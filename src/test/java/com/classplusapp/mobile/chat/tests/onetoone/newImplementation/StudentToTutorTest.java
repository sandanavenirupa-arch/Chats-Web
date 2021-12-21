package com.classplusapp.mobile.chat.tests.onetoone.newImplementation;

import org.apache.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import com.classplusapp.mobile.chat.pages.login.StudentLoginPage;
import com.classplusapp.mobile.chat.pages.student.StudentToTutorConversationPage;
import com.classplusapp.mobile.chat.tests.login.BaseMobileAutomationTest;
import com.classplusapp.mobile.chat.tests.tutor.BiDirectionalTutorToStudentConversationTest;
import com.classplusapp.vo.MobileConfigurationVO;

public class StudentToTutorTest extends BaseMobileAutomationTest {

	
	public static final Logger logger = Logger.getLogger(StudentToTutorTest.class.getName());
	
	private StudentToTutorConversationPage studentToTutorConversationPage = null;
	private StudentLoginPage studentLoginPage = null;


	@BeforeClass 
	@Parameters({ "deviceName1", "udid1", "platformName1", "platformVersion1", "deviceName2", "udid2", "platformName2", "platformVersion2"})
	public void initClass(String deviceName1, String udid1, String platformName1, String platformVersion1,String deviceName2,String udid2, String platformName2, String platformVersion2) throws Exception {
		logger.info("Starting of initClass method in ChatsLoginTest");

		MobileConfigurationVO mobileConfigurationVO1 = new MobileConfigurationVO(deviceName1, udid1, platformName1, platformVersion1);
		MobileConfigurationVO mobileConfigurationVO2 = new MobileConfigurationVO(deviceName2, udid2, platformName2, platformVersion2);

		this.initMobileDriver(mobileConfigurationVO1);
		this.initMobileDriver(mobileConfigurationVO2);

		this.studentLoginPage = new StudentLoginPage(this.getMobileDriver(udid2));
		this.studentToTutorConversationPage = new StudentToTutorConversationPage(this.getMobileDriver(udid2));

		logger.info("Ending of initClass method in ChatsLoginTest");
	}

