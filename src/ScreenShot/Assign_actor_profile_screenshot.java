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

public class Assign_actor_profile_screenshot {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		LocalDateTime dateTime = LocalDateTime.now();
		String dynamic = dateTime.toString().replaceAll(":","-");
		System.out.println(dynamic);
		String fileName = "ShradhaKapurIcon"+dynamic;
		System.out.println(fileName);
		
   WebDriver driver = new ChromeDriver();
   driver.manage().window().maximize();
   driver.get("https://x.com/ShraddhaKapoor");
   WebElement profile = driver.findElement(By.xpath("//div[@class='css-175oi2r r-12181gd r-1pi2tsx r-13qz1uu r-o7ynqc r-6416eg r-1ny4l3l']"));
   File from = profile.getScreenshotAs(OutputType.FILE);
   File to =  new File("C:\\Users\\HP\\pratiksha\\com.crm.m8\\src\\StoreScreenshot\\"+fileName+".png");
	FileHandler.copy(from, to);
    
    
	}

}
