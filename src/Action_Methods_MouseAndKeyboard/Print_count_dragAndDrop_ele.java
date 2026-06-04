package Action_Methods_MouseAndKeyboard;

import java.util.List;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Print_count_dragAndDrop_ele {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
	      driver.manage().window().maximize();
	      driver.get("https://demo.automationtesting.in/Static.html");
	      
	      
	        int s1=0;
			int s2=0;
			int s3=0;
	      Actions acs=new Actions(driver);
	   
	     for(int i=0;i<=9;i++) {
	    	 
	    	  WebElement source = driver.findElement(By.id("node"));
				WebElement mongo = driver.findElement(By.id("mongo"));
				WebElement angular = driver.findElement(By.id("angular"));
				WebElement target = driver.findElement(By.id("droparea"));
	    	    int randomele=(int) (Math.random()*3);
	    	 
	    	    if(randomele==0) {
		        	acs.dragAndDrop(source, target).perform();
		        	s1++;
	    	    }
	    	    else if(randomele==1){
		        	acs.dragAndDrop(mongo, target).perform();
		        	s2++;    	
		        }
	    	    else {
		        	acs.dragAndDrop(angular, target).perform();
		        	s3++;
	     }
	     
	}
	       System.out.println("node : " + s1);
			System.out.println("mongo : " + s2);
			System.out.println("angular : " + s3);
			
			

}
}
