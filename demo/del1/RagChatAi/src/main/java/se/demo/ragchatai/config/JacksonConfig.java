package se.demo.ragchatai.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/*
 Registrerar standardinställningar för JSON-serialisering i HTTP-lagret.
 */
@Configuration
public class JacksonConfig {

    /*
     Exponerar den delade ObjectMapper som används för förfrågningar och svar.
     */
    @Bean
    ObjectMapper objectMapper() {
        return new ObjectMapper();
    }
}
