package ChatAppPoe;

import org.junit.Test;
import static org.junit.Assert.*;

public class LoginTest {
    
    public LoginTest() {
    }
    
    // ===== TESTS FOR checkUserName() =====
    // Test: Username is correctly formatted
    @Test
    public void testCheckUserNameCorrect() {
        Login instance = new Login();
        boolean expResult = true;
        boolean result = instance.checkUserName("KyL_1"); // Test Data from assignment
        assertEquals("Username with underscore and 5 chars should be valid", expResult, result);
    }
    // Test: Username is incorrectly formatted
    @Test
    public void testCheckUserNameIncorrect() {
        Login instance = new Login();
        boolean expResult = false;
        boolean result = instance.checkUserName("kyle!!!!!!!"); // Test Data from assignment
        assertEquals("Username without underscore or >5 chars should be invalid", expResult, result);
    }

    // ===== TESTS FOR checkPasswordComplexity() =====
    // Test: Password meets complexity requirements
    @Test
    public void testCheckPasswordComplexityCorrect() {
        Login instance = new Login();
        boolean expResult = true;
        boolean result = instance.checkPasswordComplexity("Ch&&sec@ke99!"); // Test Data from assignment
        assertEquals("Complex password with cap, number, special char, and length>=8 should be valid", expResult, result);
    }
    // Test: Password does not meet complexity requirements
    @Test
    public void testCheckPasswordComplexityIncorrect() {
        Login instance = new Login();
        boolean expResult = false;
        boolean result = instance.checkPasswordComplexity("password"); // Test Data from assignment
        assertEquals("Simple password should be invalid", expResult, result);
    }

    // ===== TESTS FOR checkCellPhoneNumber() =====
    // Test: Cell phone is correctly formatted
    @Test
    public void testCheckCellPhoneNumberCorrect() {
        Login instance = new Login();
        boolean expResult = true;
        boolean result = instance.checkCellPhoneNumber("+27838968976"); // Test Data from assignment
        assertEquals("SA number with +27 and 9 digits should be valid", expResult, result);
    }
    // Test: Cell phone number is incorrectly formatted
    @Test
    public void testCheckCellPhoneNumberIncorrect() {
        Login instance = new Login();
        boolean expResult = false;
        boolean result = instance.checkCellPhoneNumber("08966553"); // Test Data from assignment
        assertEquals("Number without international code should be invalid", expResult, result);
    }

    // ===== TESTS FOR registerUser() - These test the MESSAGES (assertEquals) =====
    // Test: registerUser() returns correct message for BAD username
    @Test
    public void testRegisterUserBadUsername() {
        Login instance = new Login();
        // Trying to register with a bad username but good other data
        String result = instance.registerUser("Kyle", "Smith", "kyle!!!!!!!", "Ch&&sec@ke99!", "+27838968976");
        String expResult = "Username is not correctly formatted, please ensure that your username contains an underscore and is no more than five characters in length.";
        assertEquals("Should return username error message", expResult, result);
    }
    // Test: registerUser() returns correct message for BAD password
    @Test
    public void testRegisterUserBadPassword() {
        Login instance = new Login();
        // Trying to register with a bad password but good other data
        String result = instance.registerUser("Kyle", "Smith", "KyL_1", "password", "+27838968976");
        String expResult = "Password is not correctly formatted, please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.";
        assertEquals("Should return password error message", expResult, result);
    }
    // Test: registerUser() returns correct message for BAD cellphone
    @Test
    public void testRegisterUserBadCellphone() {
        Login instance = new Login();
        // Trying to register with a bad cellphone but good other data
        String result = instance.registerUser("Kyle", "Smith", "KyL_1", "Ch&&sec@ke99!", "08966553");
        String expResult = "Cell phone number is incorrectly formatted or does not contain international code.";
        assertEquals("Should return cellphone error message", expResult, result);
    }
    // Test: registerUser() returns success message for GOOD data
    @Test
    public void testRegisterUserSuccess() {
        Login instance = new Login();
        // Registering with all good data
        String result = instance.registerUser("Kyle", "Smith", "KyL_1", "Ch&&sec@ke99!", "+27838968976");
        // We check if the result CONTAINS the success messages
        assertTrue("Should return a success message", result.contains("successfully captured"));
    }

    // ===== TESTS FOR loginUser() =====
    // Test: Login Successful (assertTrue)
    @Test
    public void testLoginUserSuccess() {
        Login instance = new Login();
        // First, register a user to create stored credentials
        instance.registerUser("Kyle", "Smith", "KyL_1", "Ch&&sec@ke99!", "+27838968976");
        // Now test login with the correct credentials
        boolean result = instance.loginUser("KyL_1", "Ch&&sec@ke99!");
        assertTrue("Login with correct credentials should return true", result);
    }
    // Test: Login Failed (assertFalse)
    @Test
    public void testLoginUserFailure() {
        Login instance = new Login();
        // First, register a user
        instance.registerUser("Kyle", "Smith", "KyL_1", "Ch&&sec@ke99!", "+27838968976");
        // Now test login with INCORRECT credentials
        boolean result = instance.loginUser("WrongUser", "WrongPass");
        assertFalse("Login with incorrect credentials should return false", result);
    }

    // ===== TESTS FOR returnLoginStatus() =====
    // Test: returnLoginStatus() for successful login
    @Test
    public void testReturnLoginStatusSuccess() {
        Login instance = new Login();
        instance.registerUser("Kyle", "Smith", "KyL_1", "Ch&&sec@ke99!", "+27838968976");
        String result = instance.returnLoginStatus("KyL_1", "Ch&&sec@ke99!");
        String expResult = "Welcome Kyle, Smith it is great to see you again.";
        assertEquals("Should return the welcome message", expResult, result);
    }
    // Test: returnLoginStatus() for failed login
    @Test
    public void testReturnLoginStatusFailure() {
        Login instance = new Login();
        instance.registerUser("Kyle", "Smith", "KyL_1", "Ch&&sec@ke99!", "+27838968976");
        String result = instance.returnLoginStatus("WrongUser", "WrongPass");
        String expResult = "Username or password incorrect, please try again.";
        assertEquals("Should return the login failed message", expResult, result);
    } 
}
