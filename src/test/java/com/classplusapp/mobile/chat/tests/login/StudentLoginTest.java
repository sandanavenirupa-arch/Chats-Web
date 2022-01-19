package com.classplusapp.mobile.chat.tests.login;

import org.apache.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import com.classplusapp.mobile.chat.pages.login.StudentLoginPage;
import com.classplusapp.vo.MobileConfigurationVO;

public class StudentLoginTest extends BaseMobileAutomationTest {

	public static final Logger logger = Logger.getLogger(StudentLoginTest.class.getName());

	private StudentLoginPage studentLoginPage = null;
	
	@BeforeClass
	@Parameters({ "deviceName2", "udid2", "platformName2", "platformVersion2" })
	public void initClass(String deviceName2, String udid2, String platformName2, String platformVersion2)throws Exception {
		logger.info("Starting of initClass method in ChatsLoginTest");

		MobileConfigurationVO mobileConfigurationVO = new MobileConfigurationVO(deviceName2, udid2, platformName2,	platformVersion2);
		this.initMobileDriver(mobileConfigurationVO);
		
		this.studentLoginPage = new StudentLoginPage(this.getMobileDriver(udid2));

		logger.info("Ending of initClass method in ChatsLoginTest");
	}
	
	@Test(priority = 1, description = "Click On clickOnInformationIcon Number")
	public void clickOnInformationIcon() {
		logger.info("Starting of  method clickOnInformationIcon");

		studentLoginPage.clickOnInformationIcon();

		logger.info("Ending of clickOnInformationIcon method");
	}

	@Test(priority = 2, description = "Click On clickOnChangeEvironment Number")
	public void clickOnChangeEvironment() {
		logger.info("Starting of  method clickOnChangeEvironment");

		studentLoginPage.clickOnChangeEnvironment();
		
		logger.info("Ending of clickOnChangeEvironment method");
	}
	
	@Test(priority = 3, description = "Set Mobile number")
	public void loginWithMobileNumber() {
		logger.info("Starting of login method");

		studentLoginPage.setMobileNumber(testDataProp.getProperty("login.chats.student.mobile.number"));

		String actualTitle = "Verify your mobile number";
		Assert.assertEquals(actualTitle, expectedAssertionsProp.getProperty("verify.otp.page.title"));

		logger.info("Ending of login method");
	}


	@Test(priority = 4, description = "Verify your Mobile Number Page")
	public void verifyOTP() {
		logger.info("Starting of verifyOTP method");

		studentLoginPage.verifyYourMobileNumberPage(testDataProp.getProperty("login.student.otp"));

		String actualTitle = "CLASSPLUS";
		Assert.assertEquals(actualTitle, expectedAssertionsProp.getProperty("dashboard.page.title"));

		logger.info("Ending of verifyOTP method");
	}

/*	@Parameters({ "deviceName", "udid" })
	@Test(priority = 5, description = "Menu Bar")
	public void clickOnMenuBar(String deviceName, String udid) {
		logger.info("Starting of clickOnMenuBar method");

		studentLoginPage.clickOnMenuBar(SCREEN_ID.MENU_BAR, deviceName);

		logger.info("Ending of clickOnMenuBar method");
	}

	@Parameters({ "deviceName", "udid" })
	@Test(priority = 6, description = "Settings Page")
	public void settingsPage(String deviceName, String udid) {
		logger.info("Starting of settingsPage method");

		studentLoginPage.clickOnSettingsButton(SCREEN_ID.SETTINGS_PAGE, deviceName);

		logger.info("Ending of settingsPage method");
	}

	@Parameters({ "deviceName", "udid" })
	@Test(priority = 7, description = "Click On SignOut Button")
	public void clickOnSignOutButton(String deviceName, String udid) {
		logger.info("Starting of clickOnSignOutButton method");

		studentLoginPage.clickOnSignOutButton(SCREEN_ID.SIGNOUT_POPUP, deviceName);

		String actualTitle = "Sign out from Clasplus ?";
		Assert.assertEquals(actualTitle, expectedAssertionsProp.getProperty("signout.popup"));

		logger.info("Ending of clickOnSignOutButton method");
	}

	@Test(priority = 8, description = "Sign Out")
	public void signOut() {
		logger.info("Starting of signOut method");

		studentLoginPage.clickOnCancelButton();
		studentLoginPage.clickOnSignOutButton();

		String actualTitle = "Signing out...";
		Assert.assertEquals(actualTitle, expectedAssertionsProp.getProperty("signout.text"));

		logger.info("Ending of signOut method");
	}
	*/
	@AfterClass
	public void quitDriver(String udid1) {
		try {
			quitMobileDriver(udid1);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
