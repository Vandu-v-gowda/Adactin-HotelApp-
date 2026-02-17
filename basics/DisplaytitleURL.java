package basics;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DisplaytitleURL {
		public static void main(String[] args) {
		// Create an instance of ChromeDriver
		WebDriver driver = new ChromeDriver();
		// Open a application
		driver.get("https://www.google.com");
		// Print the page title
		System.out.println("Page Title: " + driver.getTitle());
		//get the URL of the application
		System.out.println("URL: " + driver.getCurrentUrl());
		// Close the browser
		driver.quit();
		}
	}

