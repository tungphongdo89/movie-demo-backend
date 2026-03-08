package com.tunght;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class MovieControllerSecurityTest {

    @Autowired
    private MockMvc mockMvc;

    private static final String REQUEST_BODY = """
            {
              "title": "Test movie",
              "overview": "overview",
              "posterUrl": "poster.jpg",
              "releaseDate": "2026-04-01",
              "runtime": 120,
              "rating": 8.5,
              "genres":[{"id":1}]
            }
            """;

    @Test
    void createMovie_withoutAuth_shouldReturn403() throws Exception {
        //Spring Security Test auto add anonymous user -> return 403 instead 401 like postman
        mockMvc.perform(post("/api/v1/movies")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(REQUEST_BODY))
                .andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser(roles = "USER")
    void createMovie_withUserRole_shouldReturn403() throws Exception {
        mockMvc.perform(post("/api/v1/movies")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(REQUEST_BODY))
                .andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void createMovie_withAdminRole_shouldReturn200() throws Exception {
        mockMvc.perform(post("/api/v1/movies")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(REQUEST_BODY))
                .andExpect(status().isOk());
    }
}