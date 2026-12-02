package com.abhishek.tenanthub;

import com.abhishek.tenanthub.common.util.JsonResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class ApiInfoController {

    @GetMapping("/")
    public JsonResult<Map<String, String>> info() {
        return JsonResult.success(
                "TenantHub API is running. This host serves API requests, not the web UI.",
                Map.of("health", "/actuator/health")
        );
    }
}
