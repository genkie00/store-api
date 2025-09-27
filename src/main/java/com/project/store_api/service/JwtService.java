package com.project.store_api.service;

import org.springframework.security.core.userdetails.UserDetails;

import java.util.Map;

public interface JwtService {

    /**
     * Extracts the username (subject) from the JWT token.
     *
     * @param token
     * @return username
     */
    String extractUserName(String token);

    /**
     * Generates a JWT token for the given user details with a fixed expiration time.
     *
     * @param userDetails
     * @return token
     */
    String generateToken(UserDetails userDetails);

    /**
     * Validates the JWT token against the provided user details.
     * Checks if the username matches and token is not expired.
     *
     * @param token
     * @param userDetails
     * @return true if valid, false otherwise
     */
    Boolean isTokenValid(String token, UserDetails userDetails);

    /**
     * Generates a refresh JWT token with additional claims.
     *
     * @param extractClaims
     * @param userDetails
     * @return refresh token
     */
    String generateRefreshToken(Map<String, Object> extractClaims, UserDetails userDetails);
}
