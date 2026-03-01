package ${basePackage}.service;

import java.util.List;
import ${basePackage}.dto.${entityName}DTO;

public interface ${entityName}Service {

    ${entityName}DTO create(${entityName}DTO dto);

    ${entityName}DTO getById(Long id);

    List<${entityName}DTO> getAll();

    ${entityName}DTO update(Long id, ${entityName}DTO dto);

    void delete(Long id);
}