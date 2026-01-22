package bd.edu.seu.doctors_point.service;

import bd.edu.seu.doctors_point.model.Doctor;
import bd.edu.seu.doctors_point.model.Payment;
import bd.edu.seu.doctors_point.utility.ConnectionSingleton;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class PaymentService {
    public void addPayment(Payment payment) {
        try {
            Connection connection = ConnectionSingleton.getConnection();
            Statement statement = connection.createStatement();
            String query = "INSERT INTO payment VALUE(" + payment.getId() + ",'" + payment.getDoctorName() + "','" + payment.getPatientName() + "','" + payment.getAssistantName() + "','" + payment.getAppointmentType() + "'," + payment.getAppointmentFee() + ",'" + payment.getDate() + "'," + payment.getDiscountFee() + "," + payment.getReceivedFee() + ")";
            statement.execute(query);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Payment> findAllPayment() {
        List<Payment> paymentList = new ArrayList<>();
        try {
            Connection connection = ConnectionSingleton.getConnection();
            Statement statement = connection.createStatement();
            String query = "SELECT *FROM  payment";
            ResultSet resultSet = statement.executeQuery(query);
            while (resultSet.next()) {
                int id = resultSet.getInt("id");
                String doctorName = resultSet.getString("doctor_name");
                String patientName = resultSet.getString("patient_name");
                String assistantName = resultSet.getString("assistant_name");
                String appointmentType = resultSet.getString("appointment_type");
                double appointmentFee = resultSet.getDouble("appointment_fee");
                LocalDateTime date = resultSet.getTimestamp("date").toLocalDateTime();
                double discountFee = resultSet.getDouble("discount_fee");
                double receivedFee = resultSet.getDouble("received_fee");
                Payment payment = new Payment(id, doctorName, patientName, assistantName, appointmentType, appointmentFee, date, discountFee, receivedFee);
                paymentList.add(payment);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return paymentList;
    }

    public boolean update(Payment payment) {
        try {
            Connection connection = ConnectionSingleton.getConnection();
            Statement statement = connection.createStatement();
            String query = "UPDATE payment SET " +
                    "doctor_name = '" + payment.getDoctorName() + "', " +
                    "patient_name = '" + payment.getPatientName() + "', " +
                    "assistant_name = '" + payment.getAssistantName() + "', " +
                    "appointment_type = '" + payment.getAppointmentType() + "', " +
                    "appointment_fee = " + payment.getAppointmentFee() + "," +
                    "date = '" + payment.getDate() + "'," +
                    "discount_fee = " + payment.getDiscountFee() + "," +
                    "received_fee =" + payment.getReceivedFee() + " " +
                    "WHERE id = " + payment.getId();
            statement.execute(query);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}