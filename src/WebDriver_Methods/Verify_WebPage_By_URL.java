package WebDriver_Methods;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Verify_WebPage_By_URL {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
   String expected_url="https://demowebshop.tricentis.com";
   WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.navigate().to ("https://demowebshop.tricentis.com/");
	Thread.sleep(2000);
	String actual_url=driver.getCurrentUrl();
	if(expected_url.equals(actual_url)) {
		System.out.println("i am in dws page");
	}
	else {
		driver.close();
		throw new Exception("i am  not in dws page");
	}
	driver.close();

}
}
