package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.DriverManager;

import java.time.Duration;
import java.util.List;

public class HomePage {

    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(xpath = "//span[@class='title']")
    private WebElement pageTitle;

    @FindBy(id = "react-burger-menu-btn")
    private WebElement menuButton;

    @FindBy(xpath = "//div[@class='app_logo']")
    private WebElement appLogo;

    @FindBy(xpath = "//div[@class='inventory_list']")
    private WebElement inventoryList;

    public HomePage() {
        this.driver = DriverManager.getDriver();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    public boolean isLoggedIn() {
        try {

            boolean hasProductsPage = pageTitle.isDisplayed() &&
                    pageTitle.getText().equals("Products");
            boolean hasAppLogo = appLogo.isDisplayed();
            boolean hasInventory = inventoryList.isDisplayed();
            boolean hasMenuButton = menuButton.isDisplayed();


            boolean hasCorrectUrl = driver.getCurrentUrl().contains("inventory.html");

            return hasProductsPage && hasAppLogo && hasInventory &&
                    hasMenuButton && hasCorrectUrl;
        } catch (Exception e) {
            return false;
        }
    }


}