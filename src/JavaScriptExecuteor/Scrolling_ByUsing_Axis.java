package JavaScriptExecuteor;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Scrolling_ByUsing_Axis {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.navigate().to ("https://omayo.blogspot.com/");
		Thread.sleep(2000);
		JavascriptExecutor js = (JavascriptExecutor)driver;    //if we use webdriver then only we want do upcasting 
		//                                                         if we use chromdriver then we use direct method

		
//		js.executeScript("window.scrollBy(0,1000);");
//		Thread.sleep(1000);
//		js.executeScript("window.scrollBy(0,-1000);");
		
		
		js.executeScript("window.scrollTo(0,1000);");
		Thread.sleep(1000);
		js.executeScript("window.scrollTo(0,-1000);");
		
		
	}

}
