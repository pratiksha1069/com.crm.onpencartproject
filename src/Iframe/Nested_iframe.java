package Iframe;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Nested_iframe {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		 WebDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.navigate().to ("https://demo.automationtesting.in/Frames.html");
			Thread.sleep(2000);
			driver.findElement(By.linkText("Iframe with in an Iframe")).click();
			//by indexing
//			driver.switchTo().frame(1);
//			Thread.sleep(1000);
//			driver.switchTo().frame(0);
//			Thread.sleep(1000);
			
			//by webElement
			WebElement first = driver.findElement(By.xpath("//iframe[@src='MultipleFrames.html']"));
			driver.switchTo().frame(first);
			WebElement second = driver.findElement(By.xpath("//iframe[@src='SingleFrame.html']"));
			driver.switchTo().frame(second);
			
			driver.findElement(By.xpath("//input[@type='text']")).sendKeys("pratiksha");
			driver.switchTo().defaultContent();
			driver.findElement(By.linkText("Home")).click();
	}

}
