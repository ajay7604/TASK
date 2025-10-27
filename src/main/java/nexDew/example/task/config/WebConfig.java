package nexDew.example.task.config;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import nexDew.example.task.service.impl.JwtFilterAuth;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;


@Configuration
@RequiredArgsConstructor
@Slf4j
public class WebConfig {
    private final JwtFilterAuth jwtFilterAuth;

    public final String[] PUBLIC_PATH = {
            "/auth/**",
            "/api/departments/create-department",
            "/api/employees/all",
            "/api/files/upload",
            "/api/files/getLoggedInUserDoc"
    };


    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {
        httpSecurity
                .csrf(AbstractHttpConfigurer::disable)
                .sessionManagement(session-> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth
                                .requestMatchers(PUBLIC_PATH).permitAll()
                                .anyRequest().authenticated())
                .addFilterBefore(jwtFilterAuth, UsernamePasswordAuthenticationFilter.class);

        return httpSecurity.build();
    }

}
