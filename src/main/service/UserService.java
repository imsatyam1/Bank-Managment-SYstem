package main.service;

import main.dao.User;
import main.model.UserModel;
import main.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserService implements User {

    private static final String create_user_query =  "INSERT INTO USER(NAME, EMAIL, PHONE, PIN) VALUE (?,?,?,?)";
    private static final String get_user_by_id_query =  "SELECT * FROM USER WHERE Id = ?";
    private static final String get_user_by_email_query =  "SELECT * FROM USER WHERE Email = ?";
    private static final String user_has_account = "SELECT * FROM ";

    public boolean createUser(UserModel user)
    {
        try(Connection conn = DBConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(create_user_query))
        {
            stmt.setString(1, user.getName());
            stmt.setString(2, user.getEmail());
            stmt.setLong(1, user.getPhone());
            stmt.setInt(1, user.getPIN());

            return stmt.executeUpdate() > 0;
        }
        catch (SQLException e)
        {
            e.printStackTrace();
            return false;
        }
    }

    public UserModel getUserById(int Id)
    {
        UserModel user = null;

        try(Connection conn = DBConnection.getConnection();
        PreparedStatement stmt = conn.prepareStatement(get_user_by_id_query))
        {
            stmt.setInt(1, Id);

            ResultSet rs = stmt.executeQuery();

            user = new UserModel();

            user.setId(rs.getInt(1));
            user.setName(rs.getString(2));
            user.setEmail(rs.getString(3));
            user.setPhone(rs.getLong(4));
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }

        return user;
    }

    public UserModel getUserByEmail(String email)
    {
        UserModel user = null;

        try(Connection conn = DBConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(get_user_by_email_query))
        {
            stmt.setString(1, email);

            ResultSet rs = stmt.executeQuery();

            user = new UserModel();

            user.setId(rs.getInt(1));
            user.setName(rs.getString(2));
            user.setEmail(rs.getString(3));
            user.setPhone(rs.getLong(4));
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }

        return user;
    }

    public boolean deleteUser(int Id)
    {

    }

}
