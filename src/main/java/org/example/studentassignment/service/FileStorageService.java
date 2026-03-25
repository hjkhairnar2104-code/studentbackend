package org.example.studentassignment.service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Service
public class FileStorageService {

    private static final String ASSIGNMENT_UPLOAD_DIR = "uploads/assignments/";

    // ===============================
    // SAVE ASSIGNMENT PDF
    // ===============================
    public String saveAssignmentPdf(MultipartFile file) {
        try {
            // create directory if not exists
            File directory = new File(ASSIGNMENT_UPLOAD_DIR);
            if (!directory.exists()) {
                directory.mkdirs();
            }

            String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
            Path filePath = Paths.get(ASSIGNMENT_UPLOAD_DIR + fileName);

            Files.write(filePath, file.getBytes());

            return filePath.toString();

        } catch (Exception e) {
            return null;
        }
    }
}
