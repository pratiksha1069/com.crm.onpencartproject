package Action_Methods_MouseAndKeyboard;

import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ScrollByKeyboard_pageDown_pageUp_method {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver  driver = new ChromeDriver();
	      driver.manage().window().maximize();
	      driver.get("https://demowebshop.tricentis.com/");
	      Actions act = new Actions(driver);
	      act.keyDown(Keys.PAGE_DOWN).perform();
	      Thread.sleep(2000);
	      act.keyUp(Keys.PAGE_UP).perform();      
	      
	}

}
