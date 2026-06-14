package com.shuttle.linkedIn.commonAuth.auth;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
@Slf4j
public class RequestInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String userId = request.getHeader("X-User-Id");
        log.info("requestor userId: {}", userId);
        if (userId != null) {
            AuthContextHolder.setCurrentUserAuthContext(
                    AuthContext.builder()
                        .userId(Long.valueOf(userId))
                        .build()
                    );
        }
        else {
            response.sendError(
                    HttpServletResponse.SC_UNAUTHORIZED,
                    "Missing X-User-Id in the headers"
            );
            return false;
        }
        return HandlerInterceptor.super.preHandle(request, response, handler);
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
        AuthContextHolder.clear();
        HandlerInterceptor.super.afterCompletion(request, response, handler, ex);
    }
}
