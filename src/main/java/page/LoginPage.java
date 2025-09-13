package page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

	private WebDriver driver;
	
	private By loginUsername = By.id("Email");
	private By loginPassword = By.id("Password");
	private By loginBtn = By.xpath("//*[@id=\"main\"]/div/div/div/div[2]/div[1]/div/form/div[3]/button");
	
	
	public LoginPage(WebDriver driver) {
		this.driver = driver;
	}
	
	
	public void enterUsername(String username) {
		
		driver.findElement(loginUsername).clear();
		driver.findElement(loginUsername).sendKeys(username);
	}
	
	public void enterPassword(String password) {
		driver.findElement(loginPassword).clear();
		driver.findElement(loginPassword).sendKeys(password);
	}
	
	public void clkLogin() {
		driver.findElement(loginBtn).click();
	}
	
}
