package nexDew.example.task.service.impl;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import nexDew.example.task.dto.LoginRequestDto;
import nexDew.example.task.dto.LoginResponseDto;
import nexDew.example.task.dto.SignupRequestDto;
import nexDew.example.task.dto.SignupResponseDto;
import nexDew.example.task.entity.*;
import nexDew.example.task.exception.UserAlreadyExistsException;
import nexDew.example.task.repository.UserRepository;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@Slf4j
@RequiredArgsConstructor
public class AuthService {
    private final AuthenticationManager authenticationManager;
    private final AuthUtil authUtil;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public LoginResponseDto login(LoginRequestDto loginRequestDto) {
        // 1.
        Authentication authenticate = authenticationManager.authenticate(
                //2.
                new UsernamePasswordAuthenticationToken(loginRequestDto.getUsername(), loginRequestDto.getPassword())
        );

        // 3.
        UserEntity userEntity = (UserEntity) authenticate.getPrincipal();
        // 4.
        String token = authUtil.generateAccessToken(userEntity);
        // 5.
        return new LoginResponseDto(token, userEntity.getId());

    }

    public UserEntity signUpInternal(SignupRequestDto signupRequestDto ){
            userRepository.findByUsername(signupRequestDto.getUsername())
                    .ifPresent(u -> { throw new UserAlreadyExistsException("User is already Present");
                    });

            UserEntity userEntity = UserEntity.builder()
                    .username(signupRequestDto.getUsername())
                    .password(passwordEncoder.encode(signupRequestDto.getPassword()))
                    .email(signupRequestDto.getEmail())
                    .build();

            return userRepository.save(userEntity);
        }

        public SignupResponseDto signup(SignupRequestDto signupRequestDto) {
            UserEntity userEntity = signUpInternal(signupRequestDto);
            return new SignupResponseDto(userEntity.getId(), userEntity.getUsername());
        }

}
