package Utility_class;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class Functional_Testing extends Base{

    public static void testCase1() throws InterruptedException {
    	System.out.println("test case1");
    	preCondition();
		Thread.sleep(2000);
		login();
		driver.findElement(By.name("q")).sendKeys("laptop");
		driver.findElement(By.xpath("//input[@value='Search']")).click();
		logout();
		postCondition();
	}
    public static void testCase2() throws InterruptedException
    {  
        preCondition();
        login();
        driver.findElement(By.linkText("Digital downloads")).click();
        WebElement music = driver.findElement(By.xpath("//a[text()='Music 2']/../following-sibling::div[3]/div/span"));
  		System.out.println(music.getText());
  		Thread.sleep(2000);
  		logout();
  		postCondition();
    }
    public static void testCase3() throws InterruptedException{
    	System.out.println("test case3");
    	preCondition();
		Thread.sleep(2000);
		login();
		driver.findElement(By.name("q")).sendKeys("laptop");
		driver.findElement(By.xpath("//input[@value='Search']")).click();
		logout();
		postCondition();
    }
    }
	


