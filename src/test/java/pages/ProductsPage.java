package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.DriverManager;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class ProductsPage {

    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(xpath = "//button[contains(text(),'Add to cart')]")
    private List<WebElement> addToCartButtons;

    @FindBy(xpath = "//div[@class='inventory_item_name ']")
    private List<WebElement> productNames;

    public ProductsPage() {
        this.driver = DriverManager.getDriver();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    public void clickFirstAddToCart() {
        if (!addToCartButtons.isEmpty()) {
            WebElement firstAddToCartButton = addToCartButtons.get(0);

            String productName = "";
            try {
                productName = productNames.get(0).getText();
                System.out.println("Attempting to add to cart: " + productName);
            } catch (Exception e) {
                System.out.println("Adding first product to cart");
            }

            wait.until(ExpectedConditions.elementToBeClickable(firstAddToCartButton));

            try {
                System.out.println("Clicking add to cart button...");
                firstAddToCartButton.click();

                try {
                    wait.until(ExpectedConditions.textToBePresentInElement(
                            firstAddToCartButton, "Remove"));
                    System.out.println("SUCCESS: Button changed to 'Remove'");
                } catch (Exception e) {
                    System.out.println("Trying JavaScript click...");


                    ((org.openqa.selenium.JavascriptExecutor) driver)
                            .executeScript("arguments[0].click();", firstAddToCartButton);


                    try {
                        wait.until(ExpectedConditions.textToBePresentInElement(
                                firstAddToCartButton, "Remove"));
                        System.out.println("SUCCESS: JavaScript click worked!");
                    } catch (Exception ex){}
                }
            } catch (Exception e) {
                System.out.println("ERROR clicking button: " + e.getMessage());
                throw e;
            }


            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        } else {
            throw new RuntimeException("No 'Add to cart' buttons found on the page");
        }
    }

    public List<String> filterProductsByName(String keyword) {
        List<String> filteredProducts = new ArrayList<>();
        List<String> allProducts = getAllProductNames();

        for (String product : allProducts) {
            if (product.toLowerCase().contains(keyword.toLowerCase())) {
                filteredProducts.add(product);
            }
        }
        System.out.println("Filtered products for '" + keyword + "': " + filteredProducts);
        return filteredProducts;
    }



    public boolean isProductDisplayed(String productName) {
        return getAllProductNames().contains(productName);
    }


    public int getFilteredProductCount(String keyword) {
        return filterProductsByName(keyword).size();
    }


    public void clearFilter() {
        System.out.println("Clearing filter");
        try {
            driver.findElement(By.xpath("//button[contains(text(),'Clear')]")).click();
        } catch (Exception e) {
            driver.navigate().refresh();
        }
    }


    public String getCartBadgeCount() {
        try {
            WebDriverWait longWait = new WebDriverWait(driver, Duration.ofSeconds(5));

            List<WebElement> badges = driver.findElements(By.xpath("//span[@class='shopping_cart_badge']"));

            if (!badges.isEmpty() && badges.get(0).isDisplayed()) {
                String count = badges.get(0).getText();
                System.out.println("Cart badge found with count: " + count);
                return count;
            } else {
                System.out.println("Cart badge not visible or doesn't exist");
                return "0";
            }
        } catch (Exception e) {
            System.out.println("Error checking cart badge: " + e.getMessage());
            return "0";
        }
    }


    public List<String> getAllProductNames() {
        return productNames.stream()
                .map(WebElement::getText)
                .toList();
    }

    public int getTotalProductCount() {
        return productNames.size();
    }


    public List<String> getProductsInCart() {
        List<String> productsInCart = new ArrayList<>();

        for (int i = 0; i < productNames.size(); i++) {
            String productName = productNames.get(i).getText();
            try {
                String removeButtonXpath = String.format(
                        "//div[text()='%s']/ancestor::div[@class='inventory_item']//button[contains(text(),'Remove')]",
                        productName);

                driver.findElement(By.xpath(removeButtonXpath));
                productsInCart.add(productName);
            } catch (Exception e) {

            }
        }
        return productsInCart;
    }

    public boolean isProductInCart(String productName) {
        return getProductsInCart().contains(productName);
    }

    public void printCartStatus() {
        System.out.println("=== Cart Status ===");


        String badgeCount = getCartBadgeCount();
        System.out.println("Cart badge count: " + badgeCount);


        List<String> inCartProducts = new ArrayList<>();
        try {
            List<WebElement> allRemoveButtons = driver.findElements(
                    By.xpath("//button[contains(text(),'Remove')]"));

            for (WebElement removeButton : allRemoveButtons) {
                if (removeButton.isDisplayed()) {

                    try {
                        WebElement productElement = removeButton.findElement(
                                By.xpath("./ancestor::div[@class='inventory_item']//div[@class='inventory_item_name ']"));
                        inCartProducts.add(productElement.getText());
                    } catch (Exception e) {
                        inCartProducts.add("Unknown product");
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("Error checking remove buttons: " + e.getMessage());
        }

        System.out.println("Products with 'Remove' button (in cart): " + inCartProducts);
        System.out.println("Total products in cart: " + inCartProducts.size());


        try {
            List<String> productsInCart = getProductsInCart();
            System.out.println("Products in cart (via getProductsInCart): " + productsInCart);
        } catch (Exception e) {
            System.out.println("Error checking products in cart: " + e.getMessage());
        }

    }


}