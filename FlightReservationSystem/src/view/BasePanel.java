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

import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.layout.VBox;

/**
 * Base class for all view components to provide common functionality.
 * Contains shared methods for displaying alerts and confirming actions.
 */
public class BasePanel extends VBox {

    /**
     * Displays an alert dialog with the specified title and message.
     * @param title The title of the dialog
     * @param message The message of the dialog
     */
    public void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    /**
     * Displays a confirmation dialog with the specified message.
     * @param message The confirmation message
     * @return true if user clicks OK, false otherwise
     */
    public boolean confirmAction(String message) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Confirm Action");
        alert.setHeaderText(null);
        alert.setContentText(message);

        return alert.showAndWait().filter(response -> response == ButtonType.OK).isPresent();
    }

    /**
     * Validates an email address.
     * @param email The email address to validate
     * @return true If the email address is valid, false otherwise
     */
    public boolean validateEmail(String email) {
        if (email == null || email.isEmpty()) {
            return true; // Empty email is allowed for now
        }

        // Email address pattern
        String emailPattern = "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@" +
                "(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$";

        return email.matches(emailPattern);
    }

    /**
     * Filters text only allowing alphanumeric characters, underscores, dashes, and spaces.
     * @param text The text to filter
     * @return Filtered text with invalid characters removed
     */
    public String filterText(String text) {
        if (text == null) return "";
        return text.replaceAll("[^a-zA-Z0-9_\\- ]", "");
    }
}
