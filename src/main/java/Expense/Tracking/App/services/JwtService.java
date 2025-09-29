package Expense.Tracking.App.services;

import Expense.Tracking.App.entity.UserInfo;
import com.fasterxml.jackson.databind.DatabindException;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.security.Key;
import java.util.Date;
import java.util.Map;
import java.util.function.Function;

@Service
public class JwtService {
    public static final String SECRETE = "123523454653ygfsvsdfnsyyhtqvafb";

    public String extractUsername(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    public Date extractExpiration(String token) {
        return extractClaim(token, Claims::getExpiration);
    }

    public Boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }

    public Boolean isValidToken(String token, UserInfo userInfo) {
        return extractUsername(token).equals(userInfo.getUsername()) && !isTokenExpired(token);
    }

    public String createToken(Map<String, Object> claims, String subject) {
        return Jwts.
                builder().
                setClaims(claims).
                setSubject(subject).
                setIssuedAt(new Date(System.currentTimeMillis())).
                setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 1)).
                signWith(getSignKey(), SignatureAlgorithm.HS256).
                compact();
    }

    public <T> T extractClaim(String token, Function<Claims, T> claimResolver) {
        final Claims claims = extractAllClaims(token);
        return claimResolver.apply(claims);
    }

    public Claims extractAllClaims(String token) {
        Key key = getSignKey();
        return Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token).getBody();
    }

    public Key getSignKey() {
        byte[] keyBytes = Decoders.BASE64.decode(SECRETE);
        return Keys.hmacShaKeyFor(keyBytes);
    }
}
