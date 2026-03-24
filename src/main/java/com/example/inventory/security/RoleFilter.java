package com.example.inventory.security;

import java.io.IOException;

import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class RoleFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(HttpServletRequest req, HttpServletResponse res, FilterChain chain)
            throws ServletException, IOException {

        if (req.getRequestURI().startsWith("/admin")) {
            String role = req.getHeader("X-Role");
            if (!"GLOBAL_ADMIN".equals(role)) {
                res.sendError(403, "Forbidden");
                return;
            }
        }

        chain.doFilter(req, res);
    }
}