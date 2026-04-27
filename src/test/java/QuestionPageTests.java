import utils.DataProvider;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class QuestionPageTests extends BaseTest{

    @BeforeMethod
    @Override
    public void setUp() {
        super.setUp();
        authPage.fillAuthPage(DataProvider.EMAIL, DataProvider.PASSWORD).authButtonClick();
    }

    @Test
    public void allFieldsAddCorrect(){
        questionnairePage
                .fillEmail(DataProvider.getRandomEmail())
                .fillName(DataProvider.getRandomName())
                .chooseGenderWomen()
                .chooseDataCheck11()
                .chooseDataSelect23()
                .clickSubmitButtonWithWait();
        boolean result = questionnairePage.addDataConfirm();
        assertTrue(result);
        assertTrue(questionnairePage.modalWindow());

        assertEquals(questionnairePage.getTextModalWindow(),"Данные добавлены.");
        questionnairePage.clickOkButton();
        assertEquals(questionnairePage.getInputEmail(), questionnairePage.getAddedEmail());
        assertEquals(questionnairePage.getInputName(), questionnairePage.getAddedName());
        assertEquals(questionnairePage.getInputGender(),questionnairePage.getAddedGender());
        assertEquals(questionnairePage.getAddedDataCheck(), "1.1");
        assertEquals(questionnairePage.getAddedDataSelect(), "2.3");
    }

    @Test
    public void allFieldsAddCorrectWithTwoCheckboxes(){
        questionnairePage
                .fillEmail(DataProvider.getRandomEmail())
                .fillName(DataProvider.getRandomName())
                .chooseGenderWomen()
                .chooseDataCheck11()
                .chooseDataCheck12()
                .clickSubmitButtonWithWait();
        boolean result = questionnairePage.addDataConfirm();
        assertTrue(result);
        assertTrue(questionnairePage.modalWindow());
        questionnairePage.clickOkButton();
        assertEquals(questionnairePage.getInputEmail(), questionnairePage.getAddedEmail());
        assertEquals(questionnairePage.getInputName(), questionnairePage.getAddedName());
        assertEquals(questionnairePage.getInputGender(),questionnairePage.getAddedGender());
        assertEquals(questionnairePage.getAddedDataCheck(), "1.1, 1.2");
    }

    @Test
    public void allFieldsAddCorrectWithoutCheckboxes(){
        questionnairePage
                .fillEmail(DataProvider.getRandomEmail())
                .fillName(DataProvider.getRandomName())
                .chooseGenderWomen()
                .chooseDataSelect23()
                .clickSubmitButtonWithWait();
        boolean result = questionnairePage.addDataConfirm();
        assertTrue(result);
        assertTrue(questionnairePage.modalWindow());
        questionnairePage.clickOkButton();
        assertEquals(questionnairePage.getInputEmail(), questionnairePage.getAddedEmail());
        assertEquals(questionnairePage.getInputName(), questionnairePage.getAddedName());
        assertEquals(questionnairePage.getInputGender(),questionnairePage.getAddedGender());
        assertEquals(questionnairePage.getAddedDataSelect(), "2.3");
        assertEquals(questionnairePage.getAddedDataCheck(), "Нет");
    }

    @Test
    public void allFieldsAddCorrectWithoutCheckboxesAndRadio(){
        questionnairePage
                .fillEmail(DataProvider.getRandomEmail())
                .fillName(DataProvider.getRandomName())
                .chooseGenderWomen()
                .clickSubmitButtonWithWait();
        boolean result = questionnairePage.addDataConfirm();
        assertTrue(result);
        assertTrue(questionnairePage.modalWindow());
        questionnairePage.clickOkButton();
        assertEquals(questionnairePage.getInputEmail(), questionnairePage.getAddedEmail());
        assertEquals(questionnairePage.getInputName(), questionnairePage.getAddedName());
        assertEquals(questionnairePage.getInputGender(),questionnairePage.getAddedGender());
        assertEquals(questionnairePage.getAddedDataCheck(), "Нет");
        assertEquals(questionnairePage.getAddedDataSelect(), "");
    }

    @Test
    public void fillFormWithoutEmail(){
        questionnairePage
                .fillEmail(DataProvider.EMPTY_FIELD)
                .fillName(DataProvider.getRandomName())
                .chooseGenderWomen()
                .chooseDataCheck11()
                .chooseDataSelect21()
                .clickSubmitButton();
        boolean result = questionnairePage.emailError();
        assertTrue(result);
    }

    @Test
    public void fillFormWithoutName(){
        questionnairePage
                .fillEmail(DataProvider.getRandomEmail())
                .fillName(DataProvider.EMPTY_FIELD)
                .chooseGenderWomen()
                .chooseDataCheck11()
                .chooseDataSelect23()
                .clickSubmitButton();
        boolean result = questionnairePage.nameError();
        assertTrue(result);
    }

    @Test
    public void fillFormWithWrongEmail(){
        questionnairePage
                .fillEmail(DataProvider.INVALID_EMAIL)
                .fillName(DataProvider.getRandomName())
                .chooseGenderMen()
                .chooseDataCheck12()
                .chooseDataSelect22()
                .clickSubmitButton();
        boolean result = questionnairePage.emailError();
        assertTrue(result);
    }
}
