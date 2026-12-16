package org.bits.assignment7.beans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class FacebookAccount implements Account {

    @Autowired
    @Qualifier("secondUser")
    private Users objUser;

    @Override
    public void createAccount() {
        System.out.println("Facebook Account created for: " + objUser);
    }

    @Override
    public Users getUserDetails() {
        return objUser;
    }
}
