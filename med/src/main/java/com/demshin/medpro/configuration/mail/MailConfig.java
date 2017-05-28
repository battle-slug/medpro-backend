package com.demshin.medpro.configuration.mail;

import java.io.IOException;
import java.util.Properties;

import com.demshin.medpro.service.EnvironmentVariablesAndProperties;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.JavaMailSenderImpl;

/**
 * Mail configuration.
 */
@Configuration
public class MailConfig {

    private static final String JAVA_MAIL_FILE = "javamail.properties";

    @Autowired
    EnvironmentVariablesAndProperties environmentVariablesAndProperties;

    @Bean
    public JavaMailSender mailSender() throws IOException {
        JavaMailSenderImpl mailSender = new JavaMailSenderImpl();
        mailSender.setHost(environmentVariablesAndProperties.getHostToSendFrom());
        mailSender.setPort(Integer.parseInt(environmentVariablesAndProperties.getPortToSendFrom()));
        mailSender.setProtocol(environmentVariablesAndProperties.getEmailFromProtocol());
        mailSender.setUsername(environmentVariablesAndProperties.getEmailToSendFrom());
        mailSender.setPassword(environmentVariablesAndProperties.getPasswordToSendFrom());
        mailSender.setJavaMailProperties(javaMailProperties());
        return mailSender;
    }

    private Properties javaMailProperties() throws IOException {
        Properties properties = new Properties();
        properties.load(new ClassPathResource(JAVA_MAIL_FILE).getInputStream());
        return properties;
    }
}
