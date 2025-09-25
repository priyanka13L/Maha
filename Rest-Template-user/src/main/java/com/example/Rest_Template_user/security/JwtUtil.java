package com.example.Rest_Template_user.security;


import com.example.Rest_Template_user.entity.User;
import com.example.Rest_Template_user.repository.UserRepo;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;


import javax.crypto.SecretKey;
import java.util.Date;
import java.util.Optional;


@Component
public class JwtUtil {


    private static final String SECRET = "mySuperSecretKeyThatIsAtLeast32CharsLong123!";
    private static final SecretKey SECRET_KEY = Keys.hmacShaKeyFor(SECRET.getBytes());


    private final int jwtExpirationMs=86400000;

    public String generateToken(String username) {
        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + jwtExpirationMs))
                .signWith(SECRET_KEY)
                .compact();
    }




}

