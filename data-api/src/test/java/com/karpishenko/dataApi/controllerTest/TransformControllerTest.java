package com.karpishenko.dataApi.controllerTest;


import com.karpishenko.dataApi.controller.TransformController;
import com.karpishenko.dataApi.dto.ResultDto;
import com.karpishenko.dataApi.service.TransformService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.springframework.http.MediaType.APPLICATION_JSON;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(TransformController.class)
@TestPropertySource(properties = "internal.token=secret")
class TransformControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private TransformService transformService;

    @Test
    void shouldReturnForbiddenWhenHeaderIsMissing() throws Exception {
        String requestBody = """
                {
                  "text": "hello"
                }
                """;

        mockMvc.perform(post("/api/transform")
                        .contentType(APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isForbidden());
    }

    @Test
    void shouldReturnForbiddenWhenHeaderTokenIsInvalid() throws Exception {
        String requestBody = """
                {
                  "text": "hello"
                }
                """;

        mockMvc.perform(post("/api/transform")
                        .header("X-Internal-Token", "wrong-token")
                        .contentType(APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isForbidden());
    }

    @Test
    void shouldReturnOkAndTransformedResultWhenTokenIsValid() throws Exception {
        String requestBody = """
                {
                  "text": "hello"
                }
                """;

        given(transformService.transform(any()))
                .willReturn(new ResultDto("OLLEH NEW TEXT"));

        mockMvc.perform(post("/api/transform")
                        .header("X-Internal-Token", "secret")
                        .contentType(APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(APPLICATION_JSON))
                .andExpect(jsonPath("$.result").value("OLLEH NEW TEXT"));
    }
}