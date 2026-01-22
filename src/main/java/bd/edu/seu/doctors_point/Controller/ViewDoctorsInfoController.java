package bd.edu.seu.doctors_point.Controller;

import bd.edu.seu.doctors_point.HelloApplication;
import bd.edu.seu.doctors_point.model.Assistant;
import bd.edu.seu.doctors_point.model.Doctor;
import bd.edu.seu.doctors_point.model.User;
import bd.edu.seu.doctors_point.service.AssistantService;
import bd.edu.seu.doctors_point.service.DoctorService;
import bd.edu.seu.doctors_point.service.UserService;
import bd.edu.seu.doctors_point.utility.SingletonAuthenticatedUser;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyEvent;

import java.net.URL;
import java.util.List;
import java.util.Optional;
import java.util.ResourceBundle;
import java.util.stream.Collectors;

public class ViewDoctorsInfoController implements Initializable {
    @FXML
    public Button buttonDashboard;
    @FXML
    public Button buttonLogout;
    @FXML
    public Button buttonAppointment;
    @FXML
    public Button buttonAppointmentList;
    @FXML
    public Button assistantButton;
    @FXML
    public Button approveAssistantButton;
    @FXML
    public Button paymentButton;
    @FXML
    public Button buttonAddDoctor;
    @FXML
    public Button buttonDoctorInfo;
    @FXML
    public Button createButton;
    @FXML
    public Button deleteButton;
    @FXML
    public Button updateButton;
    @FXML
    public Button assignDoctorButton;
    @FXML
    public  Button selectedDoctorsAppointmentButton;
    @FXML
    public TableView<Doctor> doctorListTableView;
    @FXML
    public TableColumn<Doctor,String> doctorNameColumn;
    @FXML
    public TableColumn<Doctor,String> genderColumn;
    @FXML
    public TableColumn<Doctor,String> doctorDepartmentColumn;
    @FXML
    public TableColumn<Doctor,String> mobileNumberColumn;
    @FXML
    public ImageView doctorImageView;
    @FXML
    public TextArea showDoctorsDelailsTextArea;
    @FXML
    public ListView<String> timeSlotListView;
    @FXML
    public Label userAdminIdLabel;
    @FXML
    public Label userAdminNameLabel;
    @FXML
    public TextField searchField;
    @FXML
    public ComboBox<String> showDoctorComboBox;
    @FXML
    public Label timeSloteLabel;
    @FXML
    public Label showRoomNoLabel;
    @FXML
    public Label  showDoctorNameLabel;
    @FXML
    public Label pendingApprovelLabel;

    private User authenticatedUser;
    ObservableList<Doctor> doctorInfoObservableList = FXCollections.observableArrayList();

