/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.poe.part_1;

/**
 *
 * @author RC_Student_Lab
 */

import javax.swing.JOptionPane;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;


public class Message {
    //Fields
    private final String messageID;          // 10-digit random
    private final int messageNumber;         // auto-incremented count
    private final String recipient;          // recipient cell number
    private String messageText;        // the message content
    private final String messageHash;        // generated hash
    private static int globalMessageCounter = 0; // counts sent messages across runs (in-memory)

    // --------------------
    // 🔹 NEW: Collections required by Part 3
    // Store messages in-memory while program runs (used by printMessages() and storeMessage())
    private static final List<Message> sentMessages = new ArrayList<>();       // 🔹 NEW
    private static final List<Message> storedMessages = new ArrayList<>();     // 🔹 NEW
    private static final List<Message> disregardedMessages = new ArrayList<>();// 🔹 NEW
    private static final List<String> messageHashes = new ArrayList<>();      // 🔹 NEW
    private static final List<String> messageIDs = new ArrayList<>();         // 🔹 NEW
    // --------------------


    public Message(String recipient, String messageText) {
        this.messageID = generateMessageID();
        this.messageNumber = ++globalMessageCounter;
        this.recipient = recipient;
        this.messageText = messageText;
        this.messageHash = createMessageHash(this.messageID, this.messageNumber, this.messageText);

        // 🔹 NEW: ensure id & hash tracked
        messageIDs.add(this.messageID);      // 🔹 NEW
        messageHashes.add(this.messageHash); // 🔹 NEW
    }

    Message() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    //  Generate random 10-digit message ID
    private String generateMessageID() {
        long id = ThreadLocalRandom.current().nextLong(1_000_000_000L, 10_000_000_000L); // 10 digits
        String s = Long.toString(id);
        // Return and notify per spec
        // For unit testing you can call getMessageID() after creating object.
        return s;
    }

    // : Accessors
    public String getMessageID() { return messageID; }
    public int getMessageNumber() { return messageNumber; }
    public String getRecipient() { return recipient; }
    public String getMessageText() { return messageText; }
    public String getMessageHash() { return messageHash; }

    // --------------------
    // Validation methods
    // --------------------

    //  checkMessageID - ensures not more than 10 characters
    public boolean checkMessageID() {
        return messageID != null && messageID.length() <= 10;
    }

    // checkRecipientCell - ensures <= 10 digits after + and starts with + (per spec)
    // returns true/false for success/failure
    public static boolean checkRecipientCell(String cell) {
        if (cell == null) return false;
        // Must start with + and after + up to 10 digits (so total length up to 11)
        if (cell.matches("\\+\\d{1,10}")) {
            return true;
        } else {
            return false;
        }
    }

    //  returns the messages (success/failure) per spec for recipient capture (for assertEquals usage)
    public static String checkRecipientCellMessage(String cell) {
        if (checkRecipientCell(cell)) {
            return "Cell phone number successfully captured.";
        } else {
            return "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.";
        }
    }

    //  createMessageHash - <first two digits of ID>:<message number>:<firstWord><lastWord> (UPPERCASE)
    public static String createMessageHash(String msgID, int msgNumber, String messageText) {
        if (msgID == null || msgID.length() < 2) {
            // fallback
            String prefix = (msgID == null) ? "00" : (msgID.length() == 1 ? ("0" + msgID) : msgID.substring(0,2));
            return prefix + ":" + msgNumber + ":" + "UNKNOWN";
        }

        String firstTwo = msgID.substring(0,2);
        String firstWord = "";
        String lastWord = "";

        if (messageText != null && !messageText.trim().isEmpty()) {
            String[] parts = messageText.trim().split("\\s+");
            firstWord = parts[0];
            lastWord = parts[parts.length - 1];
        } else {
            firstWord = "EMPTY";
            lastWord = "EMPTY";
        }

        String hash = firstTwo + ":" + msgNumber + ":" + (firstWord + lastWord).toUpperCase().replaceAll("[^A-Z0-9]", "");
        return hash;
    }

    // --------------------
    // Send / store / disregard handling
    // --------------------

