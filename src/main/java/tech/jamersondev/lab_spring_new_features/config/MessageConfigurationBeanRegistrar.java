package tech.jamersondev.lab_spring_new_features.config;

import org.springframework.beans.factory.BeanRegistrar;
import org.springframework.beans.factory.BeanRegistry;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;
import tech.jamersondev.lab_spring_new_features.services.EmailMessageServiceImpl;
import tech.jamersondev.lab_spring_new_features.services.SmsMessageServiceImpl;

import java.util.Objects;

@Configuration
public class MessageConfigurationBeanRegistrar implements BeanRegistrar {
    @Override
    public void register(BeanRegistry registry, Environment env) {
        String messageType = env.getProperty("message.type");
        switch (Objects.requireNonNull(messageType)) {
            case "email" -> registry.registerBean(
                    "emailMessageService",
                    EmailMessageServiceImpl.class,
                    spec -> spec.description("Bean email Service register")
            );

            case "sms" -> registry.registerBean(
                    "smsMessageService",
                    SmsMessageServiceImpl.class,
                    spec -> spec.description("Bean sms Service register")
            );

            default -> throw new IllegalArgumentException("Invalid type...");
        }
    }
}
