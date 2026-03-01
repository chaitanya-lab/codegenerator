package com.code.generator.model;

import lombok.Getter;

@Getter
public class FieldModel {

    private final String name;
    private final String type;
    private final String columnName;

    public FieldModel(String name, String type, String columnName) {
        this.name = name;
        this.type = type;
        this.columnName = columnName;
    }
}