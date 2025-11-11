package coreconcepts.flows;

import java.awt.Window;
import java.time.Duration;
import java.util.Set;


import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class NykaaShampooPurchaseFlow {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:/Users/neha/eclipse-workspace/nykaa/driver/chromedriver.exe");
		WebDriver driver= new ChromeDriver();
		driver.get("https://nykaa.com");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		Actions act= new Actions(driver);
		Actions act1= new Actions(driver);
		act.moveToElement(driver.findElement(By.xpath("//a[text()='brands']"))).build().perform();
		act.click().build().perform();
		WebElement logo = driver.findElement(By.xpath("//img[@src='https://adn-static2.nykaa.com/media/wysiwyg/uiTools/menu-logo/loreal.png']"));
		act1.moveToElement(logo).click().build().perform();
		String title = driver.getTitle();
		String name="loreal-paris";
		//Assert.assertEquals(title, name);
		Thread.sleep(500);
        driver.findElement(By.xpath("//span[@class='sort-name']")).click();
        driver.findElement(By.xpath("//span[text()='customer top rated']")).click();
        //Thread.sleep(500);
        driver.findElement(By.xpath("//span[text()='Category']")).click();
        Thread.sleep(500);
        driver.findElement(By.xpath("(//span[text()='Hair'])[2]")).click();
        Thread.sleep(500);
        driver.findElement(By.xpath("//span[text()='Hair Care']")).click();
        Thread.sleep(500);
        driver.findElement(By.xpath("//span[text()='Shampoo']")).click();
		/*
		 * WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		 * WebElement element =
		 * wait.until(ExpectedConditions.elementToBeClickable(By.xpath(
		 * "//img[@src='https://images-static.nykaa.com/media/catalog/product/tr:w-220,h-220,cm-pad_resize/a/c/ace0642LP_8901526101245_1.jpg"
		 * ))); element.click();
		 */
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0, 500);");
        driver.findElement(By.xpath("//img[@src='https://images-static.nykaa.com/media/catalog/product/tr:w-220,h-220,cm-pad_resize/a/c/ace0642LP_8901526101245_1.jpg']")).click();
        Thread.sleep(1000);
        String parentWindow = driver.getWindowHandle();
        Set<String> allwindow = driver.getWindowHandles();
        for (String windowHandle : allwindow) {
            if (!windowHandle.equals(parentWindow)) {
                driver.switchTo().window(windowHandle);
                break;
            }
        }
	   Thread.sleep(500);
	    driver.findElement(By.xpath("//span[text()='200ml']")).click();
	    driver.findElement(By.xpath("(//span[text()='Add to Bag'])[1]")).click();
	   driver.findElement(By.id("header-bag-icon")).click();
	   WebElement frame1 = driver.findElement(By.xpath("//iframe[@class='css-wlxg94']"));
	   driver.switchTo().frame(frame1);
	   String TotalPrice = driver.findElement(By.xpath("//div[@class='css-15py5ir e25lf6d2']")).getText();
	   System.out.println("The total price is "+ TotalPrice);
	  driver.quit();
		
	}

}
