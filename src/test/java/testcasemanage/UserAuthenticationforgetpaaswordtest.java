package testcasemanage;

import org.testng.annotations.Test;

import pageobject.UserAuthenticationforgetpassword;
import utilize.Basedata;

public class UserAuthenticationforgetpaaswordtest extends Basedata {
@Test

public void validResetpassword()
{
UserAuthenticationforgetpassword forget =new UserAuthenticationforgetpassword(driver);
forget.Selectbnt();
forget.Selectemailbox("qa_testers@qabrains.com");
forget.Selectresetbnt();
}
@Test 
public void invalidresetpassword()
{
UserAuthenticationforgetpassword forget =new UserAuthenticationforgetpassword(driver);
forget.Selectbnt();
forget.Selectemailbox("qweerdxcvgg@fdeyh.com");
forget.Selectresetbnt();

}
@Test 
public void Emaptyrestpassword()
{
UserAuthenticationforgetpassword forget =new UserAuthenticationforgetpassword(driver);
forget.Selectbnt();
forget.Selectemailbox("");
forget.Selectresetbnt();

}
@Test
public void Paetialrestpassword()
{
UserAuthenticationforgetpassword forget =new UserAuthenticationforgetpassword(driver);
forget.Selectbnt();
forget.Selectemailbox("wertyyuu.com");
forget.Selectresetbnt();

}
@Test
public void Leadingspace()
{
UserAuthenticationforgetpassword forget =new UserAuthenticationforgetpassword(driver);
forget.Selectbnt();
forget.Selectemailbox("mailto:test@gmail.com      ");
forget.Selectresetbnt();

}
}
