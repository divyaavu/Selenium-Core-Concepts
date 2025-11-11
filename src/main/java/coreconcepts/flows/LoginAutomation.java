package coreconcepts.flows;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class LoginAutomation {

	public static void main(String[] args) {
		// TODO Auto-generated method s
		WebDriverManager.chromedriver().setup();
		WebDriver driver= new ChromeDriver();
		driver.get("https://www.fidelity.com/");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//a[text()='Log In']")).click();
		driver.findElement(By.id("dom-username-input")).sendKeys("user");
		driver.findElement(By.id("dom-pswd-input")).sendKeys("pass");
		driver.findElement(By.id("dom-login-button")).click();
		String message = driver.findElement(By.xpath("//h1[@slot='heading']")).getText();
		System.out.println(message);
		
	}

}
