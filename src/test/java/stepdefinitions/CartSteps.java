package stepdefinitions;

import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.testng.Assert;
import pages.ProductsPage;
import java.util.List;

public class CartSteps {

    private ProductsPage productsPage;

    @When("I click the first add to cart button")
    public void i_click_the_first_add_to_cart_button() {
        productsPage = new ProductsPage();

        List<String> allProducts = productsPage.getAllProductNames();
        if (!allProducts.isEmpty()) {
            System.out.println("First product name: " + allProducts.get(0));
        }

        productsPage.clickFirstAddToCart();

        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("First product added to cart");
    }

    @Then("cart badge should show {int} item")
    public void cart_badge_should_show_item(int expectedCount) {
        productsPage = new ProductsPage();
        productsPage.printCartStatus();

        String actualCount = productsPage.getCartBadgeCount();
        System.out.println("Expected cart badge: " + expectedCount);
        System.out.println("Actual cart badge: " + actualCount);

        Assert.assertEquals(actualCount, String.valueOf(expectedCount),
                "Cart badge should show " + expectedCount + " item(s)");
    }

    @Then("the first product should be in cart")
    public void the_first_product_should_be_in_cart() {
        productsPage = new ProductsPage();
        List<String> allProducts = productsPage.getAllProductNames();
        if (!allProducts.isEmpty()) {
            String firstProductName = allProducts.get(0);
            Assert.assertTrue(productsPage.isProductInCart(firstProductName),
                    "First product should be in cart: " + firstProductName);
        } else {
            Assert.fail("No products found on the page");
        }
    }
}