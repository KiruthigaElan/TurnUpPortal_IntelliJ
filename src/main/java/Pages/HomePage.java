package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {
    WebDriver driver;
    public HomePage(WebDriver driver){
        this.driver = driver;
    }
    public void NavigateToTM()
    {

        //Navigate to Time and Material Page
       // WebDriverWait wait = new WebDriverWait(driver, TimeSpan.FromSeconds(3));
        WebElement administrationTab = driver.findElement(By.xpath("//a[contains(text(),'Administration')]"));
        administrationTab.click();

       /* IWebElement tmOption = wait.Until(
                SeleniumExtras.WaitHelpers.ExpectedConditions
                        .ElementToBeClickable(By.XPath("//a[contains(text(),'Time & Materials')]"))
        );
      */
        WebElement tmOption = driver.findElement(By.xpath("//a[contains(text(),'Time & Materials')]"));
        tmOption.click();
    }
}

