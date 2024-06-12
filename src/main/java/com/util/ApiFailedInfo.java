package com.util;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ApiFailedInfo {
    private String companyName;
    private String failedMsg;
    private int alarmNum;
}
