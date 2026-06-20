package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class class_locators {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://automationwithpiyush.vercel.app/locators.html");
		driver.findElement(By.id("user_login_field")).sendKeys("nishant");
		driver.findElement(By.name("security_passphrase")).sendKeys("nishant123");
		
		Thread.sleep(5000);
        driver.quit();
	}

}
