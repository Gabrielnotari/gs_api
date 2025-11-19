package br.com.gs.service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

import javax.crypto.spec.SecretKeySpec;
import javax.crypto.SecretKey;
import java.util.Date;

public class TokenService {

    private static final String SECRET = "MINHA_CHAVE_SECRETA_MUITO_FORTE_12345";
    private static final long EXPIRATION = 1000 * 60 * 60 * 24;

    private static SecretKey gerarChave() {
        return new SecretKeySpec(SECRET.getBytes(), SignatureAlgorithm.HS256.getJcaName());
    }

    public static String gerarToken(String email) {
        return Jwts.builder()
                .setSubject(email)
                .setIssuer("SistemaGS")
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION))
                .signWith(gerarChave())
                .compact();
    }

    public static String validarToken(String token) {
        try {
            Claims claims = Jwts.parserBuilder()
                    .setSigningKey(gerarChave())
                    .build()
                    .parseClaimsJws(token)
                    .getBody();

            return claims.getSubject();
        } catch (Exception e) {
            System.out.println("Erro ao validar token: " + e.getMessage());
            return null;
        }
    }
}