    //  sendMessage - prompts user for Send/Disregard/Store (JOptionPane)
    // Returns the system message string as specified (for unit tests)
    public String sendMessageInteractive() {
        // Validate message length first
        if (this.messageText == null) this.messageText = "";

        if (this.messageText.length() > 250) {
            return "Please enter a message of less than 250 characters.";
        }

        // Prompt user for choice
        String[] options = {"Send Message", "Disregard Message", "Store Message"};
        int choice = JOptionPane.showOptionDialog(null,
                "Choose an action for this message:",
                "Send Options",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.PLAIN_MESSAGE,
                null,
                options,
                options[0]);

        // Interpret results
        if (choice == 0) { // Send
            // Save to sentMessages and show details
            sentMessages.add(this);                                       // 🔹 NEW
            // ensure ID/hash lists remain consistent (constructor already added but keep safe)
            if (!messageIDs.contains(this.messageID)) messageIDs.add(this.messageID);    // 🔹 NEW (safety)
            if (!messageHashes.contains(this.messageHash)) messageHashes.add(this.messageHash); // 🔹 NEW
            // Show details per spec: MessageID, MessageHash, Recipient, Message
            String details = "MessageID: " + this.messageID + "\n" +
                    "Message Hash: " + this.messageHash + "\n" +
                    "Recipient: " + this.recipient + "\n" +
                    "Message: " + this.messageText;
            JOptionPane.showMessageDialog(null, details);
            return "Message successfully sent.";
        } else if (choice == 1) { // Disregard
            // add to disregarded messages list
            disregardedMessages.add(this);                                // 🔹 NEW
            return "Press 0 to delete message.";
        } else if (choice == 2) { // Store Message
            storedMessages.add(this);                                      // 🔹 NEW
            return "Message successfully stored.";
        } else {
            // User closed the dialog: treat as disregard
            return "Press 0 to delete message.";
        }
    }

    // A programmatic version of sendMessage accepting an integer choice (useful for unit tests)
    // choice: 0=send,1=disregard,2=store
    public String sendMessageProgrammatic(int choice) {
        if (this.messageText == null) this.messageText = "";

        if (this.messageText.length() > 250) {
            return "Please enter a message of less than 250 characters.";
        }

        if (choice == 0) {
            sentMessages.add(this);
            // 🔹 NEW: keep ids/hashes consistent if added programmatically
            if (!messageIDs.contains(this.messageID)) messageIDs.add(this.messageID); // 🔹 NEW
            if (!messageHashes.contains(this.messageHash)) messageHashes.add(this.messageHash); // 🔹 NEW
            return "Message successfully sent.";
        } else if (choice == 1) {
            // mark disregarded
            disregardedMessages.add(this); // 🔹 NEW
            return "Press 0 to delete message.";
        } else if (choice == 2) {
            storedMessages.add(this);
            return "Message successfully stored.";
        } else {
            return "Press 0 to delete message.";
        }
    }

    // --------------------
    // Printing / Counting / Storing to JSON
    // --------------------

    //  printMessages - returns a formatted string of all sent messages while program runs
    public static String printMessages() {
        if (sentMessages.isEmpty()) {
            return "No messages have been sent.";
        }

        StringBuilder sb = new StringBuilder();
        for (Message m : sentMessages) {
            sb.append("MessageID: ").append(m.getMessageID()).append("\n");
            sb.append("Message Hash: ").append(m.getMessageHash()).append("\n");
            sb.append("Recipient: ").append(m.getRecipient()).append("\n");
            sb.append("Message: ").append(m.getMessageText()).append("\n");
            sb.append("-----\n");
        }
        return sb.toString();
    }

    // NEW: returnTotalMessages - returns total number of messages sent
    public static int returnTotalMessages() {
        return sentMessages.size();
    }

    // NEW: storeMessage - writes sentMessages and storedMessages lists into a JSON file
    // This is a simple JSON representation without external libraries
    public static String storeMessageToJSON(String filename) {
        StringBuilder sb = new StringBuilder();
        sb.append("{\n");
        sb.append("  \"sentMessages\": [\n");
        for (int i = 0; i < sentMessages.size(); i++) {
            Message m = sentMessages.get(i);
            sb.append("    {\n");
            sb.append("      \"messageID\": \"").append(escapeJson(m.getMessageID())).append("\",\n");
            sb.append("      \"messageNumber\": ").append(m.getMessageNumber()).append(",\n");
            sb.append("      \"messageHash\": \"").append(escapeJson(m.getMessageHash())).append("\",\n");
            sb.append("      \"recipient\": \"").append(escapeJson(m.getRecipient())).append("\",\n");
            sb.append("      \"messageText\": \"").append(escapeJson(m.getMessageText())).append("\"\n");
            sb.append("    }");
            if (i < sentMessages.size()-1) sb.append(",");
            sb.append("\n");
        }
        sb.append("  ],\n");

        sb.append("  \"storedMessages\": [\n");
        for (int i = 0; i < storedMessages.size(); i++) {
            Message m = storedMessages.get(i);
            sb.append("    {\n");
            sb.append("      \"messageID\": \"").append(escapeJson(m.getMessageID())).append("\",\n");
            sb.append("      \"messageNumber\": ").append(m.getMessageNumber()).append(",\n");
            sb.append("      \"messageHash\": \"").append(escapeJson(m.getMessageHash())).append("\",\n");
            sb.append("      \"recipient\": \"").append(escapeJson(m.getRecipient())).append("\",\n");
            sb.append("      \"messageText\": \"").append(escapeJson(m.getMessageText())).append("\"\n");
            sb.append("    }");
            if (i < storedMessages.size()-1) sb.append(",");
            sb.append("\n");
        }
        sb.append("  ]\n");
        sb.append("}\n");

        try (FileWriter fw = new FileWriter(filename)) {
            fw.write(sb.toString());
            return "Messages stored to " + filename;
        } catch (IOException e) {
            return "Error storing messages: " + e.getMessage();
        }
    }

