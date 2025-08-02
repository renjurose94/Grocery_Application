package elementRepository;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utilities.FakerUtility;
import utilities.GeneralUtilities;
import utilities.WaitUtility;

public class AdminListingPage {
	WebDriver driver;
	GeneralUtilities gu = new GeneralUtilities();
	FakerUtility fu = new FakerUtility();
	WaitUtility wu = new WaitUtility();
	
	public AdminListingPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//h1[contains(text(),'Admin Users')]")
	WebElement adminPageTitle;
	@FindBy(xpath = "//table[@class='table table-bordered table-hover table-sm']//tbody//tr")
	List<WebElement> rows;
	@FindBy(xpath = "//a[@class='btn btn-rounded btn-primary']")
	WebElement searchUser;
	@FindBy(xpath = "//input[@id='un']")
	WebElement searchUsername;
	@FindBy(xpath = "//button[@name='Search']")
	WebElement searchButton;
	@FindBy(xpath = "//table[@class='table table-bordered table-hover table-sm']")
	WebElement userTable;
	@FindBy(xpath = "//a[@class='btn btn-rounded btn-danger']")
	WebElement newUser;
	@FindBy(xpath = "//input[@id='username']")
	WebElement newUserTextbox;
	@FindBy(xpath = "//input[@id='password']")
	WebElement newPasswordTextbox;
	@FindBy(xpath = "//select[@id='user_type']")
	WebElement userType;
	@FindBy(xpath = "//button[@name='Create']")
	WebElement createButton;
	@FindBy(xpath = "//div[@class='alert alert-success alert-dismissible']")
	WebElement alertMessage;
	@FindBy(xpath = "(//i[@class='fas fa-edit'])[2]")
	WebElement editButton;
	@FindBy(xpath = "//button[@class='btn btn-block-sm btn-info']")
	WebElement updateButton;
	@FindBy(xpath = "(//i[@class='fas fa-trash-alt'])[1]")
	WebElement deleteButton;

	public String getAdminDashBoardText() {
		return adminPageTitle.getText();
	}

	public int getTableRowCount() {
		return rows.size();
	}

	public void searchAdminUser(String keyword) {
		searchUser.click();
		searchUsername.sendKeys(keyword);
		searchButton.click();
		
	}

	public String getAdminUserTableElementText(int row, int column) {
		String path = "//table[@class='table table-bordered table-hover table-sm']//tbody//tr[" + row + "]//td["
				+ column + "]";
		WebElement element = driver.findElement(By.xpath(path));
		return element.getText();
	}

	public String getAlertMessage() {
		return alertMessage.getText();
	}

	public void newAdminUser() {
		newUser.click();
		newUserTextbox.sendKeys(fu.generateName());
		//newUserTextbox.sendKeys("Renju"+gu.randon(100));
		//newUserTextbox.sendKeys("Renju"+gu.generateCurrentDateAndTime());
		newPasswordTextbox.sendKeys("TT123456");
		gu.selectDropdownWithIndex(userType, 1);
		createButton.click();

	}
	
	

	public void editUser() {
		editButton.click();
		newUserTextbox.clear();
		newUserTextbox.sendKeys(fu.generateName());
		updateButton.click();

	}
	
	public void deleteUser() {
		deleteButton.click();
		String alertText = driver.switchTo().alert().getText();
		System.out.println(alertText);
		wu.waitForAlertPresent(driver, 50);
		driver.switchTo().alert().accept();

	}


}
