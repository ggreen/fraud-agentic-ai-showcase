package io.cloudnativedata.config.service.controller;

import io.cloudnativedata.config.service.domain.BootProperties;
import lombok.extern.slf4j.Slf4j;
import nyla.solutions.core.io.IO;
import nyla.solutions.core.io.IoWriter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.nio.file.Path;

@RestController
@RequestMapping("files")
@Slf4j
public class FileController {

    private final IoWriter ioWriter = IO.writer();

    @Value("${app.rootDir}")
    private String rootFileDir;

    @PostMapping("properties")
    public void saveProperties(@RequestBody BootProperties bootProperties) {

        log.info("Saving properties: {}", bootProperties);

        var dir = Path.of(rootFileDir,bootProperties.fileName()).toFile();

        log.info("Saving properties to: {}", dir);

        ioWriter.writeFile(dir,
                bootProperties.properties());
    }
}
