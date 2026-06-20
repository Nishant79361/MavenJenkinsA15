package learning_actions_class;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class AWP_actions {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://automationwithpiyush.vercel.app/actions.html");
		
		Actions act = new Actions(driver);
		
		//hover
		
		WebElement hoverEle = driver.findElement(By.xpath("//button[contains(text(),'Hover')]"));
		
		act.moveToElement(hoverEle).build().perform();
		
		Thread.sleep(2000);
		
		//left click
		 
		WebElement leftClick = driver.findElement(By.id("click-box"));
		
		act.click(leftClick).build().perform();
		
		Thread.sleep(2000);
		
		//right click
		
		WebElement contextClick = driver.findElement(By.id("right-click-area"));
		
		act.click(contextClick).build().perform();
		
		Thread.sleep(2000);
		
		//double click
		
		WebElement doubleClick = driver.findElement(By.id("double-click-area"));
		
		act.doubleClick(doubleClick).build().perform();
		
		//click and hold
		
		WebElement holdIcon = driver.findElement(By.id("hold-text"));
		
		act.clickAndHold(holdIcon).pause(Duration.ofSeconds(3)).release().build().perform();
		
		//drag and drop
		
		WebElement Drag = driver.findElement(By.id("prod-phone"));
		WebElement Drop = driver.findElement(By.id("cart-zone"));
		
		act.dragAndDrop(Drag, Drop).build().perform();
		
		// move by off set
		
		WebElement slider = driver.findElement(By.id("pulse-slider"));
		act.moveToElement(slider).clickAndHold().moveByOffset(80,0).release().build().perform();
         
		
		Thread.sleep(3000);
		driver.quit();

	}

}
