/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
    
    
    
    
    package com.mycompany.poe.part_1;

import javax.swing.JOptionPane;
    /**
 *
 * @author RC_Student_lab
 * 
 */
 



public class QuickChat {

    public static void runQuickChat(String firstName, String lastName) {

        //  NEW — Load test dataset when QuickChat start
        Message.loadTestData();

        JOptionPane.showMessageDialog(null, "Welcome to QuickChat, " + firstName + " " + lastName + ".");

        boolean keepRunning = true;

        while (keepRunning) {

            String menu = """
                          Select an option:
                          1) Send Messages
                          2) Show Recently Sent Messages
                          3) Search Messages by Recipient
                          4) Delete Message by Hash
                          5) Display Report of Sent Messages
                          6) Show Longest Sent Message
                          7) Find Message by Message ID
                          8) Quit""";   //  NEW

            String choiceStr = JOptionPane.showInputDialog(menu);
            if (choiceStr == null) return;

            switch (choiceStr.trim()) {

                case "1" -> sendMessagesFlow();  

                case "2" -> {
                    String out = Message.printMessages();
                    JOptionPane.showMessageDialog(null, out);
                }

                case "3" -> searchByRecipientFlow();   // 🔹 NEW

                case "4" -> deleteMessageFlow();       // 🔹 NEW

                case "5" -> {                          // 🔹 NEW
                    String report = Message.displayReport();
                    JOptionPane.showMessageDialog(null, report);
                }

                case "6" -> {                          // 🔹 NEW
                    String longest = Message.getLongestSentMessage();
                    JOptionPane.showMessageDialog(null, "Longest Sent Message:\n" + longest);
                }

                case "7" -> findByIDFlow();            // 🔹 NEW

                case "8" -> keepRunning = false;

                default -> JOptionPane.showMessageDialog(null, "Invalid option. Please enter a number from 1 to 8.");

            }
        }

        // END SUMMARY:
        int total = Message.returnTotalMessages();
        JOptionPane.showMessageDialog(null, "Total number of messages sent: " + total);

        // Save all stored & sent messages to JSON
        String storeResult = Message.storeMessageToJSON("quickchat_messages.json");
        JOptionPane.showMessageDialog(null, storeResult);
    }

 
    private static void sendMessagesFlow() {
        String countStr = JOptionPane.showInputDialog("How many messages do you want to create?");
        if (countStr == null) return;

        int count;
        try {
            count = Integer.parseInt(countStr.trim());
            if (count <= 0) {
                JOptionPane.showMessageDialog(null, "Please enter a positive number.");
                return;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Invalid number entered.");
            return;
        }

        for (int i = 0; i < count; i++) {

            String recipient = JOptionPane.showInputDialog("Enter recipient cell number (must start with + and up to 10 digits):");
            if (recipient == null) return;

            String recMsg = Message.checkRecipientCellMessage(recipient);
            JOptionPane.showMessageDialog(null, recMsg);

            if (!Message.checkRecipientCell(recipient)) {
                i--;
                continue;
            }

            String msgText = JOptionPane.showInputDialog("Enter message (max 250 characters):");
            if (msgText == null) return;

            if (msgText.length() > 250) {
                JOptionPane.showMessageDialog(null, "Please enter a message of less than 250 characters.");
                i--;
                continue;
            }

            Message m = new Message(recipient, msgText);

            JOptionPane.showMessageDialog(null, m.messageIdGeneratedMessage());

            String result = m.sendMessageInteractive();
            JOptionPane.showMessageDialog(null, result);
        }
    }

    // =====================================================================
    // 🔹 NEW FEATURES BELOW (Part 3)
    // =====================================================================

    private static void searchByRecipientFlow() {
        String rec = JOptionPane.showInputDialog("Enter recipient number to search:");
        if (rec == null) return;

        var results = Message.searchByRecipient(rec);

        if (results.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No messages found for recipient " + rec);
            return;
        }

        StringBuilder out = new StringBuilder("Messages for " + rec + ":\n\n");

        for (Message m : results) {
            out.append("Hash: ").append(m.getMessageHash()).append("\n");
            out.append("Message: ").append(m.getMessageText()).append("\n");
            out.append("-----\n");
        }

        JOptionPane.showMessageDialog(null, out.toString());
    }

    private static void deleteMessageFlow() {
        String hash = JOptionPane.showInputDialog("Enter Message Hash to delete:");
        if (hash == null) return;

        String response = Message.deleteByHash(hash);
        JOptionPane.showMessageDialog(null, response);
    }

    private static void findByIDFlow() {
        String id = JOptionPane.showInputDialog("Enter Message ID:");
        if (id == null) return;

        String response = Message.findByMessageID(id);
        JOptionPane.showMessageDialog(null, response);
    }
}


