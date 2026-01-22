package bd.edu.seu.doctors_point.Controller;

import bd.edu.seu.doctors_point.HelloApplication;
import bd.edu.seu.doctors_point.model.User;
import bd.edu.seu.doctors_point.service.UserService;
import de.jensd.fx.glyphs.fontawesome.FontAwesomeIcon;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.util.List;

public class RegistrationController {
    private boolean validUser;
    @FXML
    public TextField usernameTextField;
    @FXML
    public TextField mobileNumberField;
    @FXML
    public PasswordField passwordField;
    @FXML
    public Label nameErrorLabel;
    @FXML
    public RadioButton  userRadioButton;
    @FXML
    public RadioButton  assistantRadioButton;
    @FXML
    public ToggleGroup roleToggleGroup;
    @FXML
    public Label mobileNumberErrorLabel;
    @FXML
    public Label passwordErrorLabel;
    @FXML
    public Label pendingApprovelLabel;
    @FXML
    public void register() {
        resetAllErrorLabel();
        checkUserValidation();
        if(validUser){
            String name = usernameTextField.getText();
            String mobileNumber = mobileNumberField.getText();
            String password = passwordField.getText();

           User user = new User(name, mobileNumber, password);
           user.setVerified(false);
           if(userRadioButton.isSelected()){
               user.setRole("USER");
           }
           if (assistantRadioButton.isSelected()){
               user.setRole("ASSISTANT");
           }
            UserService userService = new UserService();
            userService.insert(user);
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setContentText("Successfully registered");
            alert.showAndWait();
            HelloApplication.changeLoginRegisterScene("login");
        }
    }
    @FXML
    public void changeSceneToLoginScene() {
        HelloApplication.changeLoginRegisterScene("login");
    }

    public void resetAllErrorLabel(){
        nameErrorLabel.setVisible(false);
        mobileNumberErrorLabel.setVisible(false);
        passwordErrorLabel.setVisible(false);
    }

    public void checkUserValidation() {
        UserService userService = new UserService();
        validUser = true;
        if (mobileNumberField.getText().length()>14){
            mobileNumberErrorLabel.setText("Can't be more then 14 character.");
            mobileNumberErrorLabel.setVisible(true);
            validUser = false;
        }
        if(passwordField.getText().length()>10){
            passwordErrorLabel.setText("Can't be more then 10 character.");
            passwordErrorLabel.setVisible(true);
            validUser = false;
        }
        if (usernameTextField.getText().length()>25) {
            nameErrorLabel.setText("Can't be more then 25 character");
            nameErrorLabel.setVisible(true);
            validUser = false;
        }
        if (usernameTextField.getText().equals("")) {
            nameErrorLabel.setText("Username is required.");
            nameErrorLabel.setVisible(true);
            validUser = false;
        }
        if(mobileNumberField.getText().equals("")){
            mobileNumberErrorLabel.setText("Mobile number is required.");
            mobileNumberErrorLabel.setVisible(true);
            validUser = false;
        }
        if(passwordField.getText().equals("")){
            passwordErrorLabel.setText("Can not be empty.");
            passwordErrorLabel.setVisible(true);
            validUser = false;
        }

        List<User> userList = userService.findAllUsers();

        for(int i = 0; i<userList.size();i++){
            User user = userList.get(i);
            if(user.getMobileNumber().equals(mobileNumberField.getText())){
                mobileNumberErrorLabel.setText("Already registered ");
                mobileNumberErrorLabel.setVisible(true);
                validUser = false;
            }
        }

    }
}