	@Parameters({ "deviceName2", "udid2" })
	@Test(description = "Click On clickOnInformationIcon at StudentPage",dependsOnGroups = {"NoneOfTheAbovePopUp"})
	public void clickOnInformationIconStudentEnd(String deviceName2, String udid2) {
		logger.info("Starting of  method clickOnInformationIcon");

		studentLoginPage.clickOnInformationIcon();
		
		logger.info("Ending of clickOnInformationIcon method");
	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(description = "Click On clickOnChangeEvironment at Student Page",dependsOnGroups = {"InformationIcon"})
	public void clickOnChangeEnvironmentStudentEnd(String deviceName2, String udid2) {
		logger.info("Starting of  method clickOnChanTutorEndgeEnvironment");

		studentLoginPage.clickOnChangeEnvironment();
		//this.noneOfTheAbovePopupStudentrEnd(deviceName2, udid2);
		
		logger.info("Ending of clickOnChangeEnvironment method");
	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(description = "Set Mobile number at Student Page",dependsOnGroups = {"ChangeEnvironment"})
	public void loginWithMobileNumberStudentEnd(String deviceName2, String udid2) {
		logger.info("Starting of login method");

		studentLoginPage.setMobileNumber(testDataProp.getProperty("login.chats.student.mobile.number"));

		String actualTitle = "Verify your mobile number";
		Assert.assertEquals(actualTitle, expectedAssertionsProp.getProperty("verify.otp.page.title"));

		logger.info("Ending of login method");
	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(description = "Verify your Mobile Number at Student Page", dependsOnGroups = {"verifymobilenumber"})
	public void verifyOTPStudentEnd(String deviceName2, String udid2) {
		logger.info("Starting of verifyOTP method");

		studentLoginPage.verifyYourMobileNumberPage(testDataProp.getProperty("login.student.otp"));

		String actualTitle = "CLASSPLUS";
		Assert.assertEquals(actualTitle, expectedAssertionsProp.getProperty("dashboard.page.title"));

		logger.info("Ending of verifyOTP method");
	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(description = "Click on Chats at Student Page", dependsOnGroups = {"verifyotp"})
	public void clickOnChatsStudentEnd(String deviceName2, String udid2) {	
		logger.info("Starting of clickOnChats method");

		studentToTutorConversationPage.clickOnChatsIcon();

		logger.info("Ending of clickOnChats method");
	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(description = "Click on Tutor Message Card")
	public void clickOnSpecificTutorMessageCard(String deviceName2, String udid2) {
		logger.info("Starting of clickOnSpecificTutorMessageCard method");

		studentToTutorConversationPage.clickOnSpecificTutorMessageCard();

		logger.info("Ending of clickOnSpecificTutorMessageCard method");
	}
	
	/*
	 * @Parameters({ "deviceName2", "udid2" })
	 * 
	 * @Test(priority = 7, description =
	 * "Send Text Message to Tutor by Specific Student") public void
	 * clickOnSendTextMessageToTutor(String deviceName2, String udid2) {
	 * logger.info("Starting of clickOnSendTextMessage method");
	 * 
	 * studentToTutorConversationPage.clickOnSendTextMessage(testDataProp.
	 * getProperty("send.Text.Message.by.Student"));
	 * 
	 * logger.info("Ending of clickOnSendTextMessage method"); }
	 * 
	 * @Parameters({ "deviceName2", "udid2" })
	 * 
	 * @Test(priority = 8, description = "Back Navigation to Chat Page ") public
	 * void clickOnBackIconStudentPage(String deviceName2, String udid2) {
	 * logger.info("Starting of clickOnBackIcon method");
	 * 
	 * studentToTutorConversationPage.clickOnBackIcon();
	 * 
	 * logger.info("Ending of clickOnBackIcon method"); }
	 * 
	 * @Parameters({ "deviceName2", "udid2" })
	 * 
	 * @Test(priority = 9, description =
	 * "Click on Student Message Card to send message while mute conversation")
	 * public void clickOnSpecificTutorMessageCard1(String deviceName2, String
	 * udid2) { logger.info("Starting of clickOnSpecificTutorMessageCard method");
	 * 
	 * studentToTutorConversationPage.clickOnSpecificTutorMessageCard();
	 * studentToTutorConversationPage.clickOnSendTextMessage(testDataProp.
	 * getProperty("send.Text.Message.by.Student.For.Mute.Operation"));
	 * studentToTutorConversationPage.clickOnBackIcon();
	 * 
	 * logger.info("Ending of clickOnSpecificTutorMessageCard method"); }
	 * 
	 * @Parameters({ "deviceName2", "udid2" })
	 * 
	 * @Test(priority = 10, description =
	 * "Click on Student Message Card to send message while Unmute conversation")
	 * public void clickOnSpecificTutorMessageCard2(String deviceName2, String
	 * udid2) { logger.info("Starting of clickOnSpecificTutorMessageCard method");
	 * 
	 * studentToTutorConversationPage.clickOnSpecificTutorMessageCard();
	 * studentToTutorConversationPage.clickOnSendTextMessage(testDataProp.
	 * getProperty("send.Text.Message.by.Student.For.UnMute.Operation"));
	 * studentToTutorConversationPage.clickOnBackIcon();
	 * 
	 * logger.info("Ending of clickOnSpecificTutorMessageCard method"); }
	 * 
	 * @Parameters({ "deviceName2", "udid2" })
	 * 
	 * @Test(priority = 11, description =
	 * "Click on Student Message Card to chech whether replies are turned off ")
	 * public void clickOnSpecificTutorMessageCard3(String deviceName2, String
	 * udid2) { logger.info("Starting of clickOnSpecificTutorMessageCard method");
	 * 
	 * studentToTutorConversationPage.clickOnSpecificTutorMessageCard();
	 * studentToTutorConversationPage.clickOnBackIcon();
	 * 
	 * logger.info("Ending of clickOnSpecificTutorMessageCard method"); }
	 * 
	 * @Parameters({ "deviceName2", "udid2" })
	 * 
	 * @Test(priority = 12, description =
	 * "Click on Student Message Card to chech whether replies are turned on")
	 * public void clickOnSpecificTutorMessageCard4(String deviceName2, String
	 * udid2) { logger.info("Starting of clickOnSpecificTutorMessageCard method");
	 * 
	 * studentToTutorConversationPage.clickOnSpecificTutorMessageCard();
	 * studentToTutorConversationPage.clickOnSendTextMessage(testDataProp.
	 * getProperty("send.Text.Message.by.Student.For.TurnOn.Operation"));
	 * studentToTutorConversationPage.clickOnBackIcon();
	 * 
	 * logger.info("Ending of clickOnSpecificTutorMessageCard method"); }
	 * 
	 * @Parameters({ "deviceName2", "udid2" })
	 * 
	 * @Test(priority = 13, description =
	 * "Student tries to Attach Document File to Specific Tutor") public void
	 * clickOnAttachDocumentFileToTutor(String deviceName2, String udid2) {
	 * logger.info("Starting of clickOnAttachDocumentFile method");
	 * 
	 * studentToTutorConversationPage.clickOnSpecificTutorMessageCard();
	 * studentToTutorConversationPage.clickOnAttachDocumentFile();
	 * studentToTutorConversationPage.clickOnBackIcon();
	 * 
	 * logger.info("Ending of clickOnAttachDocumentFile method"); }
	 * 
	 * @Parameters({ "deviceName2", "udid2" })
	 * 
	 * @Test(priority = 14, description =
	 * "Student tries to Attach Image File to Specific Tutor") public void
	 * clickOnAttachImageFileToTutor(String deviceName1, String udid1) {
	 * logger.info("Starting of clickOnAttachImageFile method");
	 * 
	 * studentToTutorConversationPage.clickOnSpecificTutorMessageCard();
	 * studentToTutorConversationPage.clickOnAttachImageFile();
	 * studentToTutorConversationPage.clickOnBackIcon();
	 * 
	 * logger.info("Ending of clickOnAttachImageFile method"); }
	 * 
	 * @Parameters({ "deviceName2", "udid2" })
	 * 
	 * @Test(priority = 15, description =
	 * "Student tries to Attach Audio File to Specific Tutor") public void
	 * clickOnAudioRecordButtonToTutor(String deviceName2, String udid2) {
	 * logger.info("Starting of clickOnAudioRecordButton method");
	 * 
	 * studentToTutorConversationPage.clickOnSpecificTutorMessageCard();
	 * studentToTutorConversationPage.clickOnAudioRecordButton();
	 * studentToTutorConversationPage.clickOnBackIcon();
	 * 
	 * logger.info("Ending of clickOnAudioRecordButton method"); }
	 * 
	 * @Parameters({ "deviceName2", "udid2" })
	 * 
	 * @Test(priority = 16, description =
	 * "Student tries to Cancel Button in Attach Icon") public void
	 * clickOnCancelButtonToTutor(String deviceName2, String udid2) {
	 * logger.info("Starting of clickOnCancelButton method");
	 * 
	 * studentToTutorConversationPage.clickOnSpecificTutorMessageCard();
	 * studentToTutorConversationPage.clickOnCancelButton();
	 * studentToTutorConversationPage.clickOnBackIcon();
	 * 
	 * logger.info("Ending of clickOnCancelButton method"); }
	 * 
	 * @Parameters({ "deviceName2", "udid2" })
	 * 
	 * @Test(priority = 17, description =
	 * "Student tries to MuteConversation for Specific Tutor") public void
	 * clickOnMuteConversationStudentEnd(String deviceName2, String udid2) {
	 * logger.info("Starting of clickOnMuteOrUnmuteConversation method");
	 * 
	 * studentToTutorConversationPage.clickOnSpecificTutorMessageCard();
	 * studentToTutorConversationPage.clickOnMuteOrUnmuteConversation();
	 * studentToTutorConversationPage.clickOnBackIcon();
	 * 
	 * logger.info("Ending of clickOnMuteOrUnmuteConversation method"); }
	 * 
	 * @Parameters({ "deviceName2", "udid2" })
	 * 
	 * @Test(priority = 18, description =
	 * "Student tries to UnmuteConversation for Specific Tutor") public void
	 * clickOnUnmuteConversationStudentEnd(String deviceName2, String udid2) {
	 * logger.info("Starting of clickOnMuteOrUnmuteConversation method");
	 * 
	 * studentToTutorConversationPage.clickOnSpecificTutorMessageCard();
	 * studentToTutorConversationPage.clickOnMuteOrUnmuteConversation();
	 * studentToTutorConversationPage.clickOnBackIcon();
	 * 
	 * logger.info("Ending of clickOnMuteOrUnmuteConversation method"); }
	 * 
	 * @Parameters({ "deviceName2", "udid2" })
	 * 
	 * @Test(priority = 19, description =
	 * "click On ReportConversation at Student End") public void
	 * clickOnReportConversationStudentEnd(String deviceName2, String udid2) {
	 * logger.info("Starting of clickOnReportConversation method");
	 * 
	 * studentToTutorConversationPage.clickOnSpecificTutorMessageCard();
	 * studentToTutorConversationPage.clickOnReportConversation();
	 * 
	 * logger.info("Ending of clickOnReportConversation method"); }
	 * 
	 * @Parameters({ "deviceName2", "udid2" })
	 * 
	 * @Test(priority = 20, description =
	 * "click On Clea rConversation at Student End") public void
	 * clickOnClearConversationStudentEnd(String deviceName2, String udid2) {
	 * logger.info("Starting of clickOnClearConversation method");
	 * 
	 * studentToTutorConversationPage.clickOnClearConversation();
	 * 
	 * logger.info("Ending of clickOnClearConversation method"); }
	 * 
	 * @Parameters({ "deviceName2", "udid2" })
	 * 
	 * @Test(priority = 21, description =
	 * "Student tries to cofirm by clicking ok button to delete converszation")
	 * public void clickOnDeleteConversationStudentEnd(String deviceName2, String
	 * udid2) {
	 * logger.info("Starting of clickOnDeleteConversationStudentEnd method");
	 * 
	 * studentToTutorConversationPage.clickOnDeleteConversationStudentEnd();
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





