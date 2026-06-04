package JavaScriptExecuteor;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class scrollTo_facebook_usingWebElement_onDWS {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		WebElement fb = driver.findElement(By.partialLinkText("Facebook"));
		driver.executeScript("arguments[0].scrollIntoView(false);",fb);
	
	}
	}


