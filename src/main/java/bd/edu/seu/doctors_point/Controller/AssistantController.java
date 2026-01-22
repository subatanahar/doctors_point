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

import java.net.URL;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class AssistantController implements Initializable {
    @FXML
    public Button buttonDoctorInfo;
    @FXML
    public Button buttonAppointment;
    @FXML
    public Button buttonAppointmentList;
    @FXML
    public Button buttonLogout;
    @FXML
    public Button buttonAddDoctor;
    @FXML
    public Button buttonDashboard;
    @FXML
    public Button paymentButton;
    @FXML
    public Button approveAssistantButton;
    @FXML
    public  Label adminIdLabel;
    @FXML
    public  Label adminNameLabel;
    @FXML
    public Label pendingApprovelLabel;
    @FXML
    public TableView<Assistant> assistantTableView;
    @FXML
     public TableColumn<Assistant,String> nameColumn;
     public TableColumn<Assistant,String> mobileColumn;

     @FXML
     private ListView<CheckBox> selectedDoctorsListView;
    private Assistant selectedItems;

    ObservableList<Assistant> assistantObservableList = FXCollections.observableArrayList();

    private User authenticatedUser;

    public void changeSceneToAnotherMenu(Event event){
        Button clickedButton = (Button) event.getSource();
            if (clickedButton.equals(buttonDashboard)) {
            HelloApplication.changeApplicationScene("dashboard");
            }
            if(clickedButton.equals(buttonDoctorInfo)){
                HelloApplication.changeApplicationScene("viewDoctorsInfo");
            }
            if(clickedButton.equals(buttonAppointment)){
                ViewDoctorsInfoController.selecteDoctor=null;
                if( ViewDoctorsInfoController.selecteDoctor==null){
                    HelloApplication.changeApplicationScene("appointment");
                }
            }
            if(clickedButton.equals(buttonAppointmentList)){
                HelloApplication.changeApplicationScene("appointmentView");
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
    private void handleCheckboxAction(ActionEvent event) {
        AssistantService assistantService = new AssistantService();
        CheckBox selectedCheckbox = (CheckBox) event.getSource();
        if(selectedCheckbox.isSelected()){
            if(selectedItems.getDoctors() != null){
                selectedItems.setDoctors(selectedItems.getDoctors()+","+selectedCheckbox.getText());
            }else{
                selectedItems.setDoctors(selectedCheckbox.getText());

            }
            assistantService.updateAssistant(selectedItems);
        }
        if (!selectedCheckbox.isSelected()) {

            String[] split = selectedItems.getDoctors().split(",");
            List<String> list = new ArrayList<>(Arrays.asList(split));

            if (list.contains(selectedCheckbox.getText())) {
                list.remove(selectedCheckbox.getText());
                String join = String.join(",", list);
                selectedItems.setDoctors(join);
                assistantService.updateAssistant(selectedItems);
            }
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
    public void onSelectedTable(){
        selectedItems = assistantTableView.getSelectionModel().getSelectedItem();
        AssistantService assistantService = new AssistantService();
        List<Assistant> assistantList = assistantService.findAssistant();

        selectedDoctorsListView.setVisible(true);
        if(selectedItems!=null){
            DoctorService doctorService = new DoctorService();
            List<Doctor> doctorList = doctorService.findALLDoctors();

            List<CheckBox> doctorsCheckBoxList = doctorList.stream().map(doctor -> {
                CheckBox checkBox = new CheckBox();
                checkBox.setText(doctor.getDoctorName());
                checkBox.setId("doctor"+doctor.getDoctorName()+"CheckBox");
                checkBox.setOnAction(this::handleCheckboxAction);

                if (selectedItems.getDoctors() != null) {

                    String[] splitDoctors = selectedItems.getDoctors().split(",");
                    List<String> list = Arrays.asList(splitDoctors);
                    if (list.contains(doctor.getDoctorName())) {
                        checkBox.setSelected(true);
                    }
                }
                return checkBox;
            }).collect(Collectors.toList());

            ObservableList<CheckBox> checkBoxObservableList = FXCollections.observableArrayList();
            checkBoxObservableList.setAll(doctorsCheckBoxList);
            selectedDoctorsListView.setItems(checkBoxObservableList);

        }
    }
    public void delete() {
        UserService userService = new UserService();
        List<User> userList = userService.findAllUsers();
        List<User> collect = userList.stream().filter(user -> user.getMobileNumber().equals(selectedItems.getMobile())).collect(Collectors.toList());
        if (selectedItems != null) {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Are you sure want to delete");
            Optional<ButtonType> option = alert.showAndWait();
            if ((option.get() == ButtonType.OK)) {
                AssistantService assistantService = new AssistantService();
                assistantService.delete(selectedItems);

                assistantObservableList.clear();
                assistantObservableList.addAll(assistantService.findAssistant());
               for (User user :collect){
                   userService.delete(user);
               }
            }
        }
    }
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        authenticatedUser = SingletonAuthenticatedUser.getInstance().getAuthenticatedUser();
        if (authenticatedUser.getRole().equals("ADMIN")) {
            pendingApprove();
            adminIdLabel.setText("Admin Id: " + authenticatedUser.getId());
            adminNameLabel.setText("Admin Name: " + authenticatedUser.getName());
        }

        AssistantService assistantService =new AssistantService();
        List<Assistant> assistantList = assistantService.findAssistant();
        assistantObservableList.setAll(assistantList);

        nameColumn.setCellValueFactory(c->new SimpleStringProperty(c.getValue().getName()));
        mobileColumn.setCellValueFactory(c->new SimpleStringProperty(c.getValue().getMobile()));

        assistantTableView.setItems(assistantObservableList);

        selectedDoctorsListView.setVisible(false);
    }
}
