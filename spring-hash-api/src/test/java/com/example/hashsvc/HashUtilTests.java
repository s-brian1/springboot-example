package com.example.hashsvc;

import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

import static org.junit.jupiter.api.Assertions.*;

class HashUtilTests {

    private static String toHex(byte[] bytes) {
        StringBuilder sb = new StringBuilder(bytes.length * 2);
        for (byte b : bytes) {
            sb.append(String.format("%02x", b & 0xff));
        }
        return sb.toString();
    }

    @Test
    void sha256ProducesExpectedHexForHello() throws Exception {
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        byte[] digest = md.digest("hello".getBytes(StandardCharsets.UTF_8));
        String hex = toHex(digest);
        assertEquals("2cf24dba5fb0a30e26e83b2ac5b9e29e1b161e5c1fa7425e73043362938b9824", hex);
    }

    @Test
    void sha256AndSha512ProduceExpectedLengths() throws Exception {
        MessageDigest md256 = MessageDigest.getInstance("SHA-256");
        byte[] d256 = md256.digest("test".getBytes(StandardCharsets.UTF_8));
        assertEquals(32, d256.length);               // 32 bytes = 256 bits
        assertEquals(64, toHex(d256).length());     // 64 hex chars

        MessageDigest md512 = MessageDigest.getInstance("SHA-512");
        byte[] d512 = md512.digest("test".getBytes(StandardCharsets.UTF_8));
        assertEquals(64, d512.length);              // 64 bytes = 512 bits
        assertEquals(128, toHex(d512).length());    // 128 hex chars
    }

    @Test
    void invalidAlgorithmThrowsNoSuchAlgorithmException() {
        assertThrows(NoSuchAlgorithmException.class, () -> {
            MessageDigest.getInstance("INVALID-ALGO-123");
        });
    }
}