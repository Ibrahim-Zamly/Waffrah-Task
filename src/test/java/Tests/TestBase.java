package Tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

public class TestBase {
    public static WebDriver driver;
    public static WebDriverWait wait;
    @BeforeTest(alwaysRun = true)
    public static void configureDriver(){
        driver = new FirefoxDriver();
        driver.navigate().to("https://duckduckgo.com/");
        driver.manage().window().maximize();
    }

    @AfterTest(alwaysRun = true)
    public void stopDriver()
    {
        driver.quit();
    }
}
