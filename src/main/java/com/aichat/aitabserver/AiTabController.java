package com.aichat.aitabserver;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class AiTabController {

    @GetMapping("/aichat/api/aitabserver")
    public Map<String, Object> getAiTab() {
        return new HashMap<>();
    }
}
