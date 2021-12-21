package com.classplusapp.mobile.chat.tests.onetoone.newImplementation;

import org.apache.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import com.classplusapp.mobile.chat.pages.login.TutorLoginPage;
import com.classplusapp.mobile.chat.pages.tutor.TutorToStudentConversationPage;
import com.classplusapp.mobile.chat.tests.login.BaseMobileAutomationTest;
import com.classplusapp.vo.MobileConfigurationVO;

public class TutorToStudentConversation extends BaseMobileAutomationTest {

	

	public static final Logger logger = Logger.getLogger(TutorToStudentConversation.class.getName());
	private TutorToStudentConversationPage tutorToStudentConversationPage = null;
	private TutorLoginPage tutorLoginPage = null;

	@BeforeClass 
	@Parameters({ "deviceName1", "udid1", "platformName1", "platformVersion1", "deviceName2", "udid2", "platformName2", "platformVersion2"})
	public void initClass(String deviceName1, String udid1, String platformName1, String platformVersion1,String deviceName2,String udid2, String platformName2, String platformVersion2) throws Exception {
		logger.info("Starting of initClass method in ChatsLoginTest");

		MobileConfigurationVO mobileConfigurationVO1 = new MobileConfigurationVO(deviceName1, udid1, platformName1, platformVersion1);
		MobileConfigurationVO mobileConfigurationVO2 = new MobileConfigurationVO(deviceName2, udid2, platformName2, platformVersion2);

		this.initMobileDriver(mobileConfigurationVO1);
		this.initMobileDriver(mobileConfigurationVO2);

		this.tutorLoginPage = new TutorLoginPage(this.getMobileDriver(udid1));
		this.tutorToStudentConversationPage = new TutorToStudentConversationPage(this.getMobileDriver(udid1));
	
		logger.info("Ending of initClass method in ChatsLoginTest");
	}

	@Parameters({ "deviceName1", "udid1" })
	@Test(description = "Click on None Of The Above Popup at Tutor Page", groups= {"NoneOfTheAbovePopUp"})
	public void noneOfTheAboveopupTutorEnd(String deviceName1, String udid1) {
		logger.info("Starting of noneOfTheAbovePopup method");

		tutorLoginPage.clickOnNoneOfTheAbove();

		logger.info("Ending of noneOfTheAbovePopup method");
	}

