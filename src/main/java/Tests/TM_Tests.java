package Tests;

import Pages.HomePage;
import Pages.LoginPage;
import Pages.TM_Page;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.*;

import java.util.HashMap;
import java.util.Map;

public class TM_Tests {

    WebDriver driver;

    @BeforeTest
    public void SetUpSets() throws InterruptedException {

        ChromeOptions options = new ChromeOptions();

        Map<String, Object> prefs = new HashMap<>();
        prefs.put("profile.password_manager_leak_detection", false);

        options.setExperimentalOption("prefs", prefs);

        driver = new ChromeDriver(options);

        //Login page object initialization and definition
        LoginPage loginPageobj = new LoginPage(driver);
        loginPageobj.CheckLogin();

        //Home page object initialization and definition
        HomePage homePageobj = new HomePage(driver);
        homePageobj.NavigateToTM();

    }
    @Test
    public void CreateTimeTest() throws InterruptedException {
        //TM page object initilization and definition
        TM_Page tmpageObj = new TM_Page(driver);
        tmpageObj.CreateRecord();

    }
    @AfterTest
    public void CloseTestRun()
    {
        driver.quit();
    }
}
