package usa_Texas26;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class Test_action_ebay_01 {

	@Test
	public void tara() throws InterruptedException {
		//-1)sep-up the system
	    System.setProperty("WebDriver.Chrome.driver", "C:\\Users\\Mafia Rahman\\OneDrive\\Documents\\My QA Class-Final\\3rd and 4th-jointCLASS-JAVA-API-SELENIUM\\driver\\chrome_proxy.exe");
		
	    //-2)create webDriver object
	   WebDriver driver= new ChromeDriver();
		
	    //-3)use get()method to open a website
		
		driver.get("https://www.ebay.com/");
				
		
		Thread.sleep(5000);
		driver.manage().window().maximize();
		
		Actions ab =new Actions(driver);
		ab.moveToElement(driver.findElement(By.linkText("Motors"))).build().perform();
		Thread.sleep(5000);
		driver.findElement(By.linkText("All Parts & Accessories")).click();
	
	}
}
