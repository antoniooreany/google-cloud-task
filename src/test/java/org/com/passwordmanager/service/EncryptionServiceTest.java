package org.com.passwordmanager.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Unit tests for {@link EncryptionService}.
 */
class EncryptionServiceTest {

    private EncryptionService encryptionService;

    @BeforeEach
    void setUp() throws Exception {
        encryptionService = new EncryptionService();
    }

    @Test
    @DisplayName("Encrypting and then decrypting should return the original data")
    void testEncryptionAndDecryption() {
        String originalData = "SuperSecretPassword123!";
        
        String encrypted = encryptionService.encrypt(originalData);
        assertNotNull(encrypted, "Encrypted data should not be null");
        assertNotEquals(originalData, encrypted, "Encrypted data should not match original data");

        String decrypted = encryptionService.decrypt(encrypted);
        assertNotNull(decrypted, "Decrypted data should not be null");
        assertEquals(originalData, decrypted, "Decrypted data should match the original data");
    }

    @Test
    @DisplayName("Decrypting invalid data should throw a RuntimeException")
    void testDecryptInvalidDataThrowsException() {
        String invalidBase64 = "ThisIsNotBase64!!!";
        
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            encryptionService.decrypt(invalidBase64);
        });
        
        assertEquals("Decryption error", exception.getMessage());
    }
}
