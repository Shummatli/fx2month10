package com.example.fx2month2;

import com.sun.glass.ui.Accessible;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.stream.Collectors;

public class HelloController {

    private CRMCustomerActivitySystem crmSystem;

    @FXML
    private StackPane contentPane;
    @FXML
    private VBox addCustomerView;
    @FXML
    private VBox displayCustomersView;
    @FXML
    private VBox addActivityView;
    @FXML
    private VBox displayActivitiesView;
    @FXML
    private VBox statisticsView;

    // Add Customer fields
    @FXML
    private TextField customerIdField;
    @FXML
    private TextField customerNameField;
    @FXML
    private TextField customerEmailField;
    @FXML
    private TextField customerPhoneField;
    @FXML
    private Label addCustomerStatusLabel;

    // Display Customers fields
    @FXML
    private TableView<Customer> customerTable;
    @FXML
    private TableColumn<Customer, String> colCustomerId;
    @FXML
    private TableColumn<Customer, String> colCustomerName;
    @FXML
    private TableColumn<Customer, String> colCustomerEmail;
    @FXML
    private TableColumn<Customer, String> colCustomerPhone;

    // Add Activity fields
    @FXML
    private TextField activityCustomerIdField;
    @FXML
    private ComboBox<ActivityType> activityTypeComboBox;
    @FXML
    private TextField activityDescriptionField;
    @FXML
    private VBox callDetailsBox;
    @FXML
    private TextField callDurationField;
    @FXML
    private TextField callOutcomeField;
    @FXML
    private VBox emailDetailsBox;
    @FXML
    private TextField emailSubjectField;
    @FXML
    private ComboBox<Boolean> emailSentComboBox;
    @FXML
    private VBox meetingDetailsBox;
    @FXML
    private TextField meetingLocationField;
    @FXML
    private TextField meetingAttendeesField;
    @FXML
    private Label addActivityStatusLabel;

    // Display Activities fields
    @FXML
    private TextField displayActivityCustomerIdField;
    @FXML
    private TextArea activityDisplayArea;

    // Statistics fields
    @FXML
    private TextArea statisticsDisplayArea;

    @FXML
    public void initialize() {
        crmSystem = new CRMCustomerActivitySystem();

        // Initialize ActivityType ComboBox
        activityTypeComboBox.setItems(FXCollections.observableArrayList(ActivityType.values()));
        activityTypeComboBox.valueProperty().addListener((obs, oldVal, newVal) -> handleActivityTypeChange(newVal));

        // Initialize Email Sent ComboBox
        emailSentComboBox.setItems(FXCollections.observableArrayList(true, false));

        // Initialize Customer TableView
        colCustomerId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colCustomerName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colCustomerEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        colCustomerPhone.setCellValueFactory(new PropertyValueFactory<>("phone"));

        // Set initial view
        showView(addCustomerView);

        // Pre-populate some data for testing
        try {
            crmSystem.addCustomer(new Customer("C001", "Əli Məmmədov", "ali@example.com", "+994501234567"));
            crmSystem.addCustomer(new Customer("C002", "Leyla Əliyeva", "leyla@example.com", "+994551234567"));
            crmSystem.addCustomer(new Customer("C003", "Rəşad Həsənov", "reshad@example.com", "+994701234567"));

            crmSystem.addActivity("C001", ActivityType.CALL, "Məhsul haqqında məlumat verildi", new CallDetails(15, "Müvəffəqiyyətli danışıq"));
            crmSystem.addActivity("C001", ActivityType.EMAIL, "Xoş gəlmisiniz mesajı göndərildi", new EmailDetails("Xoş gəlmisiniz!", true));
            crmSystem.addActivity("C002", ActivityType.MEETING, "Məhsul təqdimatı", new MeetingDetails("Baş ofis", new ArrayList<>(Arrays.asList("Sales Manager", "Technical Lead"))));
        } catch (Exception e) {
            System.err.println("Error pre-populating data: " + e.getMessage());
        }
    }

    private void showView(VBox viewToShow) {
        addCustomerView.setVisible(false);
        displayCustomersView.setVisible(false);
        addActivityView.setVisible(false);
        displayActivitiesView.setVisible(false);
        statisticsView.setVisible(false);

        viewToShow.setVisible(true);
    }

    @FXML
    private void showAddCustomerView() {
        showView(addCustomerView);
        addCustomerStatusLabel.setText("");
        customerIdField.clear();
        customerNameField.clear();
        customerEmailField.clear();
        customerPhoneField.clear();
    }

    @FXML
    private void showDisplayCustomersView() {
        showView(displayCustomersView);
        updateCustomerTable();
    }

    @FXML
    private void showAddActivityView() {
        showView(addActivityView);
        addActivityStatusLabel.setText("");
        activityCustomerIdField.clear();
        activityDescriptionField.clear();
        activityTypeComboBox.getSelectionModel().clearSelection();
        callDurationField.clear();
        callOutcomeField.clear();
        emailSubjectField.clear();
        emailSentComboBox.getSelectionModel().clearSelection();
        meetingLocationField.clear();
        meetingAttendeesField.clear();
        callDetailsBox.setVisible(false);
        emailDetailsBox.setVisible(false);
        meetingDetailsBox.setVisible(false);
    }

    @FXML
    private void showDisplayActivitiesView() {
        showView(displayActivitiesView);
        activityDisplayArea.clear();
        displayActivityCustomerIdField.clear();
    }

