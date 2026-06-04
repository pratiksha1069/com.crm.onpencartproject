package Action_Methods_MouseAndKeyboard;

import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class SendKey_usingwithout_Findelement_usingTab {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver  driver = new ChromeDriver();
	      driver.manage().window().maximize();
	      driver.get("https://demowebshop.tricentis.com/");
	      Actions act = new Actions(driver);
//	      act.keyDown(Keys.TAB).perform();
//	      Thread.sleep(1000);
//	      act.keyDown(Keys.TAB).perform();
//	      Thread.sleep(1000);
//	      act.keyDown(Keys.TAB).perform();
//	      Thread.sleep(1000);
//	      act.keyDown(Keys.TAB).perform();
//	      Thread.sleep(1000);
//	      act.keyDown(Keys.TAB).perform();
//	      Thread.sleep(1000);
//	      act.keyDown(Keys.TAB).perform();
//	      Thread.sleep(1000);
	      
	      for(int i=1;i<=6;i++) {
	    	  act.keyDown(Keys.TAB).perform();
		      Thread.sleep(1000);
	      }
	      
	      act.sendKeys("computer").perform();
	      Thread.sleep(1000);
	      act.keyDown(Keys.TAB).perform();
	      Thread.sleep(1000);
	      act.keyDown(Keys.ENTER).perform();
	}

}
