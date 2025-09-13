package tests;

import org.testng.annotations.Test;

import base.BaseTest;
import page.LoginPage;

public class LoginTests extends BaseTest {
	
	@Test
	public void validLogin() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.enterUsername("admin@yourstore.com");
		loginPage.enterPassword("admin");
		loginPage.clkLogin();
		System.out.println("page title is- "+driver.getTitle());
	}

}
