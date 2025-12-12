package pageobject;

import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Formpage {
WebDriver driver;

    private By Formbnt=By.xpath("//span[normalize-space()='Form Submission']");
    // ===== TEXT FIELDS =====
    private By nameField = By.id("name");
    private By emailField = By.id("email");
    private By contactField = By.id("contact");
    private By dateField = By.id("date");
    private By uploadFile = By.id("file");

    // ===== RADIO BUTTONS (Color) =====
    private By colorRed = By.xpath("//span[normalize-space()='Red']");
    private By colorGreen = By.xpath("//label[@for='Green']");
    private By colorBlue = By.xpath("//label[@for='Blue']");
    private By colorYellow = By.xpath("//label[@for='Yellow']");

    // ===== CHECKBOXES (Food Menu) =====
    private By pasta = By.xpath("//label[@for='Pasta']");
    private By pizza = By.xpath("//label[@for='Pizza']");
    private By burger = By.xpath("//label[@for='Burger']");
    private By sandwich = By.xpath("//label[@for='Sandwich']");

    // ===== DROPDOWN =====
    private By countryDropdown = By.xpath("//select[@id='country']");

    // ===== BUTTONS =====
    private By submitBtn = By.xpath("//button[contains(text(),'Submit')]");


    // ======= Constructor =======
    public  Formpage(WebDriver driver) {
        this.driver = driver;
    }

    // ====== METHODS ======
    public void Selectbnt()
    {
     WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
     WebElement bnt=wait.until(ExpectedConditions.visibilityOfElementLocated(Formbnt));
     bnt.click();
    }
    public void enterName(String name) {
    	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
    	WebElement namefield1=wait.until(ExpectedConditions.visibilityOfElementLocated(nameField));
        namefield1.sendKeys(name);
    }

    public void enterEmail(String email) {
    	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
        WebElement email1=wait.until(ExpectedConditions.presenceOfElementLocated(emailField));
        email1.sendKeys(email);
    }

    public void enterContact(String number) {
    	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
    	WebElement contact=wait.until(ExpectedConditions.presenceOfElementLocated( contactField));
    	contact.clear();
    	contact.sendKeys(number);
    }

    public void selectDate(String date) {
    	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10)); 
    	WebElement date1=wait.until(ExpectedConditions.presenceOfElementLocated(dateField));
    	date1.clear();
    	date1.sendKeys(date);
    }

    public void uploadFile(String path) {
    	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
    	WebElement path1=wait.until(ExpectedConditions.elementToBeClickable(uploadFile));
        path1.sendKeys(path);
    }

    // Radio Select
    public void jsClick(By locator) {
        WebElement element = driver.findElement(locator);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", element);
        js.executeScript("arguments[0].click();", element);
    }
    public void selectRed() {
        jsClick(colorRed);
    }

    public void selectGreen() {
        jsClick(colorGreen);
    }

    public void selectBlue() {
        jsClick(colorBlue);
    }

    public void selectYellow() {
        jsClick(colorYellow);
    }
    public void selectPasta() {
        jsClick(pasta);
    }

    public void selectPizza() {
        jsClick(pizza);
    }

    public void selectBurger() {
        jsClick(burger);
    }

    public void selectSandwich() {
        jsClick(sandwich);
    }

   /* public void selectRed() {
    	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
    	WebElement colour1=wait.until(ExpectedConditions.elementToBeClickable(colorRed));
    	colour1.click();}
    public void selectGreen() {
    	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
    	WebElement colour2=wait.until(ExpectedConditions.elementToBeClickable(colorGreen));
    	colour2.click();}
    public void selectBlue() { 
    	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
    	WebElement colour3=wait.until(ExpectedConditions.elementToBeClickable(colorBlue));
    	colour3.click();
    }
    public void selectYellow() { 
    WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
    WebElement colour4=wait.until(ExpectedConditions.elementToBeClickable(colorYellow));
    colour4.click();
    }

    // Checkboxes
    
    public void selectPasta() {
    WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
    WebElement food1=wait.until(ExpectedConditions.elementToBeClickable(pasta));
    food1.click();
    }
    public void selectPizza() { 
    WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
    WebElement food2=wait.until(ExpectedConditions.elementToBeClickable(pizza));
    food2.click();
    }
    public void selectBurger() { 
    WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
    WebElement food3=wait.until(ExpectedConditions.elementToBeClickable(burger));
    food3.click();
    }
    public void selectSandwich() { 
    WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
    WebElement food4=wait.until(ExpectedConditions.elementToBeClickable(sandwich));
    food4.click();
    
    }*/

    // Dropdown
  /*  public void selectCountry(String value) {
    	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
        WebElement dd = wait.until(ExpectedConditions.elementToBeClickable(countryDropdown));
        Select select = new Select(dd);
        select.selectByVisibleText(value);

        dd.sendKeys(value);  // works for Angular forms
    }
*/  // Dropdown - Select class only
    public void selectCountry(String value) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement dd = wait.until(
                ExpectedConditions.elementToBeClickable(countryDropdown)
        );
        Select select = new Select(dd);
        select.selectByVisibleText(value);
    }

    public void clickSubmit() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement btn = wait.until(
                ExpectedConditions.presenceOfElementLocated(submitBtn)
        );
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", btn);
        js.executeScript("arguments[0].click();", btn);
    }
    private By allErrors = By.cssSelector(".text-danger");

    public List<String> getAllErrors() {
        List<WebElement> list = driver.findElements(allErrors);
        return list.stream().map(x -> x.getText()).collect(Collectors.toList());
    }

}


