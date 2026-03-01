package ${basePackage}.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

import ${basePackage}.entity.${entityName};
import ${basePackage}.repository.${entityName}Repository;
import ${basePackage}.service.${entityName}Service;
import ${basePackage}.dto.${entityName}DTO;
import ${basePackage}.mapper.${entityName}Mapper;

@Service
@RequiredArgsConstructor
public class ${entityName}ServiceImpl implements ${entityName}Service {

    private final ${entityName}Repository repository;

    @Override
    public ${entityName}DTO create(${entityName}DTO dto) {
        ${entityName} entity = ${entityName}Mapper.toEntity(dto);
        return ${entityName}Mapper.toDTO(repository.save(entity));
    }

    @Override
    public ${entityName}DTO getById(Long id) {
        return repository.findById(id)
                .map(${entityName}Mapper::toDTO)
                .orElseThrow(() -> new RuntimeException("${entityName} not found"));
    }

    @Override
    public List<${entityName}DTO> getAll() {
        return repository.findAll()
                .stream()
                .map(${entityName}Mapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public ${entityName}DTO update(Long id, ${entityName}DTO dto) {
        ${entityName} existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("${entityName} not found"));

        ${entityName}Mapper.updateEntity(existing, dto);
        return ${entityName}Mapper.toDTO(repository.save(existing));
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}