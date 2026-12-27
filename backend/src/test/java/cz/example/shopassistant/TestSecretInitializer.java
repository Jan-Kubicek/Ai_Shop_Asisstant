package cz.example.shopassistant;

import java.util.UUID;

import org.springframework.context.ApplicationContextInitializer;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.core.env.MapPropertySource;

/**
 * Vygeneruje náhodný JWT secret pro testovací kontext.
 * V repozitáři není žádná pevná hodnota tajemství.
 */
public class TestSecretInitializer
        implements ApplicationContextInitializer<ConfigurableApplicationContext> {

    @Override
    public void initialize(ConfigurableApplicationContext context) {
        String secret = UUID.randomUUID().toString() + UUID.randomUUID().toString();
        context.getEnvironment().getPropertySources().addFirst(
                new MapPropertySource("testGeneratedSecret",
                        java.util.Map.of("app.jwt.secret", secret)));
    }
}
