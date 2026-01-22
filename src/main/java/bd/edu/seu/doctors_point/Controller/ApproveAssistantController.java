package bd.edu.seu.doctors_point.Controller;

import bd.edu.seu.doctors_point.HelloApplication;
import bd.edu.seu.doctors_point.model.Appointment;
import bd.edu.seu.doctors_point.model.Assistant;
import bd.edu.seu.doctors_point.model.Payment;
import bd.edu.seu.doctors_point.model.User;
import bd.edu.seu.doctors_point.service.AssistantService;
import bd.edu.seu.doctors_point.service.PaymentService;
import bd.edu.seu.doctors_point.service.UserService;
import bd.edu.seu.doctors_point.utility.SingletonAuthenticatedUser;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.CheckBoxTableCell;
import javafx.scene.input.MouseEvent;

import java.net.URL;
import java.util.List;
import java.util.Optional;
import java.util.ResourceBundle;
import java.util.stream.Collectors;

public class ApproveAssistantController implements Initializable {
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
    public Button paymentButton;
    @FXML
    public Button buttonAppointment;
    @FXML
    public Button assistantButton;
    @FXML
    public Label userAdminNameLabel;
    @FXML
    public Label userAdminIdLabel;
    @FXML
    public TableView<User> approvalTableView;
    @FXML
    public TableColumn<User,String> nameColumn;
    @FXML
    public TableColumn<User,String> mobileColumn;
    @FXML
    public TableColumn<User,Boolean> actionColumn;
    public User authenticatedUser ;
    ObservableList<User> userObservableList = FXCollections.observableArrayList();
    public void changeSceneToAnotherMenu(Event event){
        Button clickedButton = (Button) event.getSource();

        if(clickedButton.equals(buttonDashboard)){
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
    User selectedRow;
    public void onSelectedRow(){
         selectedRow = approvalTableView.getSelectionModel().getSelectedItem();
    }
    @FXML
    public void delete(){
        if(selectedRow!=null) {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Are you sure want to delete");
            Optional<ButtonType> option = alert.showAndWait();
            if ((option.get() == ButtonType.OK)) {
                UserService userService = new UserService();
                userService.delete(selectedRow);

                userObservableList.clear();
                List<User> userList = userService.findAllUsers();
                List<User> filterList = userList.stream().filter(user -> user.getRole().equals("ASSISTANT")&&!user.isVerified()).collect(Collectors.toList());
                userObservableList.setAll(filterList);
            }
        }
    }
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        authenticatedUser = SingletonAuthenticatedUser.getInstance().getAuthenticatedUser();
        if (authenticatedUser.getRole().equals("ADMIN")){
            userAdminIdLabel.setText("Admin Id: "+authenticatedUser.getId());
            userAdminNameLabel.setText("Admin Name: "+authenticatedUser.getName());
        }

        UserService userService = new UserService();
        List<User> userList = userService.findAllUsers();
        List<User> filterList = userList.stream().filter(user -> user.getRole().equals("ASSISTANT")&&!user.isVerified()).collect(Collectors.toList());
        userObservableList.setAll(filterList);

        nameColumn.setCellValueFactory(cell-> new SimpleStringProperty(cell.getValue().getName()));
        mobileColumn.setCellValueFactory(cell-> new SimpleStringProperty(cell.getValue().getMobileNumber()));
        actionColumn.setCellFactory(column -> {
            CheckBoxTableCell<User, Boolean> cell = new CheckBoxTableCell<>();

            cell.addEventFilter(MouseEvent.MOUSE_PRESSED, event -> {
                event.consume();
                int index = cell.getIndex();
                User user = approvalTableView.getItems().get(index);
                boolean currentValue = user.isVerified();
                if(currentValue){
                    cell.setDisable(true);
                }else {
                    Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
                    alert.setTitle("Are you sure want to add as a Assistant");
                    alert.setContentText("You can't edit later");
                    Optional<ButtonType> option = alert.showAndWait();
                    if (option.get() == ButtonType.OK){
                        user.setVerified(!currentValue);
                        userObservableList.set(index,user);
                        if(user.isVerified()) {

                            userService.update(user);
                            Assistant assistant = new Assistant();
                            assistant.setName(user.getName());
                            assistant.setMobile(user.getMobileNumber());
                            AssistantService assistantService = new AssistantService();
                            assistantService.addAssistant(assistant);
                        }
                    }
                    userObservableList.set(index,user);
                }
            });
            return cell;
        });
        actionColumn.setCellValueFactory(cell -> new SimpleBooleanProperty(cell.getValue().isVerified()));
        approvalTableView.setItems(userObservableList);


    }
}