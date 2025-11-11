package com.besysoft.talentManager.web;

import com.besysoft.talentManager.csv.CsvImportService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/event-acces")
@RequiredArgsConstructor
@Slf4j
public class EventAccesCsvController {

    private final CsvImportService csvImportService;

    @PostMapping("/upload-csv")
    public ResponseEntity<?> upload(@RequestParam("file") MultipartFile file) throws Exception {
        if (file == null || file.isEmpty()) {
            return ResponseEntity.badRequest()
                    .body(java.util.Collections.singletonMap("error", "No se recibió archivo"));
        }

        java.nio.file.Path tempDir = java.nio.file.Files.createTempDirectory("event-acces-import-");
        java.nio.file.Path csvPath = tempDir.resolve("EventAcces.csv");

        java.nio.file.Files.copy(file.getInputStream(), csvPath, java.nio.file.StandardCopyOption.REPLACE_EXISTING);

        long total = csvImportService.importEventAccesFromCsv(csvPath.toFile());

        java.util.Map<String, Object> body = new java.util.LinkedHashMap<String, Object>();
        body.put("status", "ok");
        body.put("rowsInTable", total);
        body.put("storedFile", csvPath.toString());

        return ResponseEntity.ok(body);
    }

}
