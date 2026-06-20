package com.example.studentdemo.repository;

import com.example.studentdemo.entity.Resume;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 简历数据访问层（Repository） —— 实验6-7 任务2：JPA编程
 *
 * 该接口继承 JpaRepository<Resume, Long>，其中：
 * - Resume：操作的实体类型
 * - Long：实体主键的数据类型
 *
 * JpaRepository 内置了常用的 CRUD 方法，无需手动编写 SQL：
 * - save(Resume entity)：保存或更新实体
 * - findById(Long id)：根据主键查询
 * - findAll()：查询所有记录
 * - deleteById(Long id)：根据主键删除
 * - count()：统计记录总数
 * - existsById(Long id)：判断记录是否存在
 *
 * 自定义查询方法遵循 Spring Data JPA 的方法命名规范，
 * 框架会自动根据方法名生成对应的 SQL 查询语句。
 */
@Repository
public interface ResumeRepository extends JpaRepository<Resume, Long> {

    /**
     * 根据学号精确查询简历
     * 方法名 findBy + 字段名(首字母大写) = Spring Data JPA 自动生成 SQL：
     * SELECT * FROM resume WHERE student_id = ?
     */
    Resume findByStudentId(String studentId);

    /**
     * 根据姓名模糊查询（LIKE）
     * Containing = LIKE %keyword%
     */
    List<Resume> findByNameContaining(String name);

    /**
     * 根据专业查询
     */
    List<Resume> findByMajor(String major);

    /**
     * 根据学校查询，结果按姓名排序
     * OrderBy + 字段名 + Asc/Desc
     */
    List<Resume> findByUniversityOrderByNameAsc(String university);

    /**
     * 自定义 JPQL 查询：按姓名搜索（模糊匹配）
     * @Query 注解允许手写 JPQL（Java Persistence Query Language），
     * 语法类似 SQL 但操作的是实体对象而非数据库表
     */
    @Query("SELECT r FROM Resume r WHERE r.name LIKE %:keyword% OR r.major LIKE %:keyword%")
    List<Resume> searchByKeyword(@Param("keyword") String keyword);

    /**
     * 统计某专业的学生人数
     */
    long countByMajor(String major);
}
