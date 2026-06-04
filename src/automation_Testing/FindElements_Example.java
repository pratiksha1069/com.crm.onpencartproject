package automation_Testing;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindElements_Example {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
      ChromeDriver  driver = new ChromeDriver();
      driver.manage().window().maximize();
      driver.get("https://demowebshop.tricentis.com/");
      
      //1st: by using common attribute
      
//     List<WebElement> poll = driver.findElements(By.name("pollanswers-1"));
//      for(WebElement ele: poll) {
//    	 ele.click();
//    	 Thread.sleep(2000);
//     }
      
      
      //2nd: by using traversing from common parent to targeted ele
     List<WebElement> poll = driver.findElements(By.xpath("//ul[@class='poll-options']/li/input"));
     for(WebElement web : poll) {
    	 web.click();     
    	 }
      
      
      
	}
	
	

}
