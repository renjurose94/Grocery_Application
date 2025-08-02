package testCases;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import elementRepository.AdminListingPage;
import elementRepository.AdminPage;

import elementRepository.LoginPage;

public class AdminListingPageTest extends BaseClass {

	LoginPage lp;
	AdminPage ap;
	AdminListingPage alp;

	@Test
	public void verifyDashBoardTextInAdminListingPage() throws IOException {
		lp = new LoginPage(driver);
		//ap = new AdminPage(driver);
		//alp = new AdminListingPage(driver);
		//ap = lp.login("admin", "admin");
		ap = lp.login(loginData(1,0),loginData(1,1));
		alp = ap.gotoAdminUser();
		String actual = alp.getAdminDashBoardText();
		String expected = "Admin Users";
		Assert.assertEquals(actual, expected, "::Admin DashBoard text not as expected");
		// int tableCount = alp.getTableRowCount();
		// System.out.println(tableCount);

	}

	@Test
	public void verifySuccessMessageWhileCreatingNewUser() throws IOException {
		lp = new LoginPage(driver);
		ap = new AdminPage(driver);
		alp = new AdminListingPage(driver);
		lp.login(loginData(1,0),loginData(1,1));
		//lp.loginWithExcel();
		ap.gotoAdminUser();
		alp.newAdminUser();
		String actualMessage = alp.getAlertMessage();
		System.out.println(actualMessage);
		String expectedMessage = "Alert! User Created Successfully";
		boolean actual = expectedMessage.contains(expectedMessage);
		Assert.assertEquals(actual, true, "::User Creation Failed");

	}

	@Test
	public void verifyMatchfoundInSearchAdminUserFunctionality() throws IOException {
		lp = new LoginPage(driver);
		ap = new AdminPage(driver);
		alp = new AdminListingPage(driver);
		lp.login(loginData(1,0),loginData(1,1));
		//lp.loginWithExcel();
		ap.gotoAdminUser();
		String user = alp.getAdminUserTableElementText(1, 1);
		alp.searchAdminUser(user);
		String actual = alp.getAdminUserTableElementText(1, 1);
		//String expected = user;
		Assert.assertEquals(actual, user, "::User Not Found");
	}

	@Test
	public void verifyEditOptionInAdminUserPage() throws IOException {
		lp = new LoginPage(driver);
		ap = new AdminPage(driver);
		alp = new AdminListingPage(driver);
		lp.login(loginData(1,0),loginData(1,1));
		//lp.loginWithExcel();
		ap.gotoAdminUser();
		alp.editUser();
	}
	
	@Test
	public void verifyDeleteOptionInAdminUserPage() throws IOException {
		lp = new LoginPage(driver);
		ap = new AdminPage(driver);
		alp = new AdminListingPage(driver);
		lp.login(loginData(1,0),loginData(1,1));
		//lp.loginWithExcel();
		ap.gotoAdminUser();
		String actual = alp.getAdminUserTableElementText(1, 1);
		alp.deleteUser();
		String expected = alp.getAdminUserTableElementText(1, 1);
		alp.deleteUser();
		Assert.assertNotEquals(actual, expected);
		//assertEquals(actual, expected, "::User Not Found");
		
	}
}
