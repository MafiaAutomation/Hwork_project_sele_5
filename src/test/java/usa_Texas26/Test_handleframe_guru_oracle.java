package usa_Texas26;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Test_handleframe_guru_oracle {
@Test
	public void sarah() throws InterruptedException {
		System.setProperty("WebDriver.ChromeDriver", "C:\\Users\\Mafia Rahman\\OneDrive\\Documents\\My QA Class-Final\\3rd and 4th-jointCLASS-JAVA-API-SELENIUM\\driver\\chrome_proxy.exe");
	    WebDriver driver =new ChromeDriver();
	  
	    //handle frame
	    //driver.get("https://demo.guru99.com/V1/index.php");
	    driver.get("https://docs.oracle.com/javase/7/docs/api/");
	driver.manage().window().maximize();
	//Handle frame
		driver.switchTo().frame("packageListFrame");
		driver.findElement(By.linkText("java.applet")).click();
		
		
	}
}
