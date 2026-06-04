package ScreenShot;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;

import org.bouncycastle.oer.its.ieee1609dot2.basetypes.Duration;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class DynamicName_wepage {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
     
		LocalDateTime dateTime = LocalDateTime.now();
		String dynamic = dateTime.toString().replaceAll(":", "-");
		System.out.println(dynamic);
		String fileName = "dwsHome"+dynamic;
		System.out.println(fileName);
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com");
		TakesScreenshot ts = (TakesScreenshot)driver;
		File from = ts.getScreenshotAs(OutputType.FILE);
		File to = new File("C:\\Users\\HP\\pratiksha\\com.crm.m8\\src\\StoreScreenshot\\"+fileName+".png");
		FileHandler.copy(from, to);
	}

}
