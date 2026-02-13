package hooks;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import utils.DriverManager;

public class Hooks {
	
 
	
	@Before
	public void setUp() {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		DriverManager.setDriver(driver);
		System.out.println("Browser Launched");
	}
	
	@After
	public void tearDown() {
		DriverManager.quitDriver();
		System.out.println("Browser closed");
	}

}
