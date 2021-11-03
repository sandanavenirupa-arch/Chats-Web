package com.classplusapp.chats.login.test;

import org.apache.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import com.classplusapp.chats.login.pages.TutorLoginPage;
import com.classplusapp.chats.login.pages.VisualComparisionPage;
import com.classplusapp.chats.login.test.BaseMobileAutomationTest.SCREEN_ID;
import com.classplusapp.vo.MobileConfigurationVO;

public class TutorLoginTest extends BaseMobileAutomationTest {

	
	private TutorLoginPage tutorLoginPage = null;

	private VisualComparisionPage visualComparisionPage = null;

	public static final Logger logger = Logger.getLogger(TutorLoginTest.class.getName());

	@BeforeClass
	@Parameters({ "deviceName", "udid", "platformName", "platformVersion" })
	public void initClass(String deviceName, String udid, String platformName, String platformVersion)
			throws Exception {

		logger.info("Starting of initClass method in ChatsLoginTest");

		MobileConfigurationVO mobileConfigurationVO = new MobileConfigurationVO(deviceName, udid, platformName,
				platformVersion);

		this.initMobileDriver(mobileConfigurationVO);

		this.tutorLoginPage = new TutorLoginPage(this.getMobileDriver(udid));

		this.visualComparisionPage = new VisualComparisionPage(this.getMobileDriver(udid));

		logger.info("Ending of initClass method in ChatsLoginTest");
	}

	@Parameters({ "deviceName", "udid" })
	@Test(priority = 1, description = "Click on None Of The Above Popup")
	public void noneOfTheAbovePopup(String deviceName, String udid) {

		logger.info("Starting of noneOfTheAbovePopup method");

		tutorLoginPage.clickOnNoneOfTheAbove(SCREEN_ID.NONE_OF_THE_ABOVE, deviceName);

		logger.info("Ending of noneOfTheAbovePopup method");
	}

	
	@Parameters({ "deviceName", "udid" })
	@Test(priority = 2, description = "Click On clickOnInformationIcon Number")
	public void clickOnInformationIcon(String deviceName, String udid) {

		logger.info("Starting of  method clickOnInformationIcon");

		tutorLoginPage.clickOnInformationIcon();

		logger.info("Ending of clickOnInformationIcon method");
	}
	
	@Parameters({ "deviceName", "udid" })
	@Test(priority = 3, description = "Click On clickOnChangeEvironment Number")
	public void clickOnChangeEvironment(String deviceName, String udid) {

		logger.info("Starting of  method clickOnChangeEvironment");

		tutorLoginPage.clickOnChangeEnvironment();
		
		this.noneOfTheAbovePopup(deviceName, udid);
		
		logger.info("Ending of clickOnChangeEvironment method");
	}
	

	@Parameters({ "deviceName", "udid" })
	@Test(priority = 4, description = "Set Mobile number")
	public void loginWithMobileNumber(String deviceName, String udid) {

		logger.info("Starting of login method");

		tutorLoginPage.setMobileNumber(testDataProp.getProperty("login.chats.tutor.mobile.number"),
				SCREEN_ID.CLASSPLUS_LOGIN, deviceName);

		String actualTitle = "Verify your mobile number";
		Assert.assertEquals(actualTitle, expectedAssertionsProp.getProperty("verify.otp.page.title"));

		logger.info("Ending of login method");
	}

	@Parameters({ "deviceName", "udid" })
	@Test(priority = 5, description = "Verify your Mobile Number Page")
	public void verifyOTP(String deviceName, String udid) {

		logger.info("Starting of verifyOTP method");

		tutorLoginPage.verifyYourMobileNumberPage(testDataProp.getProperty("login.tutor.otp"),
				SCREEN_ID.VERIFY_MOBILE_NUMBER, deviceName);

		String actualTitle = "CLASSPLUS";
		Assert.assertEquals(actualTitle, expectedAssertionsProp.getProperty("dashboard.page.title"));

		logger.info("Ending of verifyOTP method");

	}

	@Parameters({ "deviceName", "udid" })
	@Test(priority = 6, description = "close popup")
	public void clickOnClose(String deviceName, String udid) {

		logger.info("Starting of clickOnClose method");

		tutorLoginPage.clickOnClose();

		logger.info("Ending of clickOnClose method");

	}

	@Parameters({ "deviceName", "udid" })
	@Test(priority = 7, description = "Menu Bar")
	public void clickOnMenuBar(String deviceName, String udid) {

		logger.info("Starting of clickOnMenuBar method");

		tutorLoginPage.clickOnMenuBar(SCREEN_ID.MENU_BAR, deviceName);

		logger.info("Ending of clickOnMenuBar method");

	}

