package Utility_class;

import org.openqa.selenium.By;

public class TC3_Login_SearchPro_Logout_cls extends Base {
	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		preCondition();
		Thread.sleep(2000);
		login();
		driver.findElement(By.name("q")).sendKeys("laptop");
		driver.findElement(By.xpath("//input[@value='Search']")).click();
		logout();
		postCondition();
		

	}


}
