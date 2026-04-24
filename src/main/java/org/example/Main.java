package org.example;

import org.example.jpa.AppConfig;
import org.example.jpa.service.UserService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {

        ApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        UserService service = context.getBean(UserService.class);

        service.createUser("Rahul", "rahul@example.com");
        service.createUser("Amit", "amit@example.com");

        service.getUsers().forEach(u ->
                System.out.println(u.getId() + " " + u.getName()));
    }
}
