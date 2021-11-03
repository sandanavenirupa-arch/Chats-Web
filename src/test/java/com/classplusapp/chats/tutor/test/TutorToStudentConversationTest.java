package com.classplusapp.chats.tutor.test;

import org.apache.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import com.classplusapp.chats.login.pages.TutorLoginPage;
import com.classplusapp.chats.login.pages.VisualComparisionPage;
import com.classplusapp.chats.login.test.BaseMobileAutomationTest;
import com.classplusapp.chats.login.test.StudentLoginTest;
import com.classplusapp.chats.login.test.BaseMobileAutomationTest.SCREEN_ID;
import com.classplusapp.chats.tutor.pages.TutorToStudentConversationPage;
import com.classplusapp.vo.MobileConfigurationVO;

public class TutorToStudentConversationTest extends BaseMobileAutomationTest {
	
	private TutorToStudentConversationPage tutorToStudentConversationPage = null;
	
	private TutorLoginPage tutorLoginPage=null;

	private VisualComparisionPage visualComparisionPage = null;

	public static final Logger logger = Logger.getLogger(StudentLoginTest.class.getName());

	@BeforeClass
	@Parameters({ "deviceName", "udid", "platformName", "platformVersion" })
	public void initClass(String deviceName, String udid, String platformName, String platformVersion)
			throws Exception {
		logger.info("Starting of initClass method in ChatsLoginTest");

		MobileConfigurationVO mobileConfigurationVO = new MobileConfigurationVO(deviceName, udid, platformName,
				platformVersion);

		this.initMobileDriver(mobileConfigurationVO);

		this.tutorLoginPage = new TutorLoginPage(this.getMobileDriver(udid));
	
		this.tutorToStudentConversationPage = new TutorToStudentConversationPage(this.getMobileDriver(udid));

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
	@Test(priority = 7, description = "Click on Chats")
	public void clickOnChats(String deviceName, String udid) {
		logger.info("Starting of clickOnChats method");

		tutorToStudentConversationPage.clickOnChatsIcon();

		logger.info("Ending of clickOnChats method");

	}
	
	@Parameters({ "deviceName", "udid" })
	@Test(priority = 8, description = "Click On MoreOptionsIcon")
	public void clickOnMoreOptionsIcon(String deviceName, String udid) {
		logger.info("Starting of clickOnMoreOptionsIcon method");

		tutorToStudentConversationPage.clickOnMoreOptionsIcon();

		logger.info("Ending of clickOnMoreOptionsIcon method");

	}
	
	@Parameters({ "deviceName", "udid" })
	@Test(priority = 9, description = "Start Conversation")
	public void clickOnStartConversation(String deviceName, String udid) {
		logger.info("Starting of clickOnStartConversation method");

		tutorToStudentConversationPage.clickOnStartConversation();

		logger.info("Ending of clickOnStartConversation method");

	}
	
	@Parameters({ "deviceName", "udid" })
	@Test(priority = 10, description = "Search For a Student")
	public void clickOnSearchForStudent(String deviceName, String udid) {
		logger.info("Starting of clickOnSearchForStudent method");

		tutorToStudentConversationPage.clickOnSearchForStudent();

		logger.info("Ending of clickOnSearchForStudent method");

	}
	
	@Parameters({ "deviceName", "udid" })
	@Test(priority = 11, description = "Send Text Message")
	public void clickOnSendTextMessage(String deviceName, String udid) {
		logger.info("Starting of clickOnSendTextMessage method");

		tutorToStudentConversationPage.clickOnSendTextMessage();

		logger.info("Ending of clickOnSendTextMessage method");

	}
	
	@Parameters({ "deviceName", "udid" })
	@Test(priority = 12, description = "Attach Document File")
	public void clickOnAttachDocumentFile(String deviceName, String udid) {
		logger.info("Starting of clickOnAttachDocumentFile method");

		tutorToStudentConversationPage.clickOnAttachDocumentFile();

		logger.info("Ending of clickOnAttachDocumentFile method");

	}
	
	@Parameters({ "deviceName", "udid" })
	@Test(priority = 13, description = "Attach Image File")
	public void clickOnAttachImageFile(String deviceName, String udid) {
		logger.info("Starting of clickOnAttachImageFile method");

		tutorToStudentConversationPage.clickOnAttachImageFile();

		logger.info("Ending of clickOnAttachImageFile method");

	}

	@Parameters({ "deviceName", "udid" })
	//@Test(priority = 14, description = "Audio Record Button")
	public void clickOnAudioRecordButton(String deviceName, String udid) {
		logger.info("Starting of clickOnAudioRecordButton method");

		tutorToStudentConversationPage.clickOnAudioRecordButton();

		logger.info("Ending of clickOnAudioRecordButton method");

	}
	
	@Parameters({ "deviceName", "udid" })
	@Test(priority = 15, description = "Cancel Button in Attach Icon")
	public void clickOnCancelButton(String deviceName, String udid) {
		logger.info("Starting of clickOnCancelButton method");

		tutorToStudentConversationPage.clickOnCancelButton();

		logger.info("Ending of clickOnCancelButton method");

	}
/*	
	@Parameters({ "deviceName", "udid" })
	@Test(priority = 16, description = "MuteOrUnmuteConversation")
	public void clickOnMuteOrUnmuteConversation(String deviceName, String udid) {
		logger.info("Starting of clickOnMuteOrUnmuteConversation method");

		startConversation.clickOnMuteOrUnmuteConversation();
		
		logger.info("Ending of clickOnMuteOrUnmuteConversation method");

	}
	
	@Parameters({ "deviceName", "udid" })
	//@Test(priority = 17, description = "clickOnClearConversation")
	public void clickOnClearConversation(String deviceName, String udid) {
		logger.info("Starting of clickOnClearConversation method");

		startConversation.clickOnClearConversation();

		logger.info("Ending of clickOnClearConversation method");

	}
	
	@Parameters({ "deviceName", "udid" })
	@Test(priority = 18, description = "clickOnReportConversation")
	public void clickOnReportConversation(String deviceName, String udid) {
		logger.info("Starting of clickOnReportConversation method");

		startConversation.clickOnReportConversation();

		logger.info("Ending of clickOnReportConversation method");

	}
	
	@Parameters({ "deviceName", "udid" })
	@Test(priority = 19, description = "clickOnDeleteGroup")
	public void clickOnDeleteGroup(String deviceName, String udid) {
		logger.info("Starting of clickOnDeleteGroup method");

		startConversation.clickOnDeleteGroup();

		logger.info("Ending of clickOnDeleteGroup method");

	}*/
	
	@AfterClass
	@Parameters({ "deviceName", "udid" })
	public void quitDriver(String deviceName, String udid) {
		
		quitMobileDriver(udid);
		
	
	}
}