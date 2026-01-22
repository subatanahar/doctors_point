package bd.edu.seu.doctors_point.service;

import bd.edu.seu.doctors_point.model.Appointment;
import bd.edu.seu.doctors_point.model.User;
import bd.edu.seu.doctors_point.utility.ConnectionSingleton;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserService {
    public void insert(User user) {

        try {
            Connection connection = ConnectionSingleton.getConnection();
            Statement statement = connection.createStatement();
            //0 is ID of table which will auto increase
            String query = "INSERT INTO USERS value(0,+'" + user.getName() + "','" + user.getMobileNumber() + "','" + user.getPassword() + "',+" + user.isVerified() + ",'" + user.getRole() + "')";
            statement.execute(query);
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public List<User> findAllUsers() {
        List<User> userList = new ArrayList<>();
        try {
            Connection connection = ConnectionSingleton.getConnection();
            Statement statement = connection.createStatement();

            String query = "SELECT *FROM USERS";
            ResultSet resultSet = statement.executeQuery(query);

            while (resultSet.next()) {
                int id = resultSet.getInt("id");
                String name = resultSet.getString("name");
                String mobile = resultSet.getString("mobile");
                String password = resultSet.getString("password");
                boolean isVerified = resultSet.getBoolean("is_verified");
                String role = resultSet.getString("role");
                User user = new User(id, name, mobile, password, isVerified);
                user.setRole(role);
                userList.add(user);

            }

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return userList;
    }

    public boolean update(User user) {
        try {
            Connection connection = ConnectionSingleton.getConnection();
            Statement statement = connection.createStatement();
            String query = "UPDATE USERS SET is_verified = " + user.isVerified() + " WHERE id = '" + user.getId() + "'";
            statement.execute(query);
        } catch (SQLException e) {
            e.printStackTrace();

        }
        return false;
    }
    public boolean delete(User user) {
        try {
            Connection connection = ConnectionSingleton.getConnection();
            Statement statement = connection.createStatement();
            String query = "DELETE FROM USERS  WHERE id = " + user.getId() + "";
            statement.execute(query);
        } catch (SQLException e) {
            e.printStackTrace();

        }
        return false;
    }
}