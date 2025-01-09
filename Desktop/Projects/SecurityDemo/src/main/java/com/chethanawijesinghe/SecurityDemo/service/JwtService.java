package com.chethanawijesinghe.SecurityDemo.service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import lombok.Data;
import org.springframework.stereotype.Service;

import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;

import java.util.Date;

import static org.springframework.cache.interceptor.SimpleKeyGenerator.generateKey;

@Service
public class JwtService {
    //භාවිත කරන්නන්ගේ දත්ත ආරක්ෂා කිරීමට JWT (authentication) සඳහා යොදා ගනු ලබන රහස් යතුරකි
    private final SecretKey secretKey;
    public JwtService() {
        try {
            //HmacSHA256 කියන hashing algorithm එක භාවිතා කර SecretKey එකක් නිර්මාණය කරයි.
            SecretKey k = KeyGenerator.getInstance("HmacSHA256").generateKey();
            //මීට පෙර සාදන ලද SecretKey එකේ encoded අගයන්ට (byte array) අනුව JWT සඳහා සුදුසු යතුරක් සාදයි.
            secretKey = Keys.hmacShaKeyFor(k.getEncoded());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }


    //මෙම method  ක්‍රියාත්මක කිරීමෙන් JWT එකක් (JSON Web Token) සාදයි.

public String getJWToken(){
        //JWT එකක් නිර්මාණය කිරීමට io.jsonwebtoken නියෝජනයක් ලෙස builder() ක්‍රමය භාවිතා කරයි.
        return Jwts.builder()
                //JWT එකේ අන්තර්ගතය නියෝජනය කරන මූලික user ID එකක් ලෙස chethana යොදා ඇත.
                // පසුකාලීනව dynamic subject එකක් යොදා ගත හැක.
                .subject("chethana")
                //JWT එක නිර්මාණය කරන විට (current date and time) නියෝජනය කරයි.
                //System.currentTimeMillis() මඟින් වත්මන් timestamp එක ලබා ගනී.
                .issuedAt(new Date(System.currentTimeMillis()))
                /*JWT එකේ කල් ඉකුත් වන දිනය (expiration date) සකසයි.
මෙහිදී 15 මිනිත්තු (1000 milliseconds * 60 seconds * 15 minutes) ක කාලසීමාවක් දක්වා තිබේ.*/
                .expiration(new Date(System.currentTimeMillis()+1000*60*15))
                //JWT එකේ signature එකක් secretKey එකෙන් නිර්මාණය කරයි.
                //මෙම secretKey එක පහසුකම් සපයන ලද hashing algorithm එකක් (HMAC SHA256) භාවිතා කර නිර්මාණය කරන ලදී.
                .signWith(secretKey)
                //JWT එක compact string එකක් ලෙස output කරයි (final format).
                .compact();
}

//token එකෙන් user එක ගන්න
public String getUsername(String token) {

    return Jwts
            //JWT එක විෂ්ලේෂණය (parsing) කිරීමට io.jsonwebtoken ගබඩාවේ parser() ක්‍රමය ආරම්භ කරයි.
            .parser()
            //Token එකේ Signature එක verify කිරීම සඳහා secretKey භාවිතා කරයි.
            .verifyWith(secretKey).build()
            /*සත්‍යාපනය (verification) අවසන්වූ පසු, JWT එකේ Signed Claims (Payload)
            විස්තර parser() මඟින් Token එකෙන් ලබා ගනී.*/
            .parseSignedClaims(token)
            //Token එකේ Payload (ඇතුළත් කරන ලද data) ලබා ගනී.
            .getPayload()
            //Token එකේ Payload (ඇතුළත් කරන ලද data) ලබා ගනී.
            .getSubject();
}


}