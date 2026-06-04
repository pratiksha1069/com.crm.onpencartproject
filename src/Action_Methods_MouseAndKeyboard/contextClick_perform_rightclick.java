package Action_Methods_MouseAndKeyboard;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class contextClick_perform_rightclick {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
	      driver.manage().window().maximize();
	      driver.get("https://demo.guru99.com/test/simple_context_menu.html");
	      Actions act = new Actions(driver);
	     WebElement rightClick = driver.findElement(By.xpath("//span[text()='right click me']"));
//	     act.contextClick(rightClick).perform();
//	     Thread.sleep(2000);
	     WebElement paste = driver.findElement(By.xpath("//span[text()='Paste']"));
//	     act.click(copy).perform();
	     act.contextClick(rightClick).click(paste).perform();
	    
	     
	     
	     
//	   
	     
	}

}
