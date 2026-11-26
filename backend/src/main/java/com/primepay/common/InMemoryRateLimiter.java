package com.primepay.common;
import org.springframework.http.HttpStatus;import org.springframework.scheduling.annotation.Scheduled;import org.springframework.stereotype.Component;import org.springframework.web.server.ResponseStatusException;import java.util.concurrent.ConcurrentHashMap;import java.util.concurrent.atomic.AtomicInteger;
@Component public class InMemoryRateLimiter {
 private final ConcurrentHashMap<String,Window> windows=new ConcurrentHashMap<>();
 public void check(String key,int limit){long now=System.currentTimeMillis();Window w=windows.compute(key,(k,v)->v==null||v.started()+60000<now?new Window(now,new AtomicInteger(0)):v);if(w.count().incrementAndGet()>limit)throw new ResponseStatusException(HttpStatus.TOO_MANY_REQUESTS,"Rate limit exceeded; retry shortly");}
 @Scheduled(fixedDelay=60000) void cleanup(){long edge=System.currentTimeMillis()-120000;windows.entrySet().removeIf(e->e.getValue().started()<edge);}
 private record Window(long started,AtomicInteger count){}
}
