/*
 This script demonstrates Selenium synchronization:
 - Implicit Wait
 - Explicit Wait (WebDriverWait + ExpectedConditions)
 - Handling dynamic pop-ups
 - Mouse Hover using Actions class
 - Clicking elements only when they become clickable
*/

package coreconcepts.waits;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SynchronizationWaitsDemo {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:/Users/neha/eclipse-workspace/nykaa/driver/chromedriver.exe");
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-notifications");
		WebDriver driver= new ChromeDriver();
		driver.get("https://zalando.com");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.xpath("(//span[@class='name'])[24]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//button[@class='IPH5OT r9BRio Md_Vex NN8L-8 heWLCX LyRfpJ VWL_Ot _13ipK_ _5Yd-hZ bjCoB7 Uwsb06 Wy3rmK DikYjn _6MANVh x7LsVH HlZ_Tf']")).click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("usercentrics-root")));
	  Actions act= new Actions(driver);
	  WebElement destination = driver.findElement(By.xpath("//span[text()='Clothing']"));
	  act.moveToElement(destination).build().perform();
	  WebElement coatsLink = new WebDriverWait(driver, Duration.ofSeconds(10))
		        .until(ExpectedConditions.elementToBeClickable(By.linkText("Coats")));
		coatsLink.click();
		WebElement element = driver.findElement(By.xpath("(//span[text()='Material'])[2]"));
		element.click();
		/*
		 * WebElement materiallink = new WebDriverWait(driver, Duration.ofSeconds(10))
		 * .until(ExpectedConditions.elementToBeClickable(By.xpath(
		 * "(//span[text()='Material'])[2]"))); materiallink.click();
		 */
	driver.findElement(By.xpath("//span[text()='Cotton']")).click();
	    


		
		
		
	}

}
