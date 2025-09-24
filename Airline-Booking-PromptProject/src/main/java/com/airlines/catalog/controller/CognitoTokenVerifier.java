package com.airlines.catalog.controller;

import com.airlines.catalog.exception.AuthenticationException;
import com.auth0.jwk.Jwk;
import com.auth0.jwk.JwkProvider;
import com.auth0.jwk.UrlJwkProvider;
import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.net.URL;
import java.security.interfaces.RSAPublicKey;

@Component
public class CognitoTokenVerifier {
    
    @Value("${cognito.userpool.id}")
    private String userPoolId;
    
    @Value("${aws.region}")
    private String awsRegion;
    
    public boolean verifyToken(String token) throws AuthenticationException {
        try {
            System.out.println("token=" + token);

            String cognitoWellKnownUrl = "https://cognito-idp." + awsRegion + ".amazonaws.com/" + userPoolId + "/.well-known/jwks.json";
            JwkProvider provider = new UrlJwkProvider(new URL(cognitoWellKnownUrl));
            DecodedJWT jwt = JWT.decode(token);
            Jwk jwk = provider.get(jwt.getKeyId());
            Algorithm algorithm = Algorithm.RSA256((RSAPublicKey) jwk.getPublicKey(), null);
            JWTVerifier verifier = JWT.require(algorithm).build();
            verifier.verify(token);
            return true;
        } catch (Exception e) {
            throw new AuthenticationException(e);
        }
    }
}