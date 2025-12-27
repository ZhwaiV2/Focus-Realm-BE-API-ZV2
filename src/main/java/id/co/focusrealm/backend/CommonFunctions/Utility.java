package id.co.focusrealm.backend.CommonFunctions;

import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.argon2.Argon2PasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class Utility {

    public static String generateId() {
        String id = UUID.randomUUID().toString().replace("-", "");
        return id;
    }

    @Bean
    public PasswordEncoder passwordEncoder(){
        return new Argon2PasswordEncoder(16, 32, 1, 1 << 13, 3);
    }

}