    // Small helper to escape quotes and backslashes
    private static String escapeJson(String s) {
        if (s == null) return "";
        return s.replace("\\", "\\\\").replace("\"", "\\\"").replace("\n", "\\n");
    }

    // convenience method to generate and return "Message ID generated: <id>"
    public String messageIdGeneratedMessage() {
        return "Message ID generated: " + this.messageID;
    }

    // --------------------
    // 🔹 NEW: Part 3 helper methods (arrays, reports, search, delete)
    // --------------------

    /**
     * Load test data messages (the ones from assignment screenshots).
     * This will populate sent/stored/disregarded arrays and the ids/hashes lists.
     */
    public static void loadTestData() { // 🔹 NEW
        // clear existing lists to avoid duplicates
        sentMessages.clear();
        storedMessages.clear();
        disregardedMessages.clear();
        messageHashes.clear();
        messageIDs.clear();
        globalMessageCounter = 0;

        // Message 1: Sent
        Message m1 = new Message("+27834557896", "Did you get the cake?");
        sentMessages.add(m1);

        // Message 2: Stored
        Message m2 = new Message("+27388884567", "Where are you? You are late! I have asked you to be on time.");
        storedMessages.add(m2);

        // Message 3: Disregarded
        Message m3 = new Message("+27834484567", "Yohoooo, I am at your gate.");
        disregardedMessages.add(m3);

        // Message 4: Sent
        Message m4 = new Message("0838884567", "It is dinner time!");
        sentMessages.add(m4);

        // Message 5: Stored (additional)
        Message m5 = new Message("+27838884567", "Ok, I am leaving without you.");
        storedMessages.add(m5);
    }

    /**
     * Search all sent OR stored messages for a particular recipient and return their messages.
     */
    public static List<Message> searchByRecipient(String recipient) { // 🔹 NEW
        List<Message> results = new ArrayList<>();
        for (Message m : sentMessages) {
            if (m.getRecipient().equals(recipient)) results.add(m);
        }
        for (Message m : storedMessages) {
            if (m.getRecipient().equals(recipient)) results.add(m);
        }
        return results;
    }

    /**
     * Delete a message using its message hash. Returns a human message like the spec.
     */
    public static String deleteByHash(String hash) { // 🔹 NEW
        if (hash == null) return "No hash provided.";
        // find in sentMessages first
        for (int i = 0; i < sentMessages.size(); i++) {
            Message m = sentMessages.get(i);
            if (hash.equals(m.getMessageHash())) {
                sentMessages.remove(i);
                messageHashes.remove(hash);
                messageIDs.remove(m.getMessageID());
                return "Message \"" + m.getMessageText() + "\" successfully deleted.";
            }
        }
        // try stored messages
        for (int i = 0; i < storedMessages.size(); i++) {
            Message m = storedMessages.get(i);
            if (hash.equals(m.getMessageHash())) {
                storedMessages.remove(i);
                messageHashes.remove(hash);
                messageIDs.remove(m.getMessageID());
                return "Message \"" + m.getMessageText() + "\" successfully deleted.";
            }
        }
        return "Message not found.";
    }

    /**
     * Display a report listing full details of all sent messages (hash, recipient, message).
     */
    public static String displayReport() { // 🔹 NEW
        if (sentMessages.isEmpty()) return "No sent messages to report.";
        StringBuilder sb = new StringBuilder();
        sb.append("Sent Messages Report:\n");
        for (Message m : sentMessages) {
            sb.append("Hash: ").append(m.getMessageHash()).append("\n");
            sb.append("Recipient: ").append(m.getRecipient()).append("\n");
            sb.append("Message: ").append(m.getMessageText()).append("\n");
            sb.append("-----\n");
        }
        return sb.toString();
    }

    /**
     * Return the longest message text among sent messages.
     */
    public static String getLongestSentMessage() { // 🔹 NEW
        String longest = "";
        for (Message m : sentMessages) {
            if (m.getMessageText() != null && m.getMessageText().length() > longest.length()) {
                longest = m.getMessageText();
            }
        }
        return longest;
    }

    /**
     * Find a message by messageID and return a formatted string with recipient and message.
     */
    public static String findByMessageID(String id) { // 🔹 NEW
        if (id == null) return "No ID provided.";
        for (Message m : sentMessages) {
            if (id.equals(m.getMessageID())) {
                return "Recipient: " + m.getRecipient() + ", Message: " + m.getMessageText();
            }
        }
        for (Message m : storedMessages) {
            if (id.equals(m.getMessageID())) {
                return "Recipient: " + m.getRecipient() + ", Message: " + m.getMessageText();
            }
        }
        for (Message m : disregardedMessages) {
            if (id.equals(m.getMessageID())) {
                return "Recipient: " + m.getRecipient() + ", Message: " + m.getMessageText();
            }
        }
        return "Message ID not found.";
    }
}
