package com.jdframe;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
public class Student {
    //new Student(1,"a","一中","一年级",11, new BigDecimal(1))
    private int id;
    private String name;
    private String school;
    private String grade;
    private int age;
    private BigDecimal score;
}
