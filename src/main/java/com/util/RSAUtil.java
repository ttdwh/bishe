package com.util;

import java.security.KeyFactory;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;

public class RSAUtil {

    /**
     * Verify if private key and public key match
     * @param privateKeyStr private key string
     * @param publicKeyStr public key string
     * @return whether they match
     */
    public static boolean verifyKeyPair(String privateKeyStr, String publicKeyStr) {
        try {
            // Decode private key
            byte[] privateKeyBytes = Base64.getDecoder().decode(privateKeyStr);
            PKCS8EncodedKeySpec privateKeySpec = new PKCS8EncodedKeySpec(privateKeyBytes);
            KeyFactory keyFactory = KeyFactory.getInstance("RSA");
            PrivateKey privateKey = keyFactory.generatePrivate(privateKeySpec);

            // Decode public key
            byte[] publicKeyBytes = Base64.getDecoder().decode(publicKeyStr);
            X509EncodedKeySpec publicKeySpec = new X509EncodedKeySpec(publicKeyBytes);
            PublicKey publicKey = keyFactory.generatePublic(publicKeySpec);

            // Verify if key pair matches
            // We can verify by signing and verifying
            // Generate test data
            byte[] testData = "test data".getBytes();
            // Sign with private key
            java.security.Signature signature = java.security.Signature.getInstance("SHA256withRSA");
            signature.initSign(privateKey);
            signature.update(testData);
            byte[] signedData = signature.sign();
            // Verify with public key
            signature.initVerify(publicKey);
            signature.update(testData);
            return signature.verify(signedData);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static void main(String[] args) {
        // Copy private key and public key from configuration file
        String privateKey = "MIIEvQIBADANBgkqhkiG9w0BAQEFAASCBKcwggSjAgEAAoIBAQCAhSMyooyqaqmMGQeL/DDkCYWUwDKiERDA9kQHcKQC4PVxhu+Qzl07qVpzzUrVXT4m+jRzlUn+3g1wtkz0fim59S8itEFMy+M741Lw0rHJfPFKvqSDyWHXJU7OG4jkmGlsRH0in01weLVwiEz+hy/pT4fI5pm+zuRE3222G2zoP9Up3D8xOBKS6agWR568OaErinmf1R5wctY0EeIoEtnQHnKGrXt01droJyGm0Scu9tdL+XjwEaIk0QME9ti3pCMrT7upON7cLrle3IemYeYGnhQjSTlBxtGZ4XQqi6Exd3gVOeRl6jbIUpd1MrwRYttvetkM20mLVfdIuRXic51RAgMBAAECggEALMw7pJ68YXqkds0SsFzLvfEDuwHzpEJGkLxGokFFKiu34kaiotsL7Ivvl4Xrm8vQqk10kwVqsYg9LxicYmzHpqYsM/CZAmffYTSv6HnItu7yPJePSNCdZhz/ByDZ6rSlqrOE2tikaZvpwrv/+oiszqqGLiUTWktLjiZDW8Lbh2iaHOj56DtC5LHbvlKXeKCzovxgTWuhZ8aClTQz9YcWZiMhm3ZlkaqsUGHVcfE19n1vtzWDC08m7QSgHvXDsekZydONrqqiKaYy55oeSuJA0ZY08gmMQuHM06ErA+l7n+3v0U6zJmtL98Yhx6qRug/OdL+knyvxt3DSByt6oftTAQKBgQC8h1BirPQrBnXUX9ZIA0axrG2UY1eEyYV0goCB0SLFvJ2VMPVpxlDZuFZsgtK181J8eD+AUplP7aUv/k+i1ZJ+1MJhTHLQMK4wJTz06YyBFyDSGLfArb5wNHHUhw22R5467m552k5Z33ZZqe5BjdriZZUyHa4skRckNYGqOmos+QKBgQCug/DHCBWy7HX5Rk6rF+NVTKOPX/LVL/Xquq5dlfk5RJIJJTetLn6ShcRcKfiGwLEPgzSiUPj9rBTzTiEP390Qjz3h5AJtpw9vNLnR4st9udgAdVwxNfcUumdBoHui/0H/4hfiQzATNDvWXF1XXQI09umJXNBQWtEHnGlKmnpBGQKBgAFBFTPS2rz+igIjsRVBkFLWRtRZ5NcpUA36YEh8z7JpEtNPRBK0Ew2fwFNwe15ihAX39tQvuH1jo1myY2095n+ZgsGK9KiV6lK/rKwkcZ7aPImpSG+ruDye3LMBQwIXb+IMfAergCHw7qSiEMe23eHrsxZmRCZfwLuo73fmc5ZhAoGAIXuTELzOXPvdTqxcn5r/tPf1UabZEmoXRqf2mGIT5Rbw5exMGGAZTMd5ey1aT5Bc6FsGGDZs70663kuZMFCFO44gE10J0jwBTBbTqB9ZZ4/mj3/05kQyWbnB4eeGkSlkYlHgvzqg2K5m5KPoDMD9kWfmOsKh/SjPfiRWV0f4ONECgYEAq/hYskJF9TvHSu84IvnkC6bdmYUhSjT9lfTmwn2Z1sQ/fR8+cCaIZATmb7StpSbKxGO4scwTY+oJIbn3fLbarxkJsI+Qs1MO1U89sYVuv7C0bY/cqr1aIdze/Jj8bF0rhKJbYhVubi+b1uMdfe16WabMBMrLTUKbl2HaIKLaT0g=";
        String publicKey = "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAg2WuJZeOsr09Z2OIdxk/UgLQH8xb+cEEv/c6xqo5R8KTnaxsrNxivUgVSD5Q3wT1q320pYKCmGLirWT8VH3YBBZB7uCi54ZkoAfUfa010RBCuQzigJ0L1Y2yodQ/cwx8kzfYgLNy8adFhNb8eejYNbIQeaynDRNDoGwN5DVfwSZwNTfXX1hhQQA1T0YNs7DtraSDpbHYDqm5bQyKWeAxvVZMp+WFQUHNPZgp2AxLw/4W7QLM7Oh3w0BqcBw54RR6t9RSWNOOGeDOEJJ4dEkGTUF+j4hUvfZLKyPlheFaLaVTVCLc/cjnGdZP1rHleWNycNtx1H2HVyU8+qF7Tqz+WQIDAQAB";

        boolean isMatch = verifyKeyPair(privateKey, publicKey);
        System.out.println("Private key and public key match: " + isMatch);
    }
}
