package com.encrypt;

import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.Base64;
import java.util.Arrays;

/**
 * @version 1.0
 * @Author cjh
 * @Date 2025/8/29 9:40
 */
public class SM4Helper {

    // SM4 标准 S 盒表
    private static final byte[] SboxTable = {
            (byte) 0xD6, (byte) 0x90, (byte) 0xE9, (byte) 0xFE, (byte) 0xCC, (byte) 0xE1, 0x3D, (byte) 0xB7, 0x16, (byte) 0xB6, 0x14, (byte) 0xC2, 0x28, (byte) 0xFB, 0x2C, 0x05,
            0x2B, 0x67, (byte) 0x9A, 0x76, 0x2A, (byte) 0xBE, 0x04, (byte) 0xC3, (byte) 0xAA, 0x44, 0x13, 0x26, 0x49, (byte) 0x86, 0x06, (byte) 0x99,
            (byte) 0x9C, 0x42, 0x50, (byte) 0xF4, (byte) 0x91, (byte) 0xEF, (byte) 0x98, 0x7A, 0x33, 0x54, 0x0B, 0x43, (byte) 0xED, (byte) 0xCF, (byte) 0xAC, 0x62,
            (byte) 0xE4, (byte) 0xB3, 0x1C, (byte) 0xA9, (byte) 0xC9, 0x08, (byte) 0xE8, (byte) 0x95, (byte) 0x80, (byte) 0xDF, (byte) 0x94, (byte) 0xFA, 0x75, (byte) 0x8F, 0x3F, (byte) 0xA6,
            0x47, 0x07, (byte) 0xA7, (byte) 0xFC, (byte) 0xF3, 0x73, 0x17, (byte) 0xBA, (byte) 0x83, 0x59, 0x3C, 0x19, (byte) 0xE6, (byte) 0x85, 0x4F, (byte) 0xA8,
            0x68, 0x6B, (byte) 0x81, (byte) 0xB2, 0x71, 0x64, (byte) 0xDA, (byte) 0x8B, (byte) 0xF8, (byte) 0xEB, 0x0F, 0x4B, 0x70, 0x56, (byte) 0x9D, 0x35,
            0x1E, 0x24, 0x0E, 0x5E, 0x63, 0x58, (byte) 0xD1, (byte) 0xA2, 0x25, 0x22, 0x7C, 0x3B, 0x01, 0x21, 0x78, (byte) 0x87,
            (byte) 0xD4, 0x00, 0x46, 0x57, (byte) 0x9F, (byte) 0xD3, 0x27, 0x52, 0x4C, 0x36, 0x02, (byte) 0xE7, (byte) 0xA0, (byte) 0xC4, (byte) 0xC8, (byte) 0x9E,
            (byte) 0xEA, (byte) 0xBF, (byte) 0x8A, (byte) 0xD2, 0x40, (byte) 0xC7, 0x38, (byte) 0xB5, (byte) 0xA3, (byte) 0xF7, (byte) 0xF2, (byte) 0xCE, (byte) 0xF9, 0x61, 0x15, (byte) 0xA1,
            (byte) 0xE0, (byte) 0xAE, 0x5D, (byte) 0xA4, (byte) 0x9B, 0x34, 0x1A, 0x55, (byte) 0xAD, (byte) 0x93, 0x32, 0x30, (byte) 0xF5, (byte) 0x8C, (byte) 0xB1, (byte) 0xE3,
            0x1D, (byte) 0xF6, (byte) 0xE2, 0x2E, (byte) 0x82, 0x66, (byte) 0xCA, 0x60, (byte) 0xC0, 0x29, 0x23, (byte) 0xAB, 0x0D, 0x53, 0x4E, 0x6F,
            (byte) 0xD5, (byte) 0xDB, 0x37, 0x45, (byte) 0xDE, (byte) 0xFD, (byte) 0x8E, 0x2F, 0x03, (byte) 0xFF, 0x6A, 0x72, 0x6D, 0x6C, 0x5B, 0x51,
            (byte) 0x8D, 0x1B, (byte) 0xAF, (byte) 0x92, (byte) 0xBB, (byte) 0xDD, (byte) 0xBC, 0x7F, 0x11, (byte) 0xD9, 0x5C, 0x41, 0x1F, 0x10, 0x5A, (byte) 0xD8,
            0x0A, (byte) 0xC1, 0x31, (byte) 0x88, (byte) 0xA5, (byte) 0xCD, 0x7B, (byte) 0xBD, 0x2D, 0x74, (byte) 0xD0, 0x12, (byte) 0xB8, (byte) 0xE5, (byte) 0xB4, (byte) 0xB0,
            (byte) 0x89, 0x69, (byte) 0x97, 0x4A, 0x0C, (byte) 0x96, 0x77, 0x7E, 0x65, (byte) 0xB9, (byte) 0xF1, 0x09, (byte) 0xC5, 0x6E, (byte) 0xC6, (byte) 0x84,
            0x18, (byte) 0xF0, 0x7D, (byte) 0xEC, 0x3A, (byte) 0xDC, 0x4D, 0x20, 0x79, (byte) 0xEE, 0x5F, 0x3E, (byte) 0xD7, (byte) 0xCB, 0x39, 0x48
    };

