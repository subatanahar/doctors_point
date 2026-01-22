package bd.edu.seu.doctors_point.model;

import javafx.scene.control.CheckBox;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;

public class Appointment {

    private int id ;
    private String patientName;
    private String mobileNumber;
    private String gender;
    private String selectDepartment;
    private String selectDoctor;
    private String type;
    private LocalDateTime createAt;
    private LocalDateTime appointmentDate;
    private  Boolean isVisited;
    private int serialNumber;
    public void setSerialNumber(int serialNumber) {
        this.serialNumber = serialNumber;
    }

    public Boolean getVisited() {
        return isVisited;
    }

    public void setVisited(Boolean visited) {
        isVisited = visited;
    }

    public Appointment(int id,String patientName, String gender, String mobileNumber, String selectDepartment, String selectDoctor, String type, LocalDateTime createAt, LocalDateTime appointmentDate,boolean isVisited) {
        this.patientName = patientName;
        this.id = id;
        this.mobileNumber = mobileNumber;
        this.gender = gender;
        this.selectDepartment = selectDepartment;
        this.selectDoctor = selectDoctor;
        this.type = type;
        this.createAt = createAt;
        this.appointmentDate = appointmentDate;
        this.isVisited = isVisited;
    }

    public Appointment() {
    }

    public int getId() {
        return id;
    }

    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getSelectDepartment() {
        return selectDepartment;
    }

    public void setSelectDepartment(String selectDepartment) {
        this.selectDepartment = selectDepartment;
    }

    public String getSelectDoctor() {
        return selectDoctor;
    }

    public void setSelectDoctor(String selectDoctor) {
        this.selectDoctor = selectDoctor;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public LocalDateTime getCreateAt() {
        return createAt;
    }

    public void setCreateAt(LocalDateTime createAt) {
        this.createAt = createAt;
    }

    public LocalDateTime getAppointmentDate() {
        return appointmentDate;
    }

    public void setAppointmentDate(LocalDateTime appointmentDate) {
        this.appointmentDate = appointmentDate;
    }
    public void setId(int id) {
        this.id = id;
    }

    public int getSerialNumber() {
        return serialNumber;
    }

    @Override
    public String toString() {
        return "Appointment{" +
                "id=" + id +
                ", patientName='" + patientName + '\'' +
                ", mobileNumber='" + mobileNumber + '\'' +
                ", gender='" + gender + '\'' +
                ", selectDepartment='" + selectDepartment + '\'' +
                ", selectDoctor='" + selectDoctor + '\'' +
                ", type='" + type + '\'' +
                ", createAt=" + createAt +
                ", appointmentDate=" + appointmentDate +
                ", isVisited=" + isVisited +
                ", serialNumber=" + serialNumber +
                '}';
    }
}
