package testcasemanage;

import org.testng.annotations.Test;

import pageobject.UserAuthenticationlogin;
import utilize.Basedata;

public class Userauthenticationtestlogin extends Basedata{
@Test(priority=1)
public void Validuser() 
{
UserAuthenticationlogin user= new UserAuthenticationlogin(driver) ;  

user.SelectEmail("qa_testers@qabrains.com");
user.SelectPassword("Password123");
user.Submitbnt();
user.Feedback("The greate website for testing");

}
@Test(priority=2)
public void invaliduser()
{
UserAuthenticationlogin user= new UserAuthenticationlogin(driver)	;
user.SelectEmail("tetatil747@chaineor.com");
user.SelectPassword("Password974");
user.Submitbnt();
user.Feedback("greate ");
}
@Test(priority=3)
public void Partialinputuser()
{
UserAuthenticationlogin user= new UserAuthenticationlogin(driver)	;
user.SelectEmail("");
user.SelectPassword("Password123");
user.Submitbnt();
user.Feedback("qwert");
}
@Test(priority=4)
public void Emptyinputuser()
{
UserAuthenticationlogin user= new UserAuthenticationlogin(driver)	;
user.SelectEmail("");
user.SelectPassword("");
user.Submitbnt();
user.Feedback("");
}
@Test(priority=5)
public void Standarduser()
{
UserAuthenticationlogin user= new UserAuthenticationlogin(driver)	;
user.SelectEmail("qa_testers@qabrains.com");
user.SelectPassword("Password123");
user.Submitbnt();
}
@Test(priority=6)
public void Lockeduser()
{
UserAuthenticationlogin user= new UserAuthenticationlogin(driver);
user.SelectEmail("qa_testers@qabrains.com");
user.SelectPassword("Password123");
user.Submitbnt();
}
@Test(priority=7)
public void Problemuser()
{
UserAuthenticationlogin user=new UserAuthenticationlogin(driver);
user.SelectEmail("qa_testers@qabrains.com");
user.SelectPassword("Password123");
user.Submitbnt();
}
@Test(priority=8)
public void Performanceglitchuser()
{
UserAuthenticationlogin user=new UserAuthenticationlogin(driver);
user.SelectEmail("qa_testers@qabrains.com");
user.SelectPassword("Password123");
user.Submitbnt();
}
@Test(priority=9)
public void Erroruser()
{
UserAuthenticationlogin user=new UserAuthenticationlogin(driver);
user.SelectEmail("qa_testers@qabrains.com");
user.SelectPassword("Password123");
user.Submitbnt();
}
@Test(priority=10)
public void Visualuser()
{
UserAuthenticationlogin user=new UserAuthenticationlogin(driver);
user.SelectEmail("qa_testers@qabrains.com");
user.SelectPassword("Password123");
user.Submitbnt();
}
@Test(priority=11)
public void Validemailinvalidpassword()
{
UserAuthenticationlogin user=new UserAuthenticationlogin(driver);
user.SelectEmail("qa_test@qabrains.com");
user.SelectPassword("Password123");
user.Submitbnt();	
}
@Test(priority=12)
public void Invalidemailvalidpassword()
{
UserAuthenticationlogin user=new UserAuthenticationlogin(driver);
user.SelectEmail("qa_test@qabrains.com");
user.SelectPassword("Passrd123");
user.Submitbnt();	
}
@Test(priority=13)
public void Unregistereduser()
{
UserAuthenticationlogin user=new UserAuthenticationlogin(driver);
user.SelectEmail("qa_test@qabrains.com");
user.SelectPassword("Passrd123");
user.Submitbnt();	

}
@Test(priority=14)
public void trillingspace()
{
UserAuthenticationlogin user=new UserAuthenticationlogin(driver);
user.SelectEmail("qa_test@qabrains.com ");
user.SelectPassword("Passrd123 ");
user.Submitbnt();	
}
@Test(priority=15)
public void leadingspace()
{
UserAuthenticationlogin user=new UserAuthenticationlogin(driver);
user.SelectEmail("qa_test@qabrains.com   ");
user.SelectPassword("Passrd123    ");
user.Submitbnt();	

}
}
