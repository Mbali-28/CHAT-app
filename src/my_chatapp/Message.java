package my_chatapp;


import java.io.FileReader;
import java.io.IOException;
import java.text.ParseException;
import javax.swing.JOptionPane;
//import my_chatapp.Message.JSONArray;
   // import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONTokener;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.File;
import org.json.JSONArray;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author nomia
 */
public class Message {
    
    private static int TotalMessages = 0;
     private static int Messagecounter = 0;
      private static String allMessages  = "";
      private static String MessageID;
       private static  int i = 0 ;
       private static String Cellnumber ="";
       
    public boolean checkMessageID( String MessageID){
        return MessageID != null && MessageID.length()<= 10; // method validating that ID is 10 chars
    
    
 
        
    }// end of check message
    
    public boolean checkRecipientCell(String Cellnum){
    
      return Cellnum != null && Cellnum.matches("\\+27\\d{9}");  
    } // check rcell
    
    public String createMessageHash (String ID, String Message, int counter){
        String firstTwo = ID.length() >=2 ? ID.substring(0,2) : ID; //this gets the first two didgits of the ID
        
        String[] words = Message.trim().split("\\s+"); // this will split the message into words
        String firstWord = words.length > 0 ? words [0] : "";
         String lastWord = words.length > 1 ? words[words.length - 1] : firstWord ;
         
         String hash = firstTwo + ":" + counter + ":" + firstWord + lastWord;
         
         return hash.toUpperCase(); //this converts the hash to all caps
        
    }

    // mess hash
    
    public void  SendMesages(){
    
    JOptionPane.showMessageDialog(null,
            "Welcome  Chat App.",
            "Let's chat!",
            JOptionPane.INFORMATION_MESSAGE);

    int option = 0;

    while (option != 3) {
        String menuChoice = JOptionPane.showInputDialog("""
                =============== chat Menu ===============
                 Enter your choice (1-3):                                       
                1. Send Messages
                2. Show recently sent messages
                3. Quit
               """);

        
         if (menuChoice == null) return; { // exit if user cancels
        if (!menuChoice.matches("\\d+")) { //this maks sure the users input is a digit. if user types "hi", it will show an error
            JOptionPane.showMessageDialog(null, "Please enter a number between 1 and 3.");
            continue;
        }

        option = Integer.parseInt(menuChoice);// converts int to string

        switch (option) {
            case 1:
                MessageAction(); // calls the sendMessage() method //CHANGE TO MSG ACTION
                break;
            case 2:
                JOptionPane.showMessageDialog(null, "This feature is still being developed (Coming Soon.)");
                break;
            case 3:
                JOptionPane.showMessageDialog(null, "Exiting App. Thank you for chatting with us!.");
                break;
            default:
                JOptionPane.showMessageDialog(null, "Invalid option. Try again.");
                
                
        }


    }
    }//END 
    }
    
