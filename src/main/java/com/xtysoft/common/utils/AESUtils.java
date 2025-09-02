package com.xtysoft.common.utils;

import cn.hutool.core.codec.Base64Decoder;
import cn.hutool.core.codec.Base64Encoder;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.Arrays;

public class AESUtils {
    public static final String REFERRER_CODE_PASSWORD = "ADOSFJOIFA(*ljkl";
    public static final String REFERRER_CODE_SALT = "2AKLDSRU)(#4";
    public static final String TRANSFER_ID_PASSWORD = "ADOtyikyrdgljkl";
    public static final String TRANSFER_ID_SALT = "2AKLDS34522#4";

    public static String encryptUserId(String id)  throws Exception {
        return Base64Encoder.encode(encrypt(id.getBytes(StandardCharsets.UTF_8),
                REFERRER_CODE_PASSWORD.getBytes(StandardCharsets.UTF_8),
                REFERRER_CODE_SALT.getBytes(StandardCharsets.UTF_8))
        );
    }

    public static String deCodeUserId(String ciphertextWithIv) throws Exception {
        return new String(decrypt(Base64Decoder.decode(ciphertextWithIv),
                REFERRER_CODE_PASSWORD.getBytes(StandardCharsets.UTF_8),
                REFERRER_CODE_SALT.getBytes(StandardCharsets.UTF_8)
        ));
    }

    // AES 加密，要求实现最高级别的加密
    public static String encryptTransferId(String id) throws Exception {
        return Base64Encoder.encode(encrypt(id.getBytes(StandardCharsets.UTF_8),
                TRANSFER_ID_PASSWORD.getBytes(StandardCharsets.UTF_8),
                TRANSFER_ID_SALT.getBytes(StandardCharsets.UTF_8))
        );
    }
    public static String decodeTransferId(String ciphertextWithIv) throws Exception {
        return new String(decrypt(Base64Decoder.decode(ciphertextWithIv),
                TRANSFER_ID_PASSWORD.getBytes(StandardCharsets.UTF_8),
                TRANSFER_ID_SALT.getBytes(StandardCharsets.UTF_8)
        ));
    }


    // AES 加密，要求实现最高级别的加密
    public static byte[] encrypt(byte[] plaintext, byte[] password, byte[] salt) throws Exception {
        byte[] combinedPasswordAndSalt = mergeByteArrays(password, salt);
        // 密码和盐合并生成 AES 密钥
        byte[] key = deriveKey(combinedPasswordAndSalt);
//        System.out.println("合并后的密码和盐 (Base64): " + new String(combinedPasswordAndSalt, StandardCharsets.UTF_8));



        // 创建 AES 密钥
        SecretKeySpec secretKey = new SecretKeySpec(key, "AES");

        // 生成 GCM 模式的初始化向量（IV）
        byte[] iv = new byte[12]; // GCM 默认的 IV 长度为 12 字节
        new SecureRandom().nextBytes(iv); // 使用安全随机数生成 IV

        // 创建 GCMParameterSpec (包含 IV 和认证标记长度)
        GCMParameterSpec gcmSpec = new GCMParameterSpec(128, iv); // 128 位认证标签

        // 创建 AES 加密器，使用 GCM 模式
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(Cipher.ENCRYPT_MODE, secretKey, gcmSpec);

        // 执行加密
        byte[] ciphertext = cipher.doFinal(plaintext);

        // 将 IV 和密文合并后返回（Base64 编码）
        byte[] combined = new byte[iv.length + ciphertext.length];
        System.arraycopy(iv, 0, combined, 0, iv.length);
        System.arraycopy(ciphertext, 0, combined, iv.length, ciphertext.length);


        Arrays.fill(combinedPasswordAndSalt, (byte) 0);
        return combined;
    }

