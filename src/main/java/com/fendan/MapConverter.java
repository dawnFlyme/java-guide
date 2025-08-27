package com.fendan;

import com.alibaba.excel.converters.Converter;
import com.alibaba.excel.enums.CellDataTypeEnum;
import com.alibaba.excel.metadata.GlobalConfiguration;
import com.alibaba.excel.metadata.data.ReadCellData;
import com.alibaba.excel.metadata.data.WriteCellData;
import com.alibaba.excel.metadata.property.ExcelContentProperty;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.HashMap;
import java.util.Map;

public class MapConverter implements Converter<Map<String, Object>> {

    private static final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public Class<Map<String, Object>> supportJavaTypeKey() {
        return (Class<Map<String, Object>>) (Class<?>) Map.class;
    }

    @Override
    public CellDataTypeEnum supportExcelTypeKey() {
        return CellDataTypeEnum.STRING;
    }

    @Override
    public Map<String, Object> convertToJavaData(ReadCellData<?> cellData, ExcelContentProperty contentProperty,
                                                 GlobalConfiguration globalConfiguration) throws Exception {
        // 从Excel字符串转换为Map
        String jsonStr = cellData.getStringValue();
        if (jsonStr == null || jsonStr.isEmpty()) {
            return new HashMap<>();
        }
        return objectMapper.readValue(jsonStr, new TypeReference<Map<String, Object>>() {});
    }

    @Override
    public WriteCellData<?> convertToExcelData(Map<String, Object> value, ExcelContentProperty contentProperty,
                                               GlobalConfiguration globalConfiguration) throws Exception {
        // 从Map转换为Excel字符串（JSON格式）
        if (value == null) {
            return new WriteCellData<>("");
        }
        return new WriteCellData<>(objectMapper.writeValueAsString(value));
    }
}
