package bd.edu.seu.doctors_point.Controller;

import bd.edu.seu.doctors_point.HelloApplication;
import bd.edu.seu.doctors_point.model.Appointment;
import bd.edu.seu.doctors_point.model.Doctor;
import bd.edu.seu.doctors_point.model.Payment;
import bd.edu.seu.doctors_point.model.User;
import bd.edu.seu.doctors_point.service.AppointmentService;
import bd.edu.seu.doctors_point.service.DoctorService;
import bd.edu.seu.doctors_point.service.PaymentService;
import bd.edu.seu.doctors_point.service.UserService;
import bd.edu.seu.doctors_point.utility.SingletonAuthenticatedUser;
import javafx.beans.property.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.CheckBoxTableCell;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;
import javafx.util.StringConverter;

import java.net.URL;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class PaymentController implements Initializable {
        @FXML
        public Button buttonDoctorInfo;
        @FXML
        public Button buttonAppointment;
        @FXML
        public Button buttonAppointmentList;
        @FXML
        public Button buttonDashboard;
        @FXML
        public Button buttonAddDoctor;
        @FXML
        public Button buttonLogout;
        @FXML
        public Button assignDoctorButton;
        @FXML
        public Button assistantButton;
        @FXML
        public Button receivePaymentButton;
        @FXML
        public Button approveAssistantButton;
        @FXML
        public ComboBox<String> searchDoctorComboBox;
        @FXML
        public DatePicker searchDatePicker;
        @FXML
        public TableView<Payment> paymentTableView;
        @FXML
        public TableColumn<Payment, String> doctorNameColumn;
        @FXML
        public TableColumn<Payment, String>  assistantNameColumn;
        @FXML
        public TableColumn<Payment, String>  patientNameColumn;
        @FXML
        public TableColumn<Payment, String>  typeColumn;
        @FXML
        public TableColumn<Payment, String> paymentDateColumn;
        @FXML
        public TableColumn<Payment, Number>  paymentFeeColumn;
        @FXML
        public TableColumn<Payment, Number>  discountPaymentColumn;
        @FXML
        public TableColumn<Payment, Number>  paymentReceiveColumn;
        @FXML
        public TableColumn<Payment, String> paymentStatusColumn;
        @FXML
        public Label userAdminIdLabel;
        @FXML
        public Label totalAmountLabel;
        @FXML
        public Label userAdminNameLabel;
        public User authenticatedUser;
        @FXML
        public Label pendingApprovelLabel;
        ObservableList<Payment> paymentObservableList = FXCollections.observableArrayList();
        PaymentService paymentService;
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
                if (clickedButton.equals(assistantButton)) {
                        HelloApplication.changeApplicationScene("assistant");
                }
                if(clickedButton.equals(assignDoctorButton)){
                        HelloApplication.changeApplicationScene("viewDoctorsInfo");
                }
                if (clickedButton.equals(approveAssistantButton)) {
                        HelloApplication.changeApplicationScene("approveAssistant");
                }
                if(clickedButton.equals(buttonAddDoctor)){
                        HelloApplication.changeApplicationScene("addDoctor");
                }
                if(clickedButton.equals(buttonLogout)){
                        authenticatedUser=null;
                        HelloApplication.changeLoginRegisterScene("login");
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
        public void searchingByDate(){
                LocalDate searchList = searchDatePicker.getValue();
               paymentService = new PaymentService();
                List<Payment> paymentList = paymentService.findAllPayment();
                List<Payment> filterList= paymentList.stream()
                        .filter(cell ->(cell.getDate().toLocalDate().isEqual(searchList))
                                &&cell.getAssistantName().equals(authenticatedUser.getName())).collect(Collectors.toList());

                paymentObservableList.clear();
                paymentObservableList.addAll(filterList);
        }
        public void searchingByDoctor(ActionEvent event){
                String searchValue = searchDoctorComboBox.getValue();
                paymentService = new PaymentService();
                List<Payment>  appointmentList = paymentService.findAllPayment();
                if (!searchValue.equals("All")) {
                        List<Payment> filterList = appointmentList.stream().filter(cell -> (cell.getDoctorName().contains(searchValue))
                                && cell.getAssistantName().equals(authenticatedUser.getName())).collect(Collectors.toList());

                        paymentObservableList.clear();
                        paymentObservableList.addAll(filterList);
                }
                if (searchValue.equals("All")){
                        List<Payment> filterByAssistantList = appointmentList.stream().filter(cell ->
                                (cell.getAssistantName().equals(authenticatedUser.getName()))).collect(Collectors.toList());
                        paymentObservableList.clear();
                        paymentObservableList.addAll(filterByAssistantList);
                }
        }
        Payment selectedItem;
        @FXML
        public void onSelectTableRow() {
                selectedItem = paymentTableView.getSelectionModel().getSelectedItem();
                if(selectedItem!=null) {

                        if (selectedItem.getReceivedFee() == 0.0) {
                                receivePaymentButton.setDisable(false);
                        }
                        if (selectedItem.getReceivedFee() != 0.0) {
                                receivePaymentButton.setDisable(true);
                        }
                }

        }

        public void onClickReceivedPayment() {
               paymentService = new PaymentService();
               if (selectedItem != null) {
                       Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
                       alert.setTitle("RECEIVED PAYMENT");
                       alert.setContentText("Please Enter Discount Amount");
                       TextField discountAmountField = new TextField();
                       discountAmountField.setText("0.0");
                       alert.getDialogPane().setContent(discountAmountField);
                       Optional<ButtonType> option = alert.showAndWait();
                       if ((option.get() == ButtonType.OK)) {
                               double discountAmount = Double.parseDouble(discountAmountField.getText());
                               double receivedAmount = selectedItem.getAppointmentFee() - discountAmount;
                               selectedItem.setDiscountFee(discountAmount);
                               selectedItem.setReceivedFee(receivedAmount);
                               paymentService.update(selectedItem);
                               List<Payment> updatePaymentList = paymentService.findAllPayment();
                               List<Payment> payments = updatePaymentList.stream().filter(payment -> payment.getAssistantName()
                                       .contains(authenticatedUser.getName())).collect(Collectors.toList());
                               paymentObservableList.clear();
                               paymentObservableList.setAll(payments);
                               double totalAmount=0;
                               for (Payment payment :paymentObservableList){

                                       totalAmount =totalAmount+ payment.getReceivedFee();
                               }
                               totalAmountLabel.setText("Total Received Fee"+totalAmount);
                       }
               }
       }

        @Override
        public void initialize(URL location, ResourceBundle resources) {
                PaymentService paymentService = new PaymentService();
                List<Payment> paymentList = paymentService.findAllPayment();

                authenticatedUser = SingletonAuthenticatedUser.getInstance().getAuthenticatedUser();

                if (authenticatedUser.getRole().equals("ADMIN")){
                        pendingApprove();
                        assignDoctorButton.setVisible(false);
                        userAdminIdLabel.setText("Admin Id: "+authenticatedUser.getId());
                        userAdminNameLabel.setText("Admin Name: "+authenticatedUser.getName());

                        paymentObservableList.setAll(paymentList);


                }
                if (authenticatedUser.getRole().equals("ASSISTANT")){
                        buttonAddDoctor.setVisible(false);
                        buttonAppointment.setVisible(false);
                        assistantButton.setVisible(false);
                        approveAssistantButton.setVisible(false);
                        buttonDashboard.setVisible(false);
                        buttonDoctorInfo.setVisible(false);


                        userAdminIdLabel.setText("Assistant Id: "+authenticatedUser.getId());
                        userAdminNameLabel.setText("Assistant Name: "+authenticatedUser.getName());

                        List<Payment> paymentFilterList = paymentList.stream().filter(payment -> payment.getAssistantName()
                                .contains(authenticatedUser.getName())).collect(Collectors.toList());
                        paymentObservableList.clear();
                        paymentObservableList.addAll(paymentFilterList);

                }
                doctorNameColumn.setCellValueFactory(cell->new SimpleStringProperty(cell.getValue().getDoctorName()));
                assistantNameColumn.setCellValueFactory(cell->new SimpleStringProperty(cell.getValue().getAssistantName()));
                patientNameColumn.setCellValueFactory(cell->new SimpleStringProperty(cell.getValue().getPatientName()));
                typeColumn.setCellValueFactory(cell->new SimpleStringProperty(cell.getValue().getAppointmentType()));
                paymentDateColumn.setCellValueFactory(cell->new SimpleStringProperty(cell.getValue().getDate().toString()));
                paymentFeeColumn.setCellValueFactory(cell->new SimpleDoubleProperty(cell.getValue().getAppointmentFee()));
                discountPaymentColumn.setCellValueFactory(cell->new SimpleDoubleProperty(cell.getValue().getDiscountFee()));
                paymentReceiveColumn.setCellValueFactory(cell->new SimpleDoubleProperty(cell.getValue().getReceivedFee()));

                paymentTableView.setItems(paymentObservableList);

                receivePaymentButton.setDisable(true);

                searchDatePicker.valueProperty().addListener((observable, oldValue, newDate) -> {
                        if (newDate != null) {
                                searchingByDate();
                        } if(newDate==null){
                                paymentObservableList.clear();
                                paymentObservableList.setAll(paymentList);
                        }
                });

                 DoctorService doctorService = new DoctorService();
                List<Doctor> doctorList = doctorService.findALLDoctors();

                ObservableList<String> observableList = FXCollections.observableArrayList();
                List<String> doctors= doctorList.stream().map(Doctor::getDoctorName).collect(Collectors.toList());
                observableList.setAll(doctors);
                observableList.add("All");
                searchDoctorComboBox.setItems(observableList);
                searchDoctorComboBox.setOnAction(this::searchingByDoctor);


               paymentStatusColumn.setCellValueFactory(new PropertyValueFactory<>("status"));

                List<Payment> paymentList2 = paymentTableView.getItems();

                for (Payment payment : paymentList2) {

                        if (payment.getReceivedFee() > 0) {
                                payment.setStatus("Received");
                        } else {
                                payment.setStatus("Pending");
                        }
                        paymentStatusColumn.setCellValueFactory(cell-> new SimpleStringProperty(cell.getValue().getStatus()));
                }
                paymentTableView.refresh();

                double totalAmount=0;
               for (Payment payment :paymentObservableList){

                       totalAmount =totalAmount+ payment.getReceivedFee();
               }
                totalAmountLabel.setText("Total Received Fee:"+totalAmount);
        }
}