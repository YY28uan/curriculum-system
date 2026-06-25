package com.example.curriculumsystem.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class NaturalLangiageService {

    @Autowired
    private DeepSeekService deepSeekService;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public Map<String, Object> query(String question) {
        Map<String, Object> result = new HashMap<>();
        result.put("question", question);

        try {
            String sql = deepSeekService.questionToSQL(question);
            System.out.println("生成的SQL: " + sql);
            result.put("generatedSQL", sql);

            List<Map<String, Object>> data = jdbcTemplate.queryForList(sql);
            result.put("success", true);
            result.put("data", data);
            result.put("count", data.size());

        } catch (Exception e) {
            result.put("success", false);
            result.put("error", e.getMessage());
        }

        return result;
    }
}