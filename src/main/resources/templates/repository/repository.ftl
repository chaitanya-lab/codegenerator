package ${basePackage}.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ${basePackage}.entity.${entityName};

@Repository
public interface ${entityName}Repository extends JpaRepository<${entityName}, Long> {

}