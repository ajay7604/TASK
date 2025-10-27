package nexDew.example.task.service.impl;

import lombok.RequiredArgsConstructor;
import nexDew.example.task.dto.UserFilesResponse;
import nexDew.example.task.entity.FileEntity;
import nexDew.example.task.entity.UserEntity;
import nexDew.example.task.repository.FileRepository;
import nexDew.example.task.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.List;

@Service
@RequiredArgsConstructor
public class FileService {

private final FileRepository fileRepository;
private final UserRepository userRepository;
    private final String UPLOAD_DIR = "uploads/";

    public String saveFile(MultipartFile file) throws IOException {
        File uploadDir = new File(UPLOAD_DIR);
        if (!uploadDir.exists()) {
            uploadDir.mkdirs();
        }

        String filePath = uploadDir.getAbsolutePath() + File.separator + file.getOriginalFilename();
        file.transferTo(new File(filePath));

        UserEntity user = getCurrentUser();
        FileEntity fileEntity = FileEntity.builder()
                .fileName(file.getOriginalFilename())
                .fileType(file.getContentType())
                .fileSize(file.getSize())
                .data(file.getBytes())
                .user(user)
                .build();

        fileRepository.save(fileEntity);  // Saves in DB

        return file.getOriginalFilename();  //
    }



    public UserFilesResponse getLoggedInUserDocs() {
        UserEntity user = getCurrentUser();
        List<FileEntity> files = fileRepository.findByUser(user);

        List<UserFilesResponse.FileInfo> fileInfoList = files.stream()
                .map(f -> UserFilesResponse.FileInfo.builder()
                        .id(f.getId())
                        .fileName(f.getFileName())
                        .fileType(f.getFileType())
                        .fileSize(f.getFileSize())
                        .build())
                .toList();

        return UserFilesResponse.builder()
                .userId(user.getId())
                .username(user.getUsername())
                .files(fileInfoList)
                .build();
    }

    private UserEntity getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found: " + username));
    }
}

