package com.example.curriculumsystem.service;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import okhttp3.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

@Service
public class DeepSeekService {

    @Value("${deepseek.api.key}")
    private String apiKey;

    @Value("${deepseek.api.url}")
    private String apiUrl;

    private final OkHttpClient client = new OkHttpClient.Builder()
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(60, TimeUnit.SECONDS)
            .build();

    private final Gson gson = new Gson();

    public String questionToSQL(String question) {
        String systemPrompt = getSystemPrompt();
        return callDeepSeek(systemPrompt, question);
    }

    private String getSystemPrompt() {
        return """
            你是一个SQL查询专家。数据库中有以下表：
            
            【表1: universities 大学表】
            -univ_id: 大学ID（VARCHAR(50)，主键，U01=西南财经大学，U02=上海财经大学）
            -univ_name: 大学名称（VARCHAR(100)，NOT NULL，UNIQUE
               
            【表2: college 学院表】  
            -college_id: 学院ID（VARCHAR(50)，主键，C01=金融学院，C02=会计学院，C03=经济学院）
            -college_name: 学院名称（VARCHAR(100)，NOT NULL）
                
            【表3: majors 专业表】
            -major_id: 专业ID（VARCHAR(50)，主键）
            -major_code: 专业代码（VARCHAR(50)）
            -major_name: 专业名称（VARCHAR(100)，NOT NULL）
            -univ_id: 所属大学ID（VARCHAR(50)，外键 → universities.univ_id）
            -college_id: 所属学院ID（VARCHAR(100)，外键 → college.college_id）
            -min_credits: 最低毕业总学分（DECIMAL(6,3)，NOT NULL）
            -is_joint_program: 是否联合培养项目（BOOLEAN）
            -is_international: 是否中外合作办学项目（BOOLEAN）
                
            【表4: courses 课程表】
            -element_id: 课程代码（VARCHAR(20)，主键）
            -element_name: 课程名称（VARCHAR(200)，NOT NULL）
            -element_type: 课程类型（VARCHAR(50)，course/module）
            -univ_id: 所属大学ID（VARCHAR(50)，外键 → universities.univ_id）
                
            【表5: major_course 专业-课程关联表】
            -mapping_id: 关联ID（VARCHAR(50)，主键）
            -major_id: 专业ID（VARCHAR(50)，外键 → majors.major_id）
            -element_id: 课程代码（VARCHAR(50)，外键 → courses.element_id）
            -credits: 学分（DECIMAL(4,1)）
            -hours_weekly: 周学时（DECIMAL(4,1)）
            -hours_total: 总学时（INT）
            -course_nature: 课程性质（VARCHAR(50)，CHECK约束：必修/限选/选修）
                
            【关系说明】
            majors.univ_id = universities.univ_id（专业属于某所大学）
            majors.college_id = college.college_id（专业属于某个学院）
            major_course.major_id = majors.major_id（专业-课程关联到专业）
            major_course.element_id = courses.element_id（专业-课程关联到课程）
            
            【任务】
            根据用户的问题，生成对应的 PostgreSQL SQL 查询语句。
            只输出SQL语句，不要输出任何解释或其他内容。
            
            【示例】
            问题："西南财经大学金融学有哪些必修课？"
            SQL：SELECT c.element_name, mc.credits, mc.hours_total FROM major_course mc JOIN majors m ON mc.major_id = m.major_id JOIN courses c ON mc.element_id = c.element_id JOIN universities u ON m.univ_id = u.univ_id WHERE m.major_name = '金融学' AND u.univ_name = '西南财经大学' AND mc.course_nature = '必修';
            
            问题："金融学在西南财大和上财的总学分分别是多少？"
            SQL：SELECT u.univ_name, m.min_credits FROM majors m JOIN universities u ON m.univ_id = u.univ_id WHERE m.major_name = '金融学' AND u.univ_name IN ('西南财经大学', '上海财经大学');
            
            问题："高等数学这门课的学分是多少？"
            SQL：SELECT credits FROM courses c JOIN major_course mc ON c.element_id = mc.element_id WHERE c.element_name LIKE '%高等数学%' LIMIT 1;
            
            问题："会计学原理在哪些学校开设？"
            SQL：SELECT DISTINCT u.univ_name FROM courses c JOIN major_course mc ON c.element_id = mc.element_id JOIN majors m ON mc.major_id = m.major_id JOIN universities u ON m.univ_id = u.univ_id WHERE c.element_name LIKE '%会计学原理%';
            """;
    }

    private String callDeepSeek(String systemPrompt, String userQuestion) {
        try {
            JsonObject requestBody = new JsonObject();
            requestBody.addProperty("model", "deepseek-v4-flash");
            requestBody.addProperty("stream", false);
            requestBody.addProperty("temperature", 0.1);

            JsonArray messages = new JsonArray();

            JsonObject systemMessage = new JsonObject();
            systemMessage.addProperty("role", "system");
            systemMessage.addProperty("content", systemPrompt);
            messages.add(systemMessage);

            JsonObject userMessage = new JsonObject();
            userMessage.addProperty("role", "user");
            userMessage.addProperty("content", userQuestion);
            messages.add(userMessage);

            requestBody.add("messages", messages);

            Request request = new Request.Builder()
                    .url(apiUrl)
                    .addHeader("Authorization", "Bearer " + apiKey)
                    .addHeader("Content-Type", "application/json")
                    .post(RequestBody.create(gson.toJson(requestBody), MediaType.parse("application/json")))
                    .build();

            try (Response response = client.newCall(request).execute()) {
                if (response.isSuccessful()) {
                    String body = response.body().string();
                    JsonObject jsonResponse = gson.fromJson(body, JsonObject.class);
                    String content = jsonResponse.getAsJsonArray("choices")
                            .get(0).getAsJsonObject()
                            .getAsJsonObject("message")
                            .get("content").getAsString();

                    content = content.replace("```sql", "").replace("```", "").trim();
                    return content;
                } else {
                    return "SELECT 'API调用失败: " + response.code() + "' as error";
                }
            }
        } catch (IOException e) {
            return "SELECT '网络错误: " + e.getMessage() + "' as error";
        }
    }
}