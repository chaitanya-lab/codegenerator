package ${basePackage}.mapper;

import ${basePackage}.entity.${entityName};
import ${basePackage}.dto.${entityName}DTO;

public class ${entityName}Mapper {

    public static ${entityName}DTO toDTO(${entityName} entity) {
        if (entity == null) return null;

        return ${entityName}DTO.builder()
<#list fields as field>
                .${field.name}(entity.get${field.name?cap_first}())
</#list>
                .build();
    }

    public static ${entityName} toEntity(${entityName}DTO dto) {
        if (dto == null) return null;

        return ${entityName}.builder()
<#list fields as field>
                .${field.name}(dto.get${field.name?cap_first}())
</#list>
                .build();
    }

    public static void updateEntity(${entityName} entity, ${entityName}DTO dto) {
<#list fields as field>
        entity.set${field.name?cap_first}(dto.get${field.name?cap_first}());
</#list>
    }
}