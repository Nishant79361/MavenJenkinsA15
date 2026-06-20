package methods_of_webdriver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class MethodOfNavigate {

	public static void main(String[] args) throws InterruptedException {
	
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.facebook.com/");
		
		Thread.sleep(1000);
		
		driver.navigate().to("https://www.instagram.com/");
		
		Thread.sleep(500);
		
		driver.navigate().back();
		
		Thread.sleep(500);
		
		driver.navigate().forward();
		
		Thread.sleep(0);
		
		driver.navigate().refresh();
		
		Thread.sleep(3000);
		driver.quit();

	}

}
