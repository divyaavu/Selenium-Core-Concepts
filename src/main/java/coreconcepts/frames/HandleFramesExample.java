package coreconcepts.frames;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class HandleFramesExample {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
WebDriverManager.chromedriver().setup();
//System.setProperty("webdriver.chrome.driver", "C:/Users/neha/eclipse-workspace/nykaa/driver/chromedriver.exe");
WebDriver driver= new ChromeDriver();
driver.get("https://www.globalsqa.com/demo-site/frames-and-windows/");
driver.manage().window().maximize();
driver.findElement(By.id("iFrame")).click();
//driver.switchTo().frame("aswift_0");
Thread.sleep(500);
WebElement iframe = driver.findElement(By.xpath("//iframe[@name='globalSqa']"));
driver.switchTo().frame(iframe);
WebElement target = driver.findElement(By.xpath("//h3[text()='Appium Training']"));
WebElement scrollableDiv = driver.findElement(By.id("yourDivId"));
JavascriptExecutor js = (JavascriptExecutor) driver;
js.executeScript("arguments[0].scrollTop = arguments[0].scrollHeight;", scrollableDiv);
//js.executeScript("arguments[0].scrollIntoView(true);", target);
target.click();
driver.switchTo().defaultContent();
driver.quit();

	}

}
