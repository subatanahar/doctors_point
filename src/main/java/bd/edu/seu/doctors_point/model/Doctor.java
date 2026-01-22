package bd.edu.seu.doctors_point.model;

public class Doctor {
    private String doctorName;
    private String gender;
    private String mobileNumber;
    private String department;
    private String roomNo;
   private int newAppointmentFee ;
   private int reportAppointmentFee;
    private int followupAppointmentFee;
    private String doctorDetails;
    private String timeSlot;
    private String image;
    private int id;

    public Doctor(String doctorName, String gender, String mobileNumber, String department, String roomNo, int newAppointmentFee, int reportAppointmentFee, int followupAppointmentFee, String doctorDetails, String timeSlot, String image) {
        this.doctorName = doctorName;
        this.gender = gender;
        this.mobileNumber = mobileNumber;
        this.department = department;
        this.roomNo = roomNo;
        this.newAppointmentFee = newAppointmentFee;
        this.reportAppointmentFee = reportAppointmentFee;
        this.followupAppointmentFee = followupAppointmentFee;
        this.doctorDetails = doctorDetails;
        this.timeSlot = timeSlot;
        this.image = image;
    }


    public Doctor() {
    }

    public Doctor(String doctorName, String gender, String mobileNumber, String department) {
        this.doctorName = doctorName;
        this.gender = gender;
        this.mobileNumber = mobileNumber;
        this.department = department;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public void setDoctorName(String doctorName) {
        this.doctorName = doctorName;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public String getRoomNo() {
        return roomNo;
    }

    public void setRoomNo(String roomNo) {
        this.roomNo = roomNo;
    }

    public int getNewAppointmentFee() {
        return newAppointmentFee;
    }

    public void setNewAppointmentFee(int newAppointmentFee) {
        this.newAppointmentFee = newAppointmentFee;
    }

    public int getReportAppointmentFee() {
        return reportAppointmentFee;
    }

    public void setReportAppointmentFee(int reportAppointmentFee) {
        this.reportAppointmentFee = reportAppointmentFee;
    }

    public int getFollowupAppointmentFee() {
        return followupAppointmentFee;
    }

    public void setFollowupAppointmentFee(int followupAppointmentFee) {
        this.followupAppointmentFee = followupAppointmentFee;
    }

    public String getDoctorDetails() {
        return doctorDetails;
    }

    public void setDoctorDetails(String doctorDetails) {
        this.doctorDetails = doctorDetails;
    }

    public String getTimeSlot() {
        return timeSlot;
    }

    public void setTimeSlot(String timeSlot) {
        this.timeSlot = timeSlot;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}
