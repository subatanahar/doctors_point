package bd.edu.seu.doctors_point.service;

import bd.edu.seu.doctors_point.model.Appointment;
import bd.edu.seu.doctors_point.model.Doctor;
import bd.edu.seu.doctors_point.model.Payment;
import bd.edu.seu.doctors_point.utility.ConnectionSingleton;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class AppointmentService {
    public void makeAnAppointment(Appointment appointment) {

        try {
            Connection connection = ConnectionSingleton.getConnection();
            Statement statement = connection.createStatement();
            String query = "INSERT INTO APPOINTMENTS value("+appointment.getId()+","+appointment.getSerialNumber()+",'"+appointment.getPatientName()+"','"+appointment.getGender()+"','"+appointment.getMobileNumber()+"','"+appointment.getSelectDepartment()+"','"+appointment.getSelectDoctor()+"','"+appointment.getType()+"','"+appointment.getCreateAt()+"','"+appointment.getAppointmentDate()+"',"+appointment.getVisited()+")";
            statement.execute(query);
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }
    public List<Appointment> findAllAppointment() {
        List<Appointment> appointmentList = new ArrayList<>();
        try {
            Connection connection = ConnectionSingleton.getConnection();
            Statement statement = connection.createStatement();

            String query = "SELECT *FROM APPOINTMENTS";
            ResultSet resultSet = statement.executeQuery(query);

            while (resultSet.next()) {
                int id = resultSet.getInt("id");
                int serialNo = resultSet.getInt("serial_no");
                String name = resultSet.getString("name");
                String gender = resultSet.getString("gender");
                String mobile = resultSet.getString("mobile");
                String department = resultSet.getString("department");
                String doctorName = resultSet.getString("doctor");
                String type = resultSet.getString("type");
                LocalDateTime createdAt = resultSet.getTimestamp("created_at").toLocalDateTime();
                LocalDateTime appointment_date = resultSet.getTimestamp("appointment_date_time").toLocalDateTime();
                boolean visited = resultSet.getBoolean("visited");

                Appointment appointment = new Appointment(id,name, gender, mobile, department, doctorName, type, createdAt, appointment_date,visited);
                appointment.setSerialNumber(serialNo);
                appointmentList.add(appointment);
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return appointmentList;
    }

    public boolean update(Appointment appointment) {
        try {
            Connection connection = ConnectionSingleton.getConnection();
            Statement statement = connection.createStatement();
            String query = "UPDATE Appointments SET visited = " + appointment.getVisited() +" WHERE id = '"+appointment.getId()+"'";
            statement.execute(query);
        } catch (SQLException e) {
            e.printStackTrace();

        } return false;
    }
}