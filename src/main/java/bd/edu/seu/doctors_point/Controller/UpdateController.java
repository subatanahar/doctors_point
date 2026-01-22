package bd.edu.seu.doctors_point.Controller;

import bd.edu.seu.doctors_point.HelloApplication;
import bd.edu.seu.doctors_point.model.Doctor;
import bd.edu.seu.doctors_point.model.User;
import bd.edu.seu.doctors_point.service.DoctorService;
import bd.edu.seu.doctors_point.service.UserService;
import bd.edu.seu.doctors_point.utility.SingletonAuthenticatedUser;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
import java.util.stream.Collectors;

public class UpdateController implements Initializable {
    private String timeSlot;
    @FXML
    public  TextField doctorNameTextField;
    @FXML
    public ToggleGroup genderToggleGroup;
    @FXML
    public  TextField mobileNumberTextField;
    @FXML
    public ComboBox<String> departmentComboBox;
    @FXML
    public  TextField doctorRoomNoTextField;
    @FXML
    public  TextField newAppointmentFeeField;
    @FXML
    public  TextField reportAppointmentFeeField;
    @FXML
    public  TextField followupAppointmentFeeFiled;

    @FXML
    public  TextArea doctorDetailsTextArea;
    @FXML
    public  Label saveLabel;
    @FXML
    public Button buttonDashboard;
    @FXML
    public Button buttonDoctorInfo;
    @FXML
    public Button buttonLogout;
    @FXML
    public Button buttonAppointment;
    @FXML
    public Button buttonAppointmentList;
    @FXML
    public Button assistantButton;
    @FXML
    public Button paymentButton;
    @FXML
    public Button approveAssistantButton;
    public Button buttonAddDoctor;
    public Button assignDoctorButton;
    @FXML
    public  TextField saturdayTimeSlotField;
    @FXML
    public  TextField sundayTimeSlotField;
    @FXML
    public  TextField mondayTimeSlotField;
    @FXML
    public  TextField tuesdayTimeSlotField;
    @FXML
    public  TextField wednesdayTimeSlotField;
    @FXML
    public  TextField thursdayTimeSlotField;
    @FXML
    public  TextField fridayTimeSlotField;
    @FXML
    public RadioButton saturdayRadioButton;
    @FXML
    public RadioButton sundayRadioButton;
    @FXML
    public RadioButton mondayRadioButton;
    @FXML
    public RadioButton tuesdayRadioButton;
    @FXML
    public RadioButton wednesdayRadioButton;
    @FXML
    public RadioButton thursdayRadioButton;
    @FXML
    public RadioButton fridayRadioButton;
    @FXML
    public Label pendingApprovelLabel;
    @FXML
    public Label roomNoErrorLabel;
    @FXML
    public Label adminIdLabel;
    @FXML
    public Label adminNameLabel;
    private User authenticatedUser;
    public void save() {
        Doctor selecteDoctor = ViewDoctorsInfoController.selecteDoctor;
        roomNoErrorLabel.setVisible(false);
        checkValidation();
        if (validDoctorInfo) {
            String doctorName = doctorNameTextField.getText();
            String gender = selecteDoctor.getGender();
            String mobileNumber = mobileNumberTextField.getText();

            String department = selecteDoctor.getDepartment();
            String doctorRoomNo = doctorRoomNoTextField.getText();
            String stringNewAppointmentFee = newAppointmentFeeField.getText();
            String stringReportAppointmentFee = reportAppointmentFeeField.getText();
            String stringFollowupAppointmentFee = followupAppointmentFeeFiled.getText();

            String image = selecteDoctor.getImage();

            int newAppointmentFee = Integer.parseInt(stringNewAppointmentFee);
            int reportAppointmentFee = Integer.parseInt(stringReportAppointmentFee);
            int followupAppointmentFee = Integer.parseInt(stringFollowupAppointmentFee);
            String doctorDetails = doctorDetailsTextArea.getText();
            timeSlotMethod();

            Doctor doctor = new Doctor();
            doctor.setDoctorName(doctorName);
            doctor.setGender(gender);
            doctor.setMobileNumber(mobileNumber);
            doctor.setDepartment(department);
            doctor.setDoctorDetails(doctorDetails);
            doctor.setImage(image);
            doctor.setRoomNo(doctorRoomNo);
            doctor.setTimeSlot(timeSlot);
            doctor.setNewAppointmentFee(newAppointmentFee);
            doctor.setFollowupAppointmentFee(followupAppointmentFee);
            doctor.setReportAppointmentFee(reportAppointmentFee);
            DoctorService doctorService = new DoctorService();
            doctorService.update(doctor);

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setContentText("Successfully Updated");
            alert.showAndWait();

            HelloApplication.changeApplicationScene("viewDoctorsInfo");
        }
    }
    public String timeSlotMethod() {
        String saturdayTime = "", sundayTime = "", mondayTime = "", tuesdayTime = "", wednesdayTime = "", thursdayTime = "", fridayTime = "";
        if (!saturdayTimeSlotField.getText().equals("")) {
            saturdayRadioButton.setSelected(true);
            saturdayTime = saturdayRadioButton.getText() + ": " + saturdayTimeSlotField.getText();
        } else {
            saturdayRadioButton.setSelected(false);
        }
        if (!sundayTimeSlotField.getText().equals("")) {
            sundayRadioButton.setSelected(true);
            sundayTime = sundayRadioButton.getText() + ": " + sundayTimeSlotField.getText();
        } else {
            sundayRadioButton.setSelected(false);
        }
        if (!mondayTimeSlotField.getText().equals("")) {
            mondayRadioButton.setSelected(true);
            mondayTime = mondayRadioButton.getText() + ": " + mondayTimeSlotField.getText();
        } else {
            mondayRadioButton.setSelected(false);
        }
        if (!tuesdayTimeSlotField.getText().equals("")) {
            tuesdayRadioButton.setSelected(true);
            tuesdayTime = tuesdayRadioButton.getText() + ": " + tuesdayTimeSlotField.getText();
        } else {
            tuesdayRadioButton.setSelected(false);
        }
        if (!wednesdayTimeSlotField.getText().equals("")) {
            wednesdayRadioButton.setSelected(true);
            wednesdayTime = wednesdayRadioButton.getText() + ": " + wednesdayTimeSlotField.getText();
        } else {
            wednesdayRadioButton.setSelected(false);
        }
        if (!thursdayTimeSlotField.getText().equals("")) {
            thursdayRadioButton.setSelected(true);
            thursdayTime = thursdayRadioButton.getText() + ": " + thursdayTimeSlotField.getText();
        } else {
            thursdayRadioButton.setSelected(false);
        }
        if (!fridayTimeSlotField.getText().equals("")) {
            fridayRadioButton.setSelected(true);
            fridayTime = fridayRadioButton.getText() + ": " + fridayTimeSlotField.getText();
        } else {
            fridayRadioButton.setSelected(false);
        }
        timeSlot = saturdayTime + "," + sundayTime + "," + mondayTime + "," + tuesdayTime + "," + wednesdayTime + "," + thursdayTime + "," + fridayTime;
        return timeSlot;
    }
    public void changeSceneToAnotherMenu(Event event){
        Button clickedButton = (Button) event.getSource();

        if(clickedButton.equals(buttonDashboard)){
            HelloApplication.changeApplicationScene("dashboard");
        }
        if(clickedButton.equals(buttonDoctorInfo)){
            HelloApplication.changeApplicationScene("viewDoctorsInfo");
        }
        if(clickedButton.equals(assignDoctorButton)){
            HelloApplication.changeApplicationScene("viewDoctorsInfo");
        }
        if(clickedButton.equals(buttonAppointment)){
           ViewDoctorsInfoController.selecteDoctor=null;
            if( ViewDoctorsInfoController.selecteDoctor==null){
                HelloApplication.changeApplicationScene("appointment");
            }
        }
        if (clickedButton.equals(assistantButton)) {
            HelloApplication.changeApplicationScene("assistant");
        }
        if (clickedButton.equals(approveAssistantButton)) {
            HelloApplication.changeApplicationScene("approveAssistant");
        }
        if (clickedButton.equals(paymentButton)) {
            HelloApplication.changeApplicationScene("payment");
        }
        if(clickedButton.equals(buttonAddDoctor)){
            HelloApplication.changeApplicationScene("addDoctor");
        }
        if(clickedButton.equals(buttonLogout)){
            authenticatedUser=null;
            HelloApplication.changeLoginRegisterScene("login");
        }


    }
    boolean validDoctorInfo;
    public void checkValidation(){
        DoctorService doctorService = new DoctorService();
        List<Doctor> doctorList = doctorService.findALLDoctors();
        boolean anyMatchRoom = doctorList.stream()
                .anyMatch(doctor -> doctor.getRoomNo().equals(doctorRoomNoTextField.getText()));
        validDoctorInfo = true;

        if (anyMatchRoom){
            roomNoErrorLabel.setText("This Room is already fixed for another doctor");
            roomNoErrorLabel.setVisible(true);
            validDoctorInfo = false;
        }
    }
    public void pendingApprove(){
        UserService userService = new UserService();
        List<User> userList = userService.findAllUsers();
        List<User> filterList = userList.stream().filter(user -> user.getRole().equals("ASSISTANT")&&!user.isVerified()).collect(Collectors.toList());
        int pendingApproval = 0;
        for (User u : filterList){
            pendingApproval++;
        }
        if (pendingApproval==0){
            pendingApprovelLabel.setVisible(false);
        }else {
            pendingApprovelLabel.setVisible(true);
            pendingApprovelLabel.setText("+"+pendingApproval);
        }
    }
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        authenticatedUser = SingletonAuthenticatedUser.getInstance().getAuthenticatedUser();
        Doctor selecteDoctor = ViewDoctorsInfoController.selecteDoctor;

