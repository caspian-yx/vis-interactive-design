package com.example.studentdemo.controller;

import com.example.studentdemo.entity.Resume;
import com.example.studentdemo.service.ResumeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * 简历 RESTful API 控制器 —— 实验6-7 任务2：JPA编程
 *
 * 提供完整的 CRUD（增删改查）RESTful API 接口，
 * 路径前缀为 /api/resumes，所有接口返回 JSON 格式数据。
 *
 * RESTful API 设计规范：
 * - GET    /api/resumes      → 查询所有简历
 * - GET    /api/resumes/{id} → 查询单条简历
 * - POST   /api/resumes      → 新增简历
 * - PUT    /api/resumes/{id} → 更新简历
 * - DELETE /api/resumes/{id} → 删除简历
 */
@RestController
@RequestMapping("/api")
public class ResumeController {

    private final ResumeService resumeService;

    @Autowired
    public ResumeController(ResumeService resumeService) {
        this.resumeService = resumeService;
    }

    /**
     * GET /api/resumes
     * 查询所有简历记录
     *
     * @return 包含所有简历的列表
     */
    @GetMapping("/resumes")
    public ResponseEntity<List<Resume>> getAllResumes() {
        List<Resume> resumes = resumeService.getAllResumes();
        if (resumes.isEmpty()) {
            return ResponseEntity.noContent().build();  // 204 No Content
        }
        return ResponseEntity.ok(resumes);  // 200 OK
    }

