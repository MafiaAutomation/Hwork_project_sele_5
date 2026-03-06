package usa_Texas26;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Test_bofa_scrolldown {
@Test
	public void haji() throws InterruptedException {
		System.setProperty("WebDriver.ChromeDriver", "C:\\Users\\Mafia Rahman\\OneDrive\\Documents\\My QA Class-Final\\3rd and 4th-jointCLASS-JAVA-API-SELENIUM\\driver\\chrome_proxy.exe");
	    WebDriver driver =new ChromeDriver();
	  
	    //handle frame
	    driver.get("https://www.bankofamerica.com/");
	  Thread.sleep(5000);
	driver.manage().window().maximize();
	//scroll down:
		JavascriptExecutor ab = (JavascriptExecutor)driver;
		ab.executeScript("scroll(0,200)");
		Thread.sleep(5000);
		driver.findElement(By.id("footer_bofa_locations")).click();
	
	}
}
