package com.code.generator.model;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class RelationshipModel {

    private String type;          // OneToMany / ManyToOne
    private String targetEntity;  // Order, Customer etc.
    private String fieldName;     // orders, customer
    private String mappedBy;      // for OneToMany
    private String joinColumn;    // for ManyToOne
}