package br.com.susfast.api.infra.ratelimit;

import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class RateLimiterService {
    private final Map<String, Deque<Long>> buckets = new ConcurrentHashMap<>();

    public boolean allow(String key, int maxRequests, long windowSeconds){
        long now = Instant.now().getEpochSecond();
        long windowStart = now - windowSeconds;

        buckets.putIfAbsent(key, new ArrayDeque<>());
        Deque<Long> q = buckets.get(key);

        synchronized (q){
            while (!q.isEmpty() && q.peekFirst() < windowStart){
                q.pollFirst();
            }

            if (q.size() >= maxRequests){
                return false;
            }

            q.addLast(now);
            return true;
        }
    }
}
