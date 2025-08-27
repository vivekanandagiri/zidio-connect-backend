package com.example.zidio.security;

import com.example.zidio.entity.User;
import com.example.zidio.repository.UserRepository;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Arrays;

@Component
public class JWTFilter extends OncePerRequestFilter {

    @Autowired
    private JWTUtil jwtUtil;

    @Autowired
    private UserRepository userRepository;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        // 1. Get the Authorization header from the request
        String authHeader = request.getHeader("Authorization");

        // 2. Check if the header exists and starts with "Bearer "
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            String token = authHeader.substring(7); // Extract the token from the header
            String email = jwtUtil.extractEmail(token); // Use your JWTUtil to get the email

            // 3. Check if the email exists and if the user is not already authenticated
            if (email != null && SecurityContextHolder.getContext().getAuthentication() == null) {
                // 4. Load the user details from the database
                User user = userRepository.findByEmail(email).orElse(null);

                if (user != null) {
                    // 5. Create an authentication token with the user's details and roles
                    UsernamePasswordAuthenticationToken authentication =
                            new UsernamePasswordAuthenticationToken(user.getEmail(), null, Arrays.asList(new SimpleGrantedAuthority("ROLE_" + user.getRole().name())));
                    
                    // 6. Set the authentication object in the SecurityContext
                    // This tells Spring Security that the current user is authenticated
                    SecurityContextHolder.getContext().setAuthentication(authentication);
                }
            }
        }

        // 7. Continue the filter chain
        filterChain.doFilter(request, response);
    }
}