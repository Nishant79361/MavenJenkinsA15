package ss_method;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class take_screen_shot {

	public static void main(String[] args) throws IOException, InterruptedException {
	  WebDriver driver = new ChromeDriver();
	  driver.manage().window().maximize();
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	  
	//  driver.get("https://www.facebook.com/");
	  
	 TakesScreenshot tks = (TakesScreenshot) driver;
	// File ss = tks.getScreenshotAs(OutputType.FILE);
	 
	// File destination = new File("./SS./facebook.png");
	// FileHandler.copy(ss, destination);
	 
	 driver.get("https://www.instagram.com/");
	 File source1 = tks.getScreenshotAs(OutputType.FILE);
	 
	 File destination1 = new File("./SS./instagram.png");
	 FileHandler.copy(source1, destination1);
	 
	 Thread.sleep(3000);
	 driver.quit();

	}

}
