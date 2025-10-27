package nexDew.example.task.entity;



import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "files")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FileEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fileName;

    private String fileType;

    @Lob   // Large Object for binary data
    @Column(nullable = false, columnDefinition = "LONGBLOB") // For MySQL
    private byte[] data;

    private Long fileSize; // optional for easy querying

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "USER")
    private UserEntity user;

}
