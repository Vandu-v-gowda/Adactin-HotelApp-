package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

public class BaseClassCBandParallel {
	private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

	public WebDriver getDriver() {
	    return driver.get();
	}

	@Parameters("browser")
	@BeforeMethod
	public void setUp(String browser) {

	    if(browser.equalsIgnoreCase("chrome")) {
	        driver.set(new ChromeDriver());
	    }
	    else if(browser.equalsIgnoreCase("firefox")) {
	        driver.set(new FirefoxDriver());
	    }

	    getDriver().manage().window().maximize();
	    getDriver().get("https://adactinhotelapp.com/");
	}

	@AfterMethod
	public void tearDown() {
	    getDriver().quit();
	    driver.remove();
	}
}
