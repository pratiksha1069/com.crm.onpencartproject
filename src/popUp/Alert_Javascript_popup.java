package popUp;

import org.bouncycastle.jcajce.provider.symmetric.ARC4.Base;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alert_Javascript_popup extends Base{

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
//		preCondition();
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com");
		driver.findElement(By.cssSelector(".button-1.search-box-button")).click();
		Alert alt = driver.switchTo().alert();
		Thread.sleep(1000);
		System.out.print(alt.getText());
		Thread.sleep(1000);
		alt.accept();
		driver.quit();
    	
    	

	}

	
}
