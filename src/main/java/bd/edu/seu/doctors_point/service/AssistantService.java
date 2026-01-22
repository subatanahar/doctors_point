package bd.edu.seu.doctors_point.service;

import bd.edu.seu.doctors_point.model.Assistant;
import bd.edu.seu.doctors_point.model.User;
import bd.edu.seu.doctors_point.utility.ConnectionSingleton;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class AssistantService {
    public void addAssistant(Assistant assistant){
        try {
            Connection connection = ConnectionSingleton.getConnection();
            Statement statement = connection.createStatement();
            String query = "INSERT INTO ASSISTANTS VALUE(0,'"+assistant.getName()+"','"+assistant.getMobile()+"','')";
            statement.execute(query);
        }catch (SQLException e){
            e.printStackTrace();
        }
    }
    public List<Assistant> findAssistant(){
        List<Assistant> assistantList = new ArrayList<>();
        try {
            Connection connection = ConnectionSingleton.getConnection();
            Statement statement = connection.createStatement();
            String query = "SELECT * FROM ASSISTANTS";
            ResultSet resultSet = statement.executeQuery(query);
            while (resultSet.next()){
                int id = resultSet.getInt("id");
                String name = resultSet.getString("name");
                String mobile = resultSet.getString("mobile");
                String doctors = resultSet.getString("doctors");

                Assistant assistant = new Assistant();
                assistant.setId(id);
                assistant.setName(name);
                assistant.setMobile(mobile);
                assistant.setDoctors(doctors);

                assistantList.add(assistant);
            }
        } catch (SQLException e) {
           e.printStackTrace();
        }
        return assistantList;
    }
    public void updateAssistant(Assistant assistant){

        try {
            Connection connection = ConnectionSingleton.getConnection();
            Statement statement = connection.createStatement();
            String query = "UPDATE assistants SET " +
                    "name = '" + assistant.getName() + "', " +
                    "mobile = '" + assistant.getMobile() + "', " +
                    "doctors = '" + assistant.getDoctors() + "' " +
                    "WHERE id = " + assistant.getId();
            statement.execute(query);

        }catch (SQLException e){
            e.printStackTrace();
        }
    }
    public boolean delete(Assistant assistant) {
        try {
            Connection connection = ConnectionSingleton.getConnection();
            Statement statement = connection.createStatement();
            String query = "DELETE FROM ASSISTANTS  WHERE id = " + assistant.getId() + "";
            statement.execute(query);
        } catch (SQLException e) {
            e.printStackTrace();

        }
        return false;
    }
}
