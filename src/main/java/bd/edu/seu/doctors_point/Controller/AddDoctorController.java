package bd.edu.seu.doctors_point.Controller;

import bd.edu.seu.doctors_point.HelloApplication;
import bd.edu.seu.doctors_point.model.Department;
import bd.edu.seu.doctors_point.model.Doctor;
import bd.edu.seu.doctors_point.model.User;
import bd.edu.seu.doctors_point.service.DepartmentService;
import bd.edu.seu.doctors_point.service.DoctorService;
import bd.edu.seu.doctors_point.service.UserService;
import bd.edu.seu.doctors_point.utility.SingletonAuthenticatedUser;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
import java.util.stream.Collectors;

public class AddDoctorController implements Initializable {
    private boolean validDoctorInfo;
    private String timeSlot;
    @FXML
    public  TextField doctorNameTextField;
    @FXML
    public  ToggleGroup genderToggleGroup;
    @FXML
    public  TextField mobileNumberTextField;
    @FXML
    public  ComboBox<String> departmentComboBox;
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
    public ImageView doctorImageView;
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
    @FXML
    public Label nameErrorLabel;
    @FXML
    public Label genderErrorLabel;
    @FXML
    public Label mobileNumberErrorLabel;
    @FXML
    public Label departmentErrorLabel;
    @FXML
    public Label roomNoErrorLabel;
    @FXML
    public Label appointmentFeeErrorLabel;
    @FXML
    public Label doctorDetailsErrorLabel;
    @FXML
    public Label adminNameLabel;
    @FXML
    public Label adminIdLabel;
    @FXML
    public Label saveLabel;
    @FXML
    public Label pendingApprovelLabel;
    @FXML
    public Label timeSlotErrorLabel;
    private User authenticatedUser;

