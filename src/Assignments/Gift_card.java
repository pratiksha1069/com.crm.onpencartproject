package Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Gift_card {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com");
		driver.findElement(By.linkText("Register")).click();
		driver.findElement(By.id("gender-female")).click();
		driver.findElement(By.id("FirstName")).sendKeys("pratiksha");
		driver.findElement(By.id("LastName")).sendKeys("Dhoks");
		driver.findElement(By.id("Email")).sendKeys("pratiksha1414@gmail.com");
		
		driver.findElement(By.id("Password")).sendKeys("pass123");
		driver.findElement(By.id("ConfirmPassword")).sendKeys("pass123");
		driver.findElement(By.id("register-button")).click();
        Thread.sleep(2000);
		
		
		driver.findElement(By.linkText("Log in")).click();
		driver.findElement(By.id("Email")).sendKeys("pratiksha1414@gmail.com");
		driver.findElement(By.id("Password")).sendKeys("pass123");
		driver.findElement(By.id("RememberMe")).click();
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("input[value='Log in']")).click();
		Thread.sleep(2000);
		
	
	driver.findElement(By.cssSelector("input[value='Add to cart']")).click();
	Thread.sleep(2000);
	driver.findElement(By.cssSelector(".recipient-name")).sendKeys("pratiksha");
	Thread.sleep(2000);
	driver.findElement(By.cssSelector(".recipient-email")).sendKeys("pratiksha@gmail.com");
	Thread.sleep(2000);
	 driver.findElement(By.className("message")).sendKeys("This is dummy message");
	 Thread.sleep(2000);
	 WebElement qty = driver.findElement(By.id("addtocart_2_EnteredQuantity"));
		qty.sendKeys(Keys.CONTROL+ "a");
		qty.sendKeys(Keys.DELETE);
		qty.sendKeys("2");
		
		Thread.sleep(2000);
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		


	
	driver.findElement(By.cssSelector("input[value='Add to card']")).click();
		
		

	}

}
