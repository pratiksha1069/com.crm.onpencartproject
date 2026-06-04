package Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class SearchProduct_Absolute_Xpath {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		
        Thread.sleep(2000);
        
        driver.findElement(By.xpath("/html/body/div[4]/div/div/div[2]/div/ul/li[1]/a")).click();
		driver.findElement(By.id("gender-female")).click();
		driver.findElement(By.id("FirstName")).sendKeys("pratiksha");
		driver.findElement(By.id("LastName")).sendKeys("Dhoks");
		driver.findElement(By.id("Email")).sendKeys("pratiksha14042003@gmail.com");
		
		driver.findElement(By.id("Password")).sendKeys("Dhoks123");
		driver.findElement(By.id("ConfirmPassword")).sendKeys("Dhoks123");
		driver.findElement(By.id("register-button")).click();
        

		//driver.findElement(By.linkText("Log in")).click();

        driver.findElement(By.xpath("html/body/div[4]/div/div/div[2]/div/ul/li[2]/a")).click();
        Thread.sleep(2000);
       	driver.findElement(By.xpath("/html/body/div[4]/div[1]/div[4]/div[2]/div/div[2]/div[1]/div[2]/div[2]/form/div[2]/input")).sendKeys("pratiksha14042003@gmail.com");
		driver.findElement(By.xpath("/html/body/div[4]/div[1]/div[4]/div[2]/div/div[2]/div[1]/div[2]/div[2]/form/div[3]/input")).sendKeys("Dhoks123");
		driver.findElement(By.xpath("/html/body/div[4]/div[1]/div[4]/div[2]/div/div[2]/div[1]/div[2]/div[2]/form/div[4]/input[1]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("/html/body/div[4]/div[1]/div[4]/div[2]/div/div[2]/div[1]/div[2]/div[2]/form/div[5]/input")).click();
		Thread.sleep(2000);
		
		//search product 
		
		driver.findElement(By.xpath("/html/body/div[4]/div[1]/div[1]/div[3]/form/input[1]")).sendKeys("laptop");
		driver.findElement(By.xpath("/html/body/div[4]/div[1]/div[1]/div[3]/form/input[2]")).click();
		
//		driver.close();
		

	}
	

}
