package com.classplusapp.chats.parent.test;

import org.apache.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.classplusapp.chats.login.pages.TutorLoginPage;
import com.classplusapp.chats.login.pages.VisualComparisionPage;
import com.classplusapp.chats.login.test.StudentLoginTest;
import com.classplusapp.chats.parent.pages.ParentToTutorConversationPage;
import com.classplusapp.chats.login.test.BaseMobileAutomationTest;
import com.classplusapp.chats.login.test.BaseMobileAutomationTest.SCREEN_ID;
import com.classplusapp.chats.student.pages.StudentToTutorConversationPage;
import com.classplusapp.vo.MobileConfigurationVO;

public class ParentToTutorConversationTest extends BaseMobileAutomationTest {

	
	private ParentToTutorConversationPage parentToTutorConversationPage = null;
	
	private TutorLoginPage tutorLoginPage=null;

	private VisualComparisionPage visualComparisionPage = null;

	public static final Logger logger = Logger.getLogger(ParentToTutorConversationPage.class.getName());

	@BeforeClass
	@Parameters({ "deviceName", "udid", "platformName", "platformVersion" })
	public void initClass(String deviceName, String udid, String platformName, String platformVersion)
			throws Exception {
		logger.info("Starting of initClass method in ChatsLoginTest");

		MobileConfigurationVO mobileConfigurationVO = new MobileConfigurationVO(deviceName, udid, platformName,
				platformVersion);

		this.initMobileDriver(mobileConfigurationVO);

		this.tutorLoginPage = new TutorLoginPage(this.getMobileDriver(udid));
	
		this.parentToTutorConversationPage = new ParentToTutorConversationPage(this.getMobileDriver(udid));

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
	public void clickOnChangeEnvironment(String deviceName, String udid) {
		logger.info("Starting of  method clickOnChangeEnvironment");

		tutorLoginPage.clickOnChangeEnvironment();
		this.noneOfTheAbovePopup(deviceName, udid);
		
		logger.info("Ending of clickOnChangeEnvironment method");
	}
	
	@Parameters({ "deviceName", "udid" })
	@Test(priority = 4, description = "Set Mobile number")
	public void loginWithMobileNumber(String deviceName, String udid) {
		logger.info("Starting of login method");

		tutorLoginPage.setMobileNumber(testDataProp.getProperty("login.chats.parent.mobile.number"),
				SCREEN_ID.CLASSPLUS_LOGIN, deviceName);

		String actualTitle = "Verify your mobile number";
		Assert.assertEquals(actualTitle, expectedAssertionsProp.getProperty("verify.otp.page.title"));

		logger.info("Ending of login method");
	}

	@Parameters({ "deviceName", "udid" })
	@Test(priority = 5, description = "Verify your Mobile Number Page")
	public void verifyOTP(String deviceName, String udid) {
		logger.info("Starting of verifyOTP method");

		tutorLoginPage.verifyYourMobileNumberPage(testDataProp.getProperty("login.parent.otp"),
				SCREEN_ID.VERIFY_MOBILE_NUMBER, deviceName);

		String actualTitle = "CLASSPLUS";
		Assert.assertEquals(actualTitle, expectedAssertionsProp.getProperty("dashboard.page.title"));

		logger.info("Ending of verifyOTP method");
	}

	@Parameters({ "deviceName", "udid" })
	@Test(priority = 6, description = "Click on Chats")
	public void clickOnChats(String deviceName, String udid) {
		logger.info("Starting of clickOnChats method");

		parentToTutorConversationPage.clickOnChatsIcon();

		logger.info("Ending of clickOnChats method");

	}
	
	@Parameters({ "deviceName", "udid" })
	@Test(priority = 7, description = "")
	public void clickOnSpecificUser(String deviceName, String udid) {
		logger.info("Starting of clickOnSpecificUser method");

		parentToTutorConversationPage.clickOnSpecificUser();

		logger.info("Ending of clickOnSpecificUser method");

	}
	
	@Parameters({ "deviceName", "udid" })
	//@Test(priority = 8, description = "Send Text Message")
	public void clickOnSendTextMessage(String deviceName, String udid) {
		logger.info("Starting of clickOnSendTextMessage method");

		parentToTutorConversationPage.clickOnSendTextMessage();

		logger.info("Ending of clickOnSendTextMessage method");

	}
}