    public void MessageAction( ){
          
       JOptionPane.showMessageDialog(null, "Welcome to chat Messaging!", "MY_ ChatApp", JOptionPane.INFORMATION_MESSAGE);
       
       String userInput = JOptionPane.showInputDialog("How many messages would you like to send?");
       
       if (userInput == null || !userInput.matches("\\d+")){
           JOptionPane.showMessageDialog(null, "Invalid number entered");
          
    }
       
         int numOfMessages = Integer.parseInt(userInput);
       
       for (int i = 1; i <= numOfMessages; i++) {

    Messagecounter++;

    // Generate a message ID
    String MessageID = String.valueOf((int) (Math.random() * 1_000_000_000));

    // Get recipient's cell number
    String Cellnumber = JOptionPane.showInputDialog("Enter the recipient's number (+27...)");
    if (Cellnumber == null || !checkRecipientCell(Cellnumber)) {
        JOptionPane.showMessageDialog(null, "Invalid cell number.\nIt must start with '+27' and be 12 characters long (including +27).");
        i--; // Decrease counter so user can retry this message
        continue;
    }

    // Get message text
    String textMessage = JOptionPane.showInputDialog("Enter your message (max 250 characters)");
    if (textMessage == null) {
        JOptionPane.showMessageDialog(null, "Message cancelled.");
        i--; // retry
        continue;
    }

    if (textMessage.length() > 250) {
        JOptionPane.showMessageDialog(null,
            "Your message exceeds the character limit by " + (textMessage.length() - 250) + " characters.");
        i--; // retry this message
        continue;
    }

            String messageHash = createMessageHash(MessageID, textMessage, i);
           
           // message actions tha user will pick from
           String[] options = {"Send Message", "Disregard Message", "Store Message"};
           int choice = JOptionPane.showOptionDialog(
                   null,
                   "Choose an action for this message:", 
                   "Message Options",
                   JOptionPane.DEFAULT_OPTION, 
                   JOptionPane.INFORMATION_MESSAGE , 
                   null, options, 
                   options[0]);
           
           String status;  //this is dclaring the status of each message based on the users choices

             switch(choice){
               case 0:  //case starts at zero because i used an array to store the options. 0 = send messages etc
                   status = "Message successfully sent!";
                   TotalMessages++;
                   allMessages += "MessageID:" + MessageID + "\n"
                               + "Recipient:" + Cellnumber + "\n"
                               + "Message:" + textMessage + "\n\n";
                   break;
               case 1:
                   status = "Message disregarded";
                   break;
               case 2:
                   status = "Message stored successfully.";
                   storeMessage(MessageID, Cellnumber, textMessage, messageHash);
                   break;
               default:
                   status = "Action cancelled";
                   break;
           }
   
              JOptionPane.showMessageDialog(null,
                   "Message Details: \n=======\n"
                    + "Message ID: " + MessageID + "\n"
                    + "Message Hash :" + messageHash + "\n"
                    + "Recipient:" + Cellnumber + "\n"
                    + "Message" + textMessage + "\n\n"
                    + status);
                 
           JOptionPane.showMessageDialog(null, "Total messages sent: " + TotalMessages);
          } //END OF FOR LOOP
    }
public void printMessages(){ //method displays all the messages that have ben sent so far
        if (allMessages.isEmpty()){
            JOptionPane.showMessageDialog(null, "No mssages have been sent yet");
        } else {
            JOptionPane.showMessageDialog(null, "Sent Messages: \n\n" + allMessages);
        }
    } //end of prntmsg method
    
    public int returnTotalMessages(){ // this method returns total number of messages sent so far
        return TotalMessages;
    }
    
      @SuppressWarnings("unchecked")  // tells compiler to ignore warnings


public void storeMessage(String ID, String recipient, String message, String hash) {
    JSONArray messageList = new JSONArray();

    try {
        // Check if the file exists before reading
        File file = new File("storedMessages.json");
        if (file.exists()) {
            FileReader reader = new FileReader(file);
            JSONTokener tokener = new JSONTokener(reader);
            messageList = new JSONArray(tokener);
            reader.close();
        }
    } catch (Exception e) {
        System.out.println("Error reading existing messages: " + e.getMessage());
    }

    // Create a new message object
    JSONObject newMessage = new JSONObject();
    newMessage.put("ID", ID);
    newMessage.put("recipient", recipient);
    newMessage.put("message", message);
    newMessage.put("hash", hash);

    // Add the new message to the list
    messageList.put(newMessage);

    // Write back to the JSON file
    try (FileWriter writer = new FileWriter("storedMessages.json")) {
        writer.write(messageList.toString(4)); // Pretty print with indent of 4
        writer.flush();
        System.out.println("Message stored successfully!");
    } catch (IOException e) {
        System.out.println("Error saving message: " + e.getMessage());
    }
}

    
    // Helper methods for unit testing (non-redundant, small and isolated)
public boolean checkMessageLength(String message) {
    return message != null && message.length() <= 250;
}


         public String generateMessageID() {
    return String.valueOf((int)(Math.random() * 1_000_000_000));
}

public String sendMessageAction(int choice) {
    switch (choice) {
        case 0: return "Message successfully sent!";
        case 1: return "Press 0 to delete message.";
        case 2: return "Message successfully stored.";
        default: return "Invalid action.";

    }
}
    

    
    
    
}
