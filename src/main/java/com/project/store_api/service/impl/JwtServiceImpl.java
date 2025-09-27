package com.project.store_api.service.impl;

import com.project.store_api.exception.InvalidTokenException;
import com.project.store_api.exception.TokenExpiredException;
import com.project.store_api.service.JwtService;
import io.jsonwebtoken.*;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Value;

import java.security.Key;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.Map;
import java.util.function.Function;

@Service
public class JwtServiceImpl implements JwtService {

    @Value("${jwt.secret}")
    private String jwtSecret;

    @Override
    public String generateToken(UserDetails userDetails) {
        return Jwts.builder()
                .setSubject(userDetails.getUsername()) // set user identifier
                .setIssuedAt(new Date(System.currentTimeMillis())) // token creation time
                .setExpiration(Date.from(Instant.now().plus(24, ChronoUnit.HOURS))) // expires in 24 hours
                .signWith(getSigninKey(), SignatureAlgorithm.HS256) // sign with secret key
                .compact();
    }

    @Override
    public String extractUserName(String token) {
        try {
            return extractClaim(token, Claims::getSubject);
        } catch (ExpiredJwtException ex) {
            throw new TokenExpiredException("JWT token expired.");
        } catch (JwtException ex) {
            throw new InvalidTokenException("Invalid JWT token.");
        }
    }

    @Override
    public Boolean isTokenValid(String token, UserDetails userDetails) {
        try {
            final String username = extractUserName(token);
            return (username.equals(userDetails.getUsername()) && !isTokenExpired(token));
        } catch (JwtException ex) {
            throw new InvalidTokenException("Invalid JWT token.");
        }
    }

    @Override
    public String generateRefreshToken(Map<String, Object> extractClaims, UserDetails userDetails) {
        return Jwts.builder()
                .setClaims(extractClaims) // add extra claims
                .setSubject(userDetails.getUsername())
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(Date.from(Instant.now().plus(24, ChronoUnit.HOURS))) // expires in 24 hours
                .signWith(getSigninKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    /**
     * Checks if the token is expired based on its expiration claim.
     *
     * @param token
     * @return true if expired, false otherwise
     */
    private boolean isTokenExpired(String token) {
        return extractClaim(token, Claims::getExpiration).before(new Date());
    }

    /**
     * Extracts a specific claim from the token using the provided resolver function.
     *
     * @param token
     * @param claimsResolvers
     * @return extracted claim
     * @param <T>
     */
    private <T> T extractClaim(String token, Function<Claims, T> claimsResolvers) {
        final Claims claims = extractAllClaims(token);
        return claimsResolvers.apply(claims);
    }

    /**
     * Parses all claims from the JWT token.
     *
     * @param token
     * @return all claims
     */
    private Claims extractAllClaims(String token) {
        return Jwts.parserBuilder().setSigningKey(getSigninKey()).build().parseClaimsJws(token).getBody();
    }

    /**
     * Retrieves the secret key used for signing and verifying JWT tokens.
     *
     * @return signing key
     */
    private Key getSigninKey() {
        // Base64-decoded secret key for signing JWT tokens
        byte[] key = Decoders.BASE64.decode(jwtSecret);
        return Keys.hmacShaKeyFor(key);
    }
}
