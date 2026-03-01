package com.code.generator.service;

import com.code.generator.model.EntityModel;
import com.code.generator.util.ExcelReader;
import freemarker.template.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.zip.*;

@Service
@RequiredArgsConstructor
public class GeneratorService {

    private final Configuration freemarkerConfiguration;

    public String generateProject(MultipartFile file) throws Exception {

        // 1️⃣ Read Excel
        List<EntityModel> entities =
                ExcelReader.readEntities(file.getInputStream());

        String projectName = "generated-project";

        // 2️⃣ Create Base Folder
        Path basePath = Paths.get("generated-projects", projectName);
        Files.createDirectories(basePath);

        // 3️⃣ Create Maven Structure
        Path javaBase = basePath.resolve("src/main/java/com/example/demo");
        Path resourceBase = basePath.resolve("src/main/resources");

        Files.createDirectories(javaBase.resolve("entity"));
        Files.createDirectories(javaBase.resolve("dto"));
        Files.createDirectories(javaBase.resolve("repository"));
        Files.createDirectories(javaBase.resolve("service/impl"));
        Files.createDirectories(javaBase.resolve("controller"));
        Files.createDirectories(javaBase.resolve("mapper"));
        Files.createDirectories(javaBase);
        Files.createDirectories(resourceBase);

        // 4️⃣ Generate Files For Each Entity
        for (EntityModel entity : entities) {
            generateEntityFiles(entity, javaBase);
        }

        // 5️⃣ Generate pom.xml
        process("pom.ftl",
                basePath,
                "pom.xml",
                Map.of("basePackage", "com.example.demo"));

        process("application.ftl",
                javaBase,
                "Application.java",
                Map.of("basePackage", "com.example.demo"));

         //⃣ Generate application.yml
        process("applicationYml.ftl",
                resourceBase,
                "application.yml",
                Map.of());

        return "Project generated at: " + basePath.toAbsolutePath();
    }

    private void generateEntityFiles(EntityModel entity,
                                     Path javaBase) throws Exception {


        Map<String, Object> model = new HashMap<>();
        model.put("basePackage", "com.example.demo");
        model.put("entityName", entity.getEntityName());
        model.put("tableName", entity.getEntityName().toLowerCase());
        model.put("fields", entity.getFields());
        model.put("relationships", entity.getRelationships());

        process("entity/entity.ftl",
                javaBase,
                "entity/" + entity.getEntityName() + ".java",
                model);

        process("dto/dto.ftl",
                javaBase,
                "dto/" + entity.getEntityName() + "DTO.java",
                model);

        process("repository/repository.ftl",
                javaBase,
                "repository/" + entity.getEntityName() + "Repository.java",
                model);

        process("service/service.ftl",
                javaBase,
                "service/" + entity.getEntityName() + "Service.java",
                model);

        process("serviceImpl/serviceImpl.ftl",
                javaBase,
                "service/impl/" + entity.getEntityName() + "ServiceImpl.java",
                model);

        process("controller/controller.ftl",
                javaBase,
                "controller/" + entity.getEntityName() + "Controller.java",
                model);

        process("mapper/mapper.ftl",
                javaBase,
                "mapper/" + entity.getEntityName() + "Mapper.java",
                model);
    }

    private void process(String templateName,
                         Path base,
                         String fileName,
                         Map<String, Object> model) throws Exception {

        Template template =
                freemarkerConfiguration.getTemplate(templateName);

        Path output = base.resolve(fileName);
        Files.createDirectories(output.getParent());

        try (Writer writer = Files.newBufferedWriter(output)) {
            template.process(model, writer);
        }
    }

    private byte[] zipFolder(Path folder) throws IOException {

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ZipOutputStream zos = new ZipOutputStream(baos);

        Files.walk(folder)
                .filter(p -> !Files.isDirectory(p))
                .forEach(p -> {
                    try {
                        zos.putNextEntry(
                                new ZipEntry(folder.relativize(p).toString()));
                        Files.copy(p, zos);
                        zos.closeEntry();
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                });

        zos.close();
        return baos.toByteArray();
    }
}