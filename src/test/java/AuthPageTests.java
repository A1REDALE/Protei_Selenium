import utils.DataProvider;
import org.testng.annotations.*;

import static org.testng.Assert.*;

public class AuthPageTests extends BaseTest{


    @Test
    public void authWithCorrectFields() {
        authPage.fillAuthPage(utils.DataProvider.EMAIL, utils.DataProvider.PASSWORD).authButtonClick();
        boolean result = authPage.authSuccess();
        assertTrue(result);
    }

    @Test
    public void AuthWithoutEmail(){
        authPage.fillAuthPage(utils.DataProvider.EMPTY_FIELD, utils.DataProvider.PASSWORD).authButtonClick();
        boolean result = authPage.authSuccess();
        assertFalse(result);
    }

    @Test
    public void AuthWithoutPassword(){
        authPage.fillAuthPage(utils.DataProvider.EMAIL, utils.DataProvider.EMPTY_FIELD).authButtonClick();
        boolean result = authPage.authSuccess();
        assertFalse(result);
    }

    @Test
    public void AuthWithEmptyFields(){
        authPage.fillAuthPage(utils.DataProvider.EMPTY_FIELD, utils.DataProvider.EMPTY_FIELD).authButtonClick();
        boolean result = authPage.authSuccess();
        assertFalse(result);
    }

    @Test
    public void AuthWithWrongEmail() {
        authPage.fillAuthPage(utils.DataProvider.INVALID_EMAIL, utils.DataProvider.PASSWORD)
                .authButtonClick();
        boolean result = authPage.authSuccess();
        assertFalse(result);
    }

    @Test
    public void AuthWithWrongPassword() {
        authPage.fillAuthPage(utils.DataProvider.EMAIL, utils.DataProvider.getRandomPassword())
                .authButtonClick();
        boolean result = authPage.authSuccess();
        assertFalse(result);
    }

    @Test
    public void AuthWithWrongPasswordAndEmail() {
        authPage.fillAuthPage(utils.DataProvider.INVALID_EMAIL, DataProvider.getRandomPassword())
                .authButtonClick();
        boolean result = authPage.authSuccess();
        assertFalse(result);
    }
}
