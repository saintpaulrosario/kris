package com.saint.kris.service;

import com.saint.kris.model.TokenInput;
import com.saint.kris.utility.KeyLoader;
import io.jsonwebtoken.*;
import io.jsonwebtoken.io.Serializer;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.security.PrivateKey;
import java.security.PublicKey;
import java.time.Instant;
import java.util.Date;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TokenService {
    private final Serializer serializer;

    private static final long ACCESS_TOKEN_EXPIRY_MS = 60 * 60 * 10000; // 1 hour
    private static final long REFRESH_TOKEN_EXPIRY_MS = 7 * 24 * 60 * 60 * 1000; // 7 days

    private final PrivateKey privateKey = KeyLoader.loadPrivateKey(); // avoid loading multiple times
    private final PublicKey publicKey = KeyLoader.loadPublicKey();    // required for parsing JWT

    public String generateAccessToken(TokenInput input) {
        return generateJwt(input, ACCESS_TOKEN_EXPIRY_MS);
    }

    public String generateRefreshToken(TokenInput input) {
        return generateJwt(input, REFRESH_TOKEN_EXPIRY_MS);
    }

    public String generateIdToken(TokenInput input) {
        return generateJwt(input, ACCESS_TOKEN_EXPIRY_MS);
    }

    private String generateJwt(TokenInput input, long expiryMillis) {
        Instant now = Instant.now();
        return Jwts.builder()
                .json(serializer)
                .id(UUID.randomUUID().toString())
                .subject(input.getSubject())
                .issuer(input.getIssuer())
                .issuedAt(Date.from(now))
                .expiration(Date.from(now.plusMillis(expiryMillis)))
                .claims(input.getClaims())
                .claim("type", input.getType())
                .signWith(privateKey, SignatureAlgorithm.RS256)
                .compact();
    }

    public String getClaim(String token, String claimName) {
        Claims claims = getClaims(token);
        return claims.get(claimName, String.class);
    }

    public String getSubject(String token) {
        return getClaims(token).getSubject();
    }

    public Claims getClaims(String token) {
        try {
            Jws<Claims> jws = Jwts.parser()
                    .verifyWith(publicKey)
                    .build()
                    .parseSignedClaims(token);

            return jws.getPayload();
        } catch (JwtException e) {
            throw new IllegalArgumentException("Invalid JWT token", e);
        }
    }

    //TODO validate jti
    public Claims validate(String token) {
        try {
            Jws<Claims> jws = Jwts.parser()
                    .verifyWith(publicKey)
                    .build()
                    .parseSignedClaims(token);

            Claims claims = jws.getPayload();

            // Validate expiration
            Date expiration = claims.getExpiration();
            if (expiration == null || expiration.before(new Date())) {
                throw new IllegalArgumentException("Token is expired");
            }

            // Validate issued at
            Date issuedAt = claims.getIssuedAt();
            if (issuedAt == null || issuedAt.after(new Date())) {
                throw new IllegalArgumentException("Token issue time is invalid");
            }

            // Validate subject
            String subject = claims.getSubject();
            if (subject == null || subject.isEmpty()) {
                throw new IllegalArgumentException("Subject (sub) is missing in token");
            }

            // Validate issuer
            String issuer = claims.getIssuer();
            if (issuer == null || issuer.isEmpty()) {
                throw new IllegalArgumentException("Issuer (iss) is missing in token");
            }

            // Validate JWT ID
            String jti = claims.getId();
            if (jti == null || jti.isEmpty()) {
                throw new IllegalArgumentException("JWT ID (jti) is missing in token");
            }
            // Optionally log or audit the validated claims
            // logger.info("JWT validated: subject={}, issuer={}, jti={}", subject, issuer, jti);
            return claims;
        } catch (ExpiredJwtException e) {
            throw new IllegalArgumentException("Token is expired", e);
        } catch (UnsupportedJwtException e) {
            throw new IllegalArgumentException("Unsupported JWT format", e);
        } catch (MalformedJwtException e) {
            throw new IllegalArgumentException("Malformed JWT", e);
        } catch (SignatureException | SecurityException e) {
            throw new IllegalArgumentException("Invalid JWT signature", e);
        } catch (JwtException e) {
            throw new IllegalArgumentException("JWT validation failed", e);
        }
    }
}