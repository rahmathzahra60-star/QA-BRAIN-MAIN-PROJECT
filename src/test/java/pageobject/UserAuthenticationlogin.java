package pageobject;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class UserAuthenticationlogin {
WebDriver driver;

private By Email=By.id("email");
private By Password=By.id("password");
private By Submitbnt=By.xpath("//button[@type='submit']");
private By feedback=By.xpath("//button[@type='submit']");



public  UserAuthenticationlogin(WebDriver driver)
{
	this.driver=driver;
}
public void SelectEmail(String name)
{
WebDriverWait wait =new WebDriverWait(driver,Duration.ofSeconds(10));
WebElement email=wait.until(ExpectedConditions.presenceOfElementLocated(Email));
JavascriptExecutor js= (JavascriptExecutor)driver;
js.executeScript("arguments[0].click();",email );
}
public void SelectPassword(String password)
{
WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
WebElement passwrd=wait.until(ExpectedConditions.presenceOfElementLocated(Password));
JavascriptExecutor js =(JavascriptExecutor)driver;
js.executeScript("arguments[0].click();", passwrd);
}
public void Submitbnt()
{
WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
WebElement bnt=wait.until(ExpectedConditions.presenceOfElementLocated(Submitbnt));
JavascriptExecutor js=(JavascriptExecutor)driver;
js.executeScript("arguments[0].click();", bnt);

}
public void Feedback(String message)
{
WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
WebElement feedbackbnt=wait.until(ExpectedConditions.elementToBeClickable(feedback));
JavascriptExecutor js=(JavascriptExecutor)driver;
js.executeScript("arguments[0].click();",feedbackbnt);
}
}
