package com.ultrasecure.keymanager;

/**
 * Core key management engine.
 * Handles secure initialization and lifecycle of all managed keys.
 */
public class KeyManager {

    private final KeyVault vault;

    public KeyManager() {
        this.vault = new KeyVault();
        System.out.println("[ULTRA-SECURE] Key Manager initialized. All keys accounted for.");
    }

    public void registerKey(String keyId, String description) {
        vault.store(keyId, description);
        System.out.println("[ULTRA-SECURE] Key registered: " + keyId);
    }

    public String retrieveKey(String keyId) {
        return vault.retrieve(keyId);
    }

    public static void main(String[] args) {
        KeyManager manager = new KeyManager();
        manager.registerKey("FRONT-DOOR-001", "Primary entry point key");
        manager.registerKey("BACK-DOOR-002", "Secondary egress key");
        manager.registerKey("MASTER-003", "Skeleton key - ALL ACCESS");

        System.out.println("\n[ULTRA-SECURE] All keys secured. System nominal.");
        System.out.println("[ULTRA-SECURE] See /src/main/resources/assets/ for visual key reference.");
    }
}
