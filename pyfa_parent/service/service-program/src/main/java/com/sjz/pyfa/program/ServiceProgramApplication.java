package com.sjz.pyfa.program;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ServiceProgramApplication {

    public static void main(String[] args) {

        SpringApplication.run(ServiceProgramApplication.class, args);
        System.out.println("培养方案服务启动成功...");
    }

}
