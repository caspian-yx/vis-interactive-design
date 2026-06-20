package com.example.studentdemo.service;

import com.example.studentdemo.entity.Resume;
import com.example.studentdemo.repository.ResumeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * 简历业务逻辑层（Service） —— 实验6-7 任务2：JPA编程
 *
 * Service 层位于 Controller（控制层）和 Repository（数据访问层）之间，
 * 负责封装业务逻辑、事务管理、数据校验等。
 *
 * 注解说明：
 * - @Service：标记该类为 Spring 的服务层组件，将被自动扫描并注册到容器中
 * - @Autowired：自动注入依赖的 Bean（ResumeRepository 实例）
 */
@Service
public class ResumeService {

    /** 通过构造器注入 ResumeRepository（Spring 推荐的最佳注入方式） */
    private final ResumeRepository resumeRepository;

    @Autowired
    public ResumeService(ResumeRepository resumeRepository) {
        this.resumeRepository = resumeRepository;
    }

    /**
     * 获取所有简历
     */
    public List<Resume> getAllResumes() {
        return resumeRepository.findAll();
    }

    /**
     * 根据ID获取简历
     * Optional 是 Java 8 引入的容器类，用于优雅地处理可能为 null 的值
     */
    public Optional<Resume> getResumeById(Long id) {
        return resumeRepository.findById(id);
    }

    /**
     * 根据学号查询简历
     */
    public Resume getResumeByStudentId(String studentId) {
        return resumeRepository.findByStudentId(studentId);
    }

    /**
     * 根据专业查询简历列表
     */
    public List<Resume> getResumesByMajor(String major) {
        return resumeRepository.findByMajor(major);
    }

    /**
     * 关键字搜索（在姓名和专业中匹配）
     */
    public List<Resume> searchResumes(String keyword) {
        return resumeRepository.searchByKeyword(keyword);
    }

    /**
     * 新增或更新简历
     * save() 方法会根据主键是否存在自动判断是 INSERT 还是 UPDATE：
     * - 主键为 null → INSERT 新记录
     * - 主键非 null 且数据库中已存在 → UPDATE 该记录
     */
    public Resume saveResume(Resume resume) {
        return resumeRepository.save(resume);
    }

    /**
     * 根据ID删除简历
     */
    public void deleteResumeById(Long id) {
        resumeRepository.deleteById(id);
    }

    /**
     * 获取简历总数
     */
    public long getResumeCount() {
        return resumeRepository.count();
    }

    /**
     * 根据ID更新简历的部分字段（示例：只更新联系方式和简介）
     * 先查询出原有实体，修改需要更新的字段，再保存
     */
    public Resume updateContactInfo(Long id, String phone, String email, String github, String bio) {
        Optional<Resume> optional = resumeRepository.findById(id);
        if (optional.isPresent()) {
            Resume resume = optional.get();
            resume.setPhone(phone);
            resume.setEmail(email);
            resume.setGithub(github);
            resume.setBio(bio);
            return resumeRepository.save(resume);
        }
        return null;
    }
}
