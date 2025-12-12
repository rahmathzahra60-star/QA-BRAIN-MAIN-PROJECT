package testcasemanage;
import org.testng.annotations.Test;

import pageobject.DragDropPage;
import utilize.Basedata;

public class DragDropTest extends Basedata {

    @Test
    public void Dragdrop1() {

        DragDropPage dp = new DragDropPage(driver);
        dp.selectbnt();
        dp.dragAll();

       
    }
}
