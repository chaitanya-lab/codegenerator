package com.code.generator.util;

import com.code.generator.model.*;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.InputStream;
import java.util.*;

public class ExcelReader {

    public static List<EntityModel> readEntities(InputStream input) throws Exception {

        Map<String, EntityModel> entityMap = new LinkedHashMap<>();

        Workbook workbook = new XSSFWorkbook(input);
        Sheet sheet = workbook.getSheetAt(0);

        for (int i = 1; i <= sheet.getLastRowNum(); i++) {

            Row row = sheet.getRow(i);
            if (row == null) continue;

            String entityName = getCell(row, 0);
            String fieldName = getCell(row, 1);
            String fieldType = getCell(row, 2);
            String relationType = getCell(row, 3);
            String targetEntity = getCell(row, 4);
            String mappedBy = getCell(row, 5);

            if (entityName == null || fieldName == null)
                continue;

            EntityModel entity = entityMap.computeIfAbsent(
                    entityName.trim(),
                    EntityModel::new
            );

            if (relationType != null && !relationType.isBlank()) {

                entity.addRelationship(new RelationshipModel(
                        relationType.trim(),
                        targetEntity.trim(),
                        fieldName.trim(),
                        mappedBy != null ? mappedBy.trim() : null,
                        fieldName.trim().toLowerCase() + "_id"
                ));

            } else if (fieldType != null) {

                entity.addField(new FieldModel(
                        fieldName.trim(),
                        fieldType.trim(),
                        fieldName.trim().toLowerCase()
                ));
            }
        }

        workbook.close();
        return new ArrayList<>(entityMap.values());
    }

    private static String getCell(Row row, int index) {
        Cell cell = row.getCell(index);
        return (cell == null) ? null : cell.getStringCellValue();
    }
}