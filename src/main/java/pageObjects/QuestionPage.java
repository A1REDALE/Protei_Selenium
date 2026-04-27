package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class QuestionPage {

    WebDriver driver;

    @FindBy(xpath = ".//*[@id='dataEmail']")
    private WebElement inputEmail;

    @FindBy(xpath = ".//*[@id='dataName']")
    private WebElement inputName;

    @FindBy(xpath = ".//*[@id='dataGender']")
    private WebElement chooseGender;

    @FindBy(xpath = ".//*[@id='dataCheck11']")
    private WebElement dataCheck11;

    @FindBy(xpath = ".//*[@id='dataCheck12']")
    private WebElement dataCheck12;

    @FindBy(xpath = ".//*[@id='dataSelect21']")
    private WebElement dataSelect21;

    @FindBy(xpath = ".//*[@id='dataSelect22']")
    private WebElement dataSelect22;

    @FindBy(xpath = ".//*[@id='dataSelect23']")
    private WebElement dataSelect23;

    @FindBy(xpath = ".//*[@id='dataSend']")
    private WebElement submitButton;

    @FindBy(css = ".uk-margin.uk-modal-content")
    private WebElement addDataConfirm;

    @FindBy(css = ".uk-modal-close")
    private WebElement okButton;

    @FindBy(xpath = ".//*[@id='emailFormatError']")
    private WebElement emailError;

    @FindBy(xpath = ".//*[@id='blankNameError']")
    private WebElement nameError;

    @FindBy(xpath = ".//*[@class='uk-modal-dialog']")
    private WebElement modalWindow;

    public QuestionPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public QuestionPage fillEmail(String email) {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.elementToBeClickable(inputEmail));
        inputEmail.sendKeys(email);
        return this;
    }

    public String getInputEmail() {
        return inputEmail.getAttribute("value");
    }

    public QuestionPage fillName(String name) {
        inputName.sendKeys(name);
        return this;
    }

    public String getInputName() {
        return inputName.getAttribute("value");
    }

    public QuestionPage chooseGenderMen() {
        chooseGender.click();
        return this;
    }

    public QuestionPage chooseGenderWomen() {
        chooseGender.sendKeys(Keys.DOWN);
        return this;
    }

    public String getInputGender() {
        return chooseGender.getAttribute("value");
    }

    public QuestionPage chooseDataCheck11() {
        dataCheck11.click();
        return this;
    }

    public QuestionPage chooseDataCheck12() {
        dataCheck12.click();
        return this;
    }

    public QuestionPage chooseDataSelect21() {
        dataSelect21.click();
        return this;
    }

    public QuestionPage chooseDataSelect22() {
        dataSelect22.click();
        return this;
    }

    public QuestionPage chooseDataSelect23() {
        dataSelect23.click();
        return this;
    }

    public QuestionPage clickSubmitButton() {
        submitButton.click();
        return this;
    }

    public QuestionPage clickSubmitButtonWithWait() {
        submitButton.click();
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".uk-margin.uk-modal-content")));
        return this;
    }

    public QuestionPage clickOkButton() {
        okButton.click();
        return this;
    }

    public String getAddedEmail() {
        return driver.findElement(By.xpath(".//*[@id='dataTable']/tbody/tr/td[1]")).getText();
    }

    public String getAddedName() {
        return driver.findElement(By.xpath(".//*[@id='dataTable']/tbody/tr/td[2]")).getText();
    }

    public String getAddedGender() {
        return driver.findElement(By.xpath(".//*[@id='dataTable']/tbody/tr/td[3]")).getText();
    }

    public String getAddedDataCheck() {
        return driver.findElement(By.xpath(".//*[@id='dataTable']/tbody/tr/td[4]")).getText();
    }

    public String getAddedDataSelect() {
        return driver.findElement(By.xpath(".//*[@id='dataTable']/tbody/tr/td[5]")).getText();
    }

    public boolean addDataConfirm() {
        return addDataConfirm.isDisplayed();
    }

    public boolean emailError() {
        return emailError.isDisplayed();
    }

    public boolean nameError() {
        return nameError.isDisplayed();
    }

    public boolean modalWindow() {
        return modalWindow.isDisplayed();
    }

    public String getTextModalWindow() {
        WebElement el = driver.findElement(By.cssSelector(".uk-modal-dialog .uk-modal-content"));
        return el.getAttribute("textContent").trim();
    }
}