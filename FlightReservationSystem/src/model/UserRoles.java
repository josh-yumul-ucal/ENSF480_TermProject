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

/**
 * The enum representing user roles.
 */
public enum UserRoles {
    CUSTOMER("Customer"),
    FLIGHT_AGENT("Flight Agent"),
    SYSTEM_ADMINISTRATOR("System Administrator");

    private final String label;

    UserRoles(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }

    @Override
    public String toString() {
        return label;
    }

    public static UserRoles fromLabel(String label){
      for (UserRoles role : values()){
        if (role.label.equals(label)){
          return role;
        }
      }
      return null;
    }
}