    /**
     * GET /api/resumes/{id}
     * 根据主键ID查询单条简历
     *
     * @param id 简历主键ID（从URL路径中提取）
     * @return 简历实体 或 404
     */
    @GetMapping("/resumes/{id}")
    public ResponseEntity<Resume> getResumeById(@PathVariable Long id) {
        Optional<Resume> optional = resumeService.getResumeById(id);
        // 如果存在返回200，否则返回404
        return optional
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * GET /api/resumes/search?keyword=xxx
     * 根据关键字搜索简历（在姓名和专业中匹配）
     *
     * @param keyword 搜索关键字
     * @return 匹配的简历列表
     */
    @GetMapping("/resumes/search")
    public ResponseEntity<List<Resume>> searchResumes(@RequestParam String keyword) {
        List<Resume> results = resumeService.searchResumes(keyword);
        if (results.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(results);
    }

    /**
     * GET /api/resumes/studentId/{studentId}
     * 根据学号查询简历
     */
    @GetMapping("/resumes/studentId/{studentId}")
    public ResponseEntity<Resume> getByStudentId(@PathVariable String studentId) {
        Resume resume = resumeService.getResumeByStudentId(studentId);
        if (resume != null) {
            return ResponseEntity.ok(resume);
        }
        return ResponseEntity.notFound().build();
    }

    /**
     * POST /api/resumes
     * 新增一条简历记录
     *
     * @param resume 前端以 JSON 格式提交的简历数据，Spring MVC 自动反序列化为 Resume 对象
     * @return 保存后的简历实体（含数据库生成的主键ID）
     */
    @PostMapping("/resumes")
    public ResponseEntity<Resume> createResume(@RequestBody Resume resume) {
        try {
            Resume saved = resumeService.saveResume(resume);
            return ResponseEntity.status(HttpStatus.CREATED).body(saved);  // 201 Created
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();  // 400 Bad Request
        }
    }

    /**
     * PUT /api/resumes/{id}
     * 更新指定ID的简历
     *
     * @param id     要更新的简历ID
     * @param resume 新的简历数据
     * @return 更新后的简历实体
     */
    @PutMapping("/resumes/{id}")
    public ResponseEntity<Resume> updateResume(@PathVariable Long id,
                                                @RequestBody Resume resume) {
        // 先确认该ID的记录存在
        Optional<Resume> existing = resumeService.getResumeById(id);
        if (existing.isPresent()) {
            // 设置主键ID确保是更新而非新增
            resume.setId(id);
            Resume updated = resumeService.saveResume(resume);
            return ResponseEntity.ok(updated);  // 200 OK
        }
        return ResponseEntity.notFound().build();  // 404 Not Found
    }

    /**
     * DELETE /api/resumes/{id}
     * 删除指定ID的简历
     *
     * @param id 简历主键ID
     * @return 操作结果
     */
    @DeleteMapping("/resumes/{id}")
    public ResponseEntity<Map<String, Object>> deleteResume(@PathVariable Long id) {
        Optional<Resume> existing = resumeService.getResumeById(id);
        if (existing.isPresent()) {
            resumeService.deleteResumeById(id);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "简历ID=" + id + " 已成功删除");
            response.put("deletedName", existing.get().getName());
            return ResponseEntity.ok(response);  // 200 OK
        }
        return ResponseEntity.notFound().build();  // 404 Not Found
    }

    /**
     * GET /api/resumes/count
     * 获取简历总数（统计接口）
     */
    @GetMapping("/resumes/count")
    public ResponseEntity<Map<String, Object>> getCount() {
        long count = resumeService.getResumeCount();
        Map<String, Object> result = new HashMap<>();
        result.put("totalCount", count);
        return ResponseEntity.ok(result);
    }

    /**
     * POST /api/resumes/init
     * 初始化示例数据（方便测试）
     * 向数据库插入一条示例简历记录
     */
    @GetMapping("/resumes/init")
    public ResponseEntity<Map<String, Object>> initSampleData() {
        Resume sample = new Resume();
        sample.setName("Caspian");
        sample.setStudentId("202300000000");
        sample.setGender("男");
        sample.setBirthDate("2000年1月1日");
        sample.setHometown("广东省广州市");
        sample.setEducation("本科在读");
        sample.setMajor("信息与计算科学");
        sample.setCollege("数学与信息学院（软件学院）");
        sample.setUniversity("华南农业大学");
        sample.setGraduationDate("2027年7月（预计）");
        sample.setGpa("4.0 / 5.0（专业前15%）");
        sample.setEnglishLevel("CET-6（580分）");
        sample.setCourses("数据结构与算法、操作系统、计算机网络、数据库系统原理、软件工程、Java面向对象程序设计、Web前端开发技术、Java EE企业级开发、人工智能导论、软件测试、软件项目管理、编译原理");
        sample.setSkills("HTML5,CSS3,JavaScript,Vue.js,Spring Boot,Spring Data JPA,MyBatis,MySQL,Redis,Git,Docker");
        sample.setProjectExperience("1.基于Spring Boot的在线商城后台管理系统; 2.校园二手书交易平台(微信小程序); 3.个人博客系统(全栈)");
        sample.setAwards("2024年全国大学生数学建模竞赛广东省二等奖; 2024年蓝桥杯Java组省赛三等奖; 2023年校级优秀学生干部; 2023年校级二等奖学金");
        sample.setPhone("13800000000");
        sample.setEmail("caspian@example.com");
        sample.setGithub("https://github.com/caspian-dev");
        sample.setBio("华南农业大学信息与计算科学专业本科生，具备扎实的计算机专业基础，掌握Web全栈开发技术，性格沉稳踏实，具有较强的自学能力和团队协作精神。");

        Resume saved = resumeService.saveResume(sample);

        Map<String, Object> result = new HashMap<>();
        result.put("success", true);
        result.put("message", "示例数据初始化成功！");
        result.put("resumeId", saved.getId());
        result.put("resumeName", saved.getName());
        return ResponseEntity.status(HttpStatus.CREATED).body(result);
    }

    /**
     * GET /api/products 和 GET /api/products/{id}
     *
     * 保留与PPT规范中提到的路径兼容（PPT提到访问 /api/products）。
     * 此接口代理转发到 /api/resumes 对应的查询逻辑。
     */
    @GetMapping("/products")
    public ResponseEntity<List<Resume>> getProducts() {
        return getAllResumes();
    }

    @GetMapping("/products/{id}")
    public ResponseEntity<Resume> getProductById(@PathVariable Long id) {
        return getResumeById(id);
    }
}
