package ChatAppPoe;

public class Login {
    // Private attributes to store user data after successful registration
    private String username;
    private String password;
    private String cellphone;
    private String firstName;
    private String lastName;

    // Method to check username format
    public boolean checkUserName(String username) {
        // Check if username contains an underscore and is 5 characters or less
        return username.contains("_") && username.length() <= 5;
    }

    // Method to check password complexity
    public boolean checkPasswordComplexity(String password) {
        // Check if password is at least 8 characters long
        if (password.length() < 8) {
            return false;
        }

        // Check if password contains a capital letter
        boolean hasCapital = !password.equals(password.toLowerCase());
        // Check if password contains a digit (number)
        boolean hasNumber = password.matches(".*\\d.*");
        // Check if password contains a special character (non-letter, non-digit, non-space)
        boolean hasSpecial = !password.matches("[A-Za-z0-9 ]*");

        // Return true only if ALL conditions are met
        return hasCapital && hasNumber && hasSpecial;
    }

    // Method to check cellphone number format
    // Regex generated with the assistance of ChatGPT (https://chat.openai.com/)
    // Prompt: "Write a Java regular expression (regex) to validate a South African cell phone number. It must start with the international code '+27' followed by 9 digits, making the total length 11 characters."
    public boolean checkCellPhoneNumber(String cellphone) {
        String regex = "^\\+27\\d{9}$"; // This is the AI-generated code
        return cellphone.matches(regex);
    }

    // Method to register a new user
    public String registerUser(String fName, String lName, String uName, String pWord, String cellNum) {
        // Check each condition and return the appropriate error message
        if (!checkUserName(uName)) {
            return "Username is not correctly formatted, please ensure that your username contains an underscore and is no more than five characters in length.";
        }
        if (!checkPasswordComplexity(pWord)) {
            return "Password is not correctly formatted, please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.";
        }
        if (!checkCellPhoneNumber(cellNum)) {
            return "Cell phone number is incorrectly formatted or does not contain international code.";
        }

        // If all checks pass, save the user details to the attributes
        this.firstName = fName;
        this.lastName = lName;
        this.username = uName;
        this.password = pWord;
        this.cellphone = cellNum;

        // Return success message
        return "Username successfully captured.\nPassword successfully captured.\nCell phone number is successfully added.\nUser registered successfully!";
    }

    // Method to verify login credentials
    public boolean loginUser(String uName, String pWord) {
        // Check if the provided username and password match the stored ones
        // Also check that the stored username is not null (meaning a user is registered)
        if (this.username != null) {
            return this.username.equals(uName) && this.password.equals(pWord);
        } else {
            return false; // No user is registered yet
        }
    }

    // Method to return the login status message
    public String returnLoginStatus(String uName, String pWord) {
        boolean loginSuccess = loginUser(uName, pWord);

        if (loginSuccess) {
            return "Welcome " + firstName + ", " + lastName + " it is great to see you again.";
        } else {
            return "Username or password incorrect, please try again.";
        }
    }

    // MAIN METHOD - For manual testing of your class
    public static void main(String[] args) {
        // 1. Create a new Login object
        Login user1 = new Login();

        // 2. TEST REGISTRATION WITH BAD DATA (Should fail)
        System.out.println("--- Testing Bad Registration ---");
        String regResult = user1.registerUser("Kyle", "Smith", "kyle!!!!!!!", "password", "08966553");
        System.out.println(regResult); // This should print an error about the username

        // 3. TEST REGISTRATION WITH GOOD DATA (Should pass)
        System.out.println("\n--- Testing Good Registration ---");
        regResult = user1.registerUser("Kyle", "Smith", "KyL_1", "Ch&&sec@ke99!", "+27838968976");
        System.out.println(regResult); // This should show all success messages

        // 4. TEST FAILED LOGIN
        System.out.println("\n--- Testing Failed Login ---");
        String loginStatus = user1.returnLoginStatus("WrongUser", "WrongPass");
        System.out.println(loginStatus); // Should print "Username or password incorrect..."

        // 5. TEST SUCCESSFUL LOGIN
        System.out.println("\n--- Testing Successful Login ---");
        loginStatus = user1.returnLoginStatus("KyL_1", "Ch&&sec@ke99!");
        System.out.println(loginStatus); // Should print "Welcome Kyle, Smith..."
    }
}