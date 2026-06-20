package learning_dropdown;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SingleSelectDropDown {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://automationwithpiyush.vercel.app/signup.html");
		
		WebElement daydd = driver.findElement(By.id("day"));
		Select selday = new Select(daydd);
		
		selday.selectByIndex(1);
		Thread.sleep(2000);
		
		WebElement monthdd = driver.findElement(By.id("month"));
		Select selmonth = new Select(monthdd);
		
		selmonth.selectByIndex(1);
		Thread.sleep(2000);
		
		WebElement yeardd = driver.findElement(By.id("year"));
		Select selyear = new Select(yeardd);
		
		selyear.selectByVisibleText("2004");
		
	    Thread.sleep(3000);
	    driver.quit();
		
		


	}

}
