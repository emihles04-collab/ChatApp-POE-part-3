package ChatAppPoe;

import java.util.Random;
import java.util.List;

/**
 * This class handles message creation, validation, and storage for the chat application.
 * It generates message IDs, validates recipient numbers, creates message hashes, and stores messages in JSON format.
 * @author emihle
 */
public class Message {
    // Private attributes for message details
    private String messageID;
    private int messageNumber;
    private String recipient;
    private String messageText;
    private String messageHash;
    private boolean isSent;
    private boolean isStored;
    
    // Constructor
    public Message(int messageNumber, String recipient, String messageText) {
        this.messageNumber = messageNumber;
        this.recipient = recipient;
        this.messageText = messageText;
        this.messageID = generateMessageID();
        this.messageHash = createMessageHash();
        this.isSent = false;
        this.isStored = false;
    }
    
    // Method to generate a random 10-digit message ID
    public String generateMessageID() {
        Random rand = new Random();
        long id = 1000000000L + (long)(rand.nextDouble() * 9000000000L);
        return String.valueOf(id);
    }
    
    // Method to check if message ID is valid (exactly 10 characters)
    public boolean checkMessageID() {
        return this.messageID != null && this.messageID.length() == 10;
    }
    
    // Method to validate recipient cell number - REUSE from Login class!
    public boolean checkRecipientCell() {
        // Reuse the regex from Login class for consistency
        String regex = "^\\+27\\d{9}$";
        return this.recipient != null && this.recipient.matches(regex);
    }
    
    // Method to create message hash (00:0:HITHANKS format)
    public String createMessageHash() {
        if (this.messageText == null || this.messageText.isEmpty()) {
            return "00:0:EMPTY";
        }
        
        // Get first 2 digits of message ID
        String idPart = this.messageID.substring(0, 2);
        
        // Get message number
        String numPart = String.valueOf(this.messageNumber);
        
        // Get first and last words - remove any punctuation and quotes
        String cleanText = this.messageText.replaceAll("[\",]", ""); // Remove quotes and commas
        String[] words = cleanText.trim().split("\\s+");
        
        if (words.length == 0) {
            return "00:0:EMPTY";
        }
        
        String firstWord = words[0].toUpperCase();
        String lastWord = words[words.length - 1].toUpperCase();
        
        // Remove any remaining punctuation from words
        firstWord = firstWord.replaceAll("[^A-Z]", "");
        lastWord = lastWord.replaceAll("[^A-Z]", "");
        
        return idPart + ":" + numPart + ":" + firstWord + lastWord;
    }
    
    // Method to store message as JSON - AI Assisted
    // Code generated with assistance from ChatGPT
    // Prompt: "Create a Java method that converts message details to JSON format"
    public String toJSON() {
        StringBuilder json = new StringBuilder();
        json.append("{\n");
        json.append("  \"messageID\": \"").append(messageID).append("\",\n");
        json.append("  \"messageNumber\": ").append(messageNumber).append(",\n");
        json.append("  \"recipient\": \"").append(recipient).append("\",\n");
        json.append("  \"messageText\": \"").append(messageText.replace("\"", "\\\"")).append("\",\n");
        json.append("  \"messageHash\": \"").append(messageHash).append("\",\n");
        json.append("  \"isSent\": ").append(isSent).append(",\n");
        json.append("  \"isStored\": ").append(isStored).append("\n");
        json.append("}");
        return json.toString();
    }
    
    // Method to save all messages to JSON file
    public static String storeMessagesToJSON(List<Message> messages) {
        if (messages == null || messages.isEmpty()) {
            return "[]";
        }
        
        StringBuilder jsonArray = new StringBuilder();
        jsonArray.append("[\n");
        
        for (int i = 0; i < messages.size(); i++) {
            jsonArray.append(messages.get(i).toJSON());
            if (i < messages.size() - 1) {
                jsonArray.append(",");
            }
            jsonArray.append("\n");
        }
        
        jsonArray.append("]");
        return jsonArray.toString();
    }
    
    // Getters for unit testing
    public String getMessageID() { return messageID; }
    public String getRecipient() { return recipient; }
    public String getMessageText() { return messageText; }
    public String getMessageHash() { return messageHash; }
    public int getMessageNumber() { return messageNumber; }
    public boolean isSent() { return isSent; }
    public boolean isStored() { return isStored; }
}