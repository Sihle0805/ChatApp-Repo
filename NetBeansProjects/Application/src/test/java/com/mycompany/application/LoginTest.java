/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.application;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author lab_services_student
 */
public class LoginTest {
    
    public LoginTest() {
    }

    /**
     * Test of CheckUsername method, of class Login.
     */
    
    Login login = new Login(); //creating object of login class
    
    @Test
    public void testCheckUsername() {
        
        assertEquals(true,login.CheckUsername("Sih_"));
        
    }
    
    @Test
    public void testChechUsernameWithoutUnderscore(){
    
        assertEquals(false,login.CheckUsername("Sihle"));
    }
    
}
