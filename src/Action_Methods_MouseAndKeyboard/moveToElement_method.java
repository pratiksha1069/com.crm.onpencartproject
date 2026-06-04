package Action_Methods_MouseAndKeyboard;



import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class moveToElement_method {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
      ChromeDriver driver = new ChromeDriver();
      driver.manage().window().maximize();
      driver.get("https://www.myntra.com/");
      Actions act = new Actions(driver);
     WebElement men = driver.findElement(By.xpath("//a[text()='Men']"));
     act.moveToElement(men).perform();
     Thread.sleep(2000);
     WebElement pant = driver.findElement(By.xpath("//a[text()='Track Pants & Joggers']"));
     act.click(pant).perform();
     driver.close();
	}

}
