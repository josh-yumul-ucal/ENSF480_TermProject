/**
 * ENSF480 Group 1
 * Final Project: Flight Management System
 * Due Date: November 30, 2026 at 2PM MT
 * Project Members:
 *      Tyler Birkbeck
 *      Josh Yumul
 *      Li Tan
 *      Mustafa Abeidi
 */

package view;

import controller.MainController;
import model.User;
import model.UserRoles;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

/**
 * View component for login interface.
 * Provides the authentication functionality for users to access the application.
 * Manages user credentials and redirects to the appropriate main views based on role.
 */
public class LoginPanel extends BasePanel {
    private final MainController controller;
    private final Stage primaryStage;
    private TextField usernameField;
    private PasswordField passwordField;
    private ComboBox<UserRoles> roleComboBox;
    private Button loginButton;
    private Button cancelButton;

    /**
     * Initializes the login panel with the controller and UI components.
     * Sets up layout, event handlers, and initial display state.
     * @param controller The main application controller
     * @param primaryStage The primary JavaFX stage
     */
    public LoginPanel(MainController controller, Stage primaryStage) {
        this.controller = controller;
        this.primaryStage = primaryStage;
        initializeComponents();
        setupLayout();
        setupEventHandlers();
    }

    /**
     * Initializes UI components for the login panel.
     * Sets up the text fields, password fields, combo box, and buttons for authentication.
     */
    private void initializeComponents() {
        usernameField = new TextField();
        usernameField.setPromptText("Username");

        passwordField = new PasswordField();
        passwordField.setPromptText("Password");

        // Create a Userroles dropdown
        ObservableList<UserRoles> userRole = FXCollections.observableArrayList(
                UserRoles.CUSTOMER,
                UserRoles.FLIGHT_AGENT,
                UserRoles.SYSTEM_ADMINISTRATOR
        );
        roleComboBox = new ComboBox<>(userRole);
        roleComboBox.setPromptText("User Role");
        roleComboBox.setValue(UserRoles.CUSTOMER);

        loginButton = new Button("Login");
        cancelButton = new Button("Cancel");
    }

    /**
     * Sets up layout structure for the login panel.
     * Configures the spacing, padding, and arrangement of UI components.
     */
    private void setupLayout() {
        setPadding(new Insets(20));
        setSpacing(15);
        setAlignment(javafx.geometry.Pos.CENTER);

        // Create grid pane for the form elements
        GridPane grid = new GridPane();
        grid.setPadding(new Insets(10));
        grid.setHgap(10);
        grid.setVgap(10);

        // Add the title
        Label titleLabel = new Label("ENSF480 Group 1 - Flight Reservation System Login");
        titleLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");
        GridPane.setColumnSpan(titleLabel, 4);
        grid.add(titleLabel, 0, 0);

        // Username row
        Label usernameLabel = new Label("Username:");
        grid.add(usernameLabel, 0, 1);
        grid.add(usernameField, 1, 1);
        GridPane.setColumnSpan(usernameField, 2);

        // Add the password row
        Label passwordLabel = new Label("Password:");
        grid.add(passwordLabel, 0, 2);
        grid.add(passwordField, 1, 2);
        GridPane.setColumnSpan(passwordField, 2);

        // Add the user roles row
        Label roleLabel = new Label("User Role:");
        grid.add(roleLabel, 0, 3);
        grid.add(roleComboBox, 1, 3);
        GridPane.setColumnSpan(roleComboBox, 2);

        // Add the button row
        grid.add(loginButton, 1, 4);
        grid.add(cancelButton, 3, 4);

        getChildren().add(grid);
    }

    /**
     * Sets up the event handlers for UI interactions.
     * Connects the button clicks to authentication and application exit methods.
     */
    private void setupEventHandlers() {
        loginButton.setOnAction(e -> performLogin());
        cancelButton.setOnAction(e -> System.exit(0));
    }

    /**
     * Processes the login attempt by validating the user credentials.
     * Authenticates against database and displays the appropriate feedback messages.
     */
    private void performLogin() {
        String userName = usernameField.getText().trim();
        String password = passwordField.getText();
        UserRoles userRole = roleComboBox.getValue();

        if (userName.isEmpty() || password.isEmpty() || userRole == null) {
            showAlert("Login Error", "Please enter user name, password, and select a user role");
            return;
        }

        // Authenticate user with role filtering
        User user = authenticateUserWithRole(userName, password, userRole);

        // Save the current user
        controller.setCurrentUser(user);

        if (user != null) {
            showAlert("Success", "Login successful! Welcome " + user.getFirstName());

            // Switch to main application view
            controller.showMainApplication(primaryStage);
        } else {
            showAlert("Login Error", "Invalid user name, password, or user role");
        }
    }

    /**
     * Authenticates a user with role filtering.
     * @param userName The user's user name
     * @param password The user's password
     * @param userRole The user's role
     * @return User If authentication succeeds and the user role matches, null otherwise
     */
    private User authenticateUserWithRole(String userName, String password, UserRoles userRole) {
        // Get users from database
        var allUsers = controller.getAllUsers();

        // Find the user with matching user name, password and user role
        for (User user : allUsers) {
            if (user.getUsername().equals(userName) &&
                    user.getPassword().equals(password) &&
                    user.getStatus().equals("Active") &&
                    user.getRole().equals(userRole.getLabel())) {
                return user;
            }
        }

        return null;
    }

    /**
     * Displays login interface to the user.
     * Sets up the stage and shows login panel.
     */
    public void show() {
        primaryStage.setTitle("ENSF480 Group 1 - Flight Reservation System Login");
        primaryStage.setScene(new Scene(this, 440, 250));
        primaryStage.show();
    }
}
