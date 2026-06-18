package com.rsa.tool;

import java.io.File;
import java.io.FileWriter;
import java.util.Base64;

public class PemUtil {
    public static void savePublicKey(byte[] keyBytes, File file)
            throws Exception {

        String base64 = Base64.getEncoder().encodeToString(keyBytes);

        String pem =
                "-----BEGIN PUBLIC KEY-----\n"
                        + base64 +
                        "\n-----END PUBLIC KEY-----";

        try (FileWriter writer = new FileWriter(file)) {
            writer.write(pem);
        }
    }

    public static void savePrivateKey(byte[] keyBytes, File file)
            throws Exception {

        String base64 = Base64.getEncoder().encodeToString(keyBytes);

        String pem =
                "-----BEGIN PRIVATE KEY-----\n"
                        + base64 +
                        "\n-----END PRIVATE KEY-----";

        try (FileWriter writer = new FileWriter(file)) {
            writer.write(pem);
        }
    }
}
