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
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.util.List;
import java.util.ArrayList;

/**
 * View component for user management.
 * Provides a user interface for adding, updating, and deleting the user accounts.
 * Supports role-based access control with different permissions for each type of user.
 */
public class UserManagementPanel extends BasePanel {
    private final MainController controller;
    private User currentUser;

    private TextField usernameField;
    private PasswordField passwordField;
    private ComboBox<UserRoles> roleComboBox;
    private TextField firstNameField;
    private TextField lastNameField;
    private TextField emailField;
    private ComboBox<String> statusComboBox;
    private Button addButton;
    private Button updateButton;
    private Button deleteButton;
    private Button clearButton;
    private Button refreshButton;
    private TableView<User> userTable;
    private ObservableList<User> userData;

    /**
     * Initializes the user management panel with the controller and UI components.
     * Sets up layout, event handlers, and initial data display.
     * @param controller The main application controller
     */
    public UserManagementPanel(MainController controller) {
        this.controller = controller;
        initializeComponents();
        setupLayout();
        setupEventHandlers();
        refreshUsers();
    }

    /**
     * Initializes all of the UI components for the user management panel.
     * Sets up the text fields, password fields, combo boxes, and table with column definitions.
     */
    private void initializeComponents() {
        usernameField = new TextField();
        usernameField.setPromptText("Username");

        // Add filtering for username field
        usernameField.textProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null && !newValue.equals(oldValue)) {
                String filtered = filterText(newValue);
                if (!filtered.equals(newValue)) {
                    usernameField.setText(filtered);
                    usernameField.positionCaret(filtered.length());
                }
            }
        });

        passwordField = new PasswordField();
        passwordField.setPromptText("Password");

        // Create the user role dropdown with UserRoles enum values
        ObservableList<UserRoles> roles = FXCollections.observableArrayList(
                UserRoles.CUSTOMER,
                UserRoles.FLIGHT_AGENT,
                UserRoles.SYSTEM_ADMINISTRATOR
        );
        roleComboBox = new ComboBox<>(roles);
        roleComboBox.setPromptText("Select Role");
        roleComboBox.setValue(UserRoles.CUSTOMER);

        firstNameField = new TextField();
        firstNameField.setPromptText("First Name");

        // Add filtering for first name field
        firstNameField.textProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null && !newValue.equals(oldValue)) {
                String filtered = filterText(newValue);
                if (!filtered.equals(newValue)) {
                    firstNameField.setText(filtered);
                    firstNameField.positionCaret(filtered.length());
                }
            }
        });

        lastNameField = new TextField();
        lastNameField.setPromptText("Last Name");

        // Add filtering for last name field
        lastNameField.textProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null && !newValue.equals(oldValue)) {
                String filtered = filterText(newValue);
                if (!filtered.equals(newValue)) {
                    lastNameField.setText(filtered);
                    lastNameField.positionCaret(filtered.length());
                }
            }
        });

        emailField = new TextField();
        emailField.setPromptText("Email");

        // Add email verification when field loses focus
        emailField.focusedProperty().addListener((observable, oldValue, newValue) -> {
            if (!newValue) { // When focus is lost
                if (!validateEmail(emailField.getText().trim())) {
                    showAlert("Email Error", "Please enter a valid email address");
                }
            }
        });

        // Create status dropdown with "Active" and "Deleted" options
        ObservableList<String> statuses = FXCollections.observableArrayList("Active", "Deleted");
        statusComboBox = new ComboBox<>(statuses);
        statusComboBox.setPromptText("Select Status");
        statusComboBox.setValue("Active");

        addButton = new Button("Add User");
        updateButton = new Button("Update User");
        deleteButton = new Button("Delete User");
        clearButton = new Button("Clear");
        refreshButton = new Button("Refresh");

        userData = FXCollections.observableArrayList();
        userTable = new TableView<>();

        // Create columns
        TableColumn<User, String> usernameColumn = new TableColumn<>("Username");
        usernameColumn.setCellValueFactory(cellData -> cellData.getValue().usernameProperty());

        TableColumn<User, String> roleColumn = new TableColumn<>("Role");
        roleColumn.setCellValueFactory(cellData -> cellData.getValue().roleProperty());

        TableColumn<User, String> firstNameColumn = new TableColumn<>("First Name");
        firstNameColumn.setCellValueFactory(cellData -> cellData.getValue().firstNameProperty());

        TableColumn<User, String> lastNameColumn = new TableColumn<>("Last Name");
        lastNameColumn.setCellValueFactory(cellData -> cellData.getValue().lastNameProperty());

        TableColumn<User, String> emailColumn = new TableColumn<>("Email");
        emailColumn.setCellValueFactory(cellData -> cellData.getValue().emailProperty());

        TableColumn<User, String> statusColumn = new TableColumn<>("Status");
        statusColumn.setCellValueFactory(cellData -> cellData.getValue().statusProperty());

        userTable.getColumns().addAll(usernameColumn, roleColumn, firstNameColumn,
                lastNameColumn, emailColumn, statusColumn);
        userTable.setItems(userData);
    }

    /**
     * Sets up layout structure for the user management panel.
     * Configures the spacing, padding, and arrangement of UI components.
     */
    private void setupLayout() {
        setPadding(new Insets(10));
        setSpacing(10);

        // Input panel
        GridPane inputPanel = new GridPane();
        inputPanel.setPadding(new Insets(10));
        inputPanel.setHgap(10);
        inputPanel.setVgap(10);

        inputPanel.add(new Label("Username:"), 0, 0);
        inputPanel.add(usernameField, 1, 0);

        inputPanel.add(new Label("Password:"), 0, 1);
        inputPanel.add(passwordField, 1, 1);

        inputPanel.add(new Label("Role:"), 0, 2);
        inputPanel.add(roleComboBox, 1, 2); // Changed to ComboBox

        inputPanel.add(new Label("First Name:"), 0, 3);
        inputPanel.add(firstNameField, 1, 3);

        inputPanel.add(new Label("Last Name:"), 0, 4);
        inputPanel.add(lastNameField, 1, 4);

        inputPanel.add(new Label("Email:"), 0, 5);
        inputPanel.add(emailField, 1, 5);

        inputPanel.add(new Label("Status:"), 0, 6);
        inputPanel.add(statusComboBox, 1, 6);

        HBox buttonBox = new HBox(10);
        buttonBox.getChildren().addAll(addButton, updateButton, deleteButton, clearButton, refreshButton);

        VBox inputBox = new VBox(10);
        inputBox.getChildren().addAll(inputPanel, buttonBox);

        getChildren().addAll(inputBox, userTable);
    }

    /**
     * Sets up the event handlers for UI interactions.
     * Connects the button clicks and table selection to action methods.
     */
    private void setupEventHandlers() {
        addButton.setOnAction(e -> addUser());
        updateButton.setOnAction(e -> updateUser());
        deleteButton.setOnAction(e -> deleteUser());
        clearButton.setOnAction(e -> clearInputFields());
        refreshButton.setOnAction(e -> refreshUsers());

        userTable.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                loadUserData(newSelection);
            }
        });
    }

    /**
     * Sets the current user for role-based access control.
     * @param currentUser The currently authenticated user
     */
    public void setCurrentUser(User currentUser) {
        this.currentUser = currentUser;

        // If the current user is a Flight Agent, disable role selection for System Administrator
        // to prevent the user from upgrading their role
        if (currentUser != null && "Flight Agent".equals(currentUser.getRole())) {
            roleComboBox.getItems().remove(UserRoles.SYSTEM_ADMINISTRATOR);
        }

        refreshUsers();
    }

    /**
     * Adds a new user account.
     * Validates the input and refreshes the table display after successful creation.
     */
    private void addUser() {
        User user = createUserFromInput();
        if (user != null) {
            if (controller.addUser(user)) {
                showAlert("Success", "User added successfully");
                refreshUsers();
                clearInputFields();
            } else {
                showAlert("Error", "Failed to add user");
            }
        }
    }

    /**
     * Updates an existing user account.
     * Uses selected item reference to preserve ID during the update operation.
     */
    private void updateUser() {
        User selected = userTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Error", "Please select a user to update");
            return;
        }

        User user = createUserFromInput();
        if (user != null) {
            // Preserve the ID from the original selection
            user.setUserId(selected.getUserId());

            if (controller.updateUser(user)) {
                showAlert("Success", "User updated successfully");
                refreshUsers();

                // After the update, clear the input fields
                clearInputFields();
            } else {
                showAlert("Error", "Failed to update user");
            }
        }
    }

    /**
     * Deletes a user account.
     * Updates the user's status to "Deleted" instead of removing the record.
     */
    private void deleteUser() {
        User selected = userTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Error", "Please select a user to delete");
            return;
        }

        if (confirmAction("Are you sure you want to delete this user?")) {
            if (controller.deleteUser(selected.getUserId())) { // Use actual ID
                showAlert("Success", "User deleted successfully");
                refreshUsers();
            } else {
                showAlert("Error", "Failed to delete user");
            }
        }
    }

    /**
     * Refreshes the user table.
     * This ensures that auto-generated IDs are properly loaded after the record creation.
     */
    private void refreshUsers() {
        List<User> users = controller.getAllUsers();

        // Filter out System Administrator users if current user is a Flight Agent
        if (currentUser != null && "Flight Agent".equals(currentUser.getRole())) {
            List<User> filteredUsers = new ArrayList<>();
            for (User user : users) {
                if (!"System Administrator".equals(user.getRole())) {
                    filteredUsers.add(user);
                }
            }
            users = filteredUsers;
        }

        userData.clear();
        userData.addAll(users);
    }

    /**
     * Creates a User object from the user input fields.
     * Validates the required fields and parses role information.
     * @return User object if validation passes, null otherwise
     */
    private User createUserFromInput() {
        String username = usernameField.getText().trim();
        String password = passwordField.getText().trim();
        UserRoles userRole = roleComboBox.getValue();
        String firstName = firstNameField.getText().trim();
        String lastName = lastNameField.getText().trim();
        String email = emailField.getText().trim();
        String status = statusComboBox.getValue();

        if (username.isEmpty() || password.isEmpty() || userRole == null ||
                firstName.isEmpty() || lastName.isEmpty() || email.isEmpty()) {
            showAlert("Error", "Please fill in all required fields");
            return null;
        }

        // Validate email
        if (!validateEmail(email)) {
            return null;
        }

        User user = new User();
        user.setUsername(username);
        user.setPassword(password);
        user.setRole(userRole.getLabel());
        user.setFirstName(firstName);
        user.setLastName(lastName);
        user.setEmail(email);

        // Set the status for new users (default to Active)
        if (status != null) {
            user.setStatus(status);
        } else {
            user.setStatus("Active");
        }

        return user;
    }

    /**
     * Loads data from User object into the input fields.
     * Used when selecting an item to update its information.
     * @param user The User object used to load data from
     */
    private void loadUserData(User user) {
        usernameField.setText(user.getUsername());
        passwordField.setText(user.getPassword());

        // Convert the user role string back to enum value
        try {
            UserRoles userRole = UserRoles.valueOf(user.getRole().toUpperCase());
            roleComboBox.setValue(userRole);
        } catch (IllegalArgumentException e) {
            // If the role from database doesn't match our enum, default to Customer
            roleComboBox.setValue(UserRoles.CUSTOMER);
        }

        firstNameField.setText(user.getFirstName());
        lastNameField.setText(user.getLastName());
        emailField.setText(user.getEmail());

        // Set the status in the combobox
        if (user.getStatus() != null) {
            statusComboBox.setValue(user.getStatus());
        } else {
            statusComboBox.setValue("Active");
        }
    }

    /**
     * Clears all of the input fields in the form.
     * Used after the successful creation or when resetting the form.
     */
    private void clearInputFields() {
        usernameField.clear();
        passwordField.clear();
        roleComboBox.setValue(UserRoles.CUSTOMER);
        firstNameField.clear();
        lastNameField.clear();
        emailField.clear();
        statusComboBox.setValue("Active");
    }
}
