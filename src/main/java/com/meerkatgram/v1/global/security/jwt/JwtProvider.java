package com.meerkatgram.v1.global.security.jwt;


import com.meerkatgram.v1.global.security.constant.RolePolicy;
import com.meerkatgram.v1.global.security.jwt.config.JwtProperties;
import com.meerkatgram.v1.global.security.jwt.constant.TokenType;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;

@Component
public class JwtProvider {
    private final JwtProperties jwtProperties;
    private final SecretKey secretKey;

    public JwtProvider(JwtProperties jwtProperties){
        this.jwtProperties = jwtProperties;
        this.secretKey = Keys.hmacShaKeyFor(Decoders.BASE64.decode(jwtProperties.secret()));
    }
    /**
     * API 요청에 사용하는 Access Token을 생성한다.
     *
     * @param userId 사용자 ID
     * @param role 사용자 권한
     * @return 생성된 Access Token
     */

    public String generateAccessToken(long userId, RolePolicy role){
    return "";
    }
    /**
     * Access Token을 재발급받을 때 사용하는 Refresh Token을 생성한다.
     *
     * @param userId 사용자 PK
     * @param role 사용자 권한
     * @return 생성된 Refresh Token
     */
    public String generateRefreshToken(long userId, RolePolicy role){
    return  this.generateToken(userId, role, TokenType.REFRESH, jwtProperties.refreshTokenExpiry());
    }
    private String generateToken(long userID, RolePolicy role, TokenType tokenType, int expiry){
    return "";
    }

}
