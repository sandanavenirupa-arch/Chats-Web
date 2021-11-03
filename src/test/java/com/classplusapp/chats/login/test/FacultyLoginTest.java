package com.classplusapp.chats.login.test;

import org.apache.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.classplusapp.chats.login.pages.FacultyLoginPage;
import com.classplusapp.chats.login.pages.ParentLoginPage;
import com.classplusapp.chats.login.pages.VisualComparisionPage;
import com.classplusapp.chats.login.test.BaseMobileAutomationTest.SCREEN_ID;
import com.classplusapp.vo.MobileConfigurationVO;

public class FacultyLoginTest extends BaseMobileAutomationTest{


	
	private  FacultyLoginPage facultyLoginPage = null;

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

		this.facultyLoginPage = new FacultyLoginPage(this.getMobileDriver(udid));

		this.visualComparisionPage = new VisualComparisionPage(this.getMobileDriver(udid));

		logger.info("Ending of initClass method in ChatsLoginTest");
	}

	@Parameters({ "deviceName", "udid" })
	@Test(priority = 1, description = "Click on None Of The Above Popup")
	public void noneOfTheAbovePopup(String deviceName, String udid) {

		logger.info("Starting of noneOfTheAbovePopup method");

		facultyLoginPage.clickOnNoneOfTheAbove(SCREEN_ID.NONE_OF_THE_ABOVE, deviceName);

		logger.info("Ending of noneOfTheAbovePopup method");
	}

	
	@Parameters({ "deviceName", "udid" })
	@Test(priority = 2, description = "Click On clickOnInformationIcon Number")
	public void clickOnInformationIcon(String deviceName, String udid) {

		logger.info("Starting of  method clickOnInformationIcon");

		facultyLoginPage.clickOnInformationIcon();

		logger.info("Ending of clickOnInformationIcon method");
	}
	
	@Parameters({ "deviceName", "udid" })
	@Test(priority = 3, description = "Click On clickOnChangeEvironment Number")
	public void clickOnChangeEvironment(String deviceName, String udid) {

		logger.info("Starting of  method clickOnChangeEvironment");

		facultyLoginPage.clickOnChangeEnvironment();
		
		this.noneOfTheAbovePopup(deviceName, udid);
		
		logger.info("Ending of clickOnChangeEvironment method");
	}
	

	@Parameters({ "deviceName", "udid" })
	@Test(priority = 4, description = "Set Mobile number")
	public void loginWithMobileNumber(String deviceName, String udid) {

		logger.info("Starting of login method");

		facultyLoginPage.setMobileNumber(testDataProp.getProperty("login.chats.tutor.mobile.number"),
				SCREEN_ID.CLASSPLUS_LOGIN, deviceName);

		String actualTitle = "Verify your mobile number";
		Assert.assertEquals(actualTitle, expectedAssertionsProp.getProperty("verify.otp.page.title"));

		logger.info("Ending of login method");
	}

	@Parameters({ "deviceName", "udid" })
	@Test(priority = 5, description = "Verify your Mobile Number Page")
	public void verifyOTP(String deviceName, String udid) {

		logger.info("Starting of verifyOTP method");

		facultyLoginPage.verifyYourMobileNumberPage(testDataProp.getProperty("login.tutor.otp"),
				SCREEN_ID.VERIFY_MOBILE_NUMBER, deviceName);

		String actualTitle = "CLASSPLUS";
		Assert.assertEquals(actualTitle, expectedAssertionsProp.getProperty("dashboard.page.title"));

		logger.info("Ending of verifyOTP method");

	}

	@Parameters({ "deviceName", "udid" })
	@Test(priority = 6, description = "close popup")
	public void clickOnClose(String deviceName, String udid) {

		logger.info("Starting of clickOnClose method");

		facultyLoginPage.clickOnClose();

		logger.info("Ending of clickOnClose method");

	}

	@Parameters({ "deviceName", "udid" })
	@Test(priority = 7, description = "Menu Bar")
	public void clickOnMenuBar(String deviceName, String udid) {

		logger.info("Starting of clickOnMenuBar method");

		facultyLoginPage.clickOnMenuBar(SCREEN_ID.MENU_BAR, deviceName);

		logger.info("Ending of clickOnMenuBar method");

	}

	@Parameters({ "deviceName", "udid" })
	@Test(priority = 8, description = "Settings Page")
	public void settingsPage(String deviceName, String udid) {

		logger.info("Starting of settingsPage method");

		facultyLoginPage.clickOnSettingsButton(SCREEN_ID.SETTINGS_PAGE, deviceName);

		logger.info("Ending of settingsPage method");
	}

	@Parameters({ "deviceName", "udid" })
	@Test(priority = 9, description = "Click On SignOut Button")
	public void clickOnSignOutButton(String deviceName, String udid) {

		logger.info("Starting of clickOnSignOutButton method");

		facultyLoginPage.clickOnSignOutButton(SCREEN_ID.SIGNOUT_POPUP, deviceName);

		String actualTitle = "Sign out from Clasplus ?";
		Assert.assertEquals(actualTitle, expectedAssertionsProp.getProperty("signout.popup"));

		logger.info("Ending of clickOnSignOutButton method");
	}

	@Test(priority = 10, description = "Sign Out")
	public void signOut() {

		logger.info("Starting of signOut method");

		facultyLoginPage.clickOnCancelButton();

		facultyLoginPage.clickOnSignOutButton();

		String actualTitle = "Signing out...";
		Assert.assertEquals(actualTitle, expectedAssertionsProp.getProperty("signout.text"));

		logger.info("Ending of signOut method");
	}
	
}
