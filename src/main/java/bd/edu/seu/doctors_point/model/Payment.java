package bd.edu.seu.doctors_point.model;

import java.time.LocalDateTime;

public class Payment {
    private int id ;
    private String doctorName;
    private String patientName;
    private String assistantName;
    private String appointmentType;
    private double appointmentFee;
    private LocalDateTime date;
    private double discountFee;
    private double receivedFee;

    public Payment() {
    }

    public Payment(int id, String doctorName, String patientName, String assistantName, String appointmentType, double appointmentFee, LocalDateTime date, double discountFee, double receivedFee) {
        this.id = id;
        this.doctorName = doctorName;
        this.patientName = patientName;
        this.assistantName = assistantName;
        this.appointmentType = appointmentType;
        this.appointmentFee = appointmentFee;
        this.date = date;
        this.discountFee = discountFee;
        this.receivedFee = receivedFee;
    }
    private String status;

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public void setDoctorName(String doctorName) {
        this.doctorName = doctorName;
    }

    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public String getAssistantName() {
        return assistantName;
    }

    public void setAssistantName(String assistantName) {
        this.assistantName = assistantName;
    }

    public String getAppointmentType() {
        return appointmentType;
    }

    public void setAppointmentType(String appointmentType) {
        this.appointmentType = appointmentType;
    }

    public double getAppointmentFee() {
        return appointmentFee;
    }

    public void setAppointmentFee(double appointmentFee) {
        this.appointmentFee = appointmentFee;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public double getDiscountFee() {
        return discountFee;
    }

    public void setDiscountFee(double discountFee) {
        this.discountFee = discountFee;
    }

    public double getReceivedFee() {
        return receivedFee;
    }

    public void setReceivedFee(double receivedFee) {
        this.receivedFee = receivedFee;
    }
}
