package com.code.generator.model;

import lombok.Getter;
import java.util.ArrayList;
import java.util.List;

@Getter
public class EntityModel {

    private final String entityName;
    private final List<FieldModel> fields = new ArrayList<>();
    private final List<RelationshipModel> relationships = new ArrayList<>();

    public EntityModel(String entityName) {
        this.entityName = entityName;
    }

    public void addField(FieldModel field) {
        fields.add(field);
    }

    public void addRelationship(RelationshipModel relationship) {
        relationships.add(relationship);
    }
}