package bd.edu.seu.doctors_point.service;

import bd.edu.seu.doctors_point.model.Doctor;
import bd.edu.seu.doctors_point.model.Payment;
import bd.edu.seu.doctors_point.model.User;
import bd.edu.seu.doctors_point.utility.ConnectionSingleton;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class DoctorService {
    public void addDoctor(Doctor doctor){
        try {
            Connection connection = ConnectionSingleton.getConnection();
            Statement statement = connection.createStatement();
            String query = "INSERT INTO doctors value(0,'"+doctor.getDoctorName()+"','"+doctor.getGender()+"','"+doctor.getMobileNumber()+"','"+doctor.getDepartment()+"','"+doctor.getRoomNo()+"',"+doctor.getNewAppointmentFee()+","+doctor.getReportAppointmentFee()+","+doctor.getFollowupAppointmentFee()+",'"+doctor.getDoctorDetails()+"','"+doctor.getTimeSlot()+"','"+doctor.getImage()+"')";
            statement.execute(query);
        }catch (SQLException ex){
            ex.printStackTrace();
        }

    }
    public List<Doctor> findALLDoctors(){
        List<Doctor> doctorList = new ArrayList<>();
        try {
            Connection connection = ConnectionSingleton.getConnection();
            Statement statement = connection.createStatement();

            String query = "SELECT *FROM DOCTORS";
            ResultSet resultSet = statement.executeQuery(query);

            while (resultSet.next()){
                String name = resultSet.getString("name");
                String gender = resultSet.getString("gender");
                String mobile = resultSet.getString("mobile");
                String department = resultSet.getString("department");
                String roomNo = resultSet.getString("room_no");
                int newAppointmentFee = resultSet.getInt("new_appointment_fee");
                int reportAppointmentFee = resultSet.getInt("report_appointment_fee");
                int followupAppointmentFee = resultSet.getInt("followup_appointment_fee");
                String doctorDetails = resultSet.getString("doctor_details");
                String timeSlot = resultSet.getString("timeslot");
                String image = resultSet.getString("image");
                Doctor doctor = new Doctor(name,gender,mobile,department,roomNo,newAppointmentFee,reportAppointmentFee,followupAppointmentFee,doctorDetails,timeSlot,image);
                doctorList.add(doctor);

            }
        }catch (SQLException ex){
            ex.printStackTrace();
        }
        return doctorList ;
    }
    public boolean deleteDoctor(Doctor doctor){
        try {
            Connection connection = ConnectionSingleton.getConnection();
            Statement statement = connection.createStatement();
            String query = "DELETE FROM DOCTORS WHERE mobile='"+doctor.getMobileNumber()+"'";
            return statement.execute(query);
        }catch (SQLException e){
            e.printStackTrace();
        }
        return false;
    }
    public boolean update(Doctor doctor){
        try {
            Connection connection = ConnectionSingleton.getConnection();
            Statement statement = connection.createStatement();
            String query = "UPDATE DOCTORS SET " +
                    "name = '" + doctor.getDoctorName()+ "', " +
                    "room_no = '" +doctor.getRoomNo() + "'," +
                    "new_appointment_fee = "+ doctor.getNewAppointmentFee() +","+
                    "report_appointment_fee =" +doctor.getReportAppointmentFee()+","+
                    "followup_appointment_fee =" +doctor.getFollowupAppointmentFee()+","+
                    "doctor_details = '" +doctor.getDoctorDetails() + "'," +
                    "timeslot = '" +doctor.getTimeSlot() + "'" +
                    "WHERE mobile = " + doctor.getMobileNumber();

             statement.execute(query);
            return true;
        }catch (SQLException e){
            e.printStackTrace();
        }
        return false;
    }
}

