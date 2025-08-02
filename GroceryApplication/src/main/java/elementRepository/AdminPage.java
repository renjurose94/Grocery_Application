package elementRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utilities.GeneralUtilities;

public class AdminPage {

	WebDriver driver;
	GeneralUtilities gu = new GeneralUtilities();

	public AdminPage(WebDriver driver) { // constructor
		this.driver = driver;
		PageFactory.initElements(driver, this);// with page factory . initElements - static method . we use @FindBy
												// annotation in pageFactory
	}

	@FindBy(xpath = "//a[@class='nav-link']//p[contains(text(),'Dashboard')]")
	WebElement dashBoard;

	@FindBy(xpath = "//p[contains(text(),'Admin')]")
	WebElement adminUsers;
	@FindBy(xpath = "//p[contains(text(),'Manage Users')]")
	WebElement manageAdminUsers;
	

	public String getDashBoardText() {
		return dashBoard.getText();
	}
	public AdminListingPage gotoAdminUser() {
		adminUsers.click();
		manageAdminUsers.click();
		return new AdminListingPage(driver);// chaining of pages
		
	}
	
}
