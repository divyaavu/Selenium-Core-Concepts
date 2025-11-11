

package coreconcepts.windows;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import ch.qos.logback.core.recovery.ResilientSyslogOutputStream;
import io.github.bonigarcia.wdm.WebDriverManager;

public class WindowSwitchingExample {
public static void main(String[] args) throws InterruptedException {
WebDriverManager.chromedriver().setup();
//System.setProperty("webdriver.chrome.driver", "C:/Users/neha/eclipse-workspace/nykaa/driver/chromedriver.exe");
WebDriver driver= new ChromeDriver();
driver.get("https://www.globalsqa.com/demo-site/frames-and-windows/");
driver.manage().window().maximize();
driver.findElement(By.id("Open New Window")).click();
String parentwindow = driver.getWindowHandle();
driver.findElement(By.xpath("(//a[text()='Click Here'])[2]")).click();
Set<String> windowHandles = driver.getWindowHandles();
for(String window:windowHandles)
{
	if (!window.equals(parentwindow)) {
		driver.switchTo().window(window);
	System.out.println(driver.getTitle());
	driver.close();
		}
}
driver.switchTo().window(parentwindow);
System.out.println(driver.getTitle());
//driver.close();
}}
