package basics;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import java.time.Duration;

public class ParaBankNavigation {
    public static void main(String[] args) {
        WebDriver driver = null;
       
            // i. Launch Chrome
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
            
            // ii. Launch ParaBank
            System.out.println("1. Launching ParaBank");
            driver.get("https://parabank.parasoft.com/parabank/index.htm");
            System.out.println("ParaBank Title: " + driver.getTitle());
            
            // iii. Launch Anudip
            System.out.println("2. Launching Anudip");
            driver.get("https://learn.anudip.org/course/");
            System.out.println("Anudip Title: " + driver.getTitle());
            
            // iv. Navigate to PREVIOUS page (ParaBank)
            System.out.println("3. Going BACK to ParaBank");
            driver.navigate().back();
            System.out.println("After BACK - Title: " + driver.getTitle());
            
            // v. Navigate to NEXT page (Anudip)
            System.out.println("4. Going FORWARD to Anudip");
            driver.navigate().forward();
            System.out.println("After FORWARD - Title: " + driver.getTitle());
            
            // vi. Refresh current page
            System.out.println("5. Refreshing page");
            driver.navigate().refresh();
            System.out.println("After REFRESH - Title: " + driver.getTitle());
            
        
            if (driver != null) {
            	
            }
        }
    }

