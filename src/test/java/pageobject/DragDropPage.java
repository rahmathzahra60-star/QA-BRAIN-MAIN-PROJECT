package pageobject;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DragDropPage {

    WebDriver driver;

    public DragDropPage(WebDriver driver) {
        this.driver = driver;
    }

    // Correct locators from the site
    private By dpbnt=By.xpath("//span[normalize-space()='Drag and Drop List']");
    private By draggable1 = By.xpath("//div[@class='w-30 h-30 text-white flex items-center justify-center font-bold cursor-move mb-5 sm:0']");
    private By droppable2 = By.xpath("//div[@class='max-w-96 sm:w-96 h-64 flex items-center justify-center font-bold relative transition-all border-gray-300 bg-gray-100 text-black']");

    public void selectbnt()
    {
    	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
    	WebElement bnt=wait.until(ExpectedConditions.elementToBeClickable(dpbnt));
    	bnt.click();
    }

    public void dragAndDrop(By source, By target) {
    	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
        WebElement s = wait.until(ExpectedConditions.visibilityOfElementLocated(source));
        WebElement t =wait.until(ExpectedConditions.visibilityOfElementLocated(target));

        Actions act = new Actions(driver);
        act.dragAndDrop(s, t).perform();
    }

    public void dragAll() {
        dragAndDrop(draggable1, droppable2);
        
     }
    
}
