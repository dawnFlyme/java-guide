package com.encrypt;

import cn.hutool.core.util.IdcardUtil;
import cn.hutool.poi.excel.ExcelReader;
import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelWriter;
import lombok.Data;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

public class YXZAESUtils {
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

	public static String desEncrypt(String message, String key) throws Exception {
		Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");

		DESKeySpec desKeySpec = new DESKeySpec(key.getBytes("UTF-8"));

		SecretKeyFactory keyFactory = SecretKeyFactory.getInstance("DES");
		SecretKey secretKey = keyFactory.generateSecret(desKeySpec);
		IvParameterSpec iv = new IvParameterSpec(key.getBytes("UTF-8"));
		cipher.init(Cipher.ENCRYPT_MODE, secretKey, iv);

		return encodeBase64(cipher.doFinal(message.getBytes("UTF-8")));
	}

	public static String desDecrypt(String message, String key) throws Exception {

		byte[] bytesrc = decodeBase64(message);//convertHexString(message);
		Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
		DESKeySpec desKeySpec = new DESKeySpec(key.getBytes("UTF-8"));
		SecretKeyFactory keyFactory = SecretKeyFactory.getInstance("DES");
		SecretKey secretKey = keyFactory.generateSecret(desKeySpec);
		IvParameterSpec iv = new IvParameterSpec(key.getBytes("UTF-8"));

		cipher.init(Cipher.DECRYPT_MODE, secretKey, iv);

		byte[] retByte = cipher.doFinal(bytesrc);
		return new String(retByte);
	}

	public static byte[] convertHexString(String ss) {
		byte digest[] = new byte[ss.length() / 2];
		for (int i = 0; i < digest.length; i++) {
			String byteString = ss.substring(2 * i, 2 * i + 2);
			int byteValue = Integer.parseInt(byteString, 16);
			digest[i] = (byte) byteValue;
		}

		return digest;
	}

	public static String toHexString(byte b[]) {
		StringBuffer hexString = new StringBuffer();
		for (int i = 0; i < b.length; i++) {
			String plainText = Integer.toHexString(0xff & b[i]);
			if (plainText.length() < 2)
				plainText = "0" + plainText;
			hexString.append(plainText);
		}

		return hexString.toString();
	}

	public static String encodeBase64(byte[] b) {
		return org.apache.commons.codec.binary.Base64.encodeBase64String(b);
	}

	public static byte[] decodeBase64(String base64String) {
		return org.apache.commons.codec.binary.Base64.decodeBase64(base64String);
	}

	@Data
	public class TFModel{
		private String      client_id;
		private String		name;
		private String		phone;
		private String		birthday;
		private String		id_no;
		private String		id_no_decry;
		private String		id_type;
		private String		customer_name;
		private String		customer_birthday;
		private String		customer_id_no;
		private String		customer_id_no_decry;
		private String		idCardBirthday;
		private int		    idCardAge;
		private String		product_code;
		private String		product_name;
		private String		policy_no;
		private String		effective_time;
		private String		expiry_time;
		private String		invalid_time;
		private String		service_effective_time;
		private String		service_expiry_time;
		private String		create_time;
		private String		update_time;

	}

	public static void main(String args[]) throws Exception {
//		String key = "IUwhVeF1qaBVS9uZJG9RuneVlPyAPLfB";
//		String iv = "Otz/psGND93OQT/5";

		//prod
		String key = "IUwhVeF1qaBVS9uZJG9RuneVlPyAPLfB";
		String iv = "Otz/psGND93OQT/5";

		String out3 = decrypt(decodeBase64("GQRVqrq8PngN6Jn1YJiXJA=="), key, iv);
		System.out.println(out3);

		final ExcelReader reader = ExcelUtil.getReader("C:\\Users\\Administrator\\Desktop\\tongfang_202410151452.xlsx");

        final List<TFModel> list = reader.readAll(TFModel.class).stream().peek(x -> {


            try {

				final String idCard = decrypt(decodeBase64(x.getCustomer_id_no()), key, iv);
				x.setCustomer_id_no_decry(idCard);

				if (IdcardUtil.isValidCard(idCard)) {
					final String birthByIdCard = IdcardUtil.getBirthByIdCard(idCard);

					final int age = IdcardUtil.getAgeByIdCard(idCard);

					x.setIdCardBirthday(birthByIdCard);
					x.setIdCardAge(age);
				}

			}catch (Exception e){
                e.printStackTrace();
            }
        }).collect(Collectors.toList());

        ExcelWriter excelWriter = ExcelUtil.getWriter("C:\\Users\\Administrator\\Desktop\\tongfang_202410151452_res.xlsx");

        excelWriter.write(list);

        excelWriter.close();
	}
}
