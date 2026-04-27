import utils.DataProvider;
import utils.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import pageObjects.AuthPage;
import pageObjects.QuestionPage;

public class BaseTest {

    protected WebDriver driver;
    protected AuthPage authPage;
    protected QuestionPage questionnairePage;

    @BeforeMethod
    public void setUp() {
        String browserName = System.getProperty("browser", "CHROME");
        DriverFactory.Browser browser = DriverFactory.Browser.valueOf(browserName.toUpperCase());
        driver = DriverFactory.createDriver(browser);
        driver.get(DataProvider.URL);
        authPage = new AuthPage(driver);
        questionnairePage = new QuestionPage(driver);
    }

    @AfterMethod
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
