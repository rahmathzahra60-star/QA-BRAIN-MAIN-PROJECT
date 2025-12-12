package utilize;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class Basedata {
protected WebDriver driver;
protected WebDriverWait wait;
@BeforeMethod
public void  UrlLaunch()
{
driver =new ChromeDriver();
driver.navigate().to("https://practice.qabrains.com/");
driver.manage().window().maximize();
}
@AfterMethod
public void QuitBrowser()
{
driver.quit();
}
}