        if (authenticatedUser.getRole().equals("ADMIN")){
            pendingApprove();
            adminIdLabel.setText("Admin Id: "+authenticatedUser.getId());
            adminNameLabel.setText("Admin Name: "+authenticatedUser.getName());

        }

        mobileNumberTextField.setDisable(true);
        doctorNameTextField.setDisable(true);
        departmentComboBox.setDisable(true);

        if (selecteDoctor==null){
        doctorNameTextField.setText("");
        mobileNumberTextField.setText("");
        doctorRoomNoTextField.setText("");
        newAppointmentFeeField.setText( "");
        followupAppointmentFeeFiled.setText("");
        reportAppointmentFeeField.setText("");
        doctorDetailsTextArea.setText("");
        }else {

            doctorNameTextField.setText(selecteDoctor.getDoctorName());
            mobileNumberTextField.setText(selecteDoctor.getMobileNumber());
            doctorRoomNoTextField.setText(selecteDoctor.getRoomNo());
            newAppointmentFeeField.setText( selecteDoctor.getNewAppointmentFee() + "");
            followupAppointmentFeeFiled.setText(selecteDoctor.getFollowupAppointmentFee() + "");
            reportAppointmentFeeField.setText(selecteDoctor.getReportAppointmentFee() + "");
            doctorDetailsTextArea.setText(selecteDoctor.getDoctorDetails());
            departmentComboBox.setValue(selecteDoctor.getDepartment());

            String[] timeSlot = selecteDoctor.getTimeSlot().split(",");

            for(int i=0 ;i<timeSlot.length;i++){
                if (i==0){
                    String string = timeSlot[0];
                    if(string.contains(":")){
                        saturdayTimeSlotField.setText(string.split(":")[1]+"");
                        saturdayRadioButton.setSelected(true);
                    }
                }
                if (i==1){
                    String string = timeSlot[1];
                    if(string.contains(":")){
                        sundayTimeSlotField.setText(string.split(":")[1]+"");
                        sundayRadioButton.setSelected(true);
                    }
                }
                if (i==2){
                    String string = timeSlot[2];
                    if(string.contains(":")){
                        mondayTimeSlotField.setText(string.split(":")[1]+"");
                        mondayRadioButton.setSelected(true);
                    }
                } if (i==3){
                    String string = timeSlot[3];
                    if(string.contains(":")){
                        tuesdayTimeSlotField.setText(string.split(":")[1]+"");
                        tuesdayRadioButton.setSelected(true);
                    }
                }
                if (i==4){
                    String string = timeSlot[4];
                    if(string.contains(":")){
                        wednesdayTimeSlotField.setText(string.split(":")[1]+"");
                        wednesdayRadioButton.setSelected(true);
                    }
                } if (i==5){
                    String string = timeSlot[5];
                    if(string.contains(":")){
                        thursdayTimeSlotField.setText(string.split(":")[1]+"");
                        thursdayRadioButton.setSelected(true);
                    }
                } if (i==6){
                    String string = timeSlot[6];
                    if(string.contains(":")){
                        fridayTimeSlotField.setText(string.split(":")[1]+"");
                        fridayRadioButton.setSelected(true);
                    }

                }
            }

        }
    }
}
