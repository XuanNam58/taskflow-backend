package org.xuannam.taskflowbackend.common.exception;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.boot.test.system.CapturedOutput;
import org.springframework.boot.test.system.OutputCaptureExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.mock.web.MockHttpServletRequest;
import org.xuannam.taskflowbackend.common.response.ErrorResponse;

import static org.assertj.core.api.Assertions.assertThat;

@ExtendWith(OutputCaptureExtension.class)
public class GlobalExceptionHandlerTest {

    @Test
    @DisplayName("should log error when 500 error occurs")
    void shouldLogErrorWhen500Error(CapturedOutput output) {
        ResponseEntity<ErrorResponse> errorResponse = new GlobalExceptionHandler()
                .handleException(
                        new IllegalStateException("boom"),
                        new MockHttpServletRequest("GET", "/api/x")
                );
        
        ErrorResponse errorBody = errorResponse.getBody();
        assertThat(errorResponse.getStatusCode()).isEqualTo(HttpStatus.INTERNAL_SERVER_ERROR);
        assertThat(errorBody).isNotNull();
        assertThat(errorBody.message()).doesNotContain("boom");
        assertThat(output.getOut()).contains("boom");
    }
}
