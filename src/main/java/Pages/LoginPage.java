package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;

import java.awt.*;
import java.util.HashMap;
import java.util.Map;

public class LoginPage{
    WebDriver driver;
    public LoginPage(WebDriver driver){
        this.driver = driver;
    }
    public void CheckLogin() throws InterruptedException {
        //Launching TurnUp Portal
        driver.navigate().to("http://horse.industryconnect.io/");

        //Maximizing the window
        driver.manage().window().maximize();
        Thread.sleep(2000);

        try
        {
            //Identify username textbox and enter valid username
            WebElement userNameTextBox = driver.findElement(By.id("UserName"));
            userNameTextBox.sendKeys("hari");
        }
        catch (Exception ex)
        {
            Assert.fail("Username textbox not located");
        }

        //Identify Password textbox and enter valid Password
        WebElement passwordTextBox = driver.findElement(By.id("Password"));
        passwordTextBox.sendKeys("123123");

        //Identify login button and click on it
        WebElement loginButton = driver.findElement(By.xpath("//*[@id=\"loginForm\"]/form/div[3]/input[1]"));
        loginButton.click();
    }
}

