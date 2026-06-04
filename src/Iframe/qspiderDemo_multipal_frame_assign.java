package Iframe;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class qspiderDemo_multipal_frame_assign {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		 WebDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.navigate().to ("https://demoapps.qspiders.com/ui/frames/multiple?sublist=2");
			Thread.sleep(2000);
			driver.findElement(By.partialLinkText("Multiple iframe")).click();
			Thread.sleep(2000);
			WebElement signUp = driver.findElement(By.xpath("(//iframe[@class='w-full h-96'])[1]"));
			driver.switchTo().frame(signUp);
			driver.findElement(By.id("email")).sendKeys("Pratiksh@123gmail.com");
			driver.findElement(By.id("password")).sendKeys("pass123");
			driver.findElement(By.id("confirm-password")).sendKeys("pass123");
			driver.findElement(By.xpath("//button[text()='Sign Up']")).click();
			
			driver.switchTo().parentFrame();
			Thread.sleep(1000);
			WebElement login = driver.findElement(By.xpath("(//iframe[@class='w-full h-96'])[2]"));
			driver.switchTo().frame(login);
			driver.findElement(By.id("username")).sendKeys("Pratiksha");
//			driver.findElement(By.xpath("//input[@name='username']")).sendKeys("pratiksha");
			driver.findElement(By.id("password")).sendKeys("pass123");
			driver.findElement(By.xpath("//button[text()='Login']")).click();
			

	}

}
