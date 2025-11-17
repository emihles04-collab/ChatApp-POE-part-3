package ChatAppPoe;

import javax.swing.JOptionPane;
import java.util.ArrayList;
import java.util.List;

/**
 * Main chat application class that handles the menu system and message sending
 * @author emihle
 */
public class ChatApplication {
    private List<Message> messages;
    private int totalMessagesSent;
    private MessageManager messageManager;
    
    public ChatApplication() {
        this.messages = new ArrayList<>();
        this.totalMessagesSent = 0;
        this.messageManager = new MessageManager();
    }
    
    // Main method to start the application
    public void start() {
        // Display welcome message
        JOptionPane.showMessageDialog(null, "Welcome to QuickChat.");
        
        // Main application loop
        boolean running = true;
        while (running) {
            // Display menu options
            String menu = "Please choose an option:\n" +
                         "1) Send Messages\n" +
                         "2) Message Reports & Search\n" +
                         "3) Save messages to JSON\n" +
                         "4) Quit";
            
            String choice = JOptionPane.showInputDialog(menu);
            
            if (choice == null) {
                // User clicked cancel or X
                break;
            }
            
            switch (choice.trim()) {
                case "1":
                    sendMessages();
                    break;
                case "2":
                    showMessageReports();
                    break;
                case "3":
                    saveMessagesToJSON();
                    break;
                case "4":
                    running = false;
                    JOptionPane.showMessageDialog(null, "Thank you for using QuickChat. Goodbye!");
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Invalid option. Please choose 1, 2, 3, or 4.");
            }
        }
    }
    
    // Method to handle sending multiple messages
    private void sendMessages() {
        try {
            // Ask how many messages to send
            String numInput = JOptionPane.showInputDialog("How many messages would you like to send?");
            if (numInput == null) return; // User cancelled
            
            int numMessages = Integer.parseInt(numInput.trim());
            
            // For loop to create the specified number of messages
            for (int i = 1; i <= numMessages; i++) {
                createAndSendMessage(i);
            }
            
            // Show total messages sent
            JOptionPane.showMessageDialog(null, 
                "All messages processed!\nTotal messages sent: " + totalMessagesSent);
                
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Please enter a valid number.");
        }
    }
    
    // Method to create and handle a single message
    private void createAndSendMessage(int messageNumber) {
        // Get recipient number
        String recipient = JOptionPane.showInputDialog(
            "Enter recipient cell number for message " + messageNumber + ":\n" +
            "Format: +27831234567");
        if (recipient == null) return; // User cancelled
        
        // Get message text
        String messageText = JOptionPane.showInputDialog(
            "Enter your message (max 250 characters):");
        if (messageText == null) return; // User cancelled
        
        // Validate message length
        if (messageText.length() > 250) {
            JOptionPane.showMessageDialog(null, 
                "Please enter a message of less than 250 characters.");
            return;
        }
        
        // Create message object
        Message message = new Message(messageNumber, recipient, messageText);
        
        // Validate recipient number
        if (!message.checkRecipientCell()) {
            JOptionPane.showMessageDialog(null, 
                "Cell phone number is incorrectly formatted or does not contain international code.");
            return;
        }
        
        // Ask user what to do with the message
        String[] options = {"Send Message", "Disregard Message", "Store Message to send later"};
        int action = JOptionPane.showOptionDialog(null,
            "Message ready!\nWhat would you like to do?",
            "Message Action",
            JOptionPane.DEFAULT_OPTION,
            JOptionPane.QUESTION_MESSAGE,
            null,
            options,
            options[0]);
        
            // Handle user choice
        switch (action) {
            case 0: // Send
                totalMessagesSent++;
                message = new Message(messageNumber, recipient, messageText); // Refresh to get new hash
                displayMessageDetails(message);
                messages.add(message);
                messageManager.addSentMessage(message);  // <-- ADD THIS LINE
                JOptionPane.showMessageDialog(null, "Message successfully sent.");
                break;
            case 1: // Disregard
                messageManager.addDisregardedMessage(message);  // <-- ADD THIS LINE
                JOptionPane.showMessageDialog(null, "Message disregarded and not saved.");
                break;
            case 2: // Store
                messages.add(message);
                messageManager.addStoredMessage(message);  // <-- ADD THIS LINE
                JOptionPane.showMessageDialog(null, "Message successfully stored.");
                break;
            default: // Cancelled
                break;
        }
    }
    
