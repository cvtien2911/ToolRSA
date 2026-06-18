package com.rsa.tool;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.security.KeyPair;

public class MainFrame extends JFrame {

    private JTextField txtOrderId;
    private JTextField txtQuantity;
    private JTextField txtPrice;

    private JTextArea txtStatus;

    private KeyPair keyPair;

    public MainFrame() {

        setTitle("RSA Order Sign Tool");
        setSize(600, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        initUI();
    }

    private void initUI() {

        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());

        JPanel formPanel = new JPanel(new GridLayout(4, 2, 10, 10));

        formPanel.add(new JLabel("Mã đơn hàng"));
        txtOrderId = new JTextField();
        formPanel.add(txtOrderId);

        formPanel.add(new JLabel("Số lượng"));
        txtQuantity = new JTextField();
        formPanel.add(txtQuantity);

        formPanel.add(new JLabel("Đơn giá"));
        txtPrice = new JTextField();
        formPanel.add(txtPrice);

        panel.add(formPanel, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel();

        JButton btnGenerate = new JButton("Generate Key Pair");
        JButton btnSign = new JButton("Sign Order");
        JButton btnVerify = new JButton("Verify Sign");

        buttonPanel.add(btnGenerate);
        buttonPanel.add(btnSign);
        buttonPanel.add(btnVerify);

        panel.add(buttonPanel, BorderLayout.CENTER);

        txtStatus = new JTextArea(5, 30);
        txtStatus.setEditable(false);

        JScrollPane scrollPane =
                new JScrollPane(txtStatus);

        scrollPane.setPreferredSize(
                new Dimension(500, 120)
        );

        panel.add(scrollPane, BorderLayout.SOUTH);

        add(panel);

        // Sinh khóa RSA
        btnGenerate.addActionListener(e -> generateKey());

        // Ký đơn hàng
        btnSign.addActionListener(e -> signOrder());

        btnVerify.addActionListener(e -> verifySign());
    }

    private void generateKey() {

        try {

            keyPair = RSA.generateKeyPair();

            File publicFile =
                    new File("publicKey.pem");

            File privateFile =
                    new File("privateKey.pem");

            PemUtil.savePublicKey(
                    keyPair.getPublic().getEncoded(),
                    publicFile
            );

            PemUtil.savePrivateKey(
                    keyPair.getPrivate().getEncoded(),
                    privateFile
            );

            txtStatus.append(
                    "Đã tạo publicKey.pem\n"
            );

            txtStatus.append(
                    "Đã tạo privateKey.pem\n\n"
            );

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage()
            );
        }
    }

    private void signOrder() {

        try {

            if (keyPair == null) {

                JOptionPane.showMessageDialog(
                        this,
                        "Hãy tạo khóa trước"
                );

                return;
            }

            String orderId =
                    txtOrderId.getText().trim();

            String quantity =
                    txtQuantity.getText().trim();

            String price =
                    txtPrice.getText().trim();

            String data =
                    orderId + "|" +
                            quantity + "|" +
                            price;

            File signatureFile =
                    new File("signature.sig");

            Sign.signData(
                    data,
                    keyPair.getPrivate(),
                    signatureFile
            );

            txtStatus.append(
                    "Chuỗi đã ký: "
                            + data + "\n"
            );

            txtStatus.append(
                    "Đã tạo signature.sig\n\n"
            );

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage()
            );
        }
    }
    private void verifySign() {

        try {

            if (keyPair == null) {

                JOptionPane.showMessageDialog(
                        this,
                        "Chưa có public key"
                );

                return;
            }

            String data =
                    txtOrderId.getText().trim()
                            + "|"
                            + txtQuantity.getText().trim()
                            + "|"
                            + txtPrice.getText().trim();

            File signatureFile =
                    new File("signature.sig");

            boolean valid =
                    Verify.verifyData(
                            data,
                            keyPair.getPublic(),
                            signatureFile
                    );

            if (valid) {

                txtStatus.append(
                        "Verify thành công\n\n"
                );

                JOptionPane.showMessageDialog(
                        this,
                        "Chữ ký hợp lệ"
                );

            } else {

                txtStatus.append(
                        "Verify thất bại\n\n"
                );

                JOptionPane.showMessageDialog(
                        this,
                        "Chữ ký không hợp lệ"
                );
            }

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage()
            );
        }
    }
}