package pageObject;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.messages.internal.com.google.protobuf.util.Durations;


public class Baseclass {

    public static WebDriver driver;
    public static WebDriverWait mywait;

    public static void launchBrowser() {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.get("http://demo.borland.com/InsuranceWebExtJS/index.jsf");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        mywait= new WebDriverWait(driver,Duration.ofSeconds(40));
    }

    public static void closeBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }
}