    // 标准 FK 常量
    private static final int[] FK = {
            0xA3B1BAC6, 0x56AA3350, 0x677D9197, 0xB27022DC
    };

    // 修正后的 CK 常量
    private static final int[] CK = {
            0x00070E15, 0x1C232A31, 0x383F464D, 0x545B6269,
            0x70777E85, 0x8C939AA1, 0xA8AFB6BD, 0xC4CBD2D9,
            0xE0E7EEF5, 0xFC030A11, 0x181F262D, 0x343B4249,
            0x50575E65, 0x6C737A81, 0x888F969D, 0xA4ABB2B9,
            0xC0C7CED5, 0xDCE3EAF1, 0xF8FF060D, 0x141B2229,
            0x30373E45, 0x4C535A61, 0x686F767D, 0x848B9299,
            0xA0A7AEB5, 0xBCC3CAD1, 0xD8DFE6ED, 0xF4FB0209,
            0x10171E25, 0x2C333A41, 0x484F565D, 0x646B7279
    };

    // 轮密钥存储（用于调试）
    public static int[] RoundKeys;

    /**
     * 加密入口
     */
    public static String encrypt(String plainText, String keyStr) {
        byte[] keyBytes = keyStr.getBytes(StandardCharsets.US_ASCII);
        if (keyBytes.length != 16) throw new IllegalArgumentException("密钥必须为16字节");

        // 生成IV（16字节ASCII字符串）
        String ivStr = generateIV();
        byte[] ivBytes = ivStr.getBytes(StandardCharsets.US_ASCII);

        byte[] plainBytes = plainText.getBytes(StandardCharsets.UTF_8);
        byte[] paddedBytes = applyPKCS7Padding(plainBytes);
        RoundKeys = generateRoundKeys(keyBytes);

        // 加密得到密文字节数组
        byte[] encryptedBytes = sm4CBCEncrypt(paddedBytes, keyBytes, ivBytes);

        // 仅对密文部分进行Base64编码
        String encryptedBase64 = Base64.getEncoder().encodeToString(encryptedBytes);

        // 返回格式：IV(ASCII) + Base64(密文)
        return ivStr + encryptedBase64;
    }

    /**
     * 解密入口
     */
    public static String decrypt(String cipherText, String keyStr, String ivStr) {
        byte[] keyBytes = keyStr.getBytes(StandardCharsets.US_ASCII);
        byte[] ivBytes = ivStr.getBytes(StandardCharsets.US_ASCII);

        if (keyBytes.length != 16) throw new IllegalArgumentException("密钥必须为16字节");
        if (ivBytes.length != 16) throw new IllegalArgumentException("IV必须为16字节");

        byte[] cipherBytes = Base64.getDecoder().decode(cipherText);
        byte[] decryptedBytes = sm4CBCDecrypt(cipherBytes, keyBytes, ivBytes);
        byte[] unpaddedBytes = removePKCS7Padding(decryptedBytes);

        return new String(unpaddedBytes, StandardCharsets.UTF_8);
    }

