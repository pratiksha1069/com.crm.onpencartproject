package Sysnchronization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Assign_omayo_blogspot {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.navigate().to ("https://omayo.blogspot.com/");
      	
		Actions act = new Actions(driver);
		act.scrollByAmount(0, 800).perform();
         driver.findElement(By.xpath("//button[text()='Dropdown']")).click();
         
         WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(40));
         wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Flipkart']")));
		  driver.findElement(By.xpath("//a[text()='Flipkart']")).click();
			
			

//        act.keyDown(Keys.CONTROL).click(flipkart).perform();
	      driver.findElement(By.xpath("(//input[@class='nw1UBF v1zwn25'])[1]")).sendKeys("mobile");
	       driver.findElement(By.xpath("//button[@class='XFwMiH']")).click();
	      wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@class='XFwMiH']")));
		  driver.findElement(By.xpath("//button[@class='XFwMiH']")).click();
	      act.keyDown(Keys.ENTER).perform();
	}

}
