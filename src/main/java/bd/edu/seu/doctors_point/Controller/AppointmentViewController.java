package bd.edu.seu.doctors_point.Controller;

import bd.edu.seu.doctors_point.HelloApplication;
import bd.edu.seu.doctors_point.model.*;
import bd.edu.seu.doctors_point.service.*;
import bd.edu.seu.doctors_point.utility.SingletonAuthenticatedUser;
import de.jensd.fx.glyphs.fontawesome.FontAwesomeIcon;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.CheckBoxTableCell;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;

import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

public class AppointmentViewController implements Initializable {
    @FXML
    public Button buttonDashboard;
    @FXML
    public Button buttonLogout;
    @FXML
    public Button buttonDoctorInfo;
    @FXML
    public Button buttonAppointment;
    @FXML
    public Button assistantButton;
    @FXML
    public Button buttonAddDoctor;
    @FXML
    public Button approveAssistantButton;
    @FXML
    public Button paymentButton;
    @FXML
    public Button assignDoctorButton;
    @FXML
    public TableView<Appointment> appointmentTableView;
    @FXML
    public TableColumn<Appointment,Number> serialNoTableColumn;
    @FXML
    public TableColumn<Appointment,String>  patientNameTableColumn;
    @FXML
    public TableColumn<Appointment,String>  mobileNumberTableColumn;
    @FXML
    public TableColumn<Appointment,String>  appointmentDateTableColumn;
    @FXML
    public TableColumn<Appointment,String>  doctorNameTableColumn;
    @FXML
    public TableColumn<Appointment,String>  typeColumn;
    @FXML
    public TableColumn<Appointment,Boolean> actionTableColumn;
    @FXML
    public Label userAdminIdLabel;
    @FXML
    public Label userAdminNameLabel;
    @FXML
    public Label pendingApprovelLabel;
    @FXML
    public TextField searchField;
    @FXML
    public DatePicker searchDatePicker;
    public ComboBox<String> searchByDoctorComboBox;
    private User authenticatedUser;
    ObservableList<Appointment> appointmentInfoObservableList = FXCollections.observableArrayList();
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
    public void searchingByMobile(KeyEvent event){
        String searchValue = searchField.getText();
        AppointmentService appointmentService = new AppointmentService();
        List<Appointment> appointmentList = appointmentService.findAllAppointment();
        List<Appointment> filterList= appointmentList.stream()
                .filter(cell ->(cell.getPatientName().toLowerCase().contains(searchValue.toLowerCase())
                        ||(cell.getType().toLowerCase().contains(searchValue.toLowerCase())
                        ||(cell.getMobileNumber().startsWith(searchValue)))))
                .collect(Collectors.toList());

        appointmentInfoObservableList.clear();
        appointmentInfoObservableList.addAll(filterList);
    }
    public void searchingByDate(){
        LocalDate searchList = searchDatePicker.getValue();
        AppointmentService appointmentService = new AppointmentService();
        List<Appointment> appointmentList = appointmentService.findAllAppointment();
        List<Appointment> filterList= appointmentList.stream()
                .filter(cell ->(cell.getAppointmentDate().toLocalDate().isEqual(searchList))).collect(Collectors.toList());

        appointmentInfoObservableList.clear();
        appointmentInfoObservableList.addAll(filterList);
    }
    public void searchingByDoctor(ActionEvent event){
        String searchValue = searchByDoctorComboBox.getValue();
        AppointmentService appointmentService = new AppointmentService();
        List<Appointment>  appointmentList = appointmentService.findAllAppointment();
        if (!searchValue.equals("All")) {

            List<Appointment> filterList = appointmentList.stream().filter(cell -> (cell.getSelectDoctor().contains(searchValue))).collect(Collectors.toList());

            appointmentInfoObservableList.clear();
            appointmentInfoObservableList.addAll(filterList);
        }
        if (searchValue.equals("All")){
            appointmentInfoObservableList.clear();
            appointmentInfoObservableList.addAll(appointmentList);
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
    public void initialize(URL location, ResourceBundle resources)  {
        authenticatedUser = SingletonAuthenticatedUser.getInstance().getAuthenticatedUser();

        AppointmentService appointmentService = new AppointmentService();
        List<Appointment>  appointmentList = appointmentService.findAllAppointment();

        AssistantService assistantService = new AssistantService();
        List<Assistant> assistantList = assistantService.findAssistant();


        searchDatePicker.valueProperty().addListener((observable, oldValue, newDate) -> {
            if (newDate != null) {
                searchingByDate();
            } if(newDate==null){
                appointmentInfoObservableList.clear();
                appointmentInfoObservableList.setAll(appointmentList);
            }
        });

        if(authenticatedUser.getRole().equals("USER")){
            buttonAddDoctor.setVisible(false);
            assistantButton.setVisible(false);
            approveAssistantButton.setVisible(false);
            buttonDashboard.setVisible(false);
            paymentButton.setVisible(false);
            searchByDoctorComboBox.setVisible(false);
            searchDatePicker.setVisible(false);
            searchField.setVisible(false);
            actionTableColumn.setVisible(false);
            assignDoctorButton.setVisible(false);

            userAdminIdLabel.setText("User Id: "+authenticatedUser.getId());
            userAdminNameLabel.setText("User Name: "+authenticatedUser.getName());

            List<Appointment> authenticatedUsersAppointmentList = appointmentList
                    .stream()
                    .filter(appointment -> appointment.getMobileNumber().equals(authenticatedUser.getMobileNumber()))
                    .collect(Collectors.toList());
            appointmentInfoObservableList.setAll(authenticatedUsersAppointmentList);

        }
        if (authenticatedUser.getRole().equals("ADMIN")){
            pendingApprove();
            userAdminIdLabel.setText("Admin Id: "+authenticatedUser.getId());
            userAdminNameLabel.setText("Admin Name: "+authenticatedUser.getName());
            appointmentInfoObservableList.setAll(appointmentList);
            assignDoctorButton.setVisible(false);

        }
        if (authenticatedUser.getRole().equals("ASSISTANT")){
            buttonAppointment.setVisible(false);
            buttonAddDoctor.setVisible(false);
            assistantButton.setVisible(false);
            approveAssistantButton.setVisible(false);
            buttonDashboard.setVisible(false);
            buttonDoctorInfo.setVisible(false);
            searchByDoctorComboBox.setVisible(false);
            searchDatePicker.setVisible(false);
            searchField.setVisible(false);

            userAdminIdLabel.setText("Assistant Id: "+authenticatedUser.getId());
            userAdminNameLabel.setText("Assistant Name: "+authenticatedUser.getName());
            for (Assistant assistant : assistantList){
                List<Appointment> collected = appointmentList.stream().filter(appointment ->
                        assistant.getDoctors().contains(appointment.getSelectDoctor())
                                && assistant.getMobile().equals(authenticatedUser.getMobileNumber())).collect(Collectors.toList());
                actionTableColumn.setVisible(true);
                appointmentInfoObservableList.addAll(collected);
            }
        }

          serialNoTableColumn.setCellValueFactory(cell->new SimpleIntegerProperty(cell.getValue().getSerialNumber()));
          patientNameTableColumn.setCellValueFactory(cell-> new SimpleStringProperty(cell.getValue().getPatientName()));
          mobileNumberTableColumn.setCellValueFactory(cell->new SimpleStringProperty(cell.getValue().getMobileNumber()));
          appointmentDateTableColumn.setCellValueFactory(cell->new SimpleStringProperty(cell.getValue().getAppointmentDate().toString()));
          doctorNameTableColumn.setCellValueFactory(cell->new SimpleStringProperty(cell.getValue().getSelectDoctor()));
          typeColumn.setCellValueFactory(cell-> new SimpleStringProperty(cell.getValue().getType()));


          actionTableColumn.setCellFactory(column -> {
            CheckBoxTableCell<Appointment, Boolean> cell = new CheckBoxTableCell<>();

            cell.addEventFilter(MouseEvent.MOUSE_PRESSED,event -> {
                event.consume();
                int index = cell.getIndex();
               Appointment appointment = appointmentTableView.getItems().get(index);
               boolean currentValue = appointment.getVisited()!=null && appointment.getVisited();
                if (appointment.getAppointmentDate().isAfter(LocalDateTime.now())) {
                    Alert alert1 = new Alert(Alert.AlertType.WARNING);
                    alert1.setContentText("Did Not Visit Yet!");
                    alert1.showAndWait();

                } else if (appointment.getAppointmentDate().isBefore(LocalDateTime.now().minusDays(1))&& !currentValue) {
                    Alert alert1 = new Alert(Alert.AlertType.INFORMATION);
                    alert1.setContentText("Appointment Time is Over");
                    alert1.showAndWait();
                }else{
                    if (currentValue) {
                        cell.setDisable(true);
                    } else {
                        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
                        alert.setTitle("Are you sure");
                        alert.setContentText("You Can't Edit Later");
                        Optional<ButtonType> option = alert.showAndWait();

                        if (option.get() == ButtonType.OK) {
                            appointment.setVisited(!currentValue);
                            appointmentInfoObservableList.set(index, appointment);

                            if (appointment.getVisited()) {

                                appointmentService.update(appointment);

                                Payment payment = new Payment();
                                payment.setDoctorName(appointment.getSelectDoctor());
                                payment.setAssistantName(authenticatedUser.getName());
                                payment.setPatientName(appointment.getPatientName());
                                String[] type = appointment.getType().split(": ");
                                payment.setAppointmentType(type[0]);
                                payment.setDate(LocalDateTime.now());
                                double fee = Double.parseDouble(type[1]);
                                payment.setAppointmentFee(fee);

                                PaymentService paymentService = new PaymentService();
                                paymentService.addPayment(payment);
                            }
                        }
                        appointmentInfoObservableList.set(index, appointment);
                    }
                }
            });
            return cell;
        });
          actionTableColumn.setCellValueFactory(cell -> new SimpleBooleanProperty(cell.getValue().getVisited() != null && cell.getValue().getVisited()));

          appointmentTableView.setItems(appointmentInfoObservableList);


          DoctorService doctorService = new DoctorService();
        List<Doctor> doctorList = doctorService.findALLDoctors();
        ObservableList<String> observableList = FXCollections.observableArrayList();
        List<String> doctors = doctorList.stream().map(Doctor::getDoctorName).collect(Collectors.toList());
          observableList.setAll(doctors);
          observableList.add("All");

          searchByDoctorComboBox.setItems(observableList);

        searchByDoctorComboBox.setOnAction(this::searchingByDoctor);
    }

}
