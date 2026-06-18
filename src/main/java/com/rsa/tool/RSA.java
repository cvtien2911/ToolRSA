package com.rsa.tool;

import java.security.KeyPair;
import java.security.KeyPairGenerator;

public class RSA {
    protected static KeyPair generateKeyPair() throws Exception {

        KeyPairGenerator generator =
                KeyPairGenerator.getInstance("RSA");

        generator.initialize(2048);

        return generator.generateKeyPair();
    }
}
