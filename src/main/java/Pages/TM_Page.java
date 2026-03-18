package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class TM_Page {
    WebDriver driver;
    public TM_Page(WebDriver driver){
        this.driver=driver;
    }
    public void CreateRecord() throws InterruptedException {
        //Click on create button
        WebElement createNewRecord = driver.findElement(By.xpath("/html[1]/body[1]/div[4]/p[1]/a[1]"));
        createNewRecord.click();

        //Select time from dropdown
        WebElement clickTime = driver.findElement(By.xpath("/html[1]/body[1]/div[4]/form[1]/div[1]/div[1]/div[1]/span[1]/span[1]/span[1]"));
        clickTime.click();

        Thread.sleep(2000);
        WebElement selectTime = driver.findElement(By.xpath("/html[1]/body[1]/div[5]/div[1]/ul[1]/li[2]"));
        selectTime.click();

        //Type Code into code textbox
        WebElement codeTextBox = driver.findElement(By.id("Code"));
        codeTextBox.sendKeys("TA Feb");

        //Type Description into Description textbox
        WebElement descriptionTextBox = driver.findElement(By.id("Description"));
        descriptionTextBox.sendKeys("TA Feb 2026 Program");
        Thread.sleep(1000);

        //Type Price into Price textbox
        WebElement priceTextBoxOverLap = driver.findElement(By.xpath("//*[@id=\"TimeMaterialEditForm\"]/div/div[4]/div/span[1]/span/input[1]"));
        priceTextBoxOverLap.click();

        WebElement enterPrice = driver.findElement(By.id("Price"));
        enterPrice.sendKeys("1000");
        Thread.sleep(2000);

        //Click on save button
        WebElement saveButton = driver.findElement(By.id("SaveButton"));
        saveButton.click();
        Thread.sleep(2000);

        //Navigate to last page to check if the record has been created
        WebElement goToLastPage = driver.findElement(By.xpath("/html[1]/body[1]/div[4]/div[1]/div[1]/div[4]/a[4]/span[1]"));
        goToLastPage.click();
        Thread.sleep(2000);
    }
}
