package com.example.studentdemo.entity;

import javax.persistence.*;

/**
 * 个人简历实体类 —— 实验6-7 任务2：JPA编程
 *
 * 该类映射到数据库中的 resume 表，用于存储个人简历的核心信息。
 * 表结构的设计参考了实验一至实验五中个人简历的数据模型，
 * 涵盖了基本信息、教育背景、专业技能等关键字段。
 *
 * JPA 注解说明：
 * - @Entity：标记该类为 JPA 实体，将被映射到数据库表
 * - @Table(name="resume")：指定映射的表名
 * - @Id：标记主键字段
 * - @GeneratedValue：指定主键生成策略（IDENTITY=数据库自增）
 * - @Column：定制字段的列属性
 */
@Entity
@Table(name = "resume")
public class Resume {

    /** 主键ID，数据库自动递增生成 */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** 姓名 */
    @Column(name = "name", nullable = false, length = 50)
    private String name;

    /** 学号 */
    @Column(name = "student_id", nullable = false, length = 20, unique = true)
    private String studentId;

    /** 性别 */
    @Column(name = "gender", length = 5)
    private String gender;

    /** 出生年月 */
    @Column(name = "birth_date", length = 20)
    private String birthDate;

    /** 籍贯 */
    @Column(name = "hometown", length = 100)
    private String hometown;

    /** 学历 */
    @Column(name = "education", length = 20)
    private String education;

    /** 专业 */
    @Column(name = "major", length = 100)
    private String major;

    /** 学院 */
    @Column(name = "college", length = 100)
    private String college;

    /** 学校 */
    @Column(name = "university", length = 100)
    private String university;

    /** 毕业时间 */
    @Column(name = "graduation_date", length = 30)
    private String graduationDate;

    /** GPA / 成绩排名 */
    @Column(name = "gpa", length = 30)
    private String gpa;

    /** 英语水平 */
    @Column(name = "english_level", length = 100)
    private String englishLevel;

    /** 主修课程（使用TEXT类型存储较长文本，各课程用逗号分隔） */
    @Column(name = "courses", columnDefinition = "TEXT")
    private String courses;

    /** 专业技能（TEXT类型，存储JSON或逗号分隔的技能列表） */
    @Column(name = "skills", columnDefinition = "TEXT")
    private String skills;

    /** 项目经历（TEXT类型，存储JSON格式的项目列表） */
    @Column(name = "project_experience", columnDefinition = "TEXT")
    private String projectExperience;

    /** 获奖情况（TEXT类型） */
    @Column(name = "awards", columnDefinition = "TEXT")
    private String awards;

    /** 联系电话 */
    @Column(name = "phone", length = 20)
    private String phone;

    /** 电子邮箱 */
    @Column(name = "email", length = 100)
    private String email;

    /** GitHub 主页 */
    @Column(name = "github", length = 200)
    private String github;

    /** 个人简介 */
    @Column(name = "bio", columnDefinition = "TEXT")
    private String bio;

    // ==================== 构造方法 ====================

    /** 无参构造方法（JPA规范要求） */
    public Resume() {}

    /** 全参构造方法（便于创建测试数据） */
    public Resume(String name, String studentId, String gender, String birthDate,
                  String hometown, String education, String major, String college,
                  String university, String graduationDate, String gpa,
                  String englishLevel, String courses, String skills,
                  String projectExperience, String awards,
                  String phone, String email, String github, String bio) {
        this.name = name;
        this.studentId = studentId;
        this.gender = gender;
        this.birthDate = birthDate;
        this.hometown = hometown;
        this.education = education;
        this.major = major;
        this.college = college;
        this.university = university;
        this.graduationDate = graduationDate;
        this.gpa = gpa;
        this.englishLevel = englishLevel;
        this.courses = courses;
        this.skills = skills;
        this.projectExperience = projectExperience;
        this.awards = awards;
        this.phone = phone;
        this.email = email;
        this.github = github;
        this.bio = bio;
    }

    // ==================== Getter 和 Setter 方法 ====================

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public String getBirthDate() { return birthDate; }
    public void setBirthDate(String birthDate) { this.birthDate = birthDate; }

    public String getHometown() { return hometown; }
    public void setHometown(String hometown) { this.hometown = hometown; }

    public String getEducation() { return education; }
    public void setEducation(String education) { this.education = education; }

    public String getMajor() { return major; }
    public void setMajor(String major) { this.major = major; }

    public String getCollege() { return college; }
    public void setCollege(String college) { this.college = college; }

    public String getUniversity() { return university; }
    public void setUniversity(String university) { this.university = university; }

    public String getGraduationDate() { return graduationDate; }
    public void setGraduationDate(String graduationDate) { this.graduationDate = graduationDate; }

    public String getGpa() { return gpa; }
    public void setGpa(String gpa) { this.gpa = gpa; }

    public String getEnglishLevel() { return englishLevel; }
    public void setEnglishLevel(String englishLevel) { this.englishLevel = englishLevel; }

    public String getCourses() { return courses; }
    public void setCourses(String courses) { this.courses = courses; }

    public String getSkills() { return skills; }
    public void setSkills(String skills) { this.skills = skills; }

    public String getProjectExperience() { return projectExperience; }
    public void setProjectExperience(String projectExperience) { this.projectExperience = projectExperience; }

    public String getAwards() { return awards; }
    public void setAwards(String awards) { this.awards = awards; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getGithub() { return github; }
    public void setGithub(String github) { this.github = github; }

    public String getBio() { return bio; }
    public void setBio(String bio) { this.bio = bio; }
}
