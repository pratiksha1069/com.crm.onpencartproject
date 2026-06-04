package Action_Methods_MouseAndKeyboard;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class dragAndDrop_method {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
	      driver.manage().window().maximize();
	      driver.get("https://demo.automationtesting.in/Static.html");
	      Actions act = new Actions(driver);
	      WebElement source = driver.findElement(By.id("angular"));
	      WebElement targeted = driver.findElement(By.id("droparea"));
	      Thread.sleep(1000);
	      WebElement source1 = driver.findElement(By.id("mongo"));
	      Thread.sleep(1000);
	      WebElement source3= driver.findElement(By.id("node"));
         act.dragAndDrop(source, targeted).dragAndDrop(source1, targeted).dragAndDrop(source3, targeted).perform();
//	        act.clickAndHold(source).release(targeted).perform();
	     
	}

}
