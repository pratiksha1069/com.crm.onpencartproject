package ScreenShot;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Webelement_screenshot {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		LocalDateTime dateTime = LocalDateTime.now();
		String dynamic = dateTime.toString().replaceAll(":","-");
		System.out.println(dynamic);
		String fileName = "dwsIcon"+dynamic;
		System.out.println(fileName);
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com");
		WebElement demoIcon = driver.findElement(By.xpath("//div[@class='header-logo']"));
		File from = demoIcon.getScreenshotAs(OutputType.FILE);
		File to = new File("C:\\Users\\HP\\pratiksha\\com.crm.m8\\src\\StoreScreenshot\\"+fileName+".png");
		FileHandler.copy(from, to);
		
	}

}
