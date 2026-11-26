import { render, screen } from '@testing-library/react';
import { MemoryRouter } from 'react-router-dom';
import { describe, expect, it, vi } from 'vitest';

vi.mock('../api', () => ({
  api: vi.fn(),
  errorMessage: (e: unknown) => String(e),
  restoreSession: vi.fn().mockResolvedValue(null),
  setAccessToken: vi.fn(),
  setUnauthorizedHandler: vi.fn(),
  signIn: vi.fn(),
  signOut: vi.fn(),
}));

import App from '../App';

describe('PrimePay route guard', () => {
  it('renders the login route for an unauthenticated session', async () => {
    render(<MemoryRouter initialEntries={['/login']}><App /></MemoryRouter>);
    expect(await screen.findByText('PrimePay')).toBeInTheDocument();
    expect(screen.getByRole('heading', { name: /welcome back/i })).toBeInTheDocument();
  });
});