    public static String decrypt(String cipherText, String keyStr) {
        byte[] keyBytes = keyStr.getBytes(StandardCharsets.US_ASCII);
        if (keyBytes.length != 16) throw new IllegalArgumentException("密钥必须为16字节");
        String ivStr = cipherText.substring(0, 16);
        byte[] ivBytes = ivStr.getBytes(StandardCharsets.US_ASCII);
        String base64Ciphertext = cipherText.substring(16);
        base64Ciphertext = base64Ciphertext.replace(" ", "+");
        byte[] cipherBytes = Base64.getDecoder().decode(base64Ciphertext);
        byte[] decryptedBytes = sm4CBCDecrypt(cipherBytes, keyBytes, ivBytes);
        byte[] unpaddedBytes = removePKCS7Padding(decryptedBytes);

        return new String(unpaddedBytes, StandardCharsets.UTF_8);
    }

    /**
     * 生成IV（集成到加密模块）
     */
    private static String generateIV() {
        final String SAFE_CHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789_-";
        SecureRandom secureRandom = new SecureRandom();
        char[] result = new char[16];

        for (int i = 0; i < 16; i++) {
            int randomInt = secureRandom.nextInt(256);
            int index = randomInt % SAFE_CHARS.length();
            result[i] = SAFE_CHARS.charAt(index);
        }

        return new String(result);
    }

    /**
     * PKCS7 填充
     */
    private static byte[] applyPKCS7Padding(byte[] data) {
        int blockSize = 16;
        int paddingLength = blockSize - (data.length % blockSize);
        if (paddingLength == 0) paddingLength = blockSize;

        byte[] paddedData = new byte[data.length + paddingLength];
        System.arraycopy(data, 0, paddedData, 0, data.length);
        for (int i = data.length; i < paddedData.length; i++) {
            paddedData[i] = (byte) paddingLength;
        }
        return paddedData;
    }

    /**
     * 移除 PKCS7 填充
     */
    private static byte[] removePKCS7Padding(byte[] data) {
        if (data.length == 0) throw new IllegalArgumentException("数据长度不能为0");

        int paddingLength = data[data.length - 1] & 0xFF;
        if (paddingLength < 1 || paddingLength > 16) {
            throw new IllegalArgumentException("无效的PKCS7填充: 填充长度超出范围(1-16)");
        }
        if (data.length < paddingLength) {
            throw new IllegalArgumentException("无效的PKCS7填充: 数据长度小于填充长度");
        }
        for (int i = data.length - paddingLength; i < data.length; i++) {
            if ((data[i] & 0xFF) != paddingLength) {
                throw new IllegalArgumentException("无效的PKCS7填充: 填充字节不一致");
            }
        }
        return Arrays.copyOfRange(data, 0, data.length - paddingLength);
    }

    /**
     * CBC 模式加密
     */
    private static byte[] sm4CBCEncrypt(byte[] data, byte[] key, byte[] iv) {
        int blockSize = 16;
        if (data.length % blockSize != 0) {
            throw new IllegalArgumentException("数据长度必须是块大小(16字节)的整数倍");
        }

        byte[] result = new byte[data.length];
        byte[] previousBlock = iv.clone();
        int[] roundKeys = generateRoundKeys(key);

        for (int i = 0; i < data.length; i += blockSize) {
            byte[] block = Arrays.copyOfRange(data, i, i + blockSize);

            // 与前序密文块异或
            for (int j = 0; j < blockSize; j++) {
                block[j] ^= previousBlock[j];
            }

            byte[] encryptedBlock = encryptBlock(block, roundKeys);
            System.arraycopy(encryptedBlock, 0, result, i, blockSize);
            previousBlock = encryptedBlock;
        }
        return result;
    }

