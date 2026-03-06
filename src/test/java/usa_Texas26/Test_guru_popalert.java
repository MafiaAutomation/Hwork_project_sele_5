package usa_Texas26;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Test_guru_popalert {
@Test
	public void dulal() throws InterruptedException {
		System.setProperty("WebDriver.ChromeDriver", "C:\\Users\\Mafia Rahman\\OneDrive\\Documents\\My QA Class-Final\\3rd and 4th-jointCLASS-JAVA-API-SELENIUM\\driver\\chrome_proxy.exe");
		 WebDriver driver =new ChromeDriver();
		 driver.get("https://demo.guru99.com/test/guru99home/");
		 Thread.sleep(5000);
		 driver.manage().window().maximize();
		 
		 driver.findElement(By.linkText("Bank Project")).click();
		 Thread.sleep(5000);
		 driver.findElement(By.name("btnLogin")).click();
		 Thread.sleep(5000);
		 driver.switchTo().alert().accept();
		 driver.findElement(By.name("uid")).sendKeys("Rahmanmafia");
	}
}
