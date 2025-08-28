package Tests;

import Pages.HomePage;
import Pages.SearchPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class End2End extends TestBase {
    @Test
    public void Testing(){
        HomePage homePageObject = new HomePage(driver);
        SearchPage searchPageObject = new SearchPage(driver);
        homePageObject.searchForAnItem("TestNG");
        String assertionValue =searchPageObject.searchedTargetItem.getText();
        Assert.assertTrue(assertionValue.contains("TestNG Tutorial"));
    }
}
