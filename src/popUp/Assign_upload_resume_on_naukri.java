package popUp;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assign_upload_resume_on_naukri {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
 ChromeDriver driver = new ChromeDriver();
 driver.manage().window().maximize();
 driver.get("https://www.naukri.com");
 driver.findElement(By.linkText("Register")).click();
 driver.findElement(By.id("name")).sendKeys("pratiksha");
 driver.findElement(By.id("email")).sendKeys("pratiksha1414@gmail.com"); 
 driver.findElement(By.id("password")).sendKeys("pratiksha@1414");
 driver.findElement(By.id("mobile")).sendKeys("9878765423");
 driver.findElement(By.cssSelector(".main-3")).click();
 WebElement upload = driver.findElement(By.xpath("//input[@type='file']"));
 upload.sendKeys("C:\\Users\\HP\\OneDrive\\Documents\\FSD.docx");
 
 driver.findElement(By.className("checkbox-wrap  ")).click();
	}

}