    private DepartmentService departmentService;
    ObservableList<String> departmentObservableList = FXCollections.observableArrayList();
    public void uploadImage(){
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Select Image");
        fileChooser.setSelectedExtensionFilter(new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg"));

        File selectedFile = fileChooser.showOpenDialog(new Stage());
        if (selectedFile != null) {
            Image image = new Image(selectedFile.toURI().toASCIIString());
            doctorImageView.setImage(image);
        }
    }
    @FXML
    void onClickAddDepartment(ActionEvent event) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Add Department");
        alert.setHeaderText("Enter Department Name");
        alert.setContentText("Please enter the department name:");

        TextField departmentNameField = new TextField();
        departmentNameField.setPromptText("Department Name");

        alert.getDialogPane().setContent(departmentNameField);
        alert.showAndWait();

        if (!departmentNameField.getText().equals("")){
            Department department = new Department();
            department.setName(departmentNameField.getText());
            departmentService.addDepartment(department);

            departmentObservableList.clear();

            List<Department> departments = departmentService.findAllDepartment();
            List<String> departmentNameList = departments.stream().map(Department::getName).collect(Collectors.toList());
            departmentObservableList.setAll(departmentNameList);
        }
    }
    public void save() {
        resetAllErrorLabel();
        checkSaveDoctorInfoValidation();
        if (validDoctorInfo) {
            String doctorName = doctorNameTextField.getText();
            RadioButton genderRadioButton = (RadioButton) genderToggleGroup.getSelectedToggle();
            String gender = genderRadioButton.getText();
            String mobileNumber = mobileNumberTextField.getText();
            String department = departmentComboBox.getValue();
            String doctorRoomNo = doctorRoomNoTextField.getText();
            String stringNewAppointmentFee = newAppointmentFeeField.getText();
            String stringReportAppointmentFee = reportAppointmentFeeField.getText();
            String stringFollowupAppointmentFee = followupAppointmentFeeFiled.getText();


            int newAppointmentFee = Integer.parseInt(stringNewAppointmentFee);
            int reportAppointmentFee = Integer.parseInt(stringReportAppointmentFee);
            int followupAppointmentFee = Integer.parseInt(stringFollowupAppointmentFee);
            String doctorDetails = doctorDetailsTextArea.getText();
            timeSlotMethod();
            if (doctorImageView.getImage()!=null){
                String image = doctorImageView.getImage().getUrl();
                HelloApplication.storeDoctorInfo = new Doctor(doctorName,gender,mobileNumber,department,doctorRoomNo,newAppointmentFee,reportAppointmentFee,followupAppointmentFee,doctorDetails,timeSlot,image);
            }else {
                HelloApplication.storeDoctorInfo = new Doctor(doctorName,gender,mobileNumber,department,doctorRoomNo,newAppointmentFee,reportAppointmentFee,followupAppointmentFee,doctorDetails,timeSlot,"");
            }
            DoctorService doctorService = new DoctorService();
            doctorService.addDoctor(HelloApplication.storeDoctorInfo);

            saveLabel.setText("Successfully Saved");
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
    public void resetAllErrorLabel() {
        nameErrorLabel.setVisible(false);
        genderErrorLabel.setVisible(false);
        mobileNumberErrorLabel.setVisible(false);
        departmentErrorLabel.setVisible(false);
        roomNoErrorLabel.setVisible(false);
        appointmentFeeErrorLabel.setVisible(false);
        doctorDetailsErrorLabel.setVisible(false);
        timeSlotErrorLabel.setVisible(false);
    }

    public void checkSaveDoctorInfoValidation() {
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
        if (doctorNameTextField.getText().equals("")) {
            nameErrorLabel.setText("Doctor name is required.");
            nameErrorLabel.setVisible(true);
            validDoctorInfo = false;
        }
        if (genderToggleGroup.getSelectedToggle() == null) {
            genderErrorLabel.setText("Gender is required.");
            genderErrorLabel.setVisible(true);
            validDoctorInfo = false;
        }

        if (mobileNumberTextField.getText().equals("")) {
            mobileNumberErrorLabel.setText("Mobile number is required.");
            mobileNumberErrorLabel.setVisible(true);
            validDoctorInfo = false;
        }
        if (departmentComboBox.getValue() == null) {
            departmentErrorLabel.setText("Department is required.");
            departmentErrorLabel.setVisible(true);
            validDoctorInfo = false;
        }
        if (doctorRoomNoTextField.getText().equals("")) {
            roomNoErrorLabel.setText("Room no is required.");
            roomNoErrorLabel.setVisible(true);
            validDoctorInfo = false;
        }

        if (newAppointmentFeeField.getText().equals("")&&reportAppointmentFeeField.getText().equals("")&&followupAppointmentFeeFiled.getText().equals("")) {
            appointmentFeeErrorLabel.setText("Appointment Fee is required.");
            appointmentFeeErrorLabel.setVisible(true);
            validDoctorInfo = false;
        }
        if (doctorDetailsTextArea.getText().length() > 50) {
            doctorDetailsErrorLabel.setText("Only 50 characters are allowed");
            doctorDetailsErrorLabel.setVisible(true);
            validDoctorInfo = false;
        }
        if (saturdayTimeSlotField.getText().equals("") && sundayTimeSlotField.getText().equals("") && mondayTimeSlotField.getText().equals("") && tuesdayTimeSlotField.getText().equals("") && wednesdayTimeSlotField.getText().equals("") && thursdayTimeSlotField.getText().equals("") && fridayTimeSlotField.getText().equals("")) {
            timeSlotErrorLabel.setText("Time is not set for selected day(s).");
            timeSlotErrorLabel.setVisible(true);
            validDoctorInfo = false;
        }

    }

    public void changeSceneToAnotherMenu(Event event) {
        Button clickedButton = (Button) event.getSource();
        if (clickedButton.equals(buttonDashboard)) {
            HelloApplication.changeApplicationScene("dashboard");
        }
        if(clickedButton.equals(buttonDoctorInfo)){
            HelloApplication.changeApplicationScene("viewDoctorsInfo");
        }
        if(clickedButton.equals(buttonAppointment)){
            HelloApplication.changeApplicationScene("appointment");
        }
        if(clickedButton.equals(buttonAppointmentList)){
            HelloApplication.changeApplicationScene("appointmentView");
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
        if(clickedButton.equals(buttonLogout)){
            authenticatedUser=null;
            HelloApplication.changeLoginRegisterScene("login");
        }

    }

    @Override

    public void initialize(URL location, ResourceBundle resources) {
        authenticatedUser = SingletonAuthenticatedUser.getInstance().getAuthenticatedUser();

        departmentService = new DepartmentService();

        List<Department> departments = departmentService.findAllDepartment();
        List<String> departmentNameList = departments.stream().map(Department::getName).collect(Collectors.toList());
        departmentObservableList.setAll(departmentNameList);

        departmentComboBox.setItems(departmentObservableList);
        if (authenticatedUser.getRole().equals("ADMIN")) {
            pendingApprove();
            adminIdLabel.setText("Admin Id: " + authenticatedUser.getId());
            adminNameLabel.setText("Admin Name: " + authenticatedUser.getName());
        }
    }
}