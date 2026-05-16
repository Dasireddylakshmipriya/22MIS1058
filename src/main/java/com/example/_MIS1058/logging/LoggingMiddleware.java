package com.example._MIS1058.logging;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.time.LocalDateTime;

@Component
public class LoggingMiddleware extends OncePerRequestFilter {

    private static final String ACCESS_CODE = "SfFuWg";

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {

        long startTime = System.currentTimeMillis();

        System.out.println("========== AFFORDMED LOG ==========");
        System.out.println("Access Code: " + ACCESS_CODE);
        System.out.println("Time: " + LocalDateTime.now());
        System.out.println("Method: " + request.getMethod());
        System.out.println("URI: " + request.getRequestURI());

        filterChain.doFilter(request, response);

        long endTime = System.currentTimeMillis();

        System.out.println("Status: " + response.getStatus());
        System.out.println("Execution Time: "
                + (endTime - startTime) + " ms");

        System.out.println("===================================");
    }
}