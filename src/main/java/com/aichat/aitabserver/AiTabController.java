package com.aichat.aitabserver;

import org.springframework.core.io.ClassPathResource;
import org.springframework.http.MediaType;
import org.springframework.util.StreamUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

@RestController
public class AiTabController {

    @GetMapping(value = "/aichat/api/aitabserver", produces = MediaType.APPLICATION_JSON_VALUE)
    public String getAiTab() throws IOException {
        ClassPathResource resource = new ClassPathResource("demo.json");
        try (InputStream is = resource.getInputStream()) {
            return StreamUtils.copyToString(is, StandardCharsets.UTF_8);
        }
    }
}
