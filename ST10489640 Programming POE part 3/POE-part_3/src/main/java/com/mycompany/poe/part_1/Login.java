/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.poe.part_1;

import javax.swing.JOptionPane;

/**
 *
 * @author RC_Student_lab
 */
   

public class Login {
    // Stored user (after successful registration)
    private String username;
    private String password;
    private String firstName;
    private String lastName;

    // Exact messages (used in tests/spec)
    public static final String USERNAME_OK = "Username successfully captured.";
    public static final String USERNAME_FAIL = "Username is not correctly formatted, please ensure that your username contains an underscore and is no more than five characters in length.";

    public static final String PASSWORD_OK = "Password successfully captured.";
    public static final String PASSWORD_FAIL = "Password is not correctly formatted, please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.";

    public static final String CELL_OK = "Cell number successfully captured.";
    public static final String CELL_FAIL = "Cell number is incorrectly formatted or does not contain an international code, please correct the number and try again.";

    public static final String REGISTER_OK = "User has been registered successfully.";
    public static final String LOGIN_FAIL_MSG = "Username or password incorrect, please try again.";

    // --------------------
    // Message-returning validators (for assertEquals)
    // --------------------
    public static String checkUserName(String username) {
        if (username == null) return USERNAME_FAIL;
        if (username.contains("_") && username.length() <= 5) {
            return USERNAME_OK;
        } else {
            return USERNAME_FAIL;
        }
    }

    public static String checkPasswordComplexity(String password) {
        if (password == null) return PASSWORD_FAIL;
        boolean hasUppercase = password.matches(".*[A-Z].*");
        boolean hasDigit = password.matches(".*\\d.*");
        boolean hasSpecialChar = password.matches(".*[!@#$%^&*(),.?\":{}|<>].*");
        boolean longEnough = password.length() >= 8;

        if (hasUppercase && hasDigit && hasSpecialChar && longEnough) {
            return PASSWORD_OK;
        } else {
            return PASSWORD_FAIL;
        }
    }

    public static String checkCellPhoneNumber(String number) {
        if (number == null) return CELL_FAIL;
        // Exact pattern used in your POE: '+' followed by 11 digits (e.g. +27838968976)
        if (number.matches("\\+\\d{11}")) {
            return CELL_OK;
        } else {
            return CELL_FAIL;
        }
    }

    // --------------------
    // Boolean validators (for assertTrue/assertFalse)
    // --------------------
    public static boolean isUserNameValid(String username) {
        return username != null && username.contains("_") && username.length() <= 5;
    }

    public static boolean isPasswordComplex(String password) {
        if (password == null) return false;
        boolean hasUppercase = password.matches(".*[A-Z].*");
        boolean hasDigit = password.matches(".*\\d.*");
        boolean hasSpecialChar = password.matches(".*[!@#$%^&*(),.?\":{}|<>].*");
        boolean longEnough = password.length() >= 8;
        return hasUppercase && hasDigit && hasSpecialChar && longEnough;
    }

    public static boolean isCellPhoneValid(String number) {
        return number != null && number.matches("\\+\\d{11}");
    }

    // --------------------
    // Registration
    // --------------------
    public String registerUser(String username, String password, String cellNumber, String firstName, String lastName) {
        // Validate and return the first failing message (matches POE)
        String uMsg = checkUserName(username);
        if (!USERNAME_OK.equals(uMsg)) return uMsg;

        String pMsg = checkPasswordComplexity(password);
        if (!PASSWORD_OK.equals(pMsg)) return pMsg;

        String cMsg = checkCellPhoneNumber(cellNumber);
        if (!CELL_OK.equals(cMsg)) return cMsg;

        // all good -> store user
        this.username = username;
        this.password = password;
        this.firstName = firstName;
        this.lastName = lastName;

        return REGISTER_OK;
    }

    // --------------------
    // Login
    // --------------------
    public boolean loginUser(String username, String password) {
        return this.username != null &&
               this.username.equals(username) &&
               this.password.equals(password);
    }

    public String returnLoginStatus(String username, String password) {
        if (loginUser(username, password)) {
            return "Welcome " + firstName + " " + lastName + ", it is great to see you again.";
        } else {
            return LOGIN_FAIL_MSG;
        }
    }

    // --------------------
    // MAIN - simple interactive demo (JOptionPane)
    // --------------------
    public static void main(String[] args) {
        Login login = new Login();

        // Get name (allow cancel)
        String firstName = JOptionPane.showInputDialog("Enter First Name:");
        if (firstName == null) return; // user cancelled
        String lastName = JOptionPane.showInputDialog("Enter Last Name:");
        if (lastName == null) return;

        // Username - loop until valid or cancelled
        String username;
        while (true) {
            username = JOptionPane.showInputDialog("Enter Username (must contain '_' and be no more than 5 characters):");
            if (username == null) return;
            String msg = checkUserName(username);
            JOptionPane.showMessageDialog(null, msg);
            if (USERNAME_OK.equals(msg)) break;
        }

        // Password - loop until valid or cancelled
        String password;
        while (true) {
            password = JOptionPane.showInputDialog("Enter Password (min 8 chars, must have capital, number & special char):");
            if (password == null) return;
            String msg = checkPasswordComplexity(password);
            JOptionPane.showMessageDialog(null, msg);
            if (PASSWORD_OK.equals(msg)) break;
        }

        // Cell - loop until valid or cancelled
        String cell;
        while (true) {
            cell = JOptionPane.showInputDialog("Enter Cell Number (must start with + and be 11 digits after +, e.g. +27831234567):");
            if (cell == null) return;
            String msg = checkCellPhoneNumber(cell);
            JOptionPane.showMessageDialog(null, msg);
            if (CELL_OK.equals(msg)) break;
        }

        // Register (this will perform the same validations again and return a message)
        String registrationResult = login.registerUser(username, password, cell, firstName, lastName);
        JOptionPane.showMessageDialog(null, registrationResult);
        if (!REGISTER_OK.equals(registrationResult)) return;

        // Login loop (retries until success or cancel)
        while (true) {
            String u = JOptionPane.showInputDialog("LOGIN - Enter Username:");
            if (u == null) return;
            String p = JOptionPane.showInputDialog("LOGIN - Enter Password:");
            if (p == null) return;
            String status = login.returnLoginStatus(u, p);
            JOptionPane.showMessageDialog(null, status);
            if (login.loginUser(u, p)) break; // success -> exit loop
        }

        JOptionPane.showMessageDialog(null, "You are now logged in. ");
        
// After login, launch QuickChat (which internally uses Message class)
QuickChat.runQuickChat(firstName, lastName);

// Once QuickChat finishes, show a goodbye message
JOptionPane.showMessageDialog(null, "Thank you for using QuickChat. Goodbye!");


        
    
    }
    }


    