    // Method to display message reports and search options
    private void showMessageReports() {
        boolean inReportsMenu = true;
        while (inReportsMenu) {
            String reportsMenu = "MESSAGE REPORTS & SEARCH:\n" +
                                "a) Show all sent messages\n" +
                                "b) Find longest message\n" +
                                "c) Search by Message ID\n" +
                                "d) Search by Recipient\n" +
                                "f) Delete message by Hash\n" +
                                "g) Display full report\n" +
                                "h) Load from JSON\n" +
                                "e) Back to main menu";
            
            String choice = JOptionPane.showInputDialog(reportsMenu);
            
            if (choice == null) {
                break;
            }
            
            switch (choice.trim().toLowerCase()) {
                case "a":
                    String allMessages = messageManager.displayAllSentMessages();
                    JOptionPane.showMessageDialog(null, allMessages);
                    break;
                case "b":
                    String longest = messageManager.findLongestMessage();
                    JOptionPane.showMessageDialog(null, longest);
                    break;
                case "c":
                    String searchID = JOptionPane.showInputDialog("Enter Message ID to search:");
                    if (searchID != null) {
                        String result = messageManager.searchByMessageID(searchID.trim());
                        JOptionPane.showMessageDialog(null, result);
                    }
                    break;
                case "d":
                    String searchRecipient = JOptionPane.showInputDialog("Enter recipient number to search:");
                    if (searchRecipient != null) {
                        String result = messageManager.searchByRecipient(searchRecipient.trim());
                        JOptionPane.showMessageDialog(null, result);
                    }
                    break;
                case "f":
                    String deleteHash = JOptionPane.showInputDialog("Enter Message Hash to delete:");
                    if (deleteHash != null) {
                        String result = messageManager.deleteMessageByHash(deleteHash.trim());
                        JOptionPane.showMessageDialog(null, result);
                    }
                    break;
                case "g":
                    String report = messageManager.displayFullReport();
                    JOptionPane.showMessageDialog(null, report);
                    break;
                case "h":
                    String jsonInput = JOptionPane.showInputDialog("Paste JSON data to load messages:");
                    if (jsonInput != null) {
                        String result = messageManager.loadMessagesFromJSON(jsonInput.trim());
                        JOptionPane.showMessageDialog(null, result);
                    }
                    break;
                case "e":
                    inReportsMenu = false;
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Invalid option. Please choose a, b, c, d, f, g, h, or e.");
            }
        }
    }
    
    // Method to display message details
    private void displayMessageDetails(Message message) {
        String details = "Message Details:\n" +
                        "Message ID: " + message.getMessageID() + "\n" +
                        "Message Hash: " + message.getMessageHash() + "\n" +
                        "Recipient: " + message.getRecipient() + "\n" +
                        "Message: " + message.getMessageText();
        
        JOptionPane.showMessageDialog(null, details);
    }
    
    // Method to save messages to JSON file
    private void saveMessagesToJSON() {
        if (messages.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No messages to save.");
            return;
        }
        
        String jsonData = Message.storeMessagesToJSON(messages);
        
        // For now, we'll just show the JSON in a dialog
        // In a real application, you would save this to a file
        JOptionPane.showMessageDialog(null, 
            "Messages saved as JSON:\n\n" + jsonData +
            "\n\n(In a full implementation, this would be saved to a file)");
    }
    
    // Main method to run the application
    public static void main(String[] args) {
        ChatApplication app = new ChatApplication();
        app.start();
    }
}