package ${basePackage}.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

import ${basePackage}.service.${entityName}Service;
import ${basePackage}.dto.${entityName}DTO;

@RestController
@RequestMapping("/api/${entityName?lower_case}s")
@RequiredArgsConstructor
public class ${entityName}Controller {

    private final ${entityName}Service service;

    @PostMapping
    public ResponseEntity<${entityName}DTO> create(@RequestBody ${entityName}DTO dto) {
        return ResponseEntity.ok(service.create(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<${entityName}DTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @GetMapping
    public ResponseEntity<List<${entityName}DTO>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @PutMapping("/{id}")
    public ResponseEntity<${entityName}DTO> update(@PathVariable Long id,
                                                   @RequestBody ${entityName}DTO dto) {
        return ResponseEntity.ok(service.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}