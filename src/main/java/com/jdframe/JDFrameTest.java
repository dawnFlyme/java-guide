package com.jdframe;

import io.github.burukeyou.dataframe.iframe.JDFrame;
import io.github.burukeyou.dataframe.iframe.SDFrame;
import io.github.burukeyou.dataframe.iframe.item.FI2;
import io.github.burukeyou.dataframe.iframe.support.MaxMin;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class JDFrameTest {
    static List<Student> studentList = new ArrayList<>();

    static {
        studentList.add(new Student(1,"a","一中","一年级",11, new BigDecimal(1)));
        studentList.add(new Student(2,"a","一中","一年级",11, new BigDecimal(1)));
        studentList.add(new Student(3,"b","一中","三年级",12, new BigDecimal(2)));
        studentList.add(new Student(4,"c","二中","一年级",13, new BigDecimal(3)));
        studentList.add(new Student(5,"d","二中","一年级",14, new BigDecimal(4)));
        studentList.add(new Student(6,"e","三中","二年级",14, new BigDecimal(5)));
        studentList.add(new Student(7,"e","三中","二年级",15, new BigDecimal(5)));
    }


    public static void main(String[] args) {

        JDFrame<Student> frame = JDFrame.read(studentList);

        frame.whereEq(Student::getName,"e").toLists().forEach(System.out::println);

        Student s1 = frame.max(Student::getAge);// 获取年龄最大的学生
        Integer s2  = frame.maxValue(Student::getAge);      // 获取学生里最大的年龄
        Student s3 = frame.min(Student::getAge);// 获取年龄最小的学生
        Integer s4  = frame.minValue(Student::getAge);      // 获取学生里最小的年龄
        BigDecimal s5 = frame.avg(Student::getAge); // 获取所有学生的年龄的平均值
        BigDecimal s6 = frame.sum(Student::getAge); // 获取所有学生的年龄合计
        MaxMin<Student> s7 = frame.maxMin(Student::getAge); // 同时获取年龄最大和最小的学生
        MaxMin<Integer> s8 = frame.maxMinValue(Student::getAge); // 同时获取学生里最大和最小的年龄

        SDFrame.read(studentList)
                .whereBetween(Student::getAge,3,6) // 过滤年龄在[3，6]岁的
                .whereBetweenR(Student::getAge,3,6) // 过滤年龄在(3，6]岁的, 不含3岁
                .whereBetweenL(Student::getAge,3,6)      // 过滤年龄在[3，6)岁的, 不含6岁
                .whereNotNull(Student::getName) // 过滤名字不为空的数据， 兼容了空字符串''的判断
                .whereGt(Student::getAge,3)    // 过滤年龄大于3岁
                .whereGe(Student::getAge,3)   // 过滤年龄大于等于3岁
                .whereLt(Student::getAge,3)  // 过滤年龄小于3岁的
                .whereIn(Student::getAge, Arrays.asList(3,7,8)) // 过滤年龄为3岁 或者7岁 或者 8岁的数据
                .whereNotIn(Student::getAge, Arrays.asList(3,7,8)) // 过滤年龄不为为3岁 或者7岁 或者 8岁的数据
                .whereEq(Student::getAge,3) // 过滤年龄等于3岁的数据
                .whereNotEq(Student::getAge,3) // 过滤年龄不等于3岁的数据
                .whereLike(Student::getName,"jay") // 模糊查询，等价于 like "%jay%"
                .whereLikeLeft(Student::getName,"jay") // 模糊查询，等价于 like "jay%"
                .whereLikeRight(Student::getName,"jay");


        System.out.println(s1);
    }
}
