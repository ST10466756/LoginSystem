import org.junit.Test;
import static org.junit.Assert.*;

public class LoginSystemTest {

    @Test
    public void testValidUsername() {
        assertTrue(LoginSystem.checkUserName("Kyl_1"));
    }

    @Test
    public void testInvalidUsername() {
        assertFalse(LoginSystem.checkUserName("Ky!!!!!!"));
    }

    @Test
    public void testValidPassword() {
        assertTrue(LoginSystem.checkPasswordComplexity("Ch&&sec@ke99!"));
    }

    @Test
    public void testInvalidPassword() {
        assertFalse(LoginSystem.checkPasswordComplexity("password"));
    }

    @Test
    public void testValidCell() {
        assertTrue(LoginSystem.checkCellPhoneNumber("+27838968976"));
    }

    @Test
    public void testInvalidCell() {
        assertFalse(LoginSystem.checkCellPhoneNumber("08966553"));
    }

    @Test
    public void testLoginSuccess() {
        LoginSystem.username = "Kyl_1";
        LoginSystem.password = "Ch&&sec@ke99!";

        assertTrue(LoginSystem.loginUser("Kyl_1", "Ch&&sec@ke99!"));
    }

    @Test
    public void testLoginFail() {
        LoginSystem.username = "Kyl_1";
        LoginSystem.password = "Ch&&sec@ke99!";

        assertFalse(LoginSystem.loginUser("wrong", "wrong"));
    }
}