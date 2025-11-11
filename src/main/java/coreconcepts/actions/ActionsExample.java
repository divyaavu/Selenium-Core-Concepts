package coreconcepts.actions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class ActionsExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:/Users/neha/eclipse-workspace/nykaa/driver/chromedriver.exe");
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-notifications");
		WebDriver driver= new ChromeDriver();
		driver.get("https://www.malabargoldanddiamonds.com/us/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		Actions act= new Actions(driver); 
		WebElement gold = driver.findElement(By.xpath("//a[text()='Gold Rate']"));
		act.moveToElement(gold).build().perform();
		String goldrate = driver.findElement(By.id("goldrate_panel")).getText();
		System.out.println(goldrate);
		String[] text = goldrate.split("\n");
		for(String each:text) {
			if (each.contains("22 KT"))
			{
				System.out.println("the value of 22 KT gold for today is " + each);
				break;
			}
		}
		
				
			}
	
		
	}


