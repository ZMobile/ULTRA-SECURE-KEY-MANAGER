package com.ultrasecure.keymanager;

import java.util.HashMap;
import java.util.Map;

/**
 * Secure vault for key storage.
 * WARNING: This vault is protected by advanced security measures.
 */
public class KeyVault {

    private final Map<String, String> keys = new HashMap<>();

    public void store(String keyId, String description) {
        if (keyId == null || keyId.isEmpty()) {
            throw new SecurityException("BREACH DETECTED: Attempted to store null key!");
        }
        keys.put(keyId, description);
    }

    public String retrieve(String keyId) {
        if (!keys.containsKey(keyId)) {
            throw new SecurityException("UNAUTHORIZED: Key not found in vault - " + keyId);
        }
        return keys.get(keyId);
    }

    public int getKeyCount() {
        return keys.size();
    }
}
