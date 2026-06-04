package DropdownMenu;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assign2_Verify_HomePage_LoginPage {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		String expected_url ="https://demowebshop.tricentis.com/";
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(1000);
	    String actual_url=driver.getCurrentUrl();
	    if(expected_url.equals(actual_url)) {
			System.out.println("i am in dws home page");
		}
		else {
			driver.close();
			throw new Exception("i am  not in dws home page");
		}
	    
	    String expected_title= "Log in ";
	    driver.findElement(By.linkText("Log in")).click();
	    Thread.sleep(1000);
	    String actual_title= driver.getTitle();
	    if(expected_url.equals(actual_url)) {
			System.out.println("login successfully");
		}
		else {
			driver.close();
			throw new Exception("login not successfully");
		}
	    
	     
		Thread.sleep(1000);
		driver.close();
	}
      
}
