package pageobject;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;

public class EcommercePage {

    WebDriver driver;
    WebDriverWait wait;

    // ================== CONSTRUCTOR ==================
    public EcommercePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(12));
    }

    // ================== LOCATORS ==================
    private By menuEcommerce = By.xpath("//span[normalize-space()='E-Commerce Site']");
    private By siteButton = By.xpath("//a[@class='text-blue-600']");

    private By emailField = By.id("email");
    private By passwordField = By.id("password");
    private By loginBtn = By.xpath("//button[@type='submit']");

    private By firstProduct = By.xpath("//body/div/div/div/div[3]/a[1]");

    private By addToCartBtn = By.xpath("//button[normalize-space()='Add to cart']");
    private By cartIcon = By.xpath("//span[@role='button']//*[name()='svg']");
    private By checkoutBtn = By.xpath("//span[normalize-space()='Checkout']");

    // Checkout fields
   
   private By billingEmail = By.xpath("//input[@type='email']");
    private By billingName = By.name("name");
   private  By billingName2=By.xpath("");
    private By placeOrderBtn = By.xpath("//button[contains(text(),'Place') or @type='submit']");
   

    private By successMessage = By.xpath("//*[contains(text(),'Order') or contains(text(),'Success')]");
    
    private By logoutBtn = By.xpath("//button[contains(text(),'Logout')]");

    // ================== GENERIC HELPER ==================
    private WebElement waitClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    private WebElement waitVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    private void scrollTo(WebElement element) {
        new Actions(driver).moveToElement(element).perform();
    }

    // ================== PAGE ACTION METHODS ==================

    public void openEcommerceMenu() {
        waitClickable(menuEcommerce).click();
    }

    public void openSite() {
        waitClickable(siteButton).click();
    }

    public void enterEmail(String email) {
        WebElement emailBox = waitVisible(emailField);
        emailBox.clear();
        emailBox.sendKeys(email);
    }

    public void enterPassword(String pwd) {
        WebElement passBox = waitVisible(passwordField);
        passBox.clear();
        passBox.sendKeys(pwd);
    }

    public void clickLogin() {
        waitClickable(loginBtn).submit();
    }

    public void selectProduct() {
        waitClickable(firstProduct).click();
    }

    public void addToCart() {
        WebElement addBtn = waitVisible(addToCartBtn);

        // Prevent stale + scroll fix
        scrollTo(addBtn);

        waitClickable(addToCartBtn).click();
    }

    public void openCart() {
        waitClickable(cartIcon).click();
    }

    public void checkout() {
        waitClickable(checkoutBtn).click();
    }

    public void fillCheckoutDetails(String name, String email, String address, String city) {
        waitVisible(billingEmail).sendKeys(email);
        waitVisible(billingName).sendKeys(name);
        waitVisible(billingName2).sendKeys();
    }

    public void placeOrder() {
        waitClickable(placeOrderBtn).click();
    }

    public boolean isOrderSuccess() {
        try {
            return waitVisible(successMessage).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isLogoutVisible() {
        try {
            return waitVisible(logoutBtn).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void logout() {
        waitClickable(logoutBtn).click();
    }
}
