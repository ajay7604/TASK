package nexDew.example.task.repository;

import nexDew.example.task.entity.FileEntity;
import nexDew.example.task.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface FileRepository extends JpaRepository<FileEntity ,Long> {

     List<FileEntity> findByUser(UserEntity user);

}
