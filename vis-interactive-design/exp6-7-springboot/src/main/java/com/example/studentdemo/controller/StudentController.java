package com.example.studentdemo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * 学生信息控制器 —— 实验6-7 任务1
 *
 * 功能：在访问 /student 路径时返回学生的姓名+学号信息
 *
 * 注解说明：
 * - @RestController = @Controller + @ResponseBody
 *   标记该类为 REST 控制器，所有方法的返回值将直接序列化为
 *   HTTP 响应体（默认为 JSON 格式），而不会去查找视图模板
 * - @RequestMapping("/student") 将该控制器下的所有接口
 *   映射到 /student 路径下
 */
@RestController
@RequestMapping("/student")
public class StudentController {

    /**
     * GET /student
     * 返回学生的姓名和学号信息
     *
     * Spring MVC 会自动将返回的字符串作为 HTTP 响应体内容，
     * Content-Type 默认为 text/plain
     */
    @GetMapping
    public String getStudentInfo() {
        String name = "Caspian";
        String studentId = "202300000000";

        // 获取当前服务器时间
        String currentTime = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyy年MM月dd日 HH:mm:ss"));

        // 返回格式化的学生信息字符串
        return "姓名：" + name + "\n"
                + "学号：" + studentId + "\n"
                + "专业：信息与计算科学\n"
                + "学院：数学与信息学院（软件学院）\n"
                + "学校：华南农业大学\n"
                + "服务器时间：" + currentTime;
    }

    /**
     * GET /student/json
     * 返回 JSON 格式的学生信息（扩展接口，展示 @RestController 的 JSON 序列化能力）
     */
    @GetMapping("/json")
    public StudentInfo getStudentInfoJson() {
        return new StudentInfo(
                "Caspian",
                "202300000000",
                "软件工程",
                "数学与信息学院（软件学院）",
                "华南农业大学"
        );
    }

    /**
     * 内部静态类：学生信息数据对象
     * Spring MVC 使用 Jackson 库自动将此类实例序列化为 JSON
     */
    static class StudentInfo {
        private String name;
        private String studentId;
        private String major;
        private String college;
        private String university;

        public StudentInfo(String name, String studentId, String major,
                           String college, String university) {
            this.name = name;
            this.studentId = studentId;
            this.major = major;
            this.college = college;
            this.university = university;
        }

        // Getter 方法（Jackson 序列化需要）
        public String getName() { return name; }
        public String getStudentId() { return studentId; }
        public String getMajor() { return major; }
        public String getCollege() { return college; }
        public String getUniversity() { return university; }
    }
}
