package org.bits.assignment7.config;

import org.bits.assignment7.beans.Users;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
@ComponentScan(basePackages = "org.bits.assignment7.beans")
public class AppConfigurator {

    @Bean
    @Primary
    public Users defaultUser() {
        return new Users("default_user", "def@123", "Default User", "default@bits.edu");
    }

    @Bean(name = "objUser")
    public Users objUser() {
        return new Users("user_one", "one@123", "Amit Verma", "amit@bits.edu");
    }

    @Bean(name = "secondUser")
    public Users secondUser() {
        return new Users("user_two", "two@123", "Priya Nair", "priya@bits.edu");
    }
}
