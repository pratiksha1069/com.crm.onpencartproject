package Action_Methods_MouseAndKeyboard;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class scollToElement_clickOnFacebook {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver  driver = new ChromeDriver();
	      driver.manage().window().maximize();
	      driver.get("https://demowebshop.tricentis.com/");
	      Actions act = new Actions(driver);
	      //scolling perform on targeted ele
//	      WebElement facebook = driver.findElement(By.xpath("//a[text()='Facebook']"));
//	      act.scrollToElement(facebook).perform();
//	      facebook.click();
	      
	      
	      act.scrollByAmount(0, 500).perform();
	      WebElement facebook = driver.findElement(By.xpath("//a[text()='Facebook']"));
	      facebook.click();
	         
	      
	      
	    
	 
	}

}
