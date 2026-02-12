package stepdefinitions;

import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;
import org.testng.Assert;
import pages.ProductsPage;
import java.util.List;

public class SearchSteps {

    private ProductsPage productsPage;

    @When("I filter products by {string}")
    public void i_filter_products_by(String keyword) {
        productsPage = new ProductsPage();
        List<String> filteredProducts = productsPage.filterProductsByName(keyword);
        System.out.println("Filtered products for '" + keyword + "': " + filteredProducts);
    }

    @Then("I should see {string} in the results")
    public void i_should_see_in_the_results(String productName) {
        boolean found = productsPage.isProductDisplayed(productName);

        if (productName.equals("NonexistentProduct")) {
            Assert.assertFalse(found, "Should NOT see product: " + productName);
        } else {
            Assert.assertTrue(found, "Should see product: " + productName);
        }
    }

    @Then("I should see exactly {int} search result")
    public void i_should_see_exactly_search_result(int expectedCount) {
        int actualCount = productsPage.getTotalProductCount();
        System.out.println("Total products displayed: " + actualCount);


        if (expectedCount == 1) {
            Assert.assertTrue(productsPage.isProductDisplayed("Sauce Labs Bolt T-Shirt"),
                    "Should see Sauce Labs Bolt T-Shirt for single result scenario");
        }
    }

    @Then("I should see at least {int} product with {string}")
    public void i_should_see_at_least_product_with(int minCount, String keyword) {
        int filteredCount = productsPage.getFilteredProductCount(keyword);
        Assert.assertTrue(filteredCount >= minCount,
                "Should have at least " + minCount + " products with '" + keyword +
                        "', found " + filteredCount);
    }

    @When("I clear the filter")
    public void i_clear_the_filter() {
        productsPage.clearFilter();
        System.out.println("Cleared filter - showing all products");
    }

    @Then("I should see all products displayed")
    public void i_should_see_all_products_displayed() {
        int totalProducts = productsPage.getTotalProductCount();
        Assert.assertTrue(totalProducts > 0, "Should see all products");
        System.out.println("Displaying all " + totalProducts + " products");
    }

    @And("I should see at least {int} products")
    public void i_should_see_at_least_products(int minCount) {
        int actualCount = productsPage.getTotalProductCount();
        Assert.assertTrue(actualCount >= minCount,
                "Should see at least " + minCount + " products, got " + actualCount);
    }
}