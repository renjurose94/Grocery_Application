package elementRepository;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utilities.ExcelRead;

public class LoginPage {
	
	WebDriver driver;
	ExcelRead er;
	
	public LoginPage(WebDriver driver) { // constructor
		this.driver = driver;
		PageFactory.initElements(driver, this);// with page factory . initElements - static method . we use @FindBy annotation in pageFactory 
	}
	
	@FindBy(xpath = "//input[@placeholder='Username']")
	WebElement usernameField;
	@FindBy(xpath = "//input[@placeholder='Password']")
	WebElement passwordField;
	@FindBy(xpath = "//button[text()='Sign In']")
	WebElement signIn;
	
	@FindBy(xpath = "//div[@class='alert alert-danger alert-dismissible']")
	WebElement errorMessage;
	
	public AdminPage login(String username, String password)
	{
		usernameField.sendKeys(username);
		passwordField.sendKeys(password);
		signIn.click();
		return new AdminPage(driver);// chaining of pages 
	}
	
/*	public AdminPage loginWithExcel() throws IOException
	{
		String username=er.getStringData(1, 0);
		String password=er.getStringData(1, 1);
        usernameField.sendKeys(username);
		passwordField.sendKeys(password);
		signIn.click();
		return new AdminPage(driver);// chaining of pages 
	}
	*/
	public String getErrorMessage()
	{
		return errorMessage.getText();
	}

}
