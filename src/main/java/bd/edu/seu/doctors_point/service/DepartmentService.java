package bd.edu.seu.doctors_point.service;

import bd.edu.seu.doctors_point.model.Department;
import bd.edu.seu.doctors_point.model.Doctor;
import bd.edu.seu.doctors_point.utility.ConnectionSingleton;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DepartmentService {
    public void addDepartment(Department department){
        try {
            Connection connection = ConnectionSingleton.getConnection();
            Statement statement = connection.createStatement();
            int id = 0;
            String query = "INSERT INTO departments VALUE("+id+",'"+department.getName()+"')";
            statement.execute(query);
        }catch (SQLException e){
            e.printStackTrace();
        }
    }
    public List<Department> findAllDepartment(){
        List<Department> departmentList = new ArrayList<>();
        try {
            Connection connection = ConnectionSingleton.getConnection();
            Statement statement = connection.createStatement();
            String query = "SELECT * FROM DEPARTMENTS";
          ResultSet resultSet =  statement.executeQuery(query);
            while (resultSet.next()){
                int id = resultSet.getInt("id");
                String name = resultSet.getString("name");
                Department department = new Department(id,name);
                departmentList.add(department);
            }
        }catch (SQLException e) {
            e.printStackTrace();
        }
        return departmentList;
    }
}
