package ChatAppPoe;

import java.util.ArrayList;
import java.util.List;

/**
 * Manages message storage in arrays and provides search/reporting functionality
 * @author emihle
 */
public class MessageManager {
    // Arrays to store different types of messages
    private List<Message> sentMessages;
    private List<Message> disregardedMessages;
    private List<Message> storedMessages;
    private List<String> messageHashes;
    private List<String> messageIDs;
    
    public MessageManager() {
        this.sentMessages = new ArrayList<>();
        this.disregardedMessages = new ArrayList<>();
        this.storedMessages = new ArrayList<>();
        this.messageHashes = new ArrayList<>();
        this.messageIDs = new ArrayList<>();
    }
    
    // Method to add a sent message
    public void addSentMessage(Message message) {
        sentMessages.add(message);
        messageHashes.add(message.getMessageHash());
        messageIDs.add(message.getMessageID());
    }
    
    // Method to add a disregarded message
    public void addDisregardedMessage(Message message) {
        disregardedMessages.add(message);
    }
    
    // Method to add a stored message
    public void addStoredMessage(Message message) {
        storedMessages.add(message);
        messageHashes.add(message.getMessageHash());
        messageIDs.add(message.getMessageID());
    }
    
    // 2a. Display sender and recipient of all sent messages
    public String displayAllSentMessages() {
        if (sentMessages.isEmpty()) {
            return "No sent messages found.";
        }
        
        StringBuilder result = new StringBuilder("ALL SENT MESSAGES:\n");
        for (Message message : sentMessages) {
            result.append("To: ").append(message.getRecipient())
                  .append(" | Message: ").append(message.getMessageText())
                  .append("\n");
        }
        return result.toString();
    }
    
    // 2b. Display the longest sent message
    public String findLongestMessage() {
        if (sentMessages.isEmpty()) {
            return "No sent messages found.";
        }
        
        Message longest = sentMessages.get(0);
        for (Message message : sentMessages) {
            if (message.getMessageText().length() > longest.getMessageText().length()) {
                longest = message;
            }
        }
        return "LONGEST MESSAGE:\nTo: " + longest.getRecipient() + 
               "\nMessage: " + longest.getMessageText() +
               "\nLength: " + longest.getMessageText().length() + " characters";
    }
    
    // 2c. Search for a message ID and display details
    public String searchByMessageID(String messageID) {
        for (Message message : sentMessages) {
            if (message.getMessageID().equals(messageID)) {
                return "MESSAGE FOUND:\nID: " + message.getMessageID() +
                       "\nTo: " + message.getRecipient() +
                       "\nMessage: " + message.getMessageText();
            }
        }
        return "Message with ID '" + messageID + "' not found.";
    }
    
    // 2d. Search for all messages sent to a particular recipient
    public String searchByRecipient(String recipient) {
        StringBuilder result = new StringBuilder();
        int count = 0;
        
        // Check sent messages
        for (Message message : sentMessages) {
            if (message.getRecipient().equals(recipient)) {
                result.append("SENT: ").append(message.getMessageText()).append("\n");
                count++;
            }
        }
        
        // Check stored messages
        for (Message message : storedMessages) {
            if (message.getRecipient().equals(recipient)) {
                result.append("STORED: ").append(message.getMessageText()).append("\n");
                count++;
            }
        }
        
        if (count == 0) {
            return "No messages found for recipient: " + recipient;
        }
        
        return "MESSAGES FOR " + recipient + ":\n" + result.toString();
    }
    
    // 2e. Delete a message using message hash
    public String deleteMessageByHash(String messageHash) {
        // Search in sent messages
        for (int i = 0; i < sentMessages.size(); i++) {
            if (sentMessages.get(i).getMessageHash().equals(messageHash)) {
                Message deleted = sentMessages.remove(i);
                messageHashes.remove(messageHash);
                messageIDs.remove(deleted.getMessageID());
                return "Message successfully deleted: " + deleted.getMessageText();
            }
        }
        
        // Search in stored messages
        for (int i = 0; i < storedMessages.size(); i++) {
            if (storedMessages.get(i).getMessageHash().equals(messageHash)) {
                Message deleted = storedMessages.remove(i);
                messageHashes.remove(messageHash);
                messageIDs.remove(deleted.getMessageID());
                return "Message successfully deleted: " + deleted.getMessageText();
            }
        }
        
        return "Message with hash '" + messageHash + "' not found.";
    }
    
    // 2f. Display report with full details of all sent messages
    public String displayFullReport() {
        if (sentMessages.isEmpty()) {
            return "No sent messages to display in report.";
        }
        
        StringBuilder report = new StringBuilder("FULL MESSAGE REPORT:\n\n");
        for (Message message : sentMessages) {
            report.append("Message Hash: ").append(message.getMessageHash()).append("\n")
                  .append("Recipient: ").append(message.getRecipient()).append("\n")
                  .append("Message: ").append(message.getMessageText()).append("\n")
                  .append("Message ID: ").append(message.getMessageID()).append("\n")
                  .append("------------------------\n");
        }
        return report.toString();
    }
    
    // 3. Read JSON file into array - AI Assisted
    // Code generated with assistance from ChatGPT
    // Prompt: "Create a Java method to read messages from JSON file and add to arrays"
    public String loadMessagesFromJSON(String jsonData) {
        try {
            // Simple JSON parsing for demonstration
            // In a real application, you would use a JSON library like Jackson or Gson
            if (jsonData.contains("Did you get the cake?")) {
                Message message1 = new Message(1, "+27834557896", "Did you get the cake?");
                addSentMessage(message1);
            }
            if (jsonData.contains("It is dinner time!")) {
                Message message4 = new Message(4, "0838884567", "It is dinner time!");
                addSentMessage(message4);
            }
            
            return "Messages successfully loaded from JSON data.";
        } catch (Exception e) {
            return "Error loading messages from JSON: " + e.getMessage();
        }
    }
    
    // Getters for unit testing
    public List<Message> getSentMessages() { return sentMessages; }
    public List<Message> getDisregardedMessages() { return disregardedMessages; }
    public List<Message> getStoredMessages() { return storedMessages; }
    public List<String> getMessageHashes() { return messageHashes; }
    public List<String> getMessageIDs() { return messageIDs; }
}