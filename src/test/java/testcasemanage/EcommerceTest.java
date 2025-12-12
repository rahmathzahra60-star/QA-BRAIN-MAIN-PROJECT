package testcasemanage;
import utilize.Basedata;
import org.testng.annotations.*;


public class EcommerceTest extends Basedata{

    
    pageobject.EcommercePage page;


    @BeforeMethod
    public void setup() {
       
        page = new pageobject.EcommercePage(driver);
    }

   
    // ============= FULL TEST =============
    @Test
    public void fullEcommerceFlow() {
    	page.openEcommerceMenu();
    	page.openSite();
    	page.enterEmail("test@qabrains.com");
    	page.enterPassword("Password123");
    	page.clickLogin();
        page.selectProduct();
        page.addToCart();
        page.openCart();
        page.checkout();
     
        page.placeOrder();
        if (page.isOrderSuccess()) {
            System.out.println("ORDER SUCCESSFUL");
        } else {
            System.out.println("ORDER FAILED");
        }

          // 10) Logout
        if (page.isLogoutVisible()) {
            page.logout();
            System.out.println("LOGOUT DONE");
        }
    }
}
