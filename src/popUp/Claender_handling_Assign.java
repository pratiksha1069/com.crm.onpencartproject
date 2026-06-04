package popUp;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Claender_handling_Assign {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
	      driver.manage().window().maximize();
	      driver.get("https://demo.automationtesting.in/Datepicker.html");
	      driver.findElement(By.id("datepicker2")).click();
	      WebElement month = driver.findElement(By.xpath("//select[@title='Change the month']"));
	      Select sel = new Select(month);
	      sel.selectByVisibleText("January");
	      Thread.sleep(2000);
	      
	      WebElement year = driver.findElement(By.xpath("//select[@title='Change the year']"));
	      Select sel1 = new Select(year);
	       sel1.selectByVisibleText("2017");
	       Thread.sleep(2000);
	      driver.findElement(By.linkText("12")).click();
	      driver.quit();
	     
	}

}
