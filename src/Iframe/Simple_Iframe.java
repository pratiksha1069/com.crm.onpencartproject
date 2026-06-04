package Iframe;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Simple_Iframe {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		 WebDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.navigate().to ("https://demo.automationtesting.in/Frames.html");
			Thread.sleep(2000);
			
//			driver.switchTo().frame(0);
//			driver.switchTo().frame("singleframe");
			WebElement iframe = driver.findElement(By.id("singleframe"));
			driver.switchTo().frame(iframe);
			
			driver.findElement(By.xpath("//input[@type='text']")).sendKeys("pratiksha");
			//back to click on home
			driver.switchTo().parentFrame();
			driver.findElement(By.linkText("Home")).click();
			
	}

}
