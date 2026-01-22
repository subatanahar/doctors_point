package bd.edu.seu.doctors_point.Controller;

import bd.edu.seu.doctors_point.HelloApplication;
import bd.edu.seu.doctors_point.model.Appointment;
import bd.edu.seu.doctors_point.model.Department;
import bd.edu.seu.doctors_point.model.Doctor;
import bd.edu.seu.doctors_point.model.User;
import bd.edu.seu.doctors_point.service.AppointmentService;
import bd.edu.seu.doctors_point.service.DepartmentService;
import bd.edu.seu.doctors_point.service.DoctorService;
import bd.edu.seu.doctors_point.service.UserService;
import bd.edu.seu.doctors_point.utility.SingletonAuthenticatedUser;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.ObservableSet;
import javafx.event.ActionEvent;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.net.URL;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

public class AppointmentController implements Initializable {
    private boolean validAppointmentInfo;
    @FXML
    public TextField patientNameTextField;
    @FXML
    public ToggleGroup patientGenderToggleGroup;
    @FXML
    public TextField mobileNumberTextField;
    @FXML
    public DatePicker appointmentDatePicker;
    @FXML
    public ComboBox<String> selectDepartmentComboBox;
    @FXML
    public ComboBox<String> selectDoctorComboBox;
    public ComboBox<String> typeComboBox;
    @FXML
    public Label nameErrorLabel;
    @FXML
    public Label genderErrorLabel;
    @FXML
    public Label mobileNumberErrorLabel;
    @FXML
    public Label appointmentDateErrorLabel;
    @FXML
    public Label selectDepartmentErrorLabel;
    @FXML
    public Label selectDoctorErrorLabel;
    @FXML
    public Label typeErrorLabel;
    @FXML
    public Button buttonDashboard;
    @FXML
    public Button buttonLogout;
    @FXML
    public Button buttonDoctorInfo;
    @FXML
    public Button buttonAppointmentList;
    @FXML
    public Button buttonAddDoctor;
    @FXML
    public Button assistantButton;
    @FXML
    public Button paymentButton;
    @FXML
    public Button approveAssistantButton;
    @FXML
    public TextArea showDoctorsDelailsTextArea;
    @FXML
    public ListView<String> timeSlotListView;
    @FXML
    public Label showRoomNoLabel;
    @FXML
    public Label showDoctorNameLabel;
    @FXML
    public Label showTimeSlotLabel;
    @FXML
    public Label userAdminIdLabel;
    @FXML
    public Label doctorNotAvailableTimeErrorLabel;
    @FXML
    public Label userAdminNameLabel;
    @FXML
    public Label pendingApprovelLabel;
    @FXML
    public ImageView showImageView;

    private User authenticatedUser;

    private AppointmentService appointmentService;

