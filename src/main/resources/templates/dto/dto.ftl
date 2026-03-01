package ${basePackage}.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ${entityName}DTO {

<#list fields as field>
    private ${field.type} ${field.name};
</#list>

}