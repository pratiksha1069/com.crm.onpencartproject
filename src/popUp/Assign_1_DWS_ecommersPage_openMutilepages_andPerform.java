package popUp;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Assign_1_DWS_ecommersPage_openMutilepages_andPerform {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		  driver.manage().window().maximize();
		  driver.get("https://demowebshop.tricentis.com/");
		  Thread.sleep(2000);
	    Actions act=new Actions(driver);
	    act.scrollByAmount(0,1000);
	    Thread.sleep(2000);
	    
	    
//	    String rssUrl="https://demowebshop.tricentis.com/news/rss/1";
		List<WebElement> list = driver.findElements(By.xpath("//div[@class='column follow-us']/ul/li/a"));
		
		for(WebElement web:list) { 
			list = driver.findElements(By.xpath("//div[@class='column follow-us']/ul/li/a"));
			System.out.println(web.getText());
			if(web.getText().equals("RSS")) {
				web.click();
				Thread.sleep(1000);
				driver.navigate().back();
				
			}
			else {
			web.click();
			}
			
//			String crnturl=web.getAttribute("href");
//			System.out.println(crnturl);
		    	    
		}
		
//		driver.navigate().to("https://www.facebook.com/nopCommerce");
//	    driver.navigate().back();
		driver.findElement(By.id("_r_5_")).sendKeys("pratiksha1414@gmail.com");
		driver.findElement(By.id("_r_n_")).sendKeys("pass@123");
		
	}

}
