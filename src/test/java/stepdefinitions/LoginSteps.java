package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.testng.Assert;
import pages.LoginPage;
import pages.HomePage;

public class LoginSteps {

    private LoginPage loginPage;
    private HomePage homePage;


    @Given("I am logged into Swag Labs as {string}")
    public void i_am_logged_into_swag_labs_as(String username) {
        i_am_logged_in_as(username);
    }


    @Given("I am logged in as {string}")
    public void i_am_logged_in_as(String username) {
        loginPage = new LoginPage();
        loginPage.navigateToLoginPage();
        loginPage.login(username, "secret_sauce");

        homePage = new HomePage();
        Assert.assertTrue(homePage.isLoggedIn(), "Login failed for user: " + username);
    }


    @Given("I am on the login page")
    public void i_am_on_the_login_page() {
        loginPage = new LoginPage();
        loginPage.navigateToLoginPage();
        Assert.assertTrue(loginPage.isLoginPage(), "Not on login page");
    }

    @When("I enter username {string} and password {string}")
    public void i_enter_username_and_password(String username, String password) {
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
    }

    @When("I click login button")
    public void i_click_login_button() {
        loginPage.clickLoginButton();
    }

    @Then("I should be logged in successfully")
    public void i_should_be_logged_in_successfully() {
        homePage = new HomePage();
        Assert.assertTrue(homePage.isLoggedIn(), "Login failed");
    }

    @Then("I should see {string}")
    public void i_should_see(String expectedMessage) {
         if (expectedMessage.contains("Epic sadface")) {
            String actualErrorMessage = loginPage.getErrorMessage();
            Assert.assertEquals(actualErrorMessage, expectedMessage,
                    "Error message mismatch");
        }
    }
}