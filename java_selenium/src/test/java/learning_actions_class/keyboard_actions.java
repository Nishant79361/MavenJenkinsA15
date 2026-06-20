package learning_actions_class;

import java.time.Duration;
import java.util.concurrent.ConcurrentHashMap.KeySetView;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class keyboard_actions {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://www.facebook.com/");
			
		Actions act = new Actions(driver);
		Thread.sleep(3000);
		
		act.sendKeys("admin").perform();
		
		act.keyDown(Keys.CONTROL).perform();
		act.sendKeys("a");
		act.sendKeys("c");
		act.keyUp(Keys.CONTROL);
		
		Thread.sleep(2000);
		
	    act.keyDown(Keys.TAB).perform();
	    act.keyUp(Keys.TAB).perform();
	    
	    Thread.sleep(1000);
	    
	    act.keyDown(Keys.CONTROL).perform();
	    act.sendKeys("v");
	    act.keyUp(Keys.CONTROL);
	    
	    Thread.sleep(3000);
	    driver.quit();
	    
	   }

}
