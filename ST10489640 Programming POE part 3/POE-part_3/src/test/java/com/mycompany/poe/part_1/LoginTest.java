/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.poe.part_1;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author RC_Student_lab
 */
public class LoginTest {
    
    public LoginTest() {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
    }
    
    @AfterEach
    public void tearDown() {
    }

    /**
     * Test of checkUserName method, of class Login.
     */
    @Test
    public void testCheckUserName() {
        System.out.println("checkUserName");
        String username = "bev_y";
        String expResult = "Username successfully captured.";
        String result = Login.checkUserName(username);
        assertEquals(expResult, result);
        
    }

    /**
     * Test of checkPasswordComplexity method, of class Login.
     */
    @Test
    public void testCheckPasswordComplexity() {
        System.out.println("checkPasswordComplexity");
        String password = "";
        String expResult = "Password is not correctly formatted, please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.";
        String result = Login.checkPasswordComplexity(password);
        assertEquals(expResult, result);
          
    }

    /**
     * Test of checkCellPhoneNumber method, of class Login.
     */
    @Test
    public void testCheckCellPhoneNumber() {
        System.out.println("checkCellPhoneNumber");
        String number = "";
        String expResult = "Cell number is incorrectly formatted or does not contain an international code, please correct the number and try again.";
        String result = Login.checkCellPhoneNumber(number);
        assertEquals(expResult, result);
       
    }

    /**
     * Test of isUserNameValid method, of class Login.
     */
    @Test
    public void testIsUserNameValid() {
        System.out.println("isUserNameValid");
        String username = "";
        boolean expResult = false;
        boolean result = Login.isUserNameValid(username);
        assertEquals(expResult, result);
        
    }

    /**
     * Test of isPasswordComplex method, of class Login.
     */
    @Test
    public void testIsPasswordComplex() {
        System.out.println("isPasswordComplex");
        String password = "";
        boolean expResult = false;
        boolean result = Login.isPasswordComplex(password);
        assertEquals(expResult, result);
       
    }

    /**
     * Test of isCellPhoneValid method, of class Login.
     */
    @Test
    public void testIsCellPhoneValid() {
        System.out.println("isCellPhoneValid");
        String number = "";
        boolean expResult = false;
        boolean result = Login.isCellPhoneValid(number);
        assertEquals(expResult, result);
       
    }

    /**
     * Test of registerUser method, of class Login.
     */
    @Test
    public void testRegisterUser() {
        System.out.println("registerUser");
        String username = "bev_y";
        String password = "Khanimamba14*";
        String cellNumber = "+27648948899";
        String firstName = "beverly";
        String lastName = "sambo";
        Login instance = new Login();
        String expResult = "User has been registered successfully.";
        String result = instance.registerUser(username, password, cellNumber, firstName, lastName);
        assertEquals(expResult, result);
       
    }

    /**
     * Test of loginUser method, of class Login.
     */
    @Test
    public void testLoginUser() {
        System.out.println("loginUser");
        String username = "";
        String password = "";
        Login instance = new Login();
        boolean expResult = false;
        boolean result = instance.loginUser(username, password);
        assertEquals(expResult, result);
        
    }

    /**
     * Test of returnLoginStatus method, of class Login.
     */
    @Test
    public void testReturnLoginStatus() {
        System.out.println("returnLoginStatus");
        String username = "";
        String password = "";
        Login instance = new Login();
        String expResult = "";
        String result = instance.returnLoginStatus(username, password);
        assertEquals(expResult, result);
        
    }

    /**
     * Test of main method, of class Login.
     */
    @Test
    public void testMain() {
        System.out.println("main");
        String[] args = null;
        Login.main(args);
        
    }
    
}