    /**
     * CBC 模式解密
     */
    private static byte[] sm4CBCDecrypt(byte[] data, byte[] key, byte[] iv) {
        int blockSize = 16;
        if (data.length % blockSize != 0) {
            throw new IllegalArgumentException("数据长度必须是块大小(16字节)的整数倍");
        }

        byte[] result = new byte[data.length];
        byte[] previousBlock = iv.clone();
        int[] roundKeys = generateRoundKeys(key);

        for (int i = 0; i < data.length; i += blockSize) {
            byte[] cipherBlock = Arrays.copyOfRange(data, i, i + blockSize);
            byte[] decryptedBlock = decryptBlock(cipherBlock, roundKeys);

            // 与前序密文块异或
            for (int j = 0; j < blockSize; j++) {
                decryptedBlock[j] ^= previousBlock[j];
            }

            System.arraycopy(decryptedBlock, 0, result, i, blockSize);
            previousBlock = cipherBlock;  // 更新前序块为当前密文块
        }
        return result;
    }

    /**
     * 生成轮密钥
     */
    private static int[] generateRoundKeys(byte[] key) {
        int[] roundKeys = new int[32];
        int[] mk = new int[4];

        // 大端序转换：字节数组转32位整数
        for (int i = 0; i < 4; i++) {
            mk[i] = ((key[i * 4] & 0xFF) << 24) |
                    ((key[i * 4 + 1] & 0xFF) << 16) |
                    ((key[i * 4 + 2] & 0xFF) << 8) |
                    (key[i * 4 + 3] & 0xFF);
        }

        int[] k = new int[36];
        for (int i = 0; i < 4; i++) {
            k[i] = mk[i] ^ FK[i];
        }

        // 生成32轮密钥
        for (int i = 0; i < 32; i++) {
            int temp = k[i + 1] ^ k[i + 2] ^ k[i + 3] ^ CK[i];
            k[i + 4] = k[i] ^ tTransformForKey(temp);
            roundKeys[i] = k[i + 4];
        }
        return roundKeys;
    }

    /**
     * 加密单个数据块
     */
    private static byte[] encryptBlock(byte[] block, int[] roundKeys) {
        int[] x = new int[4];

        // 大端序转换
        for (int i = 0; i < 4; i++) {
            x[i] = ((block[i * 4] & 0xFF) << 24) |
                    ((block[i * 4 + 1] & 0xFF) << 16) |
                    ((block[i * 4 + 2] & 0xFF) << 8) |
                    (block[i * 4 + 3] & 0xFF);
        }

        // 32轮加密
        for (int r = 0; r < 32; r++) {
            int temp = x[1] ^ x[2] ^ x[3] ^ roundKeys[r];
            temp = tTransform(temp);
            temp ^= x[0];

            // 寄存器移位
            x[0] = x[1];
            x[1] = x[2];
            x[2] = x[3];
            x[3] = temp;
        }

        // 反序转换并输出
        int[] words = {x[3], x[2], x[1], x[0]};
        return intsToBytes(words);
    }

    /**
     * 解密单个数据块
     */
    private static byte[] decryptBlock(byte[] block, int[] roundKeys) {
        int[] x = new int[4];

        // 大端序转换
        for (int i = 0; i < 4; i++) {
            x[i] = ((block[i * 4] & 0xFF) << 24) |
                    ((block[i * 4 + 1] & 0xFF) << 16) |
                    ((block[i * 4 + 2] & 0xFF) << 8) |
                    (block[i * 4 + 3] & 0xFF);
        }

        // 32轮解密（轮密钥逆序）
        for (int r = 31; r >= 0; r--) {
            int temp = x[1] ^ x[2] ^ x[3] ^ roundKeys[r];
            temp = tTransform(temp);
            temp ^= x[0];

            // 寄存器移位
            x[0] = x[1];
            x[1] = x[2];
            x[2] = x[3];
            x[3] = temp;
        }

        // 反序转换并输出
        int[] words = {x[3], x[2], x[1], x[0]};
        return intsToBytes(words);
    }

    /**
     * T 变换（用于加解密）
     */
    private static int tTransform(int input) {
        // S盒替换
        int b0 = SboxTable[(input >>> 24) & 0xFF] & 0xFF;
        int b1 = SboxTable[(input >>> 16) & 0xFF] & 0xFF;
        int b2 = SboxTable[(input >>> 8) & 0xFF] & 0xFF;
        int b3 = SboxTable[input & 0xFF] & 0xFF;

        int output = (b0 << 24) | (b1 << 16) | (b2 << 8) | b3;

        // 线性变换 L
        return output ^ rotateLeft(output, 2) ^
                rotateLeft(output, 10) ^
                rotateLeft(output, 18) ^
                rotateLeft(output, 24);
    }

