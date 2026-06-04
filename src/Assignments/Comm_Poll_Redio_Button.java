package Assignments;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;


public class Comm_Poll_Redio_Button {
	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		
		driver.findElement(By.id("poll-block-1"));
		driver.findElement(By.id("pollanswers-1")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("pollanswers-2")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("pollanswers-3")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("pollanswers-4")).click();
		Thread.sleep(1000);
		driver.close();

}
}
