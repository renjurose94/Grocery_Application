package testCases;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import constant.Constant;
import elementRepository.AdminPage;
import elementRepository.LoginPage;

public class LoginPageTest extends BaseClass {
	LoginPage lp; // aggregation
	AdminPage ap;

	@Test(groups="Smoke")
	public void verifyDashBoardTextWhileLoginWithValidCredentials() throws IOException {
		lp = new LoginPage(driver); // calling constructor in LoginPage.java class
		// ap = new AdminPage(driver);
		ap = lp.login(loginData(1, 0), loginData(1, 1)); // chaining
		// ap = lp.loginWithExcel();
		// Hard Assertion - if assertion fails stops code execution
		String actual = ap.getDashBoardText();
		String expected = "Dashboard";
		Assert.assertEquals(actual, expected, Constant.lp_verifyDashBoardTextWhileLoginWithValidCredentials);
		// Soft Assertion - Will not interrupt code flow if fails
	}

	@Test(dataProvider = "InvalidLoginCred", dataProviderClass = BaseClass.class,groups="Smoke")
	public void verifyTextWhileLoginWithInValidCredentials(String username,String password)  {
		lp = new LoginPage(driver); // mandate in all test because once after a single test execution driver will
									// quit. so we need to initialize in every @Test
		lp.login(username, password);
		String actualMessage = lp.getErrorMessage();
		String expectedMessage = "Alert! Invalid Username/Password";
		boolean actual = expectedMessage.contains(expectedMessage);
		Assert.assertEquals(actual, true, "::ErrorMessage not as expected"); // if we give false, assertion will fail
																				// and print this message
	}
}
