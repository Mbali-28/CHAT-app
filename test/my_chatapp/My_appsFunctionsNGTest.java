/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/EmptyTestNGTest.java to edit this template
 */
package my_chatapp;

import org.testng.Assert;
import static org.testng.Assert.*;
import org.testng.annotations.Test;

/**
 *
 * @author nomia
 */
public class My_appsFunctionsNGTest {
    
    public My_appsFunctionsNGTest() {
    }
 
      My_appsFunctions obj = new  My_appsFunctions();
    /**
     * Test of checkUsername method, of class My_appsFunctions.
     */
    @Test
    public void testCheckValidUsername() {
        Assert.assertTrue(obj.checkUsername("Mba_1"));
    }// tests correct username  entered 
    
     @Test
    public void testCheckInvalidUsername() {
        Assert.assertFalse(obj.checkUsername("Mbali"));
    }// testing the incorrect username entered

    /**
     * Test of checkPassword method, of class My_appsFunctions.
     */
    @Test
    public void testCheckValidPassword() {
        Assert.assertTrue(obj.checkPassword("Mba28*li"));
    }// Tests correct password entered
    
     @Test
    public void testCheckInvalidPassword() {
        Assert.assertFalse(obj.checkPassword("PASS123"));
    }// tests incorrect password entered
    

    /**
     * Test of checkCellNumber method, of class My_appsFunctions.
     */
    @Test
    public void testCheckValidCellNumber() {
        Assert.assertTrue(obj.checkCellNumber("+27123456789"));
    }// tests correct cell numbeer entered
    
     @Test
    public void testCheckInvalidCellNumber() {
        Assert.assertFalse(obj.checkCellNumber("0123456789"));
    }// tests incorrect cell number entered
    

    /**
     * Test of Registration method, of class My_appsFunctions.
     */
    @Test
    public void testRegistration() {
        
        
    }

    /**
     * Test of login method, of class My_appsFunctions.
     */
    @Test
    public void testLogin() {
    }
    
}

