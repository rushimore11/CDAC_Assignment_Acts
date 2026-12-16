package org.bits.assignment7;

import org.bits.assignment7.beans.Account;
import org.bits.assignment7.beans.Users;
import org.bits.assignment7.config.AppConfigurator;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {

    public static void main(String[] args) {

        System.out.println("=== 1 & 2. XML Configuration & @Component Scan ===");
        try (ClassPathXmlApplicationContext xmlContext = new ClassPathXmlApplicationContext("spring-beans.xml")) {
            Users xmlUser = xmlContext.getBean("xmlUser", Users.class);
            System.out.println("XML Bean: " + xmlUser);

            Users compUser = xmlContext.getBean("users", Users.class);
            compUser.setUserName("comp_user");
            compUser.setName("Sneha Kulkarni");
            System.out.println("@Component Bean: " + compUser);
        }

        System.out.println("\n=== 3 & 4. @Configuration, @Bean & @Autowired/@Qualifier ===");
        try (AnnotationConfigApplicationContext javaContext = new AnnotationConfigApplicationContext(AppConfigurator.class)) {
            Users primaryUser = javaContext.getBean(Users.class);
            System.out.println("@Primary Bean: " + primaryUser);

            Users firstUser = javaContext.getBean("objUser", Users.class);
            System.out.println("@Bean(objUser): " + firstUser);

            Account fbAccount = javaContext.getBean(Account.class);
            fbAccount.createAccount();
        }
    }
}
