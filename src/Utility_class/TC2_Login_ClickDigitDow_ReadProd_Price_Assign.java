package Utility_class;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class TC2_Login_ClickDigitDow_ReadProd_Price_Assign extends Base {

	public static void main(String[] args) throws InterruptedException  {
		// TODO Auto-generated method stub
      preCondition();
      login();
      driver.findElement(By.linkText("Digital downloads")).click();
      WebElement music = driver.findElement(By.xpath("//a[text()='Music 2']/../following-sibling::div[3]/div/span"));
		System.out.println(music.getText());
		Thread.sleep(2000);
		logout();
		postCondition();
      
	}

	

}
