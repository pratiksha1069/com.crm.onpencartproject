package ScreenShot;

import java.io.File;
import java.io.IOException;
import org.openqa.selenium.WebDriver;
import org.bouncycastle.oer.its.ieee1609dot2.basetypes.Duration;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.decorators.WebDriverDecorator;

public class demoShop_webpage {
	public static void main(String[] args) throws InterruptedException, IOException {
		// TODO Auto-generated method stub
		
		//webDriver
		
//		WebDriver driver = new ChromeDriver();
//		driver.manage().window().maximize();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
//		driver.get("https://demowebshop.tricentis.com");
//		TakesScreenshot ts = (TakesScreenshot)driver;
//		File from = ts.getScreenshotAs(OutputType.FILE);
//		File to = new File("C:\\Users\\HP\\pratiksha\\com.crm.m8\\src\\StoreScreenshot\\dwshome.png");
//		FileHandler.copy(from, to);
		
		
		
		
		
		
		//cromeDriver
		//manually we chenge the file name
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com");
		File from = driver.getScreenshotAs(OutputType.FILE);
		File to = new File("C:\\Users\\HP\\pratiksha\\com.crm.m8\\src\\StoreScreenshot\\dws.png");
		FileHandler.copy(from, to);
		
	}
}
