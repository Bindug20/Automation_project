package base;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;


public class BaseTest {
	public WebDriver driver;
	
	@BeforeClass
	public void browsersetup()
	{
		 ChromeOptions options = new ChromeOptions();
		    // Disable password manager completely
		    Map<String, Object> prefs = new HashMap<>();
		    prefs.put("credentials_enable_service", false);
		    prefs.put("profile.password_manager_enabled", false);
		    prefs.put("profile.password_manager_leak_detection", false);

		    options.setExperimentalOption("prefs", prefs);

		    //Extra arguments (important)
		    options.addArguments("--disable-notifications");
		    options.addArguments("--disable-save-password-bubble");
		    options.addArguments("--disable-infobars");

		    driver = new ChromeDriver(options);
		    driver.manage().window().maximize();
		    driver.get("https://www.saucedemo.com/");
	}
	
	@AfterClass
	public void teardown()
	{
		driver.quit();
	}

}
