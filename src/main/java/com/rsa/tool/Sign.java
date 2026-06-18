package com.rsa.tool;

import java.io.File;
import java.nio.file.Files;
import java.security.PrivateKey;
import java.security.Signature;

public class Sign {
    public static void signData(
            String data,
            PrivateKey privateKey,
            File outputFile
    ) throws Exception {

        // Dùng SHA256withRSA để ký dữ liệu
        Signature signature =
                Signature.getInstance("SHA256withRSA");

        signature.initSign(privateKey);

        // Đưa dữ liệu vào để ký
        signature.update(data.getBytes());

        byte[] signed =
                signature.sign();

        // Lưu chữ ký ra file .sig
        Files.write(
                outputFile.toPath(),
                signed
        );
    }
}
