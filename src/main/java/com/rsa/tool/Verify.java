package com.rsa.tool;

import java.io.File;
import java.nio.file.Files;
import java.security.PublicKey;
import java.security.Signature;

public class Verify {

    public static boolean verifyData(
            String data,
            PublicKey publicKey,
            File signatureFile
    ) throws Exception {

        byte[] signatureBytes =
                Files.readAllBytes(signatureFile.toPath());

        Signature signature =
                Signature.getInstance("SHA256withRSA");

        signature.initVerify(publicKey);

        signature.update(data.getBytes());

        return signature.verify(signatureBytes);
    }
}