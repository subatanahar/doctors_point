package bd.edu.seu.doctors_point.Controller;

import bd.edu.seu.doctors_point.HelloApplication;
import bd.edu.seu.doctors_point.model.User;
import bd.edu.seu.doctors_point.service.UserService;
import bd.edu.seu.doctors_point.utility.SingletonAuthenticatedUser;
import javafx.application.HostServices;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import java.io.IOException;
import java.util.List;


public class LoginController {
    private boolean validUserForLogin;
    @FXML
    public TextField mobileNumberField;
    @FXML
    public PasswordField passwordField;
    @FXML
    public Label loginErrorLabel;
    public Hyperlink hyperLink;
    @FXML
    public void login(){
        resetAllErrorLabel();
        checkValidationForLogin();
        if (validUserForLogin){
            String userName = mobileNumberField.getText();
            String password = passwordField.getText();
        }

    }
    public void resetAllErrorLabel(){
        loginErrorLabel.setVisible(false);
    }

    public void checkValidationForLogin() {
        UserService userService = new UserService();
        validUserForLogin = true;
        List<User> userList = userService.findAllUsers();

        for(int i = 0; i<userList.size();i++){
            User user = userList.get(i);
           if((user.getMobileNumber().equals(mobileNumberField.getText())&&(user.getPassword().equals(passwordField.getText())))){
               SingletonAuthenticatedUser.getInstance().setAuthenticatedUser(user);
              if (user.getRole().equals("ADMIN")){
                  HelloApplication.changeApplicationScene("dashboard");
              }
              if(user.getRole().equals("ASSISTANT")&&user.isVerified()){
                  HelloApplication.changeApplicationScene("appointmentView");
              }
              if (user.getRole().equals("USER")){
                  HelloApplication.changeApplicationScene("viewDoctorsInfo");
              }
              if(user.getRole().equals("ASSISTANT")&&!user.isVerified()){
                  loginErrorLabel.setText("You Are Not Verified As a Assistant");
                  loginErrorLabel.setVisible(true);
                  validUserForLogin = false;
              }
             } else{
               loginErrorLabel.setText("Number  / password doesn't match");
               loginErrorLabel.setVisible(true);
               validUserForLogin = false;
           }
        }

    }
    @FXML
    public void changeSceneToRegister(){
        HelloApplication.changeLoginRegisterScene("registration");
    }

    @FXML
    private void openLink(ActionEvent event) throws IOException{
       String uri = "https://www.facebook.com/najmunnahar.subata.1?mibextid=ZbWKwL";
        java.lang.Runtime.getRuntime().exec("cmd /c start "+uri);;
    }

}


