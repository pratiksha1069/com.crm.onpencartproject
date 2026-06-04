package popUp;


import java.awt.Desktop.Action;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

import Utility_class.Base;
public class Alert_Assign  {

	public static void main(String[] args) throws InterruptedException  {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.automationtesting.in/Alerts.html");
        Thread.sleep(2000);
        
        //single alert
       driver.findElement(By.cssSelector(".btn.btn-danger")).click();
       Alert alt = driver.switchTo().alert();
       Thread.sleep(2000);
       alt.accept();
       Thread.sleep(2000);
       
       //confirmation alert 
       driver.findElement(By.partialLinkText("Alert with OK & Cancel")).click();
       driver.findElement(By.cssSelector(".btn.btn-primary")).click();
       Thread.sleep(2000);
       driver.switchTo().alert().dismiss();
       
       //prompt alert
       driver.findElement(By.partialLinkText("Alert with Textbox")).click();
       driver.findElement(By.cssSelector(".btn.btn-info")).click();
        
       
       driver.quit();
	}
}
