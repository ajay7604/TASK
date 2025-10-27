package nexDew.example.task.controller;

import nexDew.example.task.dto.UserFilesResponse;
import nexDew.example.task.service.impl.FileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/files")
public class FileController {

    @Autowired
    private FileService fileService;

    @PostMapping("/upload")
    public ResponseEntity<String> uploadFile(@RequestParam("file") MultipartFile file) {
        try {
            String path = fileService.saveFile(file);
            return ResponseEntity.ok("File uploaded successfully: " + path);
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Could not upload the file: " + e.getMessage());
        }
    }


    @GetMapping("/getLoggedInUserDoc")
    public ResponseEntity<UserFilesResponse> getLoggedInUserDocs() {
        UserFilesResponse response = fileService.getLoggedInUserDocs();
        return ResponseEntity.ok(response);
    }
}