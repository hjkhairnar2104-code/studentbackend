package org.example.studentassignment.security;

import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;

public class SecurityConstants {

    public static final SecretKey SECRET_KEY =
            Keys.hmacShaKeyFor(
                    "THIS_IS_A_VERY_LONG_SECRET_KEY_FOR_JWT_123456789"
                            .getBytes(StandardCharsets.UTF_8)
            );

    public static final long EXPIRATION_TIME =
            1000 * 60 * 60 * 24; // 24 hours

    public static final String TOKEN_PREFIX = "Bearer ";
    public static final String HEADER_STRING = "Authorization";
}
