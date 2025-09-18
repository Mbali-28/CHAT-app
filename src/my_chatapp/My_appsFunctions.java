/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package my_chatapp;
import java.util.regex.Pattern;
/**
 *
 * @author nomia
 */
public class My_appsFunctions {
   
     // declare username,Password,cellNumber and make them private
    // access modifier is private
    // state ,static or nonstatic 
    //data type, identifiers
    // parameters or no parameters
      private String username;
    private String Password;
    private String cellNumber;
    
    
      public boolean checkUsername(String username) {
    if (username.contains("_") && username.length() <= 5) {
        this.username = username;
        System.out.println("Username successfully captured.");
        return true;
    } else {
        System.out.println("Username is not correctly formatted, please ensure that your username contains an underscore and is no more than five characters in length.");
        return false;
    }
      }
      
      
     public boolean checkPassword(String password) {
    // Regex explanation:
    // (?=.*[A-Z])    → must contain uppercase letter
    // (?=.*[0-9])    → must contain a digit
    // (?=.*[!@#$%^&*()_+=<>?{}\\[\\]-]) → must contain special char
    // .{8,}          → at least 8 characters long
    String regex = "^(?=.*[A-Z])(?=.*[0-9])(?=.*[!@#$%^&*()_+=<>?{}\\[\\]-]).{8,}$";

    if (Pattern.matches(regex, password)) {
        this.Password = password;
        System.out.println("Password successfully captured.");
        return true;
    } else {
        System.out.println("Password is not correctly formatted; " +
            "please ensure that the password contains at least eight characters, " +
            "a capital letter, a number, and a special character.");
        return false;
    }
}
     
    
   public boolean checkCellNumber(String cellNumber) {
    // +27 followed by 9 digits (total length 12 characters)
    String regex = "^\\+27\\d{9}$";

    if (Pattern.matches(regex,cellNumber)) {
        this.cellNumber = cellNumber;
        System.out.println("Cell phone number successfully added.");
        return true;
    } else {
        System.out.println("Cell phone number incorrectly formatted or does not contain international code.");
        return false;
    }
}
   
      
   public boolean Registration (String username , String Password, String cellNumber){
         this.username = username ;
         this.Password = Password ;
    this.cellNumber = cellNumber;
    
   if (username.equals(username) &&  Password.equals(Password) && cellNumber.equals(cellNumber)) {
     // // Check if entered details match the correct details
        System.out.println("heeyyyy! You have successfully registered ");
        return true;//outputs when the user information is correct
    } else {
        System.out.println("Your registration is unsuccessful please enter the correct details");
        return false;// outputs when user information is incorrect
    }
        
    }
     //end method
    
       public Boolean login (String checkusername , String checkPassword){
         return this.username.equals (checkusername) &&
                 this.Password.equals (checkPassword);// will return true or false
         
    

    
}
    }
