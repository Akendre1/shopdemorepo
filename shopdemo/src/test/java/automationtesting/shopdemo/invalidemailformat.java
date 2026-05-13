package automationtesting.shopdemo;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class invalidemailformat {
	
   
	public void invalidemail() {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\achyu\\OneDrive\\Desktop\\spring\\mousehoveraction\\driverresources\\chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.linkText("Register")).click();

        driver.findElement(By.id("gender-male")).click();
        driver.findElement(By.id("FirstName")).sendKeys("krishna");
        driver.findElement(By.id("LastName")).sendKeys("lord");
        driver.findElement(By.id("Email")).sendKeys("lordkrishnagmail.com");
        driver.findElement(By.id("Password")).sendKeys("123456");
        driver.findElement(By.id("ConfirmPassword")).sendKeys("123456");

        driver.findElement(By.id("register-button")).click();

	}
}
