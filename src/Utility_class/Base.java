package Utility_class;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.safari.SafariDriver;

public class Base {
	public static WebDriver driver = null;
	
	public static void preCondition(){
		String browser="chrome";
		
		if(browser.equalsIgnoreCase("chrome")) {
			 driver = new ChromeDriver();
		}
		else if(browser.equalsIgnoreCase("edge")) {
		   driver = new EdgeDriver();
		}
		else if(browser.equalsIgnoreCase("safari")) {
		 driver = new SafariDriver();
	}

else {
		 driver = new ChromeDriver();
      }
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
	}
	
	public static void login() {
		driver.findElement(By.className("ico-login")).click();
		driver.findElement(By.id("Email")).sendKeys("pratiksha1414@gmail.com");
		driver.findElement(By.id("Password")).sendKeys("pass123");
	    driver.findElement(By.cssSelector("input[value='Log in']")).click();	
	}
	
	public static void logout() {
		driver.findElement(By.className("ico-logout")).click();
	}
	
	public static void postCondition() {
		driver.close();
	}

}
