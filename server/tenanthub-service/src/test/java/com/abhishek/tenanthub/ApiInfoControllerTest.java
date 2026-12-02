package com.abhishek.tenanthub;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class ApiInfoControllerTest {

    @Test
    void rootExplainsApiPurposeAndHealthEndpoint() {
        var response = new ApiInfoController().info();

        assertThat(response.getStatus()).isEqualTo(200);
        assertThat(response.getMessage()).contains("not the web UI");
        assertThat(response.getData()).containsEntry("health", "/actuator/health");
    }
}
