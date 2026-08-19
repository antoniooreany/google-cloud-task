# Technical Plan: Password Manager Encryption Service

## Architecture
- `EncryptionService` class using `javax.crypto.Cipher` and `KeyGenerator`.
- Dependency on `spring-context` for `@Service` annotation.

## Data Flow
- `encrypt(String)` -> UTF-8 bytes -> AES cipher -> Base64 encode -> String
- `decrypt(String)` -> Base64 decode -> AES cipher -> UTF-8 String

## Testing Strategy
- JUnit 5 tests.
- Verify encryption produces different output than input.
- Verify decryption of encrypted string matches original input.
- Verify exception handling on invalid Base64 input.
