package coreconcepts.flows;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class PracticeAutomation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
WebDriverManager.chromedriver().setup();
WebDriver driver= new ChromeDriver();
driver.get("https://rahulshettyacademy.com/AutomationPractice/");
driver.manage().window().maximize();
driver.findElement(By.xpath("//input[@value='radio2']")).click();
driver.findElement(By.id("autocomplete")).sendKeys("India");
WebElement dropdown = driver.findElement(By.id("dropdown-class-example"));
Select d= new Select(dropdown);
d.selectByVisibleText("Option2");
driver.findElement(By.id("checkBoxOption3")).click();
driver.findElement(By.id("openwindow")).click();
String parentwindow = driver.getWindowHandle();
Set<String> windowHandles = driver.getWindowHandles();
for(String win:windowHandles)
{
	if(!win.equals(parentwindow))
	{
		driver.switchTo().window(win);
		driver.findElement(By.linkText("Access all our Courses")).click();
	}
}
driver.close();
driver.switchTo().window(parentwindow);
driver.findElement(By.id("opentab")).click();
String parentwindow1 = driver.getWindowHandle();
Set<String> windowHandles1 = driver.getWindowHandles();
for(String win1:windowHandles1)
{
	if(!win1.equals(parentwindow1))
	{
		driver.switchTo().window(win1);
		driver.findElement(By.linkText("Access all our Courses")).click();
	}
}
driver.close();
driver.switchTo().window(parentwindow1);
driver.findElement(By.id("name")).sendKeys("div");
driver.findElement(By.id("alertbtn")).click();
Alert al= driver.switchTo().alert();
al.accept();
driver.findElement(By.id("name")).sendKeys("divya");
driver.findElement(By.id("confirmbtn")).click();
Alert confirm = driver.switchTo().alert();
confirm.dismiss();
WebElement table = driver.findElement(By.id("product"));
List<WebElement> rows = table.findElements(By.tagName("tr"));
int rowCount = rows.size();
System.out.println("Total rows: " + rowCount);

System.out.println("Table contents:");
for (WebElement row : rows) {
    List<WebElement> cells = row.findElements(By.tagName("td"));
    for (WebElement cell : cells) {
        System.out.print(cell.getText() + "\t");
    }
    System.out.println();
}

Actions act= new Actions(driver);
WebElement target = driver.findElement(By.id("mousehover"));
act.moveToElement(target).build().perform();
driver.findElement(By.linkText("Reload")).click();
WebElement table1 = driver.findElement(By.id("product"));
List<WebElement> rows1 = table1.findElements(By.tagName("tr"));
int rowCounts = rows1.size();
System.out.println("Total rows: " + rowCounts);
if(rowCounts>1)
{
	WebElement Secondrow = rows1.get(2);
	List<WebElement> colcount = Secondrow.findElements(By.tagName("td"));
	int colsize = colcount.size();
	if(colsize>1)
	{
		WebElement celldata = colcount.get(1);
		System.out.println(celldata.getText());
	}
}
	}



	}


