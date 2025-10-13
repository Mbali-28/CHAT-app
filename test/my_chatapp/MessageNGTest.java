/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/EmptyTestNGTest.java to edit this template
 */
package my_chatapp;

import static org.testng.Assert.*;
import org.testng.annotations.Test;

/**
 * 
 * @author nomia
 */

public class MessageNGTest {

    Message message = new Message();

    // Test for checkMessageID()
    @Test
    public void testCheckMessageID_Valid() {
        assertTrue(message.checkMessageID("AB12345678"), "Valid ID should return true");
    }

    @Test
    public void testCheckMessageID_InvalidTooLong() {
        assertFalse(message.checkMessageID("ABCDEFGHIJKL"), "ID longer than 10 chars should return false");
    }

    @Test
    public void testCheckMessageID_Null() {
        assertFalse(message.checkMessageID(null), "Null ID should return false");
    }

    // Test for checkRecipientCell()
    @Test
    public void testCheckRecipientCell_Valid() {
        assertTrue(message.checkRecipientCell("+27831234567"), "Valid South African number should return true");
    }

    @Test
    public void testCheckRecipientCell_Invalid() {
        assertFalse(message.checkRecipientCell("0831234567"), "Missing +27 should return false");
    }

    @Test
    public void testCheckRecipientCell_Null() {
        assertFalse(message.checkRecipientCell(null), "Null number should return false");
    }

    //  Test for createMessageHash()
    @Test
    public void testCreateMessageHash() {
        String hash = message.createMessageHash("AB12", "Hello world", 3);
        assertNotNull(hash, "Hash should not be null");
        assertTrue(hash.contains("AB"), "Hash should contain ID prefix");
        assertTrue(hash.contains("HELLO"), "Hash should contain first word");
        assertTrue(hash.contains("WORLD"), "Hash should contain last word");
    }

    //  Test for checkMessageLength()
    @Test
    public void testCheckMessageLength_Valid() {
        assertTrue(message.checkMessageLength("Short message"), "Message under 250 chars should be valid");
    }

    @Test
    public void testCheckMessageLength_TooLong() {
        String longMsg = "a".repeat(251);
        assertFalse(message.checkMessageLength(longMsg), "Message exceeding 250 chars should be invalid");
    }

    @Test
    public void testCheckMessageLength_Null() {
        assertFalse(message.checkMessageLength(null), "Null message should return false");
    }

    //  Test for generateMessageID()
    @Test
    public void testGenerateMessageID() {
        String id = message.generateMessageID();
        assertNotNull(id, "Generated ID should not be null");
        assertTrue(id.matches("\\d+"), "Generated ID should be numeric");
    }

    //  Test for sendMessageAction()
    @Test
    public void testSendMessageAction_Send() {
        assertEquals(message.sendMessageAction(0), "Message successfully sent!");
    }

    @Test
    public void testSendMessageAction_Delete() {
        assertEquals(message.sendMessageAction(1), "Press 0 to delete message.");
    }

    @Test
    public void testSendMessageAction_Store() {
        assertEquals(message.sendMessageAction(2), "Message successfully stored.");
    }

    @Test
    public void testSendMessageAction_Invalid() {
        assertEquals(message.sendMessageAction(5), "Invalid action.");
    }

    

    @Test(enabled = false)
    public void testSendMesages() {
        // Skipped because it requires user input (JOptionPane)
    }

    @Test(enabled = false)
    public void testMessageAction() {
        // Skipped because it requires user input (JOptionPane)
    }

    @Test(enabled = false)
    public void testPrintMessages() {
        // Skipped because it shows message dialogs
    }

    @Test(enabled = false)
    public void testStoreMessage() {
        // Skipped because it writes to a JSON file
    }

    @Test(enabled = false)
    public void testReturnTotalMessages() {
        // Could be tested with controlled message sending logic
    }
}
