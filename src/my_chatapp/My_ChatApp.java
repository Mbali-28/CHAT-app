/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package my_chatapp;
import java.util.Scanner;

/**
 *
 * @author nomia
 */
public class My_ChatApp {

    private static boolean output;

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
         Scanner scanner = new Scanner(System.in);// creating an instance for the program
        My_appsFunctions obj = new  My_appsFunctions();//prompting the program / linking
        
            // menu, the user must selsect one option
            System.out.println("Press 2 to access app");
         int choice = scanner.nextInt(); 
         scanner.nextLine();
         
        while(choice != 3)   {
        
         System.out.println("Hi welcome to the app ");
        System.out.println("======================");
        System.out.println("Please select an option and press enter");
        System.out.println("1. Register ");
        System.out.println("2. login ");
        System.out.println("3. exit ");
        
        choice = scanner.nextInt();
         scanner.nextLine(); // clear newline left by nextInt
        
         

      
           
        switch(choice){ // user must enter the required field
            // switch is used for the 3 options provided
            
            case 1:
                 
                System.out.println("Please enter your username ");
        String username = scanner.nextLine();// declarations
        obj.checkUsername(username); //method itself prints success/failure
        
       
            
             System.out.println("Please enter your password");
         String Password = scanner.nextLine();
         obj.checkPassword(Password);   
        
      
         System.out.println("Please enter your cell number** SOUTH AFRICAN CELL NUMBER");
         String cellNumber = scanner.nextLine();
        obj.checkCellNumber(cellNumber);
            
      
             boolean Registration  = obj.Registration(username, Password, cellNumber);
                
               
                        
        break;

        
            case 2:// user must login into account by entering credentialss
                // login
                
                System.out.println("To login");
         
         System.out.println(" Please enter your username");
         String loginUsername = scanner.nextLine();
         
         System.out.println("Please enter your password");
         String loginPassword = scanner.nextLine();
         
         
         Boolean islogin = obj.login ( loginUsername,  loginPassword );
                      
                      if (islogin){
                      System.out.println("You are successfully logged in");
                      
                      Message msg = new Message();
        msg.SendMesages(); 
                      
                  }else{ System.out.println("Login failed ! verify your credentials");
                          }
                break;
         
                // exit
            case 3:
                 System.out.println("exit");
                break;
                
                  default:
                      System.out.println(" select a valid option");
                
            
            
        } // end of program
       
    }
    scanner.close();

    }//https://apastyle.apa.org/blog/how-to-cite-chatgpt
    // https://github.com/Mbali-28/CHAT-app.git

}
