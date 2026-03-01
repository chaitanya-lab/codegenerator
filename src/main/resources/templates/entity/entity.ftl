package ${basePackage}.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.*;

<#-- Check if relationships exist -->
<#assign hasOneToMany = false>
<#assign hasManyToOne = false>

<#if relationships?has_content>
    <#list relationships as rel>
        <#if rel.type == "OneToMany">
            <#assign hasOneToMany = true>
        </#if>
        <#if rel.type == "ManyToOne">
            <#assign hasManyToOne = true>
        </#if>
    </#list>
</#if>

@Entity
@Table(name = "${tableName}")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ${entityName} {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    <#-- Normal Fields -->
    <#if fields?has_content>
        <#list fields as field>
    @Column(name = "${field.columnName}")
    private ${field.type} ${field.name};

        </#list>
    </#if>

    <#-- Relationships -->
    <#if relationships?has_content>

        <#list relationships as relationship>

            <#if relationship.type == "OneToMany">

    @OneToMany(mappedBy = "${relationship.mappedBy}", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<${relationship.targetEntity}> ${relationship.fieldName} = new HashSet<>();

            </#if>

            <#if relationship.type == "ManyToOne">

    @ManyToOne
    @JoinColumn(name = "${relationship.joinColumn}")
    private ${relationship.targetEntity} ${relationship.fieldName};

            </#if>

        </#list>

    </#if>

}