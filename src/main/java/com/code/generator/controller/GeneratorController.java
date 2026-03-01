package com.code.generator.controller;

import com.code.generator.service.GeneratorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/generator")
@RequiredArgsConstructor
public class GeneratorController {

    private final GeneratorService generatorService;

    @PostMapping(value = "/generate",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<String> generate(
            @RequestParam("file") MultipartFile file) throws Exception {

        String result = generatorService.generateProject(file);

        return ResponseEntity.ok(result);
    }
}