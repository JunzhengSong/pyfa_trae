package com.sjz.pyfa.course;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@Slf4j
@SpringBootApplication
public class ServiceCourseApplication {

    public static void main(String[] args) {
        SpringApplication.run(ServiceCourseApplication.class, args);
        log.info("课程服务启动成功...");
    }

}
