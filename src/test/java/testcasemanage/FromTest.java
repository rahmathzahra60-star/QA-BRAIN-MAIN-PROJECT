package testcasemanage;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import pageobject.Formpage;
import utilize.Basedata;



public class FromTest extends Basedata {

	  Formpage form;
	    @BeforeMethod
	    public void setupPage() {
	        form = new Formpage(driver); // driver from Base class
	  

	    }
	@Test
	public void Validform()
	{
	 form.Selectbnt();
	 form.enterName("Rahmathoufy");
	 form.enterEmail("hohegan651@dlbazi.com");
	 form.enterContact("07428723247");
	 form.selectDate("23/03/2002");
	 form.uploadFile("C:\\Users\\DELL\\Downloads\\empty.txt");
	 form.selectRed();
	 form.selectBurger();
	 form.selectCountry("India");
	 form.clickSubmit();
	}
	@Test
	public void InvalidForm() {
	    form.Selectbnt();
	    form.enterName("12345");                     // Invalid name
	    form.enterEmail("invalid_email.com");        // Invalid email
	    form.enterContact("abcd1234");               // Invalid number
	    form.selectDate("99/99/9999");               // Invalid date
	    form.uploadFile("C:\\invalid\\wrong.pdf");   // Wrong file path
	    form.selectRed();                            // optional
	    form.selectBurger();                         // optional
	    form.selectCountry("Select");                // Invalid country value
	    form.clickSubmit();
	}
	@Test
	public void EmptyForm() {
	    form.Selectbnt();
	    form.enterName("");
	    form.enterEmail("");
	    form.enterContact("");
	    form.selectDate("");
	    // No file upload
	    // No radio
	    // No checkbox
	    // No country
	    form.clickSubmit();
	    form.getAllErrors();
	}
	@Test
	public void PartialForm() {
	    form.Selectbnt();
	    form.enterName("Rahul");
	    form.enterEmail("");                // Empty
	    form.enterContact("928374");        // Incomplete contact
	    form.selectDate("01/01/2024");
	    // No radio button
	    // No checkbox
	    form.selectCountry("India");
	    // No file upload
	    form.clickSubmit();
	}
	@Test
	public void InvalidValidMixForm() {
	    form.Selectbnt();
	    form.enterName("1234wrong");     // invalid
	    form.enterEmail("test@gmail.com"); // valid
	    form.enterContact("");           // empty
	    form.selectDate("31/02/2022");   // invalid
	    form.uploadFile("C:\\Users\\DELL\\Downloads\\empty.txt"); // valid
	    form.selectRed();
	    form.selectBurger();
	    form.selectCountry("India");
	    form.clickSubmit();
	}
	@Test
	public void ValidInvalidMixForm() {
	    form.Selectbnt();
	    form.enterName("Rahim");          // valid
	    form.enterEmail("wrong.com");     // invalid
	    form.enterContact("98765");       // partial
	    form.selectDate("32/11/2000");    // invalid
	    form.clickSubmit();
	}


}
