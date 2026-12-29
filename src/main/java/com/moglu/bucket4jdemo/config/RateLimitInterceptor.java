package com.moglu.bucket4jdemo.config;

import com.moglu.bucket4jdemo.model.constants.HeaderConstants;
import com.moglu.bucket4jdemo.service.ClientPlanService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.HandlerInterceptor;

import java.time.Duration;

@Component
public class RateLimitInterceptor implements HandlerInterceptor {

    private final ClientPlanService clientPlanService;

    public RateLimitInterceptor(ClientPlanService clientPlanService) {
        this.clientPlanService = clientPlanService;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        final var apiKey = request.getHeader(HeaderConstants.X_API_KEY);

        if(apiKey == null || apiKey.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Missing apiKey");
        }

        final var bucket = clientPlanService.getClientBucket(apiKey);

        final var consumptionProbe = bucket.tryConsumeAndReturnRemaining(1);
        if(consumptionProbe.isConsumed()) {
            response.addHeader(HeaderConstants.X_RATE_LIMIT_REMAINING, String.valueOf(consumptionProbe.getRemainingTokens()));
            return true;
        } else {
            final var retryAfter = Duration.ofNanos(consumptionProbe.getNanosToWaitForRefill()).toSeconds();
            response.addHeader(HeaderConstants.X_RATE_LIMIT_RETRY_AFTER_SECONDS, String.valueOf(retryAfter));
            response.sendError(HttpStatus.TOO_MANY_REQUESTS.value(), "Rate limit exceeded.");
            return false;
        }
    }
}
