package automation_Testing;
import org.openqa.selenium.chrome.ChromeDriver;

public class Food_App {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.zomato.com/");
		driver.close();
		

	}

}
