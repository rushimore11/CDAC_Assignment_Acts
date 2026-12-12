package org.bits.web.dao;

import java.util.List;
import org.bits.web.beans.UserBean;

public interface UserDAO {
    boolean validateUser(String userName, String password);
    String getUserRole(String userName);
    boolean createNewUser(String userName, String password, String name, String email);
    boolean updatePassword(String userName, String password);
    List<UserBean> getAllUsers();
}