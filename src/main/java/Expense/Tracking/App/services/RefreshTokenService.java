package Expense.Tracking.App.services;

import Expense.Tracking.App.entity.RefreshToken;
import Expense.Tracking.App.entity.UserInfo;
import Expense.Tracking.App.respository.RefreshTokenRespository;
import Expense.Tracking.App.respository.UserRepository;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.time.Instant;
import java.util.Date;
import java.util.Optional;
import java.util.UUID;

@Service
public class RefreshTokenService {
    @Autowired
    RefreshTokenRespository refreshTokenRespository;
    @Autowired
    UserRepository userRepository;

    public RefreshToken createRefreshToken(String username) {
        UserInfo userInfoExtracted = userRepository.findByUsername(username);
        RefreshToken refreshToken = RefreshToken.builder().
                userInfo(userInfoExtracted).
                token(UUID.randomUUID().toString()).
                expiryDate(Instant.now().plusMillis(600000))
                .build();
        return refreshTokenRespository.save(refreshToken);
    }

    public RefreshToken isRefreshTokenExpired(RefreshToken token) {
        if (token.getExpiryDate().compareTo(Instant.now()) < 0) {
            refreshTokenRespository.delete(token);
            throw new RuntimeException("Refresh Token expired and sign in");
        }
        return token;
    }

    public String findbyToken(String token){
        return refreshTokenRespository.findByToken(token);
    }
}
