package model.bo;

import model.bean.User;
import model.dao.LoginDAO;

public class LoginBO {
	public User checkLogin(String username, String password) {
		return (new LoginDAO()).checkLogin(username, password);
	}

	public boolean createAccount(String username, String password) {
		return (new LoginDAO()).createAccount(username, password);
	}
}
