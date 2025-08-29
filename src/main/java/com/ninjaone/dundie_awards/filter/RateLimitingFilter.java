package com.ninjaone.dundie_awards.filter;

import com.ninjaone.dundie_awards.service.ActivityService;
import io.github.bucket4j.BandwidthBuilder;
import io.github.bucket4j.Bucket;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.time.Duration;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

@RequiredArgsConstructor
public class RateLimitingFilter extends OncePerRequestFilter {
    private final ActivityService activityService;
    private final ConcurrentMap<String, Bucket> buckets = new ConcurrentHashMap<>();

    private final int TOKEN_LIMIT = 3;
    private final int TOKEN_REFILL = 1;
    private final Duration TOKEN_REFILL_INTERVAL = Duration.ofSeconds(30);

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String clientIp = request.getRemoteAddr();
        Bucket bucket = getBucket(clientIp);

        if (bucket.tryConsume(1)) {
            filterChain.doFilter(request, response);
        } else {
            response.setStatus(HttpStatus.TOO_MANY_REQUESTS.value());
            response.getWriter().write("Too Many Requests");
            response.getWriter().flush();

            activityService.logActivityEvent(request, response);
        }
    }

    private Bucket getBucket(String clientId) {
        return buckets.computeIfAbsent(clientId, id -> {
            var limit = BandwidthBuilder.builder()
                    .capacity(TOKEN_LIMIT)
                    .refillIntervally(TOKEN_REFILL, TOKEN_REFILL_INTERVAL)
                    .build();

            return Bucket.builder().addLimit(limit).build();
        });
    }
}
