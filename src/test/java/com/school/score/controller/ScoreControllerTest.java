package com.school.score.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * 成绩控制器测试类
 */
@SpringBootTest
@AutoConfigureMockMvc
class ScoreControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void testAddScoreWithoutLogin() throws Exception {
        // 测试未登录录入成绩
        String json = "{\"studentId\":1,\"subjectId\":1,\"score\":85.0}";
        mockMvc.perform(post("/api/score/add")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(401));
    }

    @Test
    void testGetStatisticsWithoutFilter() throws Exception {
        // 测试无条件统计
        mockMvc.perform(get("/api/score/statistics"))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200));
    }

    @Test
    void testQueryScores() throws Exception {
        // 测试条件查询成绩
        mockMvc.perform(get("/api/score/query")
                        .param("subjectId", "1"))
                .andDo(print())
                .andExpect(status().isOk());
    }

    @Test
    void testGetAllScoresWithoutLogin() throws Exception {
        // 测试未登录查询所有成绩
        mockMvc.perform(get("/api/score/all"))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(401));
    }
}
