package com.vavrtest;

import io.vavr.control.Try;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static io.vavr.API.$;
import static io.vavr.API.Case;
import static io.vavr.API.Match;
import static io.vavr.API.Try;

public class TryTest {
    public static void main(String[] args) {
        List<Record> records = Arrays.asList(
                new Record("", 300),
                new Record("2023-10-01", 200),
                new Record("2023-10-02", 150),
                new Record("2023-10-02", 250),
                new Record("2023-10-03", 300)
        );

        Map<String, Record> result = records.stream()
                .collect(Collectors.groupingBy(Record::getAdmissionDate))
                .values()
                .stream()
                .flatMap(List::stream)
                .collect(Collectors.toMap(
                        Record::getAdmissionDate,
                        record -> record,
                        (record1, record2) -> record1.getCost() > record2.getCost() ? record1 : record2
                ));

        // 打印结果
        result.forEach((date, record) -> System.out.println(date + ": " + record.getCost()));

        List<Record> resultList = records.stream()
                .collect(Collectors.groupingBy(Record::getAdmissionDate))
                .values()
                .stream()
                .map(recordsWithSameDate -> recordsWithSameDate.stream()
                        .max(Comparator.comparingInt(Record::getCost))
                        .orElse(null))
                .collect(Collectors.toList());

        resultList.forEach(record -> System.out.println(record.getAdmissionDate() + ": " + record.getCost()));

    }
}

class Record {
    private String admissionDate;
    private Integer cost;

    public Record(String admissionDate, Integer cost) {
        this.admissionDate = admissionDate;
        this.cost = cost;
    }

    public String getAdmissionDate() {
        return admissionDate;
    }

    public Integer getCost() {
        return cost;
    }
}
