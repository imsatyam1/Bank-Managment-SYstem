package main.dao;

import main.model.UserModel;

public interface User {

    public boolean createUser(UserModel user);

    public UserModel getUserById(int Id);

    public UserModel getUserByEmail(String email);

    public boolean deleteUser(int Id);
}
