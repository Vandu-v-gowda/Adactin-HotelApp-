package basics;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebElement;
import java.time.Duration;

public class AnudipLogin {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        
        driver.get("https://learn.anudip.org");
        System.out.println("Page Title: " + driver.getTitle());
        
        // 1. Username - By ID
        WebElement username = driver.findElement(By.id("username"));
        username.sendKeys("AF05037180");
        System.out.println("Username entered using By.id()");
        
        // 2. Password - By ID  
        WebElement password = driver.findElement(By.id("password"));
        password.sendKeys("van123");
        System.out.println("Password entered using By.id()");
        
        // 3. Login Button - By className
        WebElement loginBtn = driver.findElement(By.className("btn-primary"));
        loginBtn.click();
        System.out.println("Login clicked using By.className()");
        
        Thread.sleep(3000);
        driver.quit();
    }
}
