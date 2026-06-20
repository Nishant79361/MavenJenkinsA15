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

public class take_screen_shot3 {

	public static void main(String[] args) throws InterruptedException, IOException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		  
	     driver.get("https://www.facebook.com/");
			WebElement  path = driver.findElement(By.cssSelector("div['class=x9f619 x1ja2u2z x78zum5 x1n2onr6 x1r8uery x1iyjqo2 xs83m0k xeuugli x1qughib x1qjc9v5 xozqiw3 x1q0g3np xyri2b x1c1uobl x18d9i69 xexx8yu']"));
			
	        File source = path.getScreenshotAs(OutputType.FILE);
	        File destination = new File("./SS./fb.png");
	        FileHandler.copy(source, destination);
	        
			  Thread.sleep(3000);
             driver.quit();

	}

}
