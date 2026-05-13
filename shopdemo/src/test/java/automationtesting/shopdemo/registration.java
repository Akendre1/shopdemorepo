package automationtesting.shopdemo;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
@Test
public class registration {

	@Test
	public void registerTest() {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\achyu\\OneDrive\\Desktop\\spring\\shopdemo\\driverresources\\chromedriver.exe");
	ChromeDriver driver = new ChromeDriver();
	driver.get("https://demowebshop.tricentis.com/");
	driver.manage().window().maximize();
	driver.findElement(By.xpath("/html/body/div[4]/div[1]/div[1]/div[2]/div[1]/ul/li[1]/a")).click();
	driver.findElement(By.id("gender-male")).click();
    driver.findElement(By.id("FirstName")).sendKeys("krishna");
    driver.findElement(By.id("LastName")).sendKeys("lord");
    driver.findElement(By.id("Email")).sendKeys("lordkrishna@gmail.com");
    driver.findElement(By.id("Password")).sendKeys("123456");
    driver.findElement(By.id("ConfirmPassword")).sendKeys("123456");
    driver.findElement(By.id("register-button")).click();
   
	}
}

