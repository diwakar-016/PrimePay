const API_BASE = (import.meta.env.VITE_API_BASE_URL as string | undefined) ?? '/api/v1';
let accessToken: string | null = null;
let refreshPromise: Promise<boolean> | null = null;
let onUnauthorized: (() => void) | null = null;

export type SessionUser = { id: string; name: string; email: string; role: string };
export type SessionPayload = { accessToken: string; expiresIn: number; user: SessionUser };
export function setAccessToken(token: string | null) { accessToken = token; }
export function setUnauthorizedHandler(handler: () => void) { onUnauthorized = handler; }

async function refreshAccess(): Promise<boolean> {
  if (!refreshPromise) {
    refreshPromise = fetch(`${API_BASE}/auth/refresh`, { method: 'POST', credentials: 'include' })
      .then(async (response) => {
        if (!response.ok) return false;
        const session = await response.json() as SessionPayload;
        accessToken = session.accessToken;
        return true;
      }).catch(() => false).finally(() => { refreshPromise = null; });
  }
  return refreshPromise;
}

export async function restoreSession(): Promise<SessionPayload | null> {
  const ok = await refreshAccess();
  if (!ok) return null;
  const user = await api<SessionUser>('/users/me');
  return { accessToken: accessToken!, expiresIn: 600, user };
}

export async function api<T = unknown>(path: string, init: RequestInit = {}, retried = false): Promise<T> {
  const headers = new Headers(init.headers);
  if (accessToken) headers.set('Authorization', `Bearer ${accessToken}`);
  if (init.body && !(init.body instanceof FormData) && !headers.has('Content-Type')) headers.set('Content-Type', 'application/json');
  const response = await fetch(`${API_BASE}${path}`, { ...init, headers, credentials: 'include' });
  if (response.status === 401 && !retried && !path.startsWith('/auth/')) {
    if (await refreshAccess()) return api<T>(path, init, true);
    accessToken = null;
    onUnauthorized?.();
  }
  if (!response.ok) {
    let message = `Request failed (${response.status})`;
    try { const body = await response.json() as { message?: string }; if (body.message) message = body.message; } catch { /* non-JSON error body */ }
    throw new Error(message);
  }
  if (response.status === 204) return undefined as T;
  const contentType = response.headers.get('content-type') ?? '';
  if (contentType.includes('text/csv')) return await response.blob() as T;
  return await response.json() as T;
}

export async function signIn(email: string, password: string): Promise<SessionPayload> {
  const response = await fetch(`${API_BASE}/auth/login`, { method: 'POST', credentials: 'include', headers: { 'Content-Type': 'application/json' }, body: JSON.stringify({ email, password }) });
  let body: SessionPayload & { message?: string };
  try { body = await response.json() as SessionPayload & { message?: string }; }
  catch { throw new Error(`Unable to sign in (${response.status}); check API and CORS configuration.`); }
  if (!response.ok) throw new Error(body.message ?? 'Unable to sign in');
  accessToken = body.accessToken;
  return body;
}

export async function signOut() { try { await api('/auth/logout', { method: 'POST' }); } finally { accessToken = null; } }
export function errorMessage(error: unknown): string { return error instanceof Error ? error.message : 'Something went wrong. Please try again.'; }
