package Sysnchronization;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class shopperStack_website_explicity_wait {
	
		public static void main(String[] args) throws InterruptedException {
			// TODO Auto-generated method stub
			ChromeDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.navigate().to ("https://shoppersstack.com/");
	     	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(40));
	     	
	     	//based on clickable
//	     	wait.until(ExpectedConditions.elementToBeClickable(By.id("loginBtn")));
//			driver.findElement(By.id("loginBtn")).click();
	     	
	     	
	     	//based on visiblity
	     	wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("loginBtn")));
			driver.findElement(By.id("loginBtn")).click();
//			wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Create Account')")));
//	     	driver.findElement(By.xpath("//span[text()='Create Account']")).click();
			
			wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Create Account']")));
			driver.findElement(By.xpath("//span[text()='Create Account']")).click();
			
	     	
		}

	}


