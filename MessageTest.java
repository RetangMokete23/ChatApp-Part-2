package com.retang.chatApp;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import com.retang.chatapp.Message;
import com.retang.chatapp.Message;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

/**
 * Unit tests for the Message class
 */
/**
 * Unit tests for the Message class
 */
public class MessageTest {
    
    /**
     * Test 1: Message should not exceed 250 characters
     * Success case - message is valid
     */
    @Test
    public void testMessageLengthSuccess() {
        Message msg = new Message("00", "+27718693002", "Hi Mike, can you join us for dinner tonight?");
        String result = msg.sendMessage();
        assertEquals("Message ready to send.", result);
    }
    
    /**
     * Test 1 (continued): Message should not exceed 250 characters
     * Failure case - message too long
     */
    @Test
    public void testMessageLengthFailure() {
        // Create a message with 260 characters (more than 250)
        String longMessage = "This is a very long message that exceeds the maximum allowed length of two hundred and fifty characters. It needs to be longer than two hundred and fifty characters to fail the test properly.";
        Message msg = new Message("01", "+27718693002", longMessage);
        String result = msg.sendMessage();
        assertEquals("Message exceeds 250 characters by 10. Please reduce the size.", result);
    }
    
    /**
     * Test 2: Recipient cell number is correctly formatted
     * Success case - valid number with +
     */
    @Test
    public void testRecipientCellSuccess() {
        Message msg = new Message("00", "+27718693002", "Hi there");
        boolean result = msg.checkRecipientCell();
        assertTrue(result);
    }
     /**
     * Test 2 (continued): Recipient cell number is correctly formatted
     * Failure case - invalid number (no +, too long)
     */
    @Test
    public void testRecipientCellFailure() {
        Message msg = new Message("00", "12345678901", "Hi there");
        boolean result = msg.checkRecipientCell();
        assertFalse(result);
    }
    
    /**
     * Test 3: Message hash is correct
     */
    @Test
    public void testMessageHash() {
        Message msg = new Message("00", "+27718693002", "Hi Mike, can you join us for dinner tonight?");
        String hash = msg.createMessageHash();
        assertEquals("00:9:HI:TONIGHT", hash);
    }
    
    /**
     * Test 4: Message ID is created and valid
     */
    @Test
    public void testMessageIDCreated() {
        Message msg = new Message("00", "+27718693002", "Test");
        boolean result = msg.checkMessageID();
        assertTrue(result);
    }
    
}