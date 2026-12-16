package io.cloudnativedata.config.service.controller;

import io.cloudnativedata.config.service.domain.BootProperties;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.InputStream;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.util.Properties;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Slf4j
class FileControllerTest {

    @Value("${spring.cloud.config.server.native.searchLocations}")
    String searchLocation;

    private final BootProperties bootProperties = BootProperties.builder()
            .fileName("junit.properties")
            .properties("""
            name=junit
            """).build();

    @Autowired
    private FileController subject;

    @SneakyThrows
    @Test
    void saveProperties() {
       subject.saveProperties(bootProperties);

        var uri = URI.create(searchLocation+"/"+bootProperties.fileName());


        Properties props = new Properties();
        props.load(uri.toURL().openStream());

        log.info("output properties:"+props.toString());
        assertThat(props.getProperty("name")).isEqualTo("junit");

    }
}