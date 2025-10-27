package nexDew.example.task.dto;

import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserFilesResponse {
    private Long userId;
    private String username;
    private List<FileInfo> files;

    @Getter
    @Setter
    @AllArgsConstructor
    @NoArgsConstructor
    @Builder
    public static class FileInfo {
        private Long id;
        private String fileName;
        private String fileType;
        private Long fileSize;
        // if you store a file path, include here as well
    }
}
