package com.example.studentdemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Spring Boot 应用程序主入口类
 *
 * 实验6-7：Spring Boot 编程
 * 华南农业大学 | 可视化交互设计课程 | Caspian
 *
 * @SpringBootApplication 是一个组合注解，等价于：
 * - @Configuration：标记该类为Spring的Java配置类
 * - @EnableAutoConfiguration：启用Spring Boot的自动配置机制，
 *   根据classpath中的依赖自动配置Spring上下文
 * - @ComponentScan：自动扫描当前包及其子包中的Spring组件
 *   （@Controller、@Service、@Repository、@Component等）
 */
@SpringBootApplication
public class StudentDemoApplication {

    public static void main(String[] args) {
        // SpringApplication.run() 启动Spring Boot应用
        // 该方法会：1.创建Spring应用上下文 2.启动自动配置
        // 3.扫描并注册所有组件 4.启动内嵌Tomcat服务器
        SpringApplication.run(StudentDemoApplication.class, args);

        System.out.println("========================================");
        System.out.println("  StudentDemo 应用启动成功！");
        System.out.println("  访问 http://localhost:8088/student");
        System.out.println("  访问 http://localhost:8088/api/products");
        System.out.println("========================================");
    }
}
