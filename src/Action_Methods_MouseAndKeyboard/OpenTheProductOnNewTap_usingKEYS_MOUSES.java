package Action_Methods_MouseAndKeyboard;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class OpenTheProductOnNewTap_usingKEYS_MOUSES {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver  driver = new ChromeDriver();
	      driver.manage().window().maximize();
	      driver.get("https://demowebshop.tricentis.com/");
	      Actions act = new Actions(driver);
	      WebElement book = driver.findElement(By.xpath("//a[contains(text(),'Books')]"));
	      
//	      act.keyDown(Keys.CONTROL).click(book).perform();//use for open the ele in new tab
	      
	      act.keyDown(Keys.SHIFT).click(book).perform();// open on new windows
	      driver.quit();
	}

}
