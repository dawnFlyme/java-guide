package com.encrypt;

import cn.hutool.poi.excel.ExcelUtil;
import lombok.Data;
import org.bouncycastle.util.encoders.Base64;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.io.File;
import java.util.List;

public class AESIVUtils {
	private static final String KEY_ALGORITHM = "AES";
	private static final String DEFAULT_CIPHER_ALGORITHM = "AES/CBC/PKCS5Padding";
	private static final String KEY_CHARSET = "utf-8";
	
	/**
	 * AES 加密操作
	 *
	 * @param content  待加密内容
	 * @param password 加密密码
	 * @param iv       使用 CBC 模式，需要一个向量iv，可增加加密算法的强度
	 * @return 加密数据
	 */
	public static byte[] encrypt(String content, String password, String iv) throws Exception {
		//创建密码器
		Cipher cipher = Cipher.getInstance(DEFAULT_CIPHER_ALGORITHM);
		//密码key(超过16字节即128bit的key，需要替换jre中的local_policy.jar和US_export_policy.jar，否则报错：Illegal key size)
		SecretKeySpec keySpec = new SecretKeySpec(password.getBytes(KEY_CHARSET), KEY_ALGORITHM);
		//向量iv
		IvParameterSpec ivParameterSpec = new IvParameterSpec(iv.getBytes(KEY_CHARSET));
		//初始化为加密模式的密码器
		cipher.init(Cipher.ENCRYPT_MODE, keySpec, ivParameterSpec);
		//加密
		byte[] byteContent = content.getBytes(KEY_CHARSET);
		byte[] result = cipher.doFinal(byteContent);
		return result;
	}
	
	/**
	 * AES 解密操作
	 *
	 * @param contentBytes 密文
	 * @param password     密码
	 * @param iv           使用CBC模式，需要一个向量iv，可增加加密算法的强度
	 * @return 明文
	 */
	public static String decrypt(byte[] contentBytes, String password, String iv) throws Exception {
		Cipher cipher = Cipher.getInstance(DEFAULT_CIPHER_ALGORITHM);
		SecretKeySpec keySpec = new SecretKeySpec(password.getBytes(KEY_CHARSET), KEY_ALGORITHM);
		IvParameterSpec ivParameterSpec = new IvParameterSpec(iv.getBytes(KEY_CHARSET));
		cipher.init(Cipher.DECRYPT_MODE, keySpec, ivParameterSpec);
		byte[] result = cipher.doFinal(contentBytes);
		return new String(result, KEY_CHARSET);
	}
	
	/**
	 * 将16进制转换为二进制
	 *
	 * @param hexStr
	 * @return
	 */
	public static byte[] parseHexStr2Byte(String hexStr) {
		if (hexStr.length() < 1) {
			return null;
		}
		byte[] result = new byte[hexStr.length() / 2];
		for (int i = 0; i < hexStr.length() / 2; i++) {
			int high = Integer.parseInt(hexStr.substring(i * 2, i * 2 + 1), 16);
			int low = Integer.parseInt(hexStr.substring(i * 2 + 1, i * 2 + 2), 16);
			result[i] = (byte) (high * 16 + low);
		}
		return result;
	}

	public static void main(String args[]) throws Exception {
		String key = "IUwhVeF1qaBVS9uZJG9RuneVlPyAPLfB";
		String iv = "Otz/psGND93OQT/5";
		String data = "HelloWord";
		byte[] bytes = encrypt(data, key, iv);
		String out = decrypt(Base64.decode("PppZH3HdJTKrMGSf2VcvLqRTFoPoQXF04lnzY/0iEEo="), key, iv);

		System.out.println(out);
	}


	@Data
	public static class AesModel{
		private String user_id;
		private String identity_card_no;
	}
}
