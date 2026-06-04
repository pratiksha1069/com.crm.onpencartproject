package Action_Methods_MouseAndKeyboard;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class QspiderDrag_Drop_Assign {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

	ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/");
		Thread.sleep(2000);
		Actions act=new Actions(driver);
		WebElement uITesting=driver.findElement(By.xpath("//p[text()='UI Testing Concepts']"));
		act.click(uITesting).perform();
		Thread.sleep(2000);
		
		act.scrollByAmount(0, 700).perform();
		WebElement mouseAction=driver.findElement(By.xpath("//section[text()='Mouse Actions']"));
		act.click(mouseAction).perform();
		Thread.sleep(2000);
		WebElement dragAndDrop=driver.findElement(By.xpath("//section[text()='Drag & Drop']"));
		act.click(dragAndDrop).perform();
		
		Thread.sleep(2000);	
		WebElement dragPosition=driver.findElement(By.xpath("//a[text()='Drag Position']"));
		act.click(dragPosition).perform();
		
		Thread.sleep(2000);	
		WebElement  source=driver.findElement(By.xpath("//div[text()='Mobile Charger']"));
		WebElement  destination=driver.findElement(By.xpath("//div[text()='Mobile Accessories']"));
		act.dragAndDrop(source, destination).perform();

		Thread.sleep(2000);	
		WebElement  source1=driver.findElement(By.xpath("//div[text()='Mobile Cover']"));
		WebElement  destination1=driver.findElement(By.xpath("//div[text()='Mobile Accessories']"));
		act.dragAndDrop(source1, destination1).perform();
		
		Thread.sleep(2000);	
		WebElement  source2=driver.findElement(By.xpath("//div[text()='Laptop Cover']"));
		WebElement  destination2=driver.findElement(By.xpath("//div[text()='Laptop Accessories']"));
		act.dragAndDrop(source2, destination2).perform();
		
		Thread.sleep(2000);	
		WebElement  source3=driver.findElement(By.xpath("//div[text()='Laptop Charger']"));
		WebElement  destination3=driver.findElement(By.xpath("//div[text()='Laptop Accessories']"));
		act.dragAndDrop(source3, destination3).perform();
		
		//MULTIPLE POSITION
		//Drag Multiple
		
		Thread.sleep(2000);	
		WebElement dragMultiple=driver.findElement(By.xpath("//a[text()='Drag Multiple']"));
		act.click(dragMultiple).perform();
		Thread.sleep(2000);
		
		WebElement s1 = driver.findElement(By.xpath("//div[text()='Laptop Charger']"));
		s1.click();
		Thread.sleep(2000);
		
		WebElement s2 = driver.findElement(By.xpath("//div[text()='Laptop Cover']"));
		s2.click();
		Thread.sleep(2000);
		
		WebElement target = driver.findElement(By.xpath("//div[text()='Laptop Accessories']"));
		act.dragAndDrop(s1, target).perform();
		Thread.sleep(2000);
		
		WebElement s3 = driver.findElement(By.xpath("//div[text()='Mobile Cover']"));
		s3.click();
		Thread.sleep(2000);
		
		WebElement s4 = driver.findElement(By.xpath("//div[text()='Mobile Charger']"));
		s4.click();
		Thread.sleep(2000);
		
		WebElement target1 = driver.findElement(By.xpath("//div[text()='Mobile Accessories']"));
		act.dragAndDrop(s3, target1).perform();
		Thread.sleep(1000);
//		


//		driver.close();
		
	}

}
