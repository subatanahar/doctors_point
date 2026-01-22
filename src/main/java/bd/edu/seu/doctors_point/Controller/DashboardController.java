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
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Text;

import java.net.URL;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

public class DashboardController implements Initializable {
    @FXML
    public Button buttonLogout;
    @FXML
    public Button buttonDoctorInfo;
    @FXML
    public Button buttonAppointment;
    @FXML
    public Button buttonAppointmentList;
    @FXML
    public Button buttonAddDoctor;
    @FXML
    public Button paymentButton;
    @FXML
    public Button assistantButton;
    @FXML
    public Button approveAssistantButton;
    @FXML
    public ComboBox<String> doctorComboBox;
    @FXML
    public Label adminIdLabel;
    @FXML
    public Label totalDoctorLabelCart;
    @FXML
    public Label pendingApprovelLabel;
    @FXML
    public Label numberOfAppointmentsLabel;
    @FXML
    public Label todaysTotalIncomeLabel;
    @FXML
    public Label adminNameLabel;
    @FXML
    public BarChart<String,LocalDate> weeklyRevenueBarChart;
    private User authenticatedUser;
    PaymentService paymentService;

    public void changeSceneToAnotherMenu(Event event){
        Button clickedButton = (Button) event.getSource();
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
    public void searchingByDoctor(ActionEvent event){
        String searchValue = doctorComboBox.getValue();
        paymentService = new PaymentService();
        List<Payment>  paymentList = paymentService.findAllPayment();
        // filter doctor
        if (!searchValue.equals("All")) {
            List<Payment> filterList = paymentList.stream().filter(cell -> (cell.getDoctorName().contains(searchValue))).collect(Collectors.toList());

            Map<LocalDateTime, Double> localDateTimeDoubleMap = lastSevenDaysTotalAmount(filterList);
            //Sort the map by date
            SortedSet<LocalDateTime> keys = new TreeSet<>(localDateTimeDoubleMap.keySet());

            XYChart.Series series = new XYChart.Series();
            for (LocalDateTime key : keys) {
                String date = key.toLocalDate().toString();
                double fee = localDateTimeDoubleMap.get(key);
                XYChart.Data<String, Double> oneDaysFee = new XYChart.Data<>(date, fee);
                series.getData().add(oneDaysFee);
            }
            weeklyRevenueBarChart.getData().clear();
            weeklyRevenueBarChart.getData().addAll(series);
            series.setName("Weekly Revenue: " + searchValue);
        }
        if (searchValue.equals("All")){
            weeklyRevenueBarChart.getData().clear();
            barChartInfo();
        }

    }
    public void doctorsPointInformation(){
        DoctorService doctorService =new DoctorService();
        AppointmentService appointmentService = new AppointmentService();
        paymentService = new PaymentService();
        List<Doctor> doctorList = doctorService.findALLDoctors();
        int totalDoctor=0;
        for (Doctor allDoctor : doctorList) {
            allDoctor.getDoctorName();
            totalDoctor++;
        }

        int totalTodayAppointment=0;
        LocalDate currentTime= LocalDate.now();
        List<Appointment> appointmentList = appointmentService.findAllAppointment();
        for (Appointment allAppointment:appointmentList) {
            LocalDate appointmentDate = allAppointment.getAppointmentDate().toLocalDate();
            if (appointmentDate.equals(currentTime)){
                totalTodayAppointment++;
            }
        }
        numberOfAppointmentsLabel.setText(Integer.toString(totalTodayAppointment));
        totalDoctorLabelCart.setText(Integer.toString(totalDoctor));

        List<Payment> paymentList = paymentService.findAllPayment();
        double totalAmount=0;
        for (Payment payment :paymentList){
            if(payment.getDate().toLocalDate().isEqual(currentTime)){
                totalAmount =totalAmount+ payment.getReceivedFee();
            }
        }
        todaysTotalIncomeLabel.setText(totalAmount+"");

    }
    public void barChartInfo(){
        paymentService = new PaymentService();
        List<Payment> paymentList = paymentService.findAllPayment();
        //Income chart
        Map<LocalDateTime, Double> localDateTimeDoubleMap = lastSevenDaysTotalAmount(paymentList);
        //Sort the map by date
        SortedSet<LocalDateTime> keys = new TreeSet<>(localDateTimeDoubleMap.keySet());

        XYChart.Series series = new XYChart.Series();
        for (LocalDateTime key : keys) {
            String date = key.toLocalDate().toString();
            double fee = localDateTimeDoubleMap.get(key);
            XYChart.Data<String, Double> oneDaysFee = new XYChart.Data<>(date, fee);
            series.getData().add(oneDaysFee);
        }

        weeklyRevenueBarChart.getData().addAll(series);
        series.setName("Weekly Revenue");
    }
    private Map<LocalDateTime,Double> lastSevenDaysTotalAmount (List<Payment> paymentList){
        LocalDateTime today = LocalDateTime.now();

        Map<LocalDateTime,Double> timeFeeMap = new HashMap<>();


        for(int i =0 ;i<7;i++){
            LocalDateTime localDateTime = today.minusDays(i);
            double dayWiseFee = paymentList
                    .stream()
                    .filter(payment -> payment.getDate().toLocalDate().isEqual(localDateTime.toLocalDate()))
                    .mapToDouble(payment -> payment.getReceivedFee())
                    .sum();

            timeFeeMap.put(localDateTime,dayWiseFee);
        }

        return timeFeeMap;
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
        if (authenticatedUser.getRole().equals("ADMIN")){
            adminIdLabel.setText("Admin Id: "+authenticatedUser.getId());
            adminNameLabel.setText("Admin Name: "+authenticatedUser.getName());
        }

        DoctorService doctorService = new DoctorService();
        List<Doctor> doctorList = doctorService.findALLDoctors();

        ObservableList<String> observableList = FXCollections.observableArrayList();
        List<String> doctors= doctorList.stream().map(Doctor::getDoctorName).collect(Collectors.toList());
        observableList.setAll(doctors);
        observableList.add("All");
        doctorComboBox.setItems(observableList);
        doctorComboBox.setOnAction(this::searchingByDoctor);

        //Add BarChart
          barChartInfo();
          doctorsPointInformation();
          pendingApprove();
    }
}