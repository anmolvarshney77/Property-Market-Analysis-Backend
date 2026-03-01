package com.housing.analysis.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class MarketControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void getStatistics_returnsOk() throws Exception {
        mockMvc.perform(get("/api/market/statistics"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.overall.count").value(50))
                .andExpect(jsonPath("$.byBedrooms").isArray())
                .andExpect(jsonPath("$.byDecade").isArray());
    }

    @Test
    void getProperties_defaultPagination() throws Exception {
        mockMvc.perform(get("/api/market/properties"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").isArray())
                .andExpect(jsonPath("$.totalElements").value(50));
    }

    @Test
    void getProperties_withFilters() throws Exception {
        mockMvc.perform(get("/api/market/properties")
                        .param("bedrooms", "4")
                        .param("minPrice", "300000"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").isArray());
    }
}
