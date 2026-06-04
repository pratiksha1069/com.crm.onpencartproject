package popUp;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUpload_popup {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      ChromeDriver driver = new ChromeDriver();
      driver.manage().window().maximize();
      driver.get("https://www.ilovepdf.com/word_to_pdf");
       WebElement upload = driver.findElement(By.xpath("//input[@type='file']"));
       upload.sendKeys("C:\\Users\\HP\\OneDrive\\Documents\\FSD.docx");
	}

}
