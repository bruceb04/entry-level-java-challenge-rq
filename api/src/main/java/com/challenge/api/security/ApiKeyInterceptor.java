package com.challenge.api.security;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

/*
 * This interceptor checks every incoming request for
 * an API key, and compares it to the security key in the environment variable
 * It returns a 401 if the key is missing or incorrect.
 */

@Component
public class ApiKeyInterceptor implements HandlerInterceptor {
    private static final String HEADER = "X-API-Key";

    // TODO: make sure to set the runtime environment variable for the API_SECURITY_KEY
    private final byte[] expectedKey = System.getenv("API_SECURITY_KEY") == null
            ? new byte[0]
            : System.getenv("API_SECURITY_KEY").getBytes(StandardCharsets.UTF_8);

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
            throws Exception {
        String provided = request.getHeader(HEADER);
        byte[] providedBytes = provided == null ? new byte[0] : provided.getBytes(StandardCharsets.UTF_8);

        if (!MessageDigest.isEqual(providedBytes, expectedKey) || expectedKey.length == 0) {
            response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Unauthorized");
            return false;
        }

        return true;
    }
}
