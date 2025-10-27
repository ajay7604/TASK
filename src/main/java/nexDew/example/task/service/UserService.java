package nexDew.example.task.service;


import nexDew.example.task.entity.UserEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface UserService {


    UserEntity getUserById(Long id);

    List<UserEntity> getAllUsers();

    Boolean deleteUser(Long id);

    UserEntity createUser(UserEntity userEntity);
}
