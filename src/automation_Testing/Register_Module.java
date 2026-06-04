package automation_Testing;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Register_Module {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.navigate().to ("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		driver.findElement(By.linkText("Register")).click();
		driver.findElement(By.id("gender-female")).click();
		driver.findElement(By.id("FirstName")).sendKeys("pratiksha");
		driver.findElement(By.id("LastName")).sendKeys("Dhoks");
		driver.findElement(By.id("Email")).sendKeys("pratiksha14042003@gmail.com");
		
		driver.findElement(By.id("Password")).sendKeys("Dhoks123");
		driver.findElement(By.id("ConfirmPassword")).sendKeys("Dhoks123");
		driver.findElement(By.id("register-button")).click();
		driver.close();

		

		


	}

}
