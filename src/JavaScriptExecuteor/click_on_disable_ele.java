package JavaScriptExecuteor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class click_on_disable_ele {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
	
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.manage().window().maximize();
		driver.get("https://www.oracle.com/in/java/technologies/downloads/");
		Thread.sleep(2000);
		WebElement jdk = driver.findElement(By.linkText("jdk-17.0.19_linux-x64_bin.rpm"));
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView(false);", jdk);
		jdk.click();
		WebElement disableElement = driver.findElement(By.linkText("Download jdk-17.0.19_linux-x64_bin.rpm"));
		js.executeScript("arguments[0].click();", disableElement);

	}

}
