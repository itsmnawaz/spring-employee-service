package com.techvista.assignment;

import com.techvista.assignment.model.Employee;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import springfox.documentation.swagger2.annotations.EnableSwagger2;

@SpringBootApplication
@EnableSwagger2
public class TechvistaAssignmentApplication {

    public static void main(String[] args) {
        SpringApplication.run(TechvistaAssignmentApplication.class, args);
    }
}
