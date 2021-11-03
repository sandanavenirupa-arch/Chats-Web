package com.classplusapp.chats.student.test;

import org.apache.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.classplusapp.chats.login.pages.BaseAutomationPage;
import com.classplusapp.chats.login.pages.TutorLoginPage;
import com.classplusapp.chats.login.pages.VisualComparisionPage;
import com.classplusapp.chats.login.test.BaseMobileAutomationTest;
import com.classplusapp.chats.login.test.BaseMobileAutomationTest.SCREEN_ID;
import com.classplusapp.chats.student.pages.StudentCreatedGroupConversationPage;
import com.classplusapp.chats.student.pages.StudentNewGroupChatPage;
import com.classplusapp.chats.tutor.test.NewGroupChatTest;
import com.classplusapp.vo.MobileConfigurationVO;

public class StudentCreatedGroupConversationTest extends BaseMobileAutomationTest {

	private TutorLoginPage chatsLoginPage = null;

	private VisualComparisionPage visualComparisionPage = null;
	
	private StudentCreatedGroupConversationPage studentCreatedGroupConversationpage = null;

	public static final Logger logger = Logger.getLogger(NewGroupChatTest.class.getName());

	@BeforeClass
	@Parameters({ "deviceName", "udid", "platformName", "platformVersion" })
	public void initClass(String deviceName, String udid, String platformName, String platformVersion)
			throws Exception {

		logger.info("Starting of initClass method in NewGroupChatTest");

		MobileConfigurationVO mobileConfigurationVO = new MobileConfigurationVO(deviceName, udid, platformName,
				platformVersion);

		this.initMobileDriver(mobileConfigurationVO);
	
		this.chatsLoginPage = new TutorLoginPage(this.getMobileDriver(udid));

		this.visualComparisionPage = new VisualComparisionPage(this.getMobileDriver(udid));
		
		this.studentCreatedGroupConversationpage = new StudentCreatedGroupConversationPage(this.getMobileDriver(udid));

		logger.info("Ending of initClass method in NewGroupChatTest");
	}

	@Parameters({ "deviceName", "udid" })
	@Test(priority = 1, description = "Click on None Of The Above Popup")
	public void noneOfTheAbovePopup(String deviceName, String udid) {

		logger.info("Starting of noneOfTheAbovePopup method");

		chatsLoginPage.clickOnNoneOfTheAbove(SCREEN_ID.NONE_OF_THE_ABOVE, deviceName);

		logger.info("Ending of noneOfTheAbovePopup method");
	}

	@Parameters({ "deviceName", "udid" })
	@Test(priority = 2, description = "Click On clickOnInformationIcon Number")
	public void clickOnInformationIcon(String deviceName, String udid) {
		logger.info("Starting of  method clickOnInformationIcon");

		chatsLoginPage.clickOnInformationIcon();
		
		logger.info("Ending of clickOnInformationIcon method");
	}
	
	@Parameters({ "deviceName", "udid" })
	@Test(priority = 3, description = "Click On clickOnChangeEvironment Number")
	public void clickOnChangeEnvironment(String deviceName, String udid) {
		logger.info("Starting of  method clickOnChangeEnvironment");

		chatsLoginPage.clickOnChangeEnvironment();
		this.noneOfTheAbovePopup(deviceName, udid);
		
		logger.info("Ending of clickOnChangeEnvironment method");
	}
	
	@Parameters({ "deviceName", "udid" })
	@Test(priority = 4, description = "Set Mobile number")
	public void loginWithMobileNumber(String deviceName, String udid) {

		logger.info("Starting of login method");

		chatsLoginPage.setMobileNumber(testDataProp.getProperty("login.chats.student.mobile.number"),
				SCREEN_ID.CLASSPLUS_LOGIN, deviceName);

		String actualTitle = "Verify your mobile number";
		Assert.assertEquals(actualTitle, expectedAssertionsProp.getProperty("verify.otp.page.title"));

		logger.info("Ending of login method");
	}

	@Parameters({ "deviceName", "udid" })
	@Test(priority = 5, description = "Verify your Mobile Number Page")
	public void verifyOTP(String deviceName, String udid) {

		logger.info("Starting of verifyOTP method");

		chatsLoginPage.verifyYourMobileNumberPage(testDataProp.getProperty("login.student.otp"),
				SCREEN_ID.VERIFY_MOBILE_NUMBER, deviceName);

		String actualTitle = "CLASSPLUS";
		Assert.assertEquals(actualTitle, expectedAssertionsProp.getProperty("dashboard.page.title"));

		logger.info("Ending of verifyOTP method");

	}
	
	@Parameters({ "deviceName", "udid" })
	@Test(priority = 6, description = "Click on Chats")
	public void clickOnChats(String deviceName, String udid) {

		logger.info("Starting of clickOnChats method");

		studentCreatedGroupConversationpage.clickOnChatsIcon();

		logger.info("Ending of clickOnChats method");

	}
	
	@Parameters({ "deviceName", "udid" })
	@Test(priority = 7, description = "Search For a Student")
	public void clickOnSearchForStudent(String deviceName, String udid) {
		logger.info("Starting of clickOnSearchForStudent method");

		studentCreatedGroupConversationpage.clickOnSearchForStudent();

		logger.info("Ending of clickOnSearchForStudent method");

	}
	
	@Parameters({ "deviceName", "udid" })
	@Test(priority = 8, description = "Send Text Message")
	public void clickOnSendTextMessage(String deviceName, String udid) {
		logger.info("Starting of clickOnSendTextMessage method");

		studentCreatedGroupConversationpage.clickOnSendTextMessage();

		logger.info("Ending of clickOnSendTextMessage method");

	}
	
	@Parameters({ "deviceName", "udid" })
	@Test(priority = 9, description = "Attach Document File")
	public void clickOnAttachDocumentFile(String deviceName, String udid) {
		logger.info("Starting of clickOnAttachDocumentFile method");

		studentCreatedGroupConversationpage.clickOnAttachDocumentFile();

		logger.info("Ending of clickOnAttachDocumentFile method");

	}
	
	@Parameters({ "deviceName", "udid" })
	@Test(priority = 10, description = "Attach Image File")
	public void clickOnAttachImageFile(String deviceName, String udid) {
		logger.info("Starting of clickOnAttachImageFile method");

		studentCreatedGroupConversationpage.clickOnAttachImageFile();

		logger.info("Ending of clickOnAttachImageFile method");

	}

	@Parameters({ "deviceName", "udid" })
	//@Test(priority = 11, description = "Audio Record Button")
	public void clickOnAudioRecordButton(String deviceName, String udid) {
		logger.info("Starting of clickOnAudioRecordButton method");

		studentCreatedGroupConversationpage.clickOnAudioRecordButton();

		logger.info("Ending of clickOnAudioRecordButton method");

	}
	
	@Parameters({ "deviceName", "udid" })
	@Test(priority = 12, description = "Cancel Button in Attach Icon")
	public void clickOnCancelButton(String deviceName, String udid) {
		logger.info("Starting of clickOnCancelButton method");

		studentCreatedGroupConversationpage.clickOnCancelButton();

		logger.info("Ending of clickOnCancelButton method");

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
