package testcasemanage;

import java.time.Duration;

import org.testng.annotations.Test;

import pageobject.UserAuthenticationregistaration;
import utilize.Basedata;

public class UserAuthenticationregistarationtest extends Basedata{

@Test
public void Validregisteration() throws InterruptedException
{
	UserAuthenticationregistaration registration =new UserAuthenticationregistaration(driver);
	registration.Selectbnt();
    registration.Selectname("Rahmathoufy");
    registration.Selectcountry("Maldives");
    registration.Selectacttype("Engineer");
    registration.Selectemail("pasox74542@feralrex.com");
    registration.Selectpassword("12345678");
    registration.Selectconfirmpassword("12345678");
    registration.Selectloginbnt();
    
	        
}
@Test
public void Invalidregistration() throws InterruptedException
{   
	UserAuthenticationregistaration registration =new UserAuthenticationregistaration(driver);
	registration.Selectbnt();
	registration.Selectname("12345");                          // invalid name
	registration.Selectcountry("");              
	registration.Selectacttype("");                         
	registration.Selectemail("invalid-email");                 // no @
	registration.Selectpassword("123");                        // too short
	registration.Selectconfirmpassword("123456");              // mismatch
	registration.Selectloginbnt();
    registration.getAllErrorMessages();
}
@Test 
public void Emptyregistration() throws InterruptedException
{    
	UserAuthenticationregistaration registration =new UserAuthenticationregistaration(driver);
	registration.Selectbnt();
	registration.Selectname("");
	registration.Selectacttype("");
	registration.Selectemail("");
	registration.Selectpassword("");
	registration.Selectconfirmpassword("");
	registration.Selectloginbnt();
	registration.getAllErrorMessages();
	
    
}
@Test
public void Partialregistration() throws InterruptedException                                             //name only
{    
	UserAuthenticationregistaration registration =new UserAuthenticationregistaration(driver);
	registration.Selectbnt();
	registration.Selectname("Rahmath");
	registration.Selectcountry("");
	registration.Selectacttype("");
	registration.Selectemail("");
	registration.Selectpassword("");
	registration.Selectconfirmpassword("");
	registration.Selectloginbnt();
    registration.getAllErrorMessages();
    
}
@Test
public void Partialregistration2() throws InterruptedException                      //Email only
{    
	UserAuthenticationregistaration registration =new UserAuthenticationregistaration(driver);
	registration.Selectbnt();
	registration.Selectname("");
	registration.Selectcountry("");
	registration.Selectacttype("");
	registration.Selectemail("partial@testmail.com");
	registration.Selectpassword("");
	registration.Selectconfirmpassword("");
	registration.Selectloginbnt();
	registration.getAllErrorMessages();
    
}
@Test 
public void Partialregistration3() throws InterruptedException                                                        //Everything except password
{    
	UserAuthenticationregistaration registration =new UserAuthenticationregistaration(driver);
	registration.Selectbnt();
	registration.Selectname("Naseem");
	registration.Selectcountry("Maldives");
	registration.Selectacttype("Engineer");
	registration.Selectemail("naseem.partial@testmail.com");
	registration.Selectpassword("");
	registration.Selectconfirmpassword("");
	registration.Selectloginbnt();
    registration.getAllErrorMessages();
}
@Test 
public void Invalidvalidregistration() throws InterruptedException
{     
	UserAuthenticationregistaration registration =new UserAuthenticationregistaration(driver);
	registration.Selectbnt();
	registration.Selectname("Shaheen");
	registration.Selectcountry("India");
	registration.Selectacttype("Engineer");
	registration.Selectemail("shaheen@@testmail");   // invalid
	registration.Selectpassword("Test@123");
	registration.Selectconfirmpassword("Test@123");
	registration.Selectloginbnt();
    
}
@Test
public void Mismatchpassword() throws InterruptedException
{     
	UserAuthenticationregistaration registration =new UserAuthenticationregistaration(driver);
	registration.Selectbnt();
	registration.Selectname("Faizal");
	registration.Selectcountry("United Arab Emirates");
	registration.Selectacttype("Private Job");
	registration.Selectemail("faizal@testmail.com");
	registration.Selectpassword("Test@123");
	registration.Selectconfirmpassword("Test@124");  // mismatch
	registration.Selectloginbnt();
	registration.getAllErrorMessages();
    
    
}
}