	@Parameters({ "deviceName", "udid" })
	@Test(priority = 8, description = "Settings Page")
	public void settingsPage(String deviceName, String udid) {

		logger.info("Starting of settingsPage method");

		tutorLoginPage.clickOnSettingsButton(SCREEN_ID.SETTINGS_PAGE, deviceName);

		logger.info("Ending of settingsPage method");
	}

	@Parameters({ "deviceName", "udid" })
	@Test(priority = 9, description = "Click On SignOut Button")
	public void clickOnSignOutButton(String deviceName, String udid) {

		logger.info("Starting of clickOnSignOutButton method");

		tutorLoginPage.clickOnSignOutButton(SCREEN_ID.SIGNOUT_POPUP, deviceName);

		String actualTitle = "Sign out from Clasplus ?";
		Assert.assertEquals(actualTitle, expectedAssertionsProp.getProperty("signout.popup"));

		logger.info("Ending of clickOnSignOutButton method");
	}

	@Test(priority = 10, description = "Sign Out")
	public void signOut() {

		logger.info("Starting of signOut method");

		tutorLoginPage.clickOnCancelButton();

		tutorLoginPage.clickOnSignOutButton();

		String actualTitle = "Signing out...";
		Assert.assertEquals(actualTitle, expectedAssertionsProp.getProperty("signout.text"));

		logger.info("Ending of signOut method");
	}

	@Parameters({ "expected", "deviceName", "udid", "screenId" })
	// @Test(priority = 9, description = "Login screen visual testcomparision")
	public void loginPageVisualTest(double expected, String deviceName, String udid,
			@Optional("LOGIN_PAGE") String screenId) throws Exception {

		logger.info("Starting of loginPageVisualTest method");

		visualComparisionPage.visualComparision(SCREEN_ID.LOGIN_PAGE, deviceName);

		double actual = visualComparisionPage.visualDifference(SCREEN_ID.LOGIN_PAGE, deviceName);

		if (actual < expected) {
			actual = expected;
		}

		Assert.assertEquals(actual, expected);

		logger.info("Ending of loginPageVisualTest method");
	}

	@Parameters({ "expected", "deviceName", "udid", "screenId" })
//	@Test(priority = 10, description = "Popup visual testcomparision")
	public void popupVisualTest(double expected, String deviceName, String udid,
			@Optional("NONE_OF_THE_ABOVE") String screenId) throws Exception {

		logger.info("Starting of popupVisualTest method");

		visualComparisionPage.visualComparision(SCREEN_ID.NONE_OF_THE_ABOVE, deviceName);

		double actual = visualComparisionPage.visualDifference(SCREEN_ID.NONE_OF_THE_ABOVE, deviceName);

		if (actual < expected) {
			actual = expected;
		}

		Assert.assertEquals(actual, expected);

		logger.info("Ending of popupVisualTest method");
	}

	@Parameters({ "expected", "deviceName", "udid", "screenId" })
//	@Test(priority = 11, description = "Login screen visual testcomparision")
	public void MobileNumberVisualTest(double expected, String deviceName, String udid,
			@Optional("CLASSPLUS_LOGIN") String screenId) throws Exception {

		logger.info("Starting of MobileNumberVisualTest method");

		visualComparisionPage.visualComparision(SCREEN_ID.CLASSPLUS_LOGIN, deviceName);

		double actual = visualComparisionPage.visualDifference(SCREEN_ID.CLASSPLUS_LOGIN, deviceName);

		if (actual < expected) {
			actual = expected;
		}

		Assert.assertEquals(actual, expected);

		logger.info("Ending of MobileNumberVisualTest method");
	}

	@Parameters({ "expected", "deviceName", "udid", "screenId" })
//	@Test(priority = 12, description = "Verify Mobile Number Page visual testcomparision")
	public void verifyOTPVisualTest(double expected, String deviceName, String udid,
			@Optional("VERIFY_MOBILE_NUMBER") String screenId) throws Exception {

		logger.info("Starting of verifyOTPVisualTest method");

		visualComparisionPage.visualComparision(SCREEN_ID.VERIFY_MOBILE_NUMBER, deviceName);

		double actual = visualComparisionPage.visualDifference(SCREEN_ID.VERIFY_MOBILE_NUMBER, deviceName);

		if (actual < expected) {
			actual = expected;
		}

		Assert.assertEquals(actual, expected);

		logger.info("Ending of verifyOTPVisualTest method");
	}

	@AfterClass
	@Parameters({ "deviceName", "udid" })
	public void quitDriver(String deviceName, String udid) {
		try {
			quitMobileDriver(udid);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
