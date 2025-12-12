
package pageobject;

import java.time.Duration;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class UserAuthenticationregistaration {

    WebDriver driver;

    private By selectregistaration = By.xpath("//span[normalize-space()='Registration']");
    private By selectname = By.id("name");
    private By selectcountry = By.id("country");
    private By selecteacttype = By.id("account");
    private By email = By.id("email");
    private By password = By.id("password");
    private By cofirmpassword = By.id("confirm_password");
    private By Loginbnt = By.id("login");
    private By errormsg = By.xpath("//p[contains(@class,'text-red')]");

    public UserAuthenticationregistaration(WebDriver driver) {
        this.driver = driver;
    }

    // ==========================
    // CLICK REGISTRATION BUTTON
    // ==========================
    public void Selectbnt() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement regbnt = wait.until(ExpectedConditions.elementToBeClickable(selectregistaration));
        regbnt.click();
    }

    // ==========================
    // ENTER NAME
    // ==========================
    public void Selectname(String name) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement name1 = wait.until(ExpectedConditions.elementToBeClickable(selectname));
        name1.clear();

        if (name != null) {
            name1.sendKeys(name);
        }
    }

    // ==========================
    // SELECT COUNTRY
    // ==========================
    public void Selectcountry(String country) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement contrydropdown = wait.until(ExpectedConditions.visibilityOfElementLocated(selectcountry));
        Select select = new Select(contrydropdown);

        if (country == null || country.trim().isEmpty()) {
            System.out.println("⚠ Country is empty — Skipping dropdown selection");
            return;
        }

        select.selectByValue(country.trim());
    }

    // ==========================
    // SELECT ACCOUNT TYPE
    // ==========================
    public void Selectacttype(String accountType) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement acttypedropdown = wait.until(ExpectedConditions.visibilityOfElementLocated(selecteacttype));
        Select select = new Select(acttypedropdown);

        if (accountType == null || accountType.trim().isEmpty()) {
            System.out.println("⚠ Account Type is empty — Skipping dropdown selection");
            return;
        }

        select.selectByVisibleText(accountType.trim());
    }

    // ==========================
    // EMAIL
    // ==========================
    public void Selectemail(String Email) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement email1 = wait.until(ExpectedConditions.presenceOfElementLocated(email));
        email1.clear();

        if (Email != null) {
            email1.sendKeys(Email);
        }
    }

    // ==========================
    // PASSWORD
    // ==========================
    public void Selectpassword(String Password) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement pswrd = wait.until(ExpectedConditions.visibilityOfElementLocated(password));
        pswrd.clear();

        if (Password != null) {
            pswrd.sendKeys(Password);
        }
    }

    // ==========================
    // CONFIRM PASSWORD
    // ==========================
    public void Selectconfirmpassword(String confirmpass) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement confirmpasswrd = wait.until(ExpectedConditions.visibilityOfElementLocated(cofirmpassword));
        confirmpasswrd.clear();

        if (confirmpass != null) {
            confirmpasswrd.sendKeys(confirmpass);
        }
    }

    // ==========================
    // CLICK LOGIN BUTTON
    // ==========================
    public void Selectloginbnt() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement bnt = wait.until(ExpectedConditions.elementToBeClickable(Loginbnt));

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", bnt);
    }

    // ==========================
    // CAPTURE ALL ERROR MESSAGES
    // ==========================
    public List<String> getAllErrorMessages() {
        try {
            waitForVisible(errormsg);
            return driver.findElements(errormsg).stream()
                    .map(WebElement::getText)
                    .map(String::trim)
                    .filter(text -> !text.isEmpty())
                    .collect(Collectors.toList());
        } catch (TimeoutException e) {
            return Collections.emptyList();
        }
    }

	private void waitForVisible(By errormsg2) {
		
		
	}

}

 /*
public class UserAuthenticationregistaration {
WebDriver driver;
private By selectregistaration=By.xpath("//span[normalize-space()='Registration']");
private By selectname=By.id("name");
private By selectcountry=By.id("country");
private By selecteacttype=By.id("account");
private By email=By.id("email");
private By password=By.id("password");
private By cofirmpassword=By.id("confirm_password");
private By Loginbnt=By.id("login");
private By errormsg=By.xpath("//p[contains(@class,'text-red')]");


public  UserAuthenticationregistaration(WebDriver driver)
{
	this.driver=driver;
}
public void Selectbnt()
{
WebDriverWait wait =new WebDriverWait(driver,Duration.ofSeconds(10));
WebElement regbnt=wait.until(ExpectedConditions.presenceOfElementLocated(selectregistaration));
regbnt.click();

}
public void Selectname(String name)
{
WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
WebElement name1=wait.until(ExpectedConditions.elementToBeClickable(selectname));
name1.clear();
name1.sendKeys(name);
}
public void Selectcountry(String country)
{
WebDriverWait wait =new WebDriverWait(driver,Duration.ofSeconds(10));
WebElement contrydropdown=wait.until(ExpectedConditions.visibilityOfElementLocated(selectcountry));
Select selectcountrydropdown=new Select(contrydropdown);
selectcountrydropdown.selectByValue(country);

}
public void Selectacttype(String Acounttype)
{
WebDriverWait wait =new WebDriverWait(driver,Duration.ofSeconds(10));
WebElement acttypedropdown=wait.until(ExpectedConditions.visibilityOfElementLocated(selecteacttype));
Select selectcountrydropdown=new Select(acttypedropdown);
selectcountrydropdown.selectByVisibleText(Acounttype);

}
public void Selectemail(String Email)
{
WebDriverWait wait =new WebDriverWait(driver,Duration.ofSeconds(10));
WebElement email1=wait.until(ExpectedConditions.presenceOfElementLocated(email));
email1.clear();
email1.sendKeys(Email);
}
public void Selectpassword(String Password)
{
WebDriverWait wait =new WebDriverWait(driver,Duration.ofSeconds(10));
WebElement pswrd=wait.until(ExpectedConditions.visibilityOfElementLocated(password));
pswrd.clear();
pswrd.sendKeys(Password);
}
public void Selectconfirmpassword(String confirmpass)
{
WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(10));
WebElement confirmpasswrd=wait.until(ExpectedConditions.visibilityOfElementLocated(cofirmpassword));
confirmpasswrd.clear();
confirmpasswrd.sendKeys(confirmpass);

}
public void Selectloginbnt() throws InterruptedException 
{
Thread.sleep(5000);
WebDriverWait wait =new WebDriverWait(driver,Duration.ofSeconds(10));
WebElement bnt=wait.until(ExpectedConditions.elementToBeClickable(Loginbnt));
JavascriptExecutor js = (JavascriptExecutor) driver;
js.executeScript("arguments[0].click();", bnt);


}
public List<String> getAllErrorMessages() {
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    wait.until(ExpectedConditions.visibilityOfElementLocated(errormsg));

    return driver.findElements(errormsg).stream()
            .map(e -> e.getText().trim())
            .filter(t -> !t.isEmpty())
            .collect(Collectors.toList());
}
}

/* Capture all error messages
WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
List<WebElement> errors = wait.until(
        ExpectedConditions.visibilityOfAllElementsLocatedBy(
                (errormsg)
        )
);
}
*/

