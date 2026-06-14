package com.company.realtimechat.security;


import java.security.Key;
import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtTokenProvider {

    @Value("${application.security.jwt.secret-key}")
    private String jwtSecret;

    @Value("${application.security.jwt.expiration}")
    private long jwtExpiration;

    public String generateToken(
            String email) {

        Key key =
                Keys.hmacShaKeyFor(
                        jwtSecret.getBytes());

        Date currentDate =
                new Date();

        Date expiryDate =
                new Date(
                        currentDate.getTime()
                                + jwtExpiration);

        return Jwts.builder()
                .subject(email)
                .issuedAt(currentDate)
                .expiration(expiryDate)
                .signWith((SecretKey) key)
                .compact();
    }
}