    // AES 解密
    public static byte[] decrypt(byte[] ciphertextWithIv, byte[] password, byte[] salt) throws Exception {
        byte[] combinedPasswordAndSalt = mergeByteArrays(password, salt);
//        System.out.println("合并后的密码和盐 (Base64): " + new String(combinedPasswordAndSalt, StandardCharsets.UTF_8));

        // 密码和盐合并生成 AES 密钥
        byte[] key = deriveKey(combinedPasswordAndSalt);


        // 创建 AES 密钥
        SecretKeySpec secretKey = new SecretKeySpec(key, "AES");

        // 提取 IV（前 12 字节）
        byte[] iv = new byte[12];
        System.arraycopy(ciphertextWithIv, 0, iv, 0, iv.length);

        // 提取密文（剩余部分）
        byte[] ciphertext = new byte[ciphertextWithIv.length - iv.length];
        System.arraycopy(ciphertextWithIv, iv.length, ciphertext, 0, ciphertext.length);

        // 创建 GCMParameterSpec (包含 IV 和认证标记长度)
        GCMParameterSpec gcmSpec = new GCMParameterSpec(128, iv);

        // 创建 AES 解密器，使用 GCM 模式
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(Cipher.DECRYPT_MODE, secretKey, gcmSpec);

        // 执行解密
        byte[] bytes = cipher.doFinal(ciphertext);
        Arrays.fill(combinedPasswordAndSalt, (byte) 0);
        return bytes;
    }

    // 通过 PBKDF2 算法从密码派生出 AES 密钥
    private static byte[] deriveKey(byte[] password) throws Exception {
        // 盐值（固定盐，或者可以通过其他方式生成）
        byte[] salt = "随机盐值1234".getBytes("UTF-8");

        // 使用 PBKDF2 从密码和盐生成密钥
        PBEKeySpec spec = new PBEKeySpec(new String(password).toCharArray(), salt, 10000, 256);
        SecretKeyFactory keyFactory = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1");
        SecretKey secretKey = keyFactory.generateSecret(spec);
        return secretKey.getEncoded();
    }

    // 合并密码和盐为一个大字节数组
    public static byte[] mergeByteArrays(byte[] password, byte[] salt) {
        byte[] combined = new byte[password.length + salt.length];
        System.arraycopy(password, 0, combined, 0, password.length);
        System.arraycopy(salt, 0, combined, password.length, salt.length);
        return combined;
    }
//==> Parameters: 2(Long), 0(Long), 0(Long), 25105278841ee8d0493bdb5a82eb4403(String), c4883ae298ec18b22db56a0e9389166af3609b18(String), dc383648d856e7835eeb519950467e180eeac8f505741bc76c2fd2ce8bc06a3ac330521c073cd8ad5e0bad2c9b16ee1890372dbe92efc34dd928bef7b34302bd(String), 0cOhR3RsOdJ3KcBTRLrgOfc5FzlnOYD4a866CXTz8CQbFIdclZeyhgaIKU6wydIWs6gGXQZNWKzuojtWQA==(String), 0(Integer)
    // 测试代码
    public static void main(String[] args) {
        try {
            // 模拟输入的密码和盐（随机生成示例）
//            byte[] password = "123".getBytes("UTF-8");  // 非32位密码
//            byte[] salt = "7024cebb23213ca332e2e60e02b17515".getBytes("UTF-8");  // 盐值
//            String pkey = "xN3E2A7CsZ3t4QkMug2/h0TCj5C6PLJj/q+lYzeOU0l4X1Z5VEQeM6JkGGdxax38dfynl4vu0D7bBHNI";
//   byte[] salt = "03ac8067cfb278f8b84f695950db3e4c".getBytes("UTF-8");  // 盐值
//            String pkey = "CkM5pt6lQjuj0bHxHzwRD8nrzJx+Y3XEyU0E9ks4TCEZGissOpTTFYPF2ZySX+jTOwO7Ycj1EuMUKntnEA==";

//             合并密码和盐
//
//             明文数据
//
//             加密
//            byte[] ciphertext = encrypt(plaintext, password, salt);
//            System.out.println("加密后的密文 (Base64): " + Base64.getEncoder().encodeToString(ciphertext));

//             解密
//            byte[] decryptedText = decrypt(Base64.getDecoder().decode(pkey), password, salt);
//            System.out.println("解密后的明文: " + new String(decryptedText, "UTF-8"));
//            System.out.println("解密后的明文: " + Hex.toHexString(decryptedText));


        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
