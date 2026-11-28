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

package model;

import javafx.beans.property.*;

/**
 * Model class representing a user account.
 * Manages user credentials and role-based access control
 */
public class User {
    private final IntegerProperty userId;
    private final StringProperty userName;
    private final StringProperty password;
    private final StringProperty userRole;
    private final StringProperty firstName;
    private final StringProperty lastName;
    private final StringProperty email;
    private final StringProperty status;

    /**
     * Default constructor for creating a new user objects.
     */
    public User() {
        this.userId = new SimpleIntegerProperty();
        this.userName = new SimpleStringProperty();
        this.password = new SimpleStringProperty();
        this.userRole = new SimpleStringProperty();
        this.firstName = new SimpleStringProperty();
        this.lastName = new SimpleStringProperty();
        this.email = new SimpleStringProperty();
        this.status = new SimpleStringProperty("Active");
    }

    /**
     * Constructor for creating a user object with predefined values.
     * @param userId The unique identifier for the user
     * @param userName The user name
     * @param password The password
     * @param userRole The user role that determines the system access permissions
     * @param firstName The first name for the user
     * @param lastName The last name for the user
     * @param email The contact email address for the user
     * @param status The account status (Active or Deleted)
     */
    public User(int userId, String userName, String password, String userRole,
                String firstName, String lastName, String email, String status) {
        this.userId = new SimpleIntegerProperty(userId);
        this.userName = new SimpleStringProperty(userName);
        this.password = new SimpleStringProperty(password);
        this.userRole = new SimpleStringProperty(userRole);
        this.firstName = new SimpleStringProperty(firstName);
        this.lastName = new SimpleStringProperty(lastName);
        this.email = new SimpleStringProperty(email);
        this.status = new SimpleStringProperty(status);
    }

    // Getters and setters

    /**
     * Gets the unique identifier for the user.
     * @return The user ID
     */
    public int getUserId() { return userId.get(); }

    /**
     * Sets the unique identifier for the user.
     * @param userId The new user ID
     */
    public void setUserId(int userId) { this.userId.set(userId); }

    /**
     * Gets JavaFX property for user ID.
     * @return The user ID property
     */
    public IntegerProperty userIdProperty() { return userId; }

    /**
     * Gets the userName.
     * @return The userName to retrieve
     */
    public String getUsername() { return userName.get(); }

    /**
     * Sets the userName.
     * @param userName The userName to set
     */
    public void setUsername(String userName) { this.userName.set(userName); }

    /**
     * Gets JavaFX property for userName.
     * @return The userName property
     */
    public StringProperty usernameProperty() { return userName; }

    /**
     * Gets the password.
     * @return The password
     */
    public String getPassword() { return password.get(); }

    /**
     * Sets the password.
     * @param password The new password
     */
    public void setPassword(String password) { this.password.set(password); }

    /**
     * Gets JavaFX property for password.
     * @return The password property
     */
    public StringProperty passwordProperty() { return password; }

    /**
     * Gets the user role that determines the system access permissions.
     * @return The user role
     */
    public String getRole() { return userRole.get(); }

    /**
     * Sets the user role that determines the system access permissions.
     * @param role The new user role
     */
    public void setRole(String role) { this.userRole.set(role); }

    /**
     * Gets JavaFX property for role.
     * @return The role property
     */
    public StringProperty roleProperty() { return userRole; }

    /**
     * Gets the first name for the user.
     * @return The first name
     */
    public String getFirstName() { return firstName.get(); }

    /**
     * Sets the first name for the user.
     * @param firstName The new first name
     */
    public void setFirstName(String firstName) { this.firstName.set(firstName); }

    /**
     * Gets JavaFX property for first name.
     * @return The first name property
     */
    public StringProperty firstNameProperty() { return firstName; }

    /**
     * Gets the last name for user.
     * @return The last name
     */
    public String getLastName() { return lastName.get(); }

    /**
     * Sets the last name for the user.
     * @param lastName The new last name
     */
    public void setLastName(String lastName) { this.lastName.set(lastName); }

    /**
     * Gets JavaFX property for last name.
     * @return The last name property
     */
    public StringProperty lastNameProperty() { return lastName; }

    /**
     * Gets the contact email address for the user.
     * @return The email address
     */
    public String getEmail() { return email.get(); }

    /**
     * Sets the contact email address for the user.
     * @param email The new email address
     */
    public void setEmail(String email) { this.email.set(email); }

    /**
     * Gets JavaFX property for email.
     * @return The email property
     */
    public StringProperty emailProperty() { return email; }

    /**
     * Gets the user account status (Active or Deleted).
     * @return The user account status
     */
    public String getStatus() { return status.get(); }

    /**
     * Sets the user account status (Active or Deleted).
     * @param status The user account status
     */
    public void setStatus(String status) { this.status.set(status); }

    /**
     * Gets the JavaFX property for status.
     * @return The user status property
     */
    public StringProperty statusProperty() { return status; }

    /**
     * Returns a string representation of the user object to perform debugging.
     * @return Formatted string with user details
     */
    @Override
    public String toString() {
        return "User{" +
                "userId=" + userId +
                ", userName='" + userName + '\'' +
                ", userRole='" + userRole + '\'' +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", email='" + email + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}