    public void changeSceneToAnotherMenu(Event event){
        Button clickedButton = (Button) event.getSource();
        if(clickedButton.equals(buttonDashboard)){
            HelloApplication.changeApplicationScene("dashboard");
        }
        if(clickedButton.equals(buttonAppointment)){
            selecteDoctor=null;
            if(selecteDoctor==null){
                HelloApplication.changeApplicationScene("appointment");
            }
        }
        if(clickedButton.equals(selectedDoctorsAppointmentButton)){
            if (selecteDoctor != null) {
                HelloApplication.changeApplicationScene("appointment");
            }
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
    private void showSelectedDoctorsInfo(Doctor doctor) {
        showDoctorsDelailsTextArea.setText(doctor.getDoctorDetails());
        showDoctorsDelailsTextArea.setDisable(true);
        showRoomNoLabel.setText("Room no: "+doctor.getRoomNo());
        showDoctorNameLabel.setText(doctor.getDoctorName());
         String doctorImage =doctor.getImage();
        if (!doctorImage.equals("")) {
            doctorImageView.setImage(new Image(doctor.getImage()));
            doctorImageView.setVisible(true);
        }else {
            doctorImageView.setVisible(false);
        }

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
    public void startSearching(KeyEvent event){
        String searchValue = searchField.getText();
        DoctorService doctorService = new DoctorService();
        List<Doctor> doctorList = doctorService.findALLDoctors();
        List<Doctor> filterList= doctorList.stream()
                .filter(d ->(d.getDoctorName().toLowerCase().contains(searchValue.toLowerCase())
                ||(d.getDepartment().toLowerCase().contains(searchValue.toLowerCase())
                ||(d.getMobileNumber().startsWith(searchValue)))))
                .collect(Collectors.toList());

        doctorInfoObservableList.clear();
        doctorInfoObservableList.addAll(filterList);
    }
    public void seVisibleInfo(boolean visible){
        showDoctorNameLabel.setVisible(visible);
        timeSlotListView.setVisible(visible);
        timeSloteLabel.setVisible(visible);
        showDoctorsDelailsTextArea.setVisible(visible);
        showRoomNoLabel.setVisible(visible);
        doctorImageView.setVisible(visible);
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
    public static  Doctor selecteDoctor;
    @FXML
    public void onSelectTableRow(){
        seVisibleInfo(true);
         selecteDoctor = doctorListTableView.getSelectionModel().getSelectedItem();
        if(selecteDoctor!=null){
            if(authenticatedUser.getRole().equals("ADMIN")){
                createButton.setVisible(true);
                updateButton.setVisible(true);
                deleteButton.setVisible(true);
            }
            if(!authenticatedUser.getRole().equals("ASSISTANT")){
                selectedDoctorsAppointmentButton.setVisible(true);
            }
            showSelectedDoctorsInfo(selecteDoctor);
        }
    }
    @FXML
    void deleteDoctor(ActionEvent event) {
        if(selecteDoctor!=null){
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Are you sure");
            Optional<ButtonType> option = alert.showAndWait();
            if ((option.get() == ButtonType.OK)){
                DoctorService doctorService = new DoctorService();
                doctorService.deleteDoctor(selecteDoctor);

                doctorInfoObservableList.clear();
                doctorInfoObservableList.addAll(doctorService.findALLDoctors());

            }

            seVisibleInfo(false);
        }
    }
    public void showDoctors(ActionEvent event){
        String searchValue = showDoctorComboBox.getValue();
        DoctorService doctorService = new DoctorService();
        List<Doctor> doctorList = doctorService.findALLDoctors();
        AssistantService assistantService= new AssistantService();
        List<Assistant> assistantList = assistantService.findAssistant();
        List<Assistant> collect = assistantList.stream().filter(assistant -> assistant.getName().equals(authenticatedUser.getName())).collect(Collectors.toList());

        if (searchValue.equals("All Doctor")){
            doctorInfoObservableList.setAll(doctorList);
        }
        for (Assistant assistant : collect){
        if (searchValue.equals("Assign Doctor")) {
            List<Doctor> filterList = doctorList.stream().filter(doctor -> assistant.getDoctors().contains(doctor.getDoctorName())).collect(Collectors.toList());

            doctorInfoObservableList.clear();
            doctorInfoObservableList.setAll(filterList);
        }
        }

    }
   public void update() {
        if (selecteDoctor != null) {
            HelloApplication.changeApplicationScene("update");
        }
    }

    @FXML
    public void changeSceneToAddDoctorScene(){
        HelloApplication.changeApplicationScene("addDoctor");
    }
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        authenticatedUser = SingletonAuthenticatedUser.getInstance().getAuthenticatedUser();
        if(authenticatedUser.getRole().equals("USER")){
            buttonAddDoctor.setVisible(false);
            assistantButton.setVisible(false);
            approveAssistantButton.setVisible(false);
            buttonDashboard.setVisible(false);
            paymentButton.setVisible(false);
            createButton.setVisible(false);
            updateButton.setVisible(false);
            deleteButton.setVisible(false);
            assignDoctorButton.setVisible(false);
            showDoctorComboBox.setVisible(false);

            userAdminIdLabel.setText("User Id: "+authenticatedUser.getId());
            userAdminNameLabel.setText("User Name: "+authenticatedUser.getName());
        }
        if (authenticatedUser.getRole().equals("ADMIN")){
            pendingApprove();
            assignDoctorButton.setVisible(false);
            showDoctorComboBox.setVisible(false);
            userAdminIdLabel.setText("Admin Id: "+authenticatedUser.getId());
            userAdminNameLabel.setText("Admin Name: "+authenticatedUser.getName());
        }
        if (authenticatedUser.getRole().equals("ASSISTANT")) {
            buttonAddDoctor.setVisible(false);
            buttonAppointment.setVisible(false);
            assistantButton.setVisible(false);
            approveAssistantButton.setVisible(false);
            buttonDashboard.setVisible(false);
            buttonDoctorInfo.setVisible(false);
            createButton.setVisible(false);
            updateButton.setVisible(false);
            deleteButton.setVisible(false);
            selectedDoctorsAppointmentButton.setVisible(false);

            userAdminIdLabel.setText("Assistant Id: " + authenticatedUser.getId());
            userAdminNameLabel.setText("Assistant Name: " + authenticatedUser.getName());

        }
            DoctorService doctorService = new DoctorService();
        List<Doctor> doctorList = doctorService.findALLDoctors();

        doctorInfoObservableList.setAll(doctorList);


        doctorNameColumn.setCellValueFactory(cell-> new SimpleStringProperty(cell.getValue().getDoctorName()));
        mobileNumberColumn.setCellValueFactory(cell->new SimpleStringProperty(cell.getValue().getMobileNumber()));
        genderColumn.setCellValueFactory(cell->new SimpleStringProperty(cell.getValue().getGender()));
        doctorDepartmentColumn.setCellValueFactory(cell->new SimpleStringProperty(cell.getValue().getDepartment()));

        doctorListTableView.setItems(doctorInfoObservableList);
        if(!doctorInfoObservableList.isEmpty()){
            showSelectedDoctorsInfo(doctorInfoObservableList.getLast());
        }

        createButton.setVisible(false);
        updateButton.setVisible(false);
        deleteButton.setVisible(false);
        selectedDoctorsAppointmentButton.setVisible(false);
        seVisibleInfo(false);
        ObservableList<String> showDoctorsObservableList = FXCollections.observableArrayList();
        showDoctorsObservableList.add("Assign Doctor");
        showDoctorsObservableList.add("All Doctor");
        showDoctorComboBox.setItems(showDoctorsObservableList);
        showDoctorComboBox.setOnAction(this::showDoctors);
    }

}
