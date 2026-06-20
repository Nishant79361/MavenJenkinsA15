package learning_webelement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demo_webelement {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://automationwithpiyush.vercel.app/signup.html");
		Thread.sleep(3000);
		
		// Action methods
		
		// 1.Sendkeys()
		WebElement fn = driver.findElement(By.name("firstname"));
		fn.sendKeys("Nishant");
		Thread.sleep(2000);
		
		// 2.clear
		fn.clear();
		Thread.sleep(2000);
		
		// 3.submit()
	//	driver.findElement(By.xpath("//form[id='signUpForm']/button")).click();
	//	Thread.sleep(2000);
		
		// verification/validation/boolean method
		
		// 1.isEnabled()
		
		WebElement ln = driver.findElement(By.name("lastname"));
		boolean status =ln.isEnabled();
		if(status) {
			System.out.println("ln field is enabled...");
			ln.sendKeys("Rajput");
			
		}

		// 2.isDisplayed()
		
		WebElement radioButton= driver.findElement(By.xpath("//label[contains(text(),'Male')]/input"));
		if(radioButton.isDisplayed()) {
			System.out.println("Male radio button is displayed...");
			Thread.sleep(2000);
			radioButton.click();
		}
		
		//3. isselected
		
		if(radioButton.isSelected()) {
			System.out.println("Radio male button is selected...");
		}
	}

}
