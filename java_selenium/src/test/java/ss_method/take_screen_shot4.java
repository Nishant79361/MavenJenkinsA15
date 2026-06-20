package ss_method;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class take_screen_shot4 {

	public static void main(String[] args) throws InterruptedException, IOException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		  
	     driver.get("https://www.zomato.com/");
			WebElement  path = driver.findElement(By.cssSelector("div[class='absolute -bottom-5 left-0 h-full w-full']"));
			
	        File source = path.getScreenshotAs(OutputType.FILE);
	        File destination = new File("./SS./zomato1.png");
	        FileHandler.copy(source, destination);
	        
			  Thread.sleep(3000);
              driver.quit();

	}

}
