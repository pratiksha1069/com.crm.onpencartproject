package Iframe;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class qspiderDemo_multipal_and_nested_frame_assign {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.navigate().to ("https://demoapps.qspiders.com/ui/frames/multiple?sublist=2");
		Thread.sleep(2000);
		driver.findElement(By.partialLinkText("Nested with Multiple iframe")).click();
		Thread.sleep(2000);
//		WebElement iframe = driver.findElement(By.xpath("//div[@class='form_container']/iframe"));
//		driver.switchTo().frame(iframe);
		WebDriver frame1 = driver.switchTo().frame(1);
		
		driver.findElement(By.id("email")).sendKeys("admin@gmail.com");
		driver.findElement(By.id("password")).sendKeys("admin@123");
		driver.findElement(By.id("confirm")).sendKeys("admin@123");
		driver.findElement(By.xpath("//button[text()='Submit']")).click();
	}

}
