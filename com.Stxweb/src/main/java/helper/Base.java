package helper;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Base {
    
    public static WebDriver driver;
    public static Properties prop;
    
    static {
        prop = new Properties();
        try {
            FileInputStream file = new FileInputStream("TestData/UserData.properties");
            prop.load(file);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    public void setup() throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("start-maximized"); // Better than driver.manage().window().maximize()
        // Add other options if needed:
        // options.addArguments("--headless"); 
        // options.addArguments("--disable-notifications");
        
        driver = new ChromeDriver(options); // Assign to class variable
        
        driver.get("https://uat-trade.stoxkart.com/login");
        Thread.sleep(5000);
    }
}