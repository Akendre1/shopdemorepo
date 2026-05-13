package automationtesting.shopdemo;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

public class duplicateemail {

    WebDriver driver;

   
    public void registerTest() throws Exception {

        System.setProperty("webdriver.chrome.driver",
                "C:\\Users\\achyu\\OneDrive\\Desktop\\spring\\shopdemo\\driverresources\\chromedriver.exe");

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://demowebshop.tricentis.com/");

        driver.findElement(By.linkText("Register")).click();

        driver.findElement(By.id("gender-male")).click();
        driver.findElement(By.id("FirstName")).sendKeys("krishna");
        driver.findElement(By.id("LastName")).sendKeys("lord");
        driver.findElement(By.id("Email")).sendKeys("lordkrishna@gmail.com");
        driver.findElement(By.id("Password")).sendKeys("123456");
        driver.findElement(By.id("ConfirmPassword")).sendKeys("123456");

        driver.findElement(By.id("register-button")).click();

        // ⭐ Explicit Wait
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        String error = wait.until(ExpectedConditions.visibilityOfElementLocated( By.cssSelector(".validation-summary-errors"))).getText();

        System.out.println("Error Text = " + error);

        // ⭐ Intentionally Fail for Screenshot
        Assert.assertTrue(error.contains("wrong text"));

    }

    @AfterMethod
    public void getResult(ITestResult result) throws Exception {

        if (result.getStatus() == ITestResult.FAILURE) {

            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

            File dest = new File("C:\\Users\\achyu\\OneDrive\\Desktop\\testscrrenshot"+ result.getName() + ".png");

            FileHandler.copy(src, dest);

            System.out.println("Screenshot Taken");
        }

        driver.quit();
    }
}
