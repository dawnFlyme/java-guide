package com.excel;

import cn.hutool.core.util.StrUtil;
import cn.hutool.crypto.SecureUtil;
import cn.hutool.poi.excel.ExcelReader;
import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelWriter;
import com.encrypt.AesUtils;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ExcelTest {
    public static void main(String[] args) throws Exception {


        final ExcelReader reader = ExcelUtil.getReader("C:\\Users\\Administrator\\Desktop\\加密前2.xlsx");

        final List<ExcelEncryptDTO> encryptDTOList = reader.readAll(ExcelEncryptDTO.class);

        System.out.println(encryptDTOList.size());

        List<ExcelEncryptDTO> finalEncryptedList = new ArrayList<>();
        for (ExcelEncryptDTO excelEncryptDTO : encryptDTOList) {
            String idCard = excelEncryptDTO.getIdCard();
            String name = excelEncryptDTO.getName();
            String phone = excelEncryptDTO.getPhone();

            ExcelEncryptDTO newEncrypted = new ExcelEncryptDTO();
            newEncrypted.setIdCard(idCard);
            newEncrypted.setName(name);
            newEncrypted.setPhone(phone);

            if (StrUtil.isNotBlank(idCard)) {
                newEncrypted.setIdMd5(SecureUtil.md5(idCard));
                newEncrypted.setIdAes(aesEncrypt(idCard));
            }

            if (StrUtil.isNotBlank(name)) {
                newEncrypted.setNameMd5(SecureUtil.md5(name));
                newEncrypted.setNameAes(aesEncrypt(name));
            }

            if (StrUtil.isNotBlank(phone)) {
                newEncrypted.setPhoneMd5(SecureUtil.md5(phone));
                newEncrypted.setPhoneAes(aesEncrypt(phone));
            }

            finalEncryptedList.add(newEncrypted);
        }

        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");
        String fileName = String.format("加密结果_%s.xlsx", LocalDateTime.now().format(dateTimeFormatter));

        String finalPath = "E:\\ALearn\\java-guide\\src\\main\\java\\com\\excel\\" + fileName;
        ExcelWriter excelWriter = ExcelUtil.getWriter(finalPath);

        Map<String, String> headerMap = buildExcelHeaderMap(ExcelEncryptDTO.class);
        headerMap.forEach(excelWriter::addHeaderAlias);
        excelWriter.setOnlyAlias(true);

        excelWriter.write(finalEncryptedList, true);
        excelWriter.close();

    }

    private static String aesEncrypt(String content) throws Exception {
        return AesUtils.encrypt(content, "aM4qskk1mvKukP6AcVMzDP4SNmQIf8Yo");
    }


    public static <T> Map<String, String> buildExcelHeaderMap(Class<T> dataClazz){
        //设置表头
        return Arrays.stream(dataClazz.getDeclaredFields())
                .filter(field -> !Modifier.isStatic(field.getModifiers()) && field.isAnnotationPresent(ExcelField.class)).collect(Collectors.toMap(Field::getName, field -> {
                    ExcelField excelField = field.getAnnotation(ExcelField.class);
                    return excelField.value();
                },(k1,k2) -> k1 , LinkedHashMap::new));
    }
}
