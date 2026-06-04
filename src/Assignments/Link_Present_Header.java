package Assignments;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Link_Present_Header {

	public static void main(String[] args) throws InterruptedException {
		
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/25-virtual-gift-card");
		driver.findElement(By.className("ico-register")).click();
		Thread.sleep(2000);
		driver.findElement(By.className("ico-login")).click();
		Thread.sleep(2000);
		driver.findElement(By.className("cart-label")).click();
		Thread.sleep(2000);
		driver.findElement(By.className("wishlist-qty")).click();
		Thread.sleep(2000);
		driver.close();
		}

}
