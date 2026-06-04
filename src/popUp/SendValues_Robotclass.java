package popUp;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SendValues_Robotclass {

	public static void main(String[] args) throws AWTException, InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
	 driver.findElement(By.id("small-searchterms")).click();
		Robot bot = new Robot();
		Thread.sleep(1000);
		bot.keyPress(KeyEvent.VK_P);
		Thread.sleep(1000);
		bot.keyPress(KeyEvent.VK_R);
		Thread.sleep(1000);
		bot.keyPress(KeyEvent.VK_A);
		Thread.sleep(1000);
		bot.keyPress(KeyEvent.VK_T);
		Thread.sleep(1000);
		bot.keyPress(KeyEvent.VK_U);
		Thread.sleep(1000);
		
		bot.keyRelease(KeyEvent.VK_P);
		bot.keyRelease(KeyEvent.VK_R);
		bot.keyRelease(KeyEvent.VK_A);
		bot.keyRelease(KeyEvent.VK_T);
		bot.keyRelease(KeyEvent.VK_U);
		


	}

}
