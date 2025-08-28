package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage {
    public WebDriver driver;
    WebDriverWait wait;
    public HomePage(WebDriver driver)
    {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    @FindBy(id = "searchbox_input")
    WebElement searchBoxInput;
    @FindBy(xpath = "//*[@aria-label='Search']")
    WebElement searchBtn;


    public void searchForAnItem(String searchedItem)
    {
       searchBoxInput.sendKeys(searchedItem);
       wait.until(ExpectedConditions.elementToBeClickable(searchBtn));
       searchBtn.click();
    }

}
