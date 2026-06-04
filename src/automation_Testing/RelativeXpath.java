package automation_Testing;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RelativeXpath {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
//		driver.get("https://demowebshop.tricentis.com/");
//		Thread.sleep(2000);
//      xpath by Attribute
//		WebElement gift25 = driver.findElement(By.xpath("//input[@value='Add to cart']"));
//		gift25.click();
		
		
//      xpath by group of index
//		driver.findElement(By.xpath("(//input[@value='Add to cart'])[2]")).click();
//		Thread.sleep(2000);
		
		
//      xpath by text function		
//		String str =driver.findElement(By.xpath("//strong[text()='Manufacturers']")).getText();
//		System.out.println(str);
	
		
//		xpath by contains by text
//		driver.findElement(By.xpath("//a[contains(text(),'Digital downloads')]")).click();
	
		
//      xpath by contains function by class attribute		
//		driver.findElement(By.xpath("//input[contains(@class,'search-box-text ')]")).sendKeys("Laptop");
//		Thread.sleep(2000);
		
		
//		xpath by group of function
//		WebElement newslettor = driver.findElement(By.xpath("(//strong)[4]"));
//		System.out.println(newslettor.getText());
//		Thread.sleep(2000);
		
//      xpath by dependent and independent ele		
//		WebElement giftcard = driver.findElement(By.xpath("//a[text()='$25 Virtual Gift Card']/../following-sibling::div[3]/div/span"));
//		System.out.println(giftcard.getText());
//		
		
		driver.get("https://demowebshop.tricentis.com/digital-downloads");
		//2nd ele
//		WebElement music = driver.findElement(By.xpath("//a[text()='Music 2']/../following-sibling::div[3]/div/span"));
//		System.out.println(music.getText());
//		Thread.sleep(2000);
		
        //3rd ele(with sibling traversing		
//		WebElement music2 = driver.findElement(By.xpath("(//a[text()='Music 2']/../following-sibling::div[3]/div/span)[2]"));
//		System.out.println(music2.getText());
		
//		3rd ele(without sibling traversing)
		 WebElement music2 = driver.findElement(By.xpath("(//a[text()='Music 2']/../../div[3]/div/span)[2]"));
		 System.out.println(music2.getText());
     	 driver.close();
				
		
	}

}