    @FXML
    private void showStatisticsView() {
        showView(statisticsView);
        handleRefreshStatistics();
    }

    @FXML
    private void handleAddCustomer() {
        String id = customerIdField.getText();
        String name = customerNameField.getText();
        String email = customerEmailField.getText();
        String phone = customerPhoneField.getText();

        if (id.isEmpty() || name.isEmpty() || email.isEmpty() || phone.isEmpty()) {
            addCustomerStatusLabel.setText("Error: All fields must be filled!");
            addCustomerStatusLabel.setStyle("-fx-text-fill: red;");
            return;
        }

        try {
            Customer newCustomer = new Customer(id, name, email, phone);
            crmSystem.addCustomer(newCustomer);
            addCustomerStatusLabel.setText("Customer added successfully!");
            addCustomerStatusLabel.setStyle("-fx-text-fill: green;");
            customerIdField.clear();
            customerNameField.clear();
            customerEmailField.clear();
            customerPhoneField.clear();
        } catch (Exception e) {
            addCustomerStatusLabel.setText("Error adding customer: " + e.getMessage());
            addCustomerStatusLabel.setStyle("-fx-text-fill: red;");
        }
    }

    private void updateCustomerTable() {
        ObservableList<Customer> customerList = FXCollections.observableArrayList(crmSystem.getAllCustomers());
        customerTable.setItems(customerList);
    }

    private void handleActivityTypeChange(ActivityType type) {
        callDetailsBox.setVisible(false);
        emailDetailsBox.setVisible(false);
        meetingDetailsBox.setVisible(false);

        if (type == null) return;

        switch (type) {
            case CALL:
                callDetailsBox.setVisible(true);
                break;
            case EMAIL:
                emailDetailsBox.setVisible(true);
                break;
            case MEETING:
                meetingDetailsBox.setVisible(true);
                break;
        }
    }

    @FXML
    private void handleAddActivity() {
        String customerId = activityCustomerIdField.getText();
        ActivityType type = activityTypeComboBox.getSelectionModel().getSelectedItem();
        String description = activityDescriptionField.getText();
        ActivityDetails details = null;

        if (customerId.isEmpty() || type == null || description.isEmpty()) {
            addActivityStatusLabel.setText("Error: Customer ID, Type, and Description are required!");
            addActivityStatusLabel.setStyle("-fx-text-fill: red;");
            return;
        }

        try {
            switch (type) {
                case CALL:
                    int duration = Integer.parseInt(callDurationField.getText());
                    String outcome = callOutcomeField.getText();
                    details = new ActivityDetails(duration, outcome);
                    break;
                case EMAIL:
                    String subject = emailSubjectField.getText();
                    boolean sent = emailSentComboBox.getSelectionModel().getSelectedItem();
                    details = new ActivityDetails(subject, sent);
                    break;
                case MEETING:
                    String location = meetingLocationField.getText();
                    List<String> attendees = Arrays.asList(meetingAttendeesField.getText().split(",")).stream().map(String::trim).collect(Collectors.toList());
                    details = new ActivityDetails(location, attendees);
                    break;
            }
            crmSystem.addActivity(customerId, type, description, details);
            addActivityStatusLabel.setText("Activity added successfully!");
            addActivityStatusLabel.setStyle("-fx-text-fill: green;");
            // Clear fields
            activityCustomerIdField.clear();
            activityDescriptionField.clear();
            activityTypeComboBox.getSelectionModel().clearSelection();
            callDurationField.clear();
            callOutcomeField.clear();
            emailSubjectField.clear();
            emailSentComboBox.getSelectionModel().clearSelection();
            meetingLocationField.clear();
            meetingAttendeesField.clear();
            callDetailsBox.setVisible(false);
            emailDetailsBox.setVisible(false);
            meetingDetailsBox.setVisible(false);

        } catch (NumberFormatException e) {
            addActivityStatusLabel.setText("Error: Invalid number format for duration!");
            addActivityStatusLabel.setStyle("-fx-text-fill: red;");
        } catch (CustomerNotFoundException | InvalidActivityException e) {
            addActivityStatusLabel.setText("Error: " + e.getMessage());
            addActivityStatusLabel.setStyle("-fx-text-fill: red;");
        } catch (Exception e) {
            addActivityStatusLabel.setText("Unexpected error: " + e.getMessage());
            addActivityStatusLabel.setStyle("-fx-text-fill: red;");
        }
    }

    @FXML
    private void handleDisplayActivities() {
        String customerId = displayActivityCustomerIdField.getText();
        if (customerId.isEmpty()) {
            activityDisplayArea.setText("Error: Please enter a Customer ID.");
            return;
        }
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("Activities for Customer ID: ").append(customerId).append("\n");
            crmSystem.getCustomerActivities(customerId).forEach(new BiConsumer<Object, Object>() {
                @Override
                public void accept(Object o, Object o2) {
                    Accessible activity = null;
                    sb.append(activity.toString()).append("\n");
                }
            });
            activityDisplayArea.setText(sb.toString());
        } catch (CustomerNotFoundException e) {
            activityDisplayArea.setText("Error: " + e.getMessage());
        } catch (Exception e) {
            activityDisplayArea.setText("Unexpected error: " + e.getMessage());
        }
    }

    @FXML
    private void handleRefreshStatistics() {
        statisticsDisplayArea.setText(crmSystem.getStatistics());
    }

    @FXML
    private void exitApplication() {
        Platform.exit();
    }
}
