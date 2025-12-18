package tech.jamersondev.lab_spring_new_features.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

@Configuration
@Import(MessageConfigurationBeanRegistrar.class)
public class AppConfig {
}
