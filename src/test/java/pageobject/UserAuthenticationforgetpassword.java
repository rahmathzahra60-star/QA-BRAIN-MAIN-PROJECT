package pageobject;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class UserAuthenticationforgetpassword {
WebDriver driver;
private By forgetpasswordbnt=By.xpath("//span[normalize-space()='Forgot Password']");
private By Emailbox=By.id("email");
private By Resetpasswordbnt=By.xpath("//button[@type='submit']");

public UserAuthenticationforgetpassword(WebDriver driver)
{
 this.driver=driver	;
}
public void Selectbnt()
{
WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
WebElement bnt=wait.until(ExpectedConditions.elementToBeClickable(forgetpasswordbnt));
bnt.click();

}
public void Selectemailbox(String email)
{
WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
WebElement emailbox=wait.until(ExpectedConditions.presenceOfElementLocated(Emailbox));
emailbox.clear();
emailbox.sendKeys(email);
}
public void Selectresetbnt()
{
WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
WebElement resetbnt=wait.until(ExpectedConditions.presenceOfElementLocated(Resetpasswordbnt));
resetbnt.submit();

}
}