    /**
     * T' 变换（用于密钥扩展）
     */
    private static int tTransformForKey(int input) {
        // S盒替换
        int b0 = SboxTable[(input >>> 24) & 0xFF] & 0xFF;
        int b1 = SboxTable[(input >>> 16) & 0xFF] & 0xFF;
        int b2 = SboxTable[(input >>> 8) & 0xFF] & 0xFF;
        int b3 = SboxTable[input & 0xFF] & 0xFF;

        int output = (b0 << 24) | (b1 << 16) | (b2 << 8) | b3;

        // 线性变换 L'
        return output ^ rotateLeft(output, 13) ^ rotateLeft(output, 23);
    }

    /**
     * 循环左移（32位）
     */
    private static int rotateLeft(int value, int bits) {
        return (value << bits) | (value >>> (32 - bits));
    }

    /**
     * 32位整数数组转字节数组（大端序）
     */
    private static byte[] intsToBytes(int[] words) {
        byte[] result = new byte[16];
        for (int i = 0; i < 4; i++) {
            result[i * 4] = (byte) (words[i] >>> 24);
            result[i * 4 + 1] = (byte) (words[i] >>> 16);
            result[i * 4 + 2] = (byte) (words[i] >>> 8);
            result[i * 4 + 3] = (byte) words[i];
        }
        return result;
    }


    public static void main(String[] args) {
        testDecrypt();
    }
    public static void testDecrypt() {
        String key = "631B02AD47D3A54C";
        String cipher = "jlD5NTl5jUM2bRZm5acnGufWn2Dnw+atRMDQJWGXkYVZv7+FuQysmTcRJ78aquQOQ+Ni3TS5wGT29TWNiLjc807TfDrLz//kSCG91k8adhdQC7G/YQtOXN7KR8EuqhKzjj75DGupySzZefDTGCSRXrCLuuqxFOW7b05Uelsl+0/Lp6MnzVybQXcsw5330rzcRkY2AVWRN9Oz+gi2dUQQxsy17FHKi1mgzPIwYj2u/rXdkNw6Y3CaEdJRhfIVdfUC+0UjTPjXUCKwZ9/K9lBHIJFBkUeRH2YMP67mejhC/uRE13ypGnqW29Wy6n0Dc9Ljt9mnsysARg2Eu08jCRkXg4dJQrVTqyIuH5KYH98vOoYEePmKhwQZfwXlnhyYk9xRotFOB6V4rIqFu58dX3skWJ/WsP04qErNiq+oZHbVnET5WOPY2WPQGDX2tAQgnwve8anYLuie6WT0kTZigxSvSK08cEOTThr7tUzn4206SN7KyWkVb8ZfOHtrdDQDS1neI70A339Dm8GX24Nqxlat5ULFYSiM7VYdzVk+puqHSyA87LV2i13JJDkskHuqykxZXFHOq6loZZeQJ5No8kfFVBjjMhDfPIH7I9MNQE0K0My5D23BK8eSZH+jwFDPoPGcakZwQDcw2Y3MyrevHy+sWHGj4aSI0+Z5tet0x1ZOMRjsnOAp0kWKx8OlD/zU5Z90RBbE35SwD6VxBzgScPK6B+BsvKgwvST5Ulw+bwq55R+rRIOQjHhTT9oeOyaT9znYfAX7oc5vf8vsfbfkpnnWst/iV0ST8ldhblHl0Q==";
        System.out.println(decrypt(cipher,key));
        System.out.println(decrypt("zMJssKIUCkxvlY-sZQilJvsTo1QmfVsJ1Yx2VEQSSEIfwRLCxEPTbXf2oXlQDODF3cR2z15wMDf2atZKYmBQrTrOvkGhRig6JUzhA/Vlp5wlRf6RimutJMNpglSDELuLC82r56LfkMKuUR2n4tBXZDEQcBeqYU52liMwUt+CaoSdQe4hn+iTaFxYWx1zQXLMI9itNzqDl9FIFR9l","8CFA3259A4DCA819"));

    }
}