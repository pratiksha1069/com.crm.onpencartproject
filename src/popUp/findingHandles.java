package popUp;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
public class findingHandles {

	public static void main(String[] args)throws InterruptedException {
		// TODO Auto-generated method stub
       ChromeDriver driver = new ChromeDriver();
       driver.manage().window().maximize();
       driver.get("https://demowebshop.tricentis.com/");
       Thread.sleep(2000);
       String parentpage = driver.getWindowHandle();
       System.out.println(parentpage);
      WebElement facebook = driver.findElement(By.xpath("//a[text()='Facebook']"));
       Actions act = new Actions(driver);
       act.scrollToElement(facebook).perform();
       Thread.sleep(2000);
       facebook.click();
      
	 Thread.sleep(2000);
	 Set<String> childpage = driver.getWindowHandles();
	 System.out.print(childpage);
	 for(String str : childpage) {
		 driver.switchTo().window(str);
	 }
	 Thread.sleep(2000);
	 driver.findElement(By.xpath("//input[contains(@id,'_r_')]")).sendKeys("0977120183");
       
	}

}
