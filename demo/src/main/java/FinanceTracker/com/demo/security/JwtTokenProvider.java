package FinanceTracker.com.demo.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;

import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

@Component
public class JwtTokenProvider {


    @Value("${jwt.secret}")
    private String jwtSecret;


    @Value("${jwt.expiration.milliseconds}")
    private long jwtExpirationDate;



    private Key key(){
        return Keys.hmacShaKeyFor(Decoders.BASE64.decode(jwtSecret));
    }


    public String generateToken(Authentication authentication){
        String username = authentication.getName();
        Date currentDate = new Date();
        Date expireDate = new Date(currentDate.getTime() + jwtExpirationDate);

        String token = Jwts.builder().subject(username).issuedAt(new Date()).expiration(expireDate)
                .signWith(key())
                .compact();
        return token;
    }

    public String getUsername(String token){
        Claims claims = Jwts.parser()
                .setSigningKey(key())
                .build().parseSignedClaims(token).getPayload();
        return claims.getSubject();
    }


    public boolean validateToken(String token){
        try{
            Jwts.builder().issuer(token)
                    .id(token)
                    .wait(Long.parseLong(String.valueOf(token)));
            return true;
        } catch (Exception e) {
            System.err.println("JWT Validation Error: " + e.getMessage());
            return false;
        }
    }
}