package popUp;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipalChildPages {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
   String expected_url = "https://www.youtube.com/user/nopCommerce";
   ChromeDriver driver = new ChromeDriver();
   
   driver.manage().window().maximize();
   driver.get("https://demowebshop.tricentis.com/");
   Thread.sleep(1000);
   String parent = driver.getWindowHandle();
   System.out.println(parent);
   Thread.sleep(1000);
   
   List<WebElement> links = driver.findElements(By.xpath("//a[@target='_blank']"));
   for(WebElement web:links) {
	   web.click();
	   Thread.sleep(500);   
   }
   Thread.sleep(1000);
   Set<String> childs = driver.getWindowHandles();
   System.out.println(childs);
   for(String str : childs) {
	   driver.switchTo().window(str);
	   String actual_url = driver.getCurrentUrl();
//	   System.out.println(actual_url);

	   if(actual_url.equals(expected_url)) {
		   Thread.sleep(1000);
		   driver .findElement(By.name("search_query")).sendKeys("mrbeast");
	   }
	   Thread.sleep(2000);
	   
   }
	}
   
   
	}


