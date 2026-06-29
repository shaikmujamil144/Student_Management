package com.enterprise.studentmanagement.security.jwt;

import com.enterprise.studentmanagement.config.properties.JwtProperties;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.time.Instant;
import java.util.Base64;
import java.util.Set;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Service;

@Service
public class JwtService {

    private static final String HEADER_JSON = "{\"alg\":\"HS256\",\"typ\":\"JWT\"}";

    private final JwtProperties jwtProperties;
    private final byte[] secretBytes;

    public JwtService(JwtProperties jwtProperties) {
        this.jwtProperties = jwtProperties;
        this.secretBytes = jwtProperties.secret().getBytes(StandardCharsets.UTF_8);
    }

    public String generateToken(@NonNull String subject, @NonNull Set<String> roles) {
        long issuedAt = Instant.now().getEpochSecond();
        long expiresAt = issuedAt + (jwtProperties.expirationMinutes() * 60L);
        String payloadJson = buildPayload(subject, roles, issuedAt, expiresAt);
        String header = base64UrlEncode(HEADER_JSON.getBytes(StandardCharsets.UTF_8));
        String payload = base64UrlEncode(payloadJson.getBytes(StandardCharsets.UTF_8));
        String unsignedToken = header + "." + payload;
        return unsignedToken + "." + sign(unsignedToken);
    }

    public String extractUsername(@NonNull String token) {
        return parsePayload(token).subject();
    }

    public boolean isTokenValid(@NonNull String token, @NonNull String username) {
        ParsedPayload payload = parsePayload(token);
        return username.equals(payload.subject()) && payload.expiresAt() > Instant.now().getEpochSecond();
    }

    private ParsedPayload parsePayload(String token) {
        String[] parts = token.split("\\.");
        if (parts.length != 3) {
            throw new IllegalArgumentException("Invalid JWT format");
        }
        String unsignedToken = parts[0] + "." + parts[1];
        // Verify signature by comparing raw HMAC bytes to the decoded signature part
        try {
            byte[] signatureBytes = Base64.getUrlDecoder().decode(parts[2]);
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(secretBytes, "HmacSHA256"));
            byte[] expectedBytes = mac.doFinal(unsignedToken.getBytes(StandardCharsets.UTF_8));
            if (!MessageDigest.isEqual(expectedBytes, signatureBytes)) {
                throw new IllegalArgumentException("Invalid JWT signature");
            }
        } catch (IllegalArgumentException ex) {
            throw ex;
        } catch (Exception ex) {
            throw new IllegalStateException("Unable to verify JWT", ex);
        }
        String payloadJson = new String(Base64.getUrlDecoder().decode(parts[1]), StandardCharsets.UTF_8);
        return new ParsedPayload(extractString(payloadJson, "sub"), extractLong(payloadJson, "exp"));
    }

    private String buildPayload(String subject, Set<String> roles, long issuedAt, long expiresAt) {
        String rolesJson = roles.stream()
                .map(role -> "\"" + escapeJson(role) + "\"")
                .reduce((left, right) -> left + "," + right)
                .orElse("");
        return "{" +
                "\"sub\":\"" + escapeJson(subject) + "\"," +
                "\"iat\":" + issuedAt + "," +
                "\"exp\":" + expiresAt + "," +
                "\"roles\":[" + rolesJson + "]" +
                "}";
    }

    private String sign(String unsignedToken) {
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(secretBytes, "HmacSHA256"));
            return base64UrlEncode(mac.doFinal(unsignedToken.getBytes(StandardCharsets.UTF_8)));
        } catch (Exception ex) {
            throw new IllegalStateException("Unable to sign JWT", ex);
        }
    }

    private String base64UrlEncode(byte[] value) {
        return Base64.getUrlEncoder().withoutPadding().encodeToString(value);
    }

    private String escapeJson(String value) {
        return value.replace("\\", "\\\\").replace("\"", "\\\"");
    }

    private String extractString(String json, String key) {
        String marker = "\"" + key + "\":\"";
        int start = json.indexOf(marker);
        if (start < 0) {
            throw new IllegalArgumentException("Missing claim: " + key);
        }
        start += marker.length();
        int end = json.indexOf('"', start);
        return json.substring(start, end);
    }

    private long extractLong(String json, String key) {
        String marker = "\"" + key + "\":";
        int start = json.indexOf(marker);
        if (start < 0) {
            throw new IllegalArgumentException("Missing claim: " + key);
        }
        start += marker.length();
        int end = start;
        while (end < json.length() && Character.isDigit(json.charAt(end))) {
            end++;
        }
        return Long.parseLong(json.substring(start, end));
    }

    public static record ParsedPayload(String subject, long expiresAt) {
    }
}