    @FXML
    public void appointment() {
        resetAllErrorLabel();
        checkAppointmentValidation();
        if (validAppointmentInfo) {
            String patientName = patientNameTextField.getText();
            RadioButton genderRadioButton = (RadioButton) patientGenderToggleGroup.getSelectedToggle();
            String gender = genderRadioButton.getText();
            String mobileNumber = mobileNumberTextField.getText();
            String selectDepartment = selectDepartmentComboBox.getValue();
            String selectDoctor = selectDoctorComboBox.getValue();
            String type = typeComboBox.getValue();
            LocalDate appointmentLocalDate = appointmentDatePicker.getValue();

            LocalDateTime appointmentDate = appointmentLocalDate.atStartOfDay();
            LocalDateTime createAt = LocalDateTime.now();

            Appointment appointment = new Appointment(0,patientName,gender,mobileNumber,selectDepartment,selectDoctor,type,createAt,appointmentDate,false);
            appointment.setVisited(false);
            Appointment appointmentWithId = setSerial(appointment);
            appointmentService.makeAnAppointment(appointmentWithId);
            HelloApplication.changeApplicationScene("appointmentView");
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
    public void resetAllErrorLabel() {
        nameErrorLabel.setVisible(false);
        genderErrorLabel.setVisible(false);
        mobileNumberErrorLabel.setVisible(false);
        selectDoctorErrorLabel.setVisible(false);
        selectDepartmentErrorLabel.setVisible(false);
        typeErrorLabel.setVisible(false);
        appointmentDateErrorLabel.setVisible(false);
        doctorNotAvailableTimeErrorLabel.setVisible(false);
    }
    @FXML
    public void checkAppointmentValidation() {
        DoctorService doctorService = new DoctorService();
        List<Doctor> doctorList = doctorService.findALLDoctors();

        validAppointmentInfo = true;

        if (patientNameTextField.getText().isEmpty()) {
            nameErrorLabel.setText("patient name is required.");
            nameErrorLabel.setVisible(true);
            validAppointmentInfo = false;
        }
        if (patientGenderToggleGroup.getSelectedToggle() == null) {
            genderErrorLabel.setText("Gender is required.");
            genderErrorLabel.setVisible(true);
            validAppointmentInfo = false;
        }
        if (appointmentDatePicker.getValue() == null || appointmentDatePicker.getValue().isBefore(LocalDate.now())) {
            if (appointmentDatePicker.getValue() == null) {
                appointmentDateErrorLabel.setText("Appointment date required.");
            } else {
                appointmentDateErrorLabel.setText("Date can't be past date.");
            }
            appointmentDateErrorLabel.setVisible(true);
            validAppointmentInfo = false;
        }

        boolean selectedDoctorTimeSlot = doctorList.stream().anyMatch(doctor->
                doctor.getDoctorName().equals(selectDoctorComboBox.getValue()+"")
                        &&doctor.getTimeSlot().toUpperCase().contains(appointmentDatePicker.getValue().getDayOfWeek()+""));
        if (!selectedDoctorTimeSlot){
            doctorNotAvailableTimeErrorLabel.setText("Doctor is not Available in this Day");
            doctorNotAvailableTimeErrorLabel.setVisible(true);
            validAppointmentInfo = false;
        }
        if (mobileNumberTextField.getText().isEmpty()) {
            mobileNumberErrorLabel.setText("Mobile number is required.");
            mobileNumberErrorLabel.setVisible(true);
            validAppointmentInfo = false;
        }
        if(typeComboBox.getValue()==null){
            typeErrorLabel.setText("Type is required.");
            typeErrorLabel.setVisible(true);
            validAppointmentInfo = false;
        }
        if (selectDepartmentComboBox.getValue() == null) {
            selectDepartmentErrorLabel.setText("Department is required.");
            selectDepartmentErrorLabel.setVisible(true);
            validAppointmentInfo = false;
        }
        if (selectDoctorComboBox.getValue() == null) {
            selectDoctorErrorLabel.setText("Doctor must be required.");
            selectDoctorErrorLabel.setVisible(true);
            validAppointmentInfo = false;
        }
    }
    @FXML
    public List<Doctor>  onSelectDoctorNameToSHowInfo(ActionEvent event){
        String selectedDoctor = selectDoctorComboBox.getValue();

        ObservableList<String> typeObservableList = FXCollections.observableArrayList();
        DoctorService doctorService = new DoctorService();
        List<Doctor>  doctorList= doctorService.findALLDoctors();
        for (Doctor doctor : doctorList){
            if(selectedDoctor!=null&&selectedDoctor.equals(doctor.getDoctorName())){
                seVisibleInfo(true);
                showDoctorsDelailsTextArea.setText(doctor.getDoctorDetails());
                showRoomNoLabel.setText("Room no: "+doctor.getRoomNo());
                showDoctorNameLabel.setText(doctor.getDoctorName());
                String doctorImage =doctor.getImage();
                if (!doctorImage.equals("")) {
                    showImageView.setImage(new Image(doctor.getImage()));
                    showImageView.setVisible(true);
                }else {
                    showImageView.setVisible(false);
                }

                typeObservableList.add("New: "+doctor.getNewAppointmentFee());
                typeObservableList.add("Report: "+doctor.getReportAppointmentFee());
                typeObservableList.add("Followup: "+doctor.getFollowupAppointmentFee());
                typeComboBox.setItems(typeObservableList);


                ObservableList<String> timeSlotList = FXCollections.observableArrayList();
                String time = doctor.getTimeSlot();
                String[] splitTime = time.split(",");
                for (int i = 0 ; i<splitTime.length; i++){
                    if(!splitTime[i].equals("")){
                        timeSlotList.add(splitTime[i]);
                    }
                }
                timeSlotListView.setItems(timeSlotList);
            }
            if (selectedDoctor==null){
                seVisibleInfo(false);
            }
        }
        return doctorList;
    }
    public void seVisibleInfo(boolean visible){
        showDoctorNameLabel.setVisible(visible);
        timeSlotListView.setVisible(visible);
        showTimeSlotLabel.setVisible(visible);
        showDoctorsDelailsTextArea.setVisible(visible);
        showRoomNoLabel.setVisible(visible);
        showImageView.setVisible(visible);
    }
    @FXML
    public void changeSceneToAnotherMenu(Event event) {
        Button clickedButton = (Button) event.getSource();

        if (clickedButton.equals(buttonDashboard)) {
            HelloApplication.changeApplicationScene("dashboard");
        }
        if(clickedButton.equals(buttonDoctorInfo)){
            HelloApplication.changeApplicationScene("viewDoctorsInfo");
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
        if(clickedButton.equals(buttonAddDoctor)){
            HelloApplication.changeApplicationScene("addDoctor");
        }
        if(clickedButton.equals(buttonLogout)){
            authenticatedUser=null;
            HelloApplication.changeLoginRegisterScene("login");
        }
    }
    //to see sorted doctors name by there department
    public  void getSortedName(){
        ObservableList<String> selectDoctorList = FXCollections.observableArrayList();
        DoctorService doctorService = new DoctorService();
        List<Doctor> doctorList = doctorService.findALLDoctors();
            for (Doctor doctor : doctorList){
                if (selectDepartmentComboBox.getValue().contains(doctor.getDepartment())){
                    selectDoctorList.add(doctor.getDoctorName());
                }
            }
            selectDoctorComboBox.setItems(selectDoctorList);
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        LocalDate appointmentLocalDate = LocalDate.now().plusDays(1);
        appointmentDatePicker.setValue(appointmentLocalDate);

        appointmentService = new AppointmentService();

        //get the authenticated user
        authenticatedUser = SingletonAuthenticatedUser.getInstance().getAuthenticatedUser();
        if (authenticatedUser.getRole().equals("USER")) {
            patientNameTextField.setText(authenticatedUser.getName());
            mobileNumberTextField.setText(authenticatedUser.getMobileNumber());
            patientNameTextField.setDisable(true);
            mobileNumberTextField.setDisable(true);

            buttonAddDoctor.setVisible(false);
            assistantButton.setVisible(false);
            approveAssistantButton.setVisible(false);
            buttonDashboard.setVisible(false);
            paymentButton.setVisible(false);
            userAdminIdLabel.setText("User Id: " + authenticatedUser.getId());
            userAdminNameLabel.setText("User Name: " + authenticatedUser.getName());
        }
        if (authenticatedUser.getRole().equals("ADMIN")) {
            pendingApprove();
            userAdminIdLabel.setText("Admin Id: " + authenticatedUser.getId());
            userAdminNameLabel.setText("Admin Name: " + authenticatedUser.getName());
        }

        ObservableList<String> selectDepartmentObservableList = FXCollections.observableArrayList();
        ObservableList<String> selectDoctorList = FXCollections.observableArrayList();
        ObservableList<String> typeObservableList = FXCollections.observableArrayList();
        DoctorService doctorService = new DoctorService();
        List<Doctor> doctorList = doctorService.findALLDoctors();

        DepartmentService departmentService = new DepartmentService();
        List<Department> departments = departmentService.findAllDepartment();
        List<String> departmentNameList = departments.stream().map(Department::getName).collect(Collectors.toList());

        selectDepartmentObservableList.setAll(departmentNameList);

        for (Doctor doctor : doctorList) {
            selectDoctorList.add(doctor.getDoctorName());
        }
        selectDepartmentComboBox.setItems(selectDepartmentObservableList);
        selectDoctorComboBox.setItems(selectDoctorList);
        selectDoctorComboBox.setOnAction(this::onSelectDoctorNameToSHowInfo);
        typeComboBox.setItems(typeObservableList);
        seVisibleInfo(false);

        //selected table row
            Doctor selecteDoctor = ViewDoctorsInfoController.selecteDoctor;
            if (selecteDoctor != null) {
                selectDepartmentComboBox.setValue(selecteDoctor.getDepartment());
                selectDoctorComboBox.setValue(selecteDoctor.getDoctorName());

                String selectedDoctor = selectDoctorComboBox.getValue();

                for (Doctor doctor : doctorList) {
                    if (selectedDoctor != null && selectedDoctor.equals(doctor.getDoctorName())) {
                        seVisibleInfo(true);
                        showDoctorsDelailsTextArea.setText(doctor.getDoctorDetails());
                        showRoomNoLabel.setText("Room no: " + doctor.getRoomNo());
                        showDoctorNameLabel.setText(doctor.getDoctorName());
                        String doctorImage = doctor.getImage();
                        if (!doctorImage.equals("")) {
                            showImageView.setImage(new Image(doctor.getImage()));
                            showImageView.setVisible(true);
                        } else {
                            showImageView.setVisible(false);
                        }

                        typeObservableList.add("New: " + doctor.getNewAppointmentFee());
                        typeObservableList.add("Report: " + doctor.getReportAppointmentFee());
                        typeObservableList.add("Followup: " + doctor.getFollowupAppointmentFee());
                        typeComboBox.setItems(typeObservableList);


                        ObservableList<String> timeSlotList = FXCollections.observableArrayList();
                        String time = doctor.getTimeSlot();
                        String[] splitTime = time.split(",");
                        for (int i = 0; i < splitTime.length; i++) {
                            if (!splitTime[i].equals("")) {
                                timeSlotList.add(splitTime[i]);
                            }
                        }
                        timeSlotListView.setItems(timeSlotList);
                    }
                    if (selectedDoctor == null) {
                        seVisibleInfo(false);
                    }
                }
            }
       }
    private Appointment setSerial(Appointment unSerialAppointment) {

        List<Appointment> appointmentList = appointmentService.findAllAppointment();
        appointmentList.add(unSerialAppointment);

        appointmentList.sort(Comparator.comparing(Appointment::getSelectDoctor).thenComparing(Appointment::getCreateAt));

        Map<String, Integer> doctorSerialMap = new HashMap<>();

        appointmentList.forEach(appointment -> {
            String doctor = appointment.getSelectDoctor();
            String date = appointment.getAppointmentDate().toLocalDate().toString();
            String key = doctor+date;
            int serialNo = doctorSerialMap.getOrDefault(key,0)+1;
            doctorSerialMap.put(key,serialNo);
            appointment.setSerialNumber(serialNo);
        });

        Optional<Appointment>  optionalAppointmentWithSerial = appointmentList.stream().filter(appointment ->
                appointment.getSelectDoctor().equals(unSerialAppointment.getSelectDoctor())
                        && appointment.getCreateAt().equals(unSerialAppointment.getCreateAt())
        ).findFirst();

        return optionalAppointmentWithSerial.get();

    }
   }