	@Parameters({ "deviceName1", "udid1" })
	@Test(description = "Click On clickOnInformationIcon  at Tutor Page",groups = {"InformationIcon"})
	public void clickOnInformationIconTutorEnd(String deviceName1, String udid1) {
		logger.info("Starting of  method clickOnInformationIcon");

		tutorLoginPage.clickOnInformationIcon();
		
		logger.info("Ending of clickOnInformationIcon method");
	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test( description = "Click On clickOnChangeEvironment at Tutor Page",groups = {"ChangeEnvironment"})
	public void clickOnChangeEnvironmentTutorEnd(String deviceName1, String udid1) {
		logger.info("Starting of  method clickOnChanTutorEndgeEnvironment");

		tutorLoginPage.clickOnChangeEnvironment();
		this.noneOfTheAboveopupTutorEnd(deviceName1, udid1);
		
		logger.info("Ending of clickOnChangeEnvironment method");
	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(description = "Set Mobile number at Tutor Page",groups = {"verifymobilenumber"})
	public void loginWithMobileNumberTutorEnd(String deviceName1, String udid1) {
		logger.info("Starting of login method");

		tutorLoginPage.setMobileNumber(testDataProp.getProperty("login.chats.tutor.mobile.number"));

		String actualTitle = "Verify your mobile number";
		Assert.assertEquals(actualTitle, expectedAssertionsProp.getProperty("verify.otp.page.title"));

		logger.info("Ending of login method");
	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(description = "Verify your Mobile Number at Tutor Page",groups = {"verifyotp"})
	public void verifyOTPTutorEnd(String deviceName1, String udid1) {
		logger.info("Starting of verifyOTP method");

		tutorLoginPage.verifyYourMobileNumberPage(testDataProp.getProperty("login.tutor.otp"));

		String actualTitle = "CLASSPLUS";
		Assert.assertEquals(actualTitle, expectedAssertionsProp.getProperty("dashboard.page.title"));

		logger.info("Ending of verifyOTP method");
	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(description = "close popup at Tutor Page")
	public void clickOnCloseTutorEnd(String deviceName1, String udid1) {
		logger.info("Starting of clickOnClose method");

		tutorLoginPage.clickOnClose();

		logger.info("Ending of clickOnClose method");
	}
	/*
	 * @Parameters({ "deviceName1", "udid1" })
	 * 
	 * @Test(priority = 7, description = "Click on Chats at Tutor Page ") public
	 * void clickOnChatsTutorEnd(String deviceName1, String udid1) {
	 * logger.info("Starting of clickOnChats method");
	 * 
	 * tutorToStudentConversationPage.clickOnChatsIcon();
	 * 
	 * logger.info("Ending of clickOnChats method"); }
	 * 
	 * @Parameters({ "deviceName1", "udid1" })
	 * 
	 * @Test(priority = 8, description = "Click On MoreOptionsIcon at Tutor Page")
	 * public void clickOnMoreOptionsIcon(String deviceName1, String udid1) {
	 * logger.info("Starting of clickOnMoreOptionsIcon method");
	 * 
	 * tutorToStudentConversationPage.clickOnMoreOptionsIcon();
	 * 
	 * logger.info("Ending of clickOnMoreOptionsIcon method"); }
	 * 
	 * @Parameters({ "deviceName1", "udid1" })
	 * 
	 * @Test(priority = 9, description = "Start Conversation at Tutor Page") public
	 * void clickOnStartConversation(String deviceName1, String udid1) {
	 * logger.info("Starting of clickOnStartConversation method");
	 * 
	 * tutorToStudentConversationPage.clickOnStartConversation();
	 * 
	 * logger.info("Ending of clickOnStartConversation method"); }
	 * 
	 * @Parameters({ "deviceName1", "udid1" })
	 * 
	 * @Test(priority = 10, description = "clickOnFiltersIcon at Tutor Page") public
	 * void clickOnFiltersIcon(String deviceName1, String udid1) {
	 * logger.info("Starting of clickOnFiltersIcon method");
	 * 
	 * tutorToStudentConversationPage.clickOnFiltersIcon();
	 * 
	 * logger.info("Ending of clickOnFiltersIcon method"); }
	 * 
	 * @Parameters({ "deviceName1", "udid1" })
	 * 
	 * @Test(priority = 11, description = "Search For a Student at Tutor Page")
	 * public void clickOnSearchForStudent(String deviceName1, String udid1) {
	 * logger.info("Starting of clickOnSearchForStudent method");
	 * 
	 * tutorToStudentConversationPage.clickOnSearchForStudent(testDataProp.
	 * getProperty("search.studentName"));
	 * 
	 * logger.info("Ending of clickOnSearchForStudent method"); }
	 * 
	 * @Parameters({ "deviceName1", "udid1" })
	 * 
	 * @Test(priority = 12, description = "clickOnClearConversation") public void
	 * clickOnClearConversation(String deviceName1, String udid1) {
	 * logger.info("Starting of clickOnClearConversation method");
	 * 
	 * tutorToStudentConversationPage.clickOnClearConversation();
	 * 
	 * logger.info("Ending of clickOnClearConversation method"); }
	 * 
	 * @Parameters({ "deviceName1", "udid1" })
	 * 
	 * @Test(priority = 13, description = "clickOnReportConversation") public void
	 * clickOnReportConversation(String deviceName1, String udid1) {
	 * logger.info("Starting of clickOnReportConversation method");
	 * 
	 * tutorToStudentConversationPage.clickOnReportConversation();
	 * 
	 * logger.info("Ending of clickOnReportConversation method"); }
	 * 
	 * @Parameters({ "deviceName1", "udid1" })
	 * 
	 * @Test(priority = 14, description =
	 * "Send Text Message to Specific Student by Pro Tutor") public void
	 * clickOnSendTextMessageToStudent(String deviceName1, String udid1) {
	 * logger.info("Starting of clickOnSendTextMessage method");
	 * 
	 * tutorToStudentConversationPage.clickOnSendTextMessage(testDataProp.
	 * getProperty("send.Text.Message.by.Tutor"));
	 * 
	 * logger.info("Ending of clickOnSendTextMessage method"); }
	 * 
	 * @Parameters({ "deviceName1", "udid1" })
	 * 
	 * @Test(priority = 15, description = "Back Navigation to Chat Page ") public
	 * void clickOnBackIconTutorPage(String deviceName1, String udid1) {
	 * logger.info("Starting of clickOnBackIcon method");
	 * 
	 * tutorToStudentConversationPage.clickOnBackIcon();
	 * 
	 * logger.info("Ending of clickOnBackIcon method"); }
	 * 
	 * @Parameters({ "deviceName1", "udid1" })
	 * 
	 * @Test(priority = 16, description =
	 * "Tutor tries to MuteConversation for Specific Student") public void
	 * clickOnMuteConversation(String deviceName1, String udid1) {
	 * logger.info("Starting of clickOnMuteOrUnmuteConversation method");
	 * 
	 * tutorToStudentConversationPage.clickOnSpecificStudentMessageCard();
	 * tutorToStudentConversationPage.clickOnMuteOrUnmuteConversation();
	 * tutorToStudentConversationPage.clickOnBackIcon();
	 * 
	 * logger.info("Ending of clickOnMuteOrUnmuteConversation method"); }
	 * 
	 * @Parameters({ "deviceName1", "udid1" })
	 * 
	 * @Test(priority = 17, description =
	 * "Tutor tries to UnmuteConversation for Specific Student") public void
	 * clickOnUnmuteConversation(String deviceName1, String udid1) {
	 * logger.info("Starting of clickOnMuteOrUnmuteConversation method");
	 * 
	 * tutorToStudentConversationPage.clickOnSpecificStudentMessageCard();
	 * tutorToStudentConversationPage.clickOnMuteOrUnmuteConversation();
	 * tutorToStudentConversationPage.clickOnBackIcon();
	 * 
	 * logger.info("Ending of clickOnMuteOrUnmuteConversation method"); }
	 * 
	 * @Parameters({ "deviceName1", "udid1" })
	 * 
	 * @Test(priority = 18, description =
	 * "Tutor tries to TurnOffReplies for Specific Student") public void
	 * clickOnTurnOffReplies(String deviceName1, String udid1) {
	 * logger.info("Starting of clickOnTurnOffReplies method");
	 * 
	 * tutorToStudentConversationPage.clickOnSpecificStudentMessageCard();
	 * tutorToStudentConversationPage.clickOnTurnOffOnReplies();
	 * tutorToStudentConversationPage.clickOnBackIcon();
	 * 
	 * logger.info("Ending of clickOnTurnOffReplies method"); }
	 * 
	 * @Parameters({ "deviceName1", "udid1" })
	 * 
	 * @Test(priority = 19, description =
	 * "Tutor tries to TurnOnReplies for Specific Student") public void
	 * clickOnTurnOnReplies(String deviceName1, String udid1) {
	 * logger.info("Starting of clickOnTurnOnReplies method");
	 * 
	 * tutorToStudentConversationPage.clickOnSpecificStudentMessageCard();
	 * tutorToStudentConversationPage.clickOnTurnOffOnReplies();
	 * tutorToStudentConversationPage.clickOnBackIcon();
	 * 
	 * logger.info("Ending of clickOnTurnOnReplies method"); }
	 * 
	 * @Parameters({ "deviceName1", "udid1" })
	 * 
	 * @Test(priority = 20, description =
	 * "Tutor tries to Attach Document File to Specific Student") public void
	 * clickOnAttachDocumentFileToStudent(String deviceName1, String udid1) {
	 * logger.info("Starting of clickOnAttachDocumentFile method");
	 * 
	 * tutorToStudentConversationPage.clickOnSpecificStudentMessageCard();
	 * tutorToStudentConversationPage.clickOnAttachDocumentFile();
	 * tutorToStudentConversationPage.clickOnBackIcon();
	 * 
	 * logger.info("Ending of clickOnAttachDocumentFile method"); }
	 * 
	 * @Parameters({ "deviceName1", "udid1" })
	 * 
	 * @Test(priority = 21, description =
	 * "Tutor tries to Attach Image File to Specific Student") public void
	 * clickOnAttachImageFileToStudent(String deviceName1, String udid1) {
	 * logger.info("Starting of clickOnAttachImageFile method");
	 * 
	 * tutorToStudentConversationPage.clickOnSpecificStudentMessageCard();
	 * tutorToStudentConversationPage.clickOnAttachImageFile();
	 * tutorToStudentConversationPage.clickOnBackIcon();
	 * 
	 * logger.info("Ending of clickOnAttachImageFile method"); }
	 * 
	 * @Parameters({ "deviceName1", "udid1" })
	 * 
	 * @Test(priority = 22, description =
	 * "Tutor tries to Attach Audio File to Specific Student") public void
	 * clickOnAudioRecordButtonToStudent(String deviceName1, String udid1) {
	 * logger.info("Starting of clickOnAudioRecordButton method");
	 * 
	 * tutorToStudentConversationPage.clickOnSpecificStudentMessageCard();
	 * tutorToStudentConversationPage.clickOnAudioRecordButton();
	 * tutorToStudentConversationPage.clickOnBackIcon();
	 * 
	 * logger.info("Ending of clickOnAudioRecordButton method"); }
	 * 
	 * @Parameters({ "deviceName1", "udid1" })
	 * 
	 * @Test(priority = 23, description =
	 * "Tutor tries to Cancel Button in Attach Icon") public void
	 * clickOnCancelButtonAtStudentPage(String deviceName1, String udid1) {
	 * logger.info("Starting of clickOnCancelButton method");
	 * 
	 * tutorToStudentConversationPage.clickOnSpecificStudentMessageCard();
	 * tutorToStudentConversationPage.clickOnCancelButton();
	 * tutorToStudentConversationPage.clickOnBackIcon();
	 * 
	 * logger.info("Ending of clickOnCancelButton method"); }
	 * 
	 * @Parameters({ "deviceName1", "udid1" })
	 * 
	 * @Test(priority = 24, description =
	 * "Click on Student Message Card to send message while mute conversation by Tutor"
	 * ) public void clickOnSpecificTutorMessageCard5(String deviceName1, String
	 * udid1) { logger.info("Starting of clickOnSpecificTutorMessageCard method");
	 * 
	 * tutorToStudentConversationPage.clickOnSpecificStudentMessageCard();
	 * tutorToStudentConversationPage.clickOnSendTextMessage(testDataProp.
	 * getProperty("send.Text.Message.by.Tutor.For.Mute.Operation"));
	 * tutorToStudentConversationPage.clickOnBackIcon();
	 * 
	 * logger.info("Ending of clickOnSpecificTutorMessageCard method"); }
	 * 
	 * @Parameters({ "deviceName1", "udid1" })
	 * 
	 * @Test(priority = 25, description =
	 * "Click on Student Message Card to send message while Unmute conversation by Tutor"
	 * ) public void clickOnSpecificTutorMessageCard6(String deviceName1, String
	 * udid1) { logger.info("Starting of clickOnSpecificTutorMessageCard method");
	 * 
	 * tutorToStudentConversationPage.clickOnSpecificStudentMessageCard();
	 * tutorToStudentConversationPage.clickOnSendTextMessage(testDataProp.
	 * getProperty("send.Text.Message.by.Tutor.For.UnMute.Operation"));
	 * tutorToStudentConversationPage.clickOnBackIcon();
	 * 
	 * logger.info("Ending of clickOnSpecificTutorMessageCard method"); }
	 * 
	 * @Parameters({ "deviceName1", "udid1" })
	 * 
	 * @Test(priority = 26, description = "Tutor tries to selec tMessage To Copy")
	 * public void selectMessageToCopy(String deviceName1, String udid1) {
	 * logger.info("Starting of selectMessageToCopy method");
	 * 
	 * tutorToStudentConversationPage.clickOnSpecificStudentMessageCard();
	 * tutorToStudentConversationPage.clickOnSendTextMessage(testDataProp.
	 * getProperty("sample.text"));
	 * tutorToStudentConversationPage.selectMessageToCopy();
	 * 
	 * logger.info("Ending of selectMessageToCopy method"); }
	 * 
	 * @Parameters({ "deviceName1", "udid1" })
	 * 
	 * @Test(priority = 27, description =
	 * " Tutor tries to select Message To Delete") public void
	 * selectMessageToDelete(String deviceName1, String udid1) {
	 * logger.info("Starting of selectMessageToDelete method");
	 * 
	 * tutorToStudentConversationPage.selectMessageToDelete();
	 * tutorToStudentConversationPage.clickOnBackIcon();
	 * 
	 * logger.info("Ending of selectMessageToDelete method"); }
	 * 
	 * @Parameters({ "deviceName1", "udid1" })
	 * 
	 * @Test(priority = 28, description =
	 * "Tutor tries to Delete Student Conversation") public void
	 * clickOnDeleteConversation(String deviceName1, String udid1) {
	 * logger.info("Starting of clickOnDeleteConversation method");
	 * 
	 * tutorToStudentConversationPage.clickOnSpecificStudentMessageCard();
	 * tutorToStudentConversationPage.clickOnDeleteConversation();
	 * 
	 * logger.info("Ending of clickOnDeleteConversation method"); }
	 * 
	 * @AfterClass
	 * 
	 * @Parameters({ "deviceName", "udid" }) public void quitDriver(String
	 * deviceName, String udid) {
	 * logger.info("Starting of initClass method in ChatsLoginTest");
	 * 
	 * try { quitMobileDriver(udid); } catch (Exception e) { e.printStackTrace(); }
	 * 
	 * logger.info("Starting of initClass method in ChatsLoginTest"); }
	 */
}
