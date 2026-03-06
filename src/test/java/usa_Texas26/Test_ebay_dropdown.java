package usa_Texas26;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class Test_ebay_dropdown {
@Test
	public void red() throws InterruptedException {
		//drop down
		System.setProperty("WebDriver.Chrome.driver","C:\\Users\\Mafia Rahman\\OneDrive\\Documents\\My QA Class-Final\\3rd and 4th-jointCLASS-JAVA-API-SELENIUM\\driver\\chrome_proxy.exe");
		 
		WebDriver driver= new ChromeDriver();
		driver.get("https://www.ebay.com/");
	 driver.manage().window().maximize();
	 Thread.sleep(5000);
	 Select xy = new Select(driver.findElement(By.id("gh-cat")));
	 xy.selectByVisibleText("Crafts");

}
}
