package com.classplusapp.mobile.chat.tests.tutor;

import org.apache.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import com.classplusapp.mobile.chat.pages.login.StudentLoginPage;
import com.classplusapp.mobile.chat.pages.login.TutorLoginPage;
import com.classplusapp.mobile.chat.pages.student.StudentToTutorConversationPage;
import com.classplusapp.mobile.chat.pages.tutor.TutorToStudentConversationPage;
import com.classplusapp.mobile.chat.tests.login.BaseMobileAutomationTest;
import com.classplusapp.vo.MobileConfigurationVO;

public class BiDirectionalTutorToStudentConversationTest extends BaseMobileAutomationTest {

	private TutorToStudentConversationPage tutorToStudentConversationPage = null;
	private StudentToTutorConversationPage studentToTutorConversationPage = null;
	private TutorLoginPage tutorLoginPage = null;
	private StudentLoginPage studentLoginPage = null;

	public static final Logger logger = Logger.getLogger(BiDirectionalTutorToStudentConversationTest.class.getName());

	@BeforeClass 
	@Parameters({ "deviceName1", "udid1", "platformName1", "platformVersion1", "deviceName2", "udid2", "platformName2", "platformVersion2"})
	public void initClass( String deviceName1, String udid1, String platformName1, String platformVersion1,String deviceName2,String udid2, String platformName2, String platformVersion2) throws Exception {
		logger.info("Starting of initClass method in ChatsLoginTest");

		MobileConfigurationVO mobileConfigurationVO1 = new MobileConfigurationVO(deviceName1, udid1, platformName1, platformVersion1);
		MobileConfigurationVO mobileConfigurationVO2 = new MobileConfigurationVO(deviceName2, udid2, platformName2, platformVersion2);

		this.initMobileDriver(mobileConfigurationVO1);
		this.initMobileDriver(mobileConfigurationVO2);

		this.tutorLoginPage = new TutorLoginPage(this.getMobileDriver(udid1));
	    this.studentLoginPage = new StudentLoginPage(this.getMobileDriver(udid2));
		this.tutorToStudentConversationPage = new TutorToStudentConversationPage(this.getMobileDriver(udid1));
	    this.studentToTutorConversationPage = new StudentToTutorConversationPage(this.getMobileDriver(udid2));

		logger.info("Ending of initClass method in ChatsLoginTest");
	}

/*	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 1, description = "Click on None Of The Above Popup at Tutor Page")
	public void noneOfTheAboveopupTutorEnd(String deviceName1, String udid1) {
		logger.info("Starting of noneOfTheAbovePopup method");

		tutorLoginPage.clickOnNoneOfTheAbove();

		logger.info("Ending of noneOfTheAbovePopup method");
	}
*/
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 1, description = "Click On clickOnInformationIcon  at Tutor Page")
	public void clickOnInformationIconTutorEnd(String deviceName1, String udid1) {
		logger.info("Starting of  method clickOnInformationIcon");

		tutorLoginPage.clickOnInformationIcon();
		
		logger.info("Ending of clickOnInformationIcon method");
	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 2, description = "Click On clickOnInformationIcon at StudentPage")
	public void clickOnInformationIconStudentEnd(String deviceName2, String udid2) {
		logger.info("Starting of  method clickOnInformationIcon");

		studentLoginPage.clickOnInformationIcon();
		
		logger.info("Ending of clickOnInformationIcon method");
	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 3, description = "Click On clickOnChangeEvironment at Tutor Page")
	public void clickOnChangeEnvironmentTutorEnd(String deviceName1, String udid1) {
		logger.info("Starting of  method clickOnChanTutorEndgeEnvironment");

		tutorLoginPage.clickOnChangeEnvironment();
		//this.noneOfTheAboveopupTutorEnd(deviceName1, udid1);
		
		logger.info("Ending of clickOnChangeEnvironment method");
	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 4, description = "Click On clickOnChangeEvironment at Student Page")
	public void clickOnChangeEnvironmentStudentEnd(String deviceName2, String udid2) {
		logger.info("Starting of  method clickOnChanTutorEndgeEnvironment");

		studentLoginPage.clickOnChangeEnvironment();
		//this.noneOfTheAbovePopupStudentrEnd(deviceName2, udid2);
		
		logger.info("Ending of clickOnChangeEnvironment method");
	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 5, description = "Set Mobile number at Tutor Page")
	public void loginWithMobileNumberTutorEnd(String deviceName1, String udid1) {
		logger.info("Starting of login method");

		tutorLoginPage.setMobileNumber(testDataProp.getProperty("login.chats.tutor.mobile.number"));

		String actualTitle = "Verify your mobile number";
		Assert.assertEquals(actualTitle, expectedAssertionsProp.getProperty("verify.otp.page.title"));

		logger.info("Ending of login method");
	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 6, description = "Set Mobile number at Student Page")
	public void loginWithMobileNumberStudentEnd(String deviceName2, String udid2) {
		logger.info("Starting of login method");

		studentLoginPage.setMobileNumber(testDataProp.getProperty("login.chats.student.mobile.number"));

		String actualTitle = "Verify your mobile number";
		Assert.assertEquals(actualTitle, expectedAssertionsProp.getProperty("verify.otp.page.title"));

		logger.info("Ending of login method");
	}

	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 7, description = "Verify your Mobile Number at Tutor Page")
	public void verifyOTPTutorEnd(String deviceName1, String udid1) {
		logger.info("Starting of verifyOTP method");

		tutorLoginPage.verifyYourMobileNumberPage(testDataProp.getProperty("login.tutor.otp"));

		String actualTitle = "CLASSPLUS";
		Assert.assertEquals(actualTitle, expectedAssertionsProp.getProperty("dashboard.page.title"));

		logger.info("Ending of verifyOTP method");
	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 8, description = "Verify your Mobile Number at Student Page")
	public void verifyOTPStudentEnd(String deviceName2, String udid2) {
		logger.info("Starting of verifyOTP method");

		studentLoginPage.verifyYourMobileNumberPage(testDataProp.getProperty("login.student.otp"));

		String actualTitle = "CLASSPLUS";
		Assert.assertEquals(actualTitle, expectedAssertionsProp.getProperty("dashboard.page.title"));

		logger.info("Ending of verifyOTP method");
	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 9, description = "close popup at Tutor Page")
	public void clickOnCloseTutorEnd(String deviceName1, String udid1) {
		logger.info("Starting of clickOnClose method");

		tutorLoginPage.clickOnClose();

		logger.info("Ending of clickOnClose method");
	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 10, description = "Click on Chats at Tutor Page ")
	public void clickOnChatsTutorEnd(String deviceName1, String udid1) {
		logger.info("Starting of clickOnChats method");

		tutorToStudentConversationPage.clickOnChatsIcon();

		logger.info("Ending of clickOnChats method");
	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 11, description = "Click On MoreOptionsIcon at Tutor Page")
	public void clickOnMoreOptionsIcon(String deviceName1, String udid1) {
		logger.info("Starting of clickOnMoreOptionsIcon method");

		tutorToStudentConversationPage.clickOnMoreOptionsIcon();

		logger.info("Ending of clickOnMoreOptionsIcon method");
	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 12, description = "Start Conversation at Tutor Page")
	public void clickOnStartConversation(String deviceName1, String udid1) {
		logger.info("Starting of clickOnStartConversation method");

		tutorToStudentConversationPage.clickOnStartConversation();

		logger.info("Ending of clickOnStartConversation method");
	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 13, description = "clickOnFiltersIcon at Tutor Page")
	public void clickOnFiltersIcon(String deviceName1, String udid1) {
		logger.info("Starting of clickOnFiltersIcon method");

		tutorToStudentConversationPage.clickOnFiltersIcon();

		logger.info("Ending of clickOnFiltersIcon method");
	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 14, description = "Search For a Student at Tutor Page")
	public void clickOnSearchForStudent(String deviceName1, String udid1) {
		logger.info("Starting of clickOnSearchForStudent method");

		tutorToStudentConversationPage.setSearchForStudent(testDataProp.getProperty("search.studentName"));

		logger.info("Ending of clickOnSearchForStudent method");
	}

	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 15, description = "clickOnClearConversation")
	public void clickOnClearConversation(String deviceName1, String udid1) {
		logger.info("Starting of clickOnClearConversation method");

		tutorToStudentConversationPage.clickOnClearConversation();

		logger.info("Ending of clickOnClearConversation method");
	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 16, description = "clickOnReportConversation")
	public void clickOnReportConversation(String deviceName1, String udid1) {
		logger.info("Starting of clickOnReportConversation method");

		tutorToStudentConversationPage.clickOnReportConversation();

		logger.info("Ending of clickOnReportConversation method");
	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 17, description = "Send Text Message to Specific Student by Pro Tutor")
	public void clickOnSendTextMessageToStudent(String deviceName1, String udid1) {
		logger.info("Starting of clickOnSendTextMessage method");

		tutorToStudentConversationPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Tutor"));

		logger.info("Ending of clickOnSendTextMessage method");
	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 18, description = "Back Navigation to Chat Page ")
	public void clickOnBackIconTutorPage(String deviceName1, String udid1) {
		logger.info("Starting of clickOnBackIcon method");

		tutorToStudentConversationPage.clickOnBackIcon();

		logger.info("Ending of clickOnBackIcon method");
	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 19, description = "Click on Chats at Student Page")
	public void clickOnChatsStudentEnd(String deviceName2, String udid2) {	
		logger.info("Starting of clickOnChats method");

		studentToTutorConversationPage.clickOnChatsIcon();

		logger.info("Ending of clickOnChats method");
	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 20, description = "Click on Tutor Message Card")
	public void clickOnSpecificTutorMessageCard(String deviceName2, String udid2) {
		logger.info("Starting of clickOnSpecificTutorMessageCard method");

		studentToTutorConversationPage.clickOnSpecificTutorMessageCard();

		logger.info("Ending of clickOnSpecificTutorMessageCard method");
	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 21, description = "Send Text Message to Tutor by Specific Student")
	public void clickOnSendTextMessageToTutor(String deviceName2, String udid2) {
		logger.info("Starting of clickOnSendTextMessage method");

		studentToTutorConversationPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Student"));
		

		logger.info("Ending of clickOnSendTextMessage method");
	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 22, description = "Back Navigation to Chat Page ")
	public void clickOnBackIconStudentPage(String deviceName2, String udid2) {
		logger.info("Starting of clickOnBackIcon method");

		studentToTutorConversationPage.clickOnBackIcon();

		logger.info("Ending of clickOnBackIcon method");
	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 23, description = "Tutor tries to MuteConversation for Specific Student")
	public void clickOnMuteConversation(String deviceName1, String udid1) {
		logger.info("Starting of clickOnMuteOrUnmuteConversation method");

		tutorToStudentConversationPage.clickOnSpecificStudentMessageCard();
		tutorToStudentConversationPage.clickOnMuteOrUnmuteConversation();
		tutorToStudentConversationPage.clickOnBackIcon();
		
		logger.info("Ending of clickOnMuteOrUnmuteConversation method");
	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 24, description = "Click on Student Message Card to send message while mute conversation")
	public void clickOnSpecificTutorMessageCard1(String deviceName2, String udid2) {
		logger.info("Starting of clickOnSpecificTutorMessageCard method");

		studentToTutorConversationPage.clickOnSpecificTutorMessageCard();
		studentToTutorConversationPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Student.For.Mute.Operation"));
		studentToTutorConversationPage.clickOnBackIcon();

		logger.info("Ending of clickOnSpecificTutorMessageCard method");
	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 25, description = "Tutor tries to UnmuteConversation for Specific Student")
	public void clickOnUnmuteConversation(String deviceName1, String udid1) {
		logger.info("Starting of clickOnMuteOrUnmuteConversation method");

		tutorToStudentConversationPage.clickOnSpecificStudentMessageCard();
		tutorToStudentConversationPage.clickOnMuteOrUnmuteConversation();
		tutorToStudentConversationPage.clickOnBackIcon();
		
		logger.info("Ending of clickOnMuteOrUnmuteConversation method");
	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 26, description = "Click on Student Message Card to send message while Unmute conversation")
	public void clickOnSpecificTutorMessageCard2(String deviceName2, String udid2) {
		logger.info("Starting of clickOnSpecificTutorMessageCard method");

		studentToTutorConversationPage.clickOnSpecificTutorMessageCard();
		studentToTutorConversationPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Student.For.UnMute.Operation"));
		studentToTutorConversationPage.clickOnBackIcon();

		logger.info("Ending of clickOnSpecificTutorMessageCard method");
	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 27, description = "Tutor tries to TurnOffReplies for Specific Student")
	public void clickOnTurnOffReplies(String deviceName1, String udid1) {
		logger.info("Starting of clickOnTurnOffReplies method");
		
		tutorToStudentConversationPage.clickOnSpecificStudentMessageCard();
		tutorToStudentConversationPage.clickOnTurnOffOnReplies();
		tutorToStudentConversationPage.clickOnBackIcon();
		
		logger.info("Ending of clickOnTurnOffReplies method");
	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 28, description = "Click on Student Message Card to chech whether replies are turned off ")
	public void clickOnSpecificTutorMessageCard3(String deviceName2, String udid2) {
		logger.info("Starting of clickOnSpecificTutorMessageCard method");

		studentToTutorConversationPage.clickOnSpecificTutorMessageCard();
		studentToTutorConversationPage.clickOnBackIcon();

		logger.info("Ending of clickOnSpecificTutorMessageCard method");
	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 29, description = "Tutor tries to TurnOnReplies for Specific Student")
	public void clickOnTurnOnReplies(String deviceName1, String udid1) {
		logger.info("Starting of clickOnTurnOnReplies method");

		tutorToStudentConversationPage.clickOnSpecificStudentMessageCard();
		tutorToStudentConversationPage.clickOnTurnOffOnReplies();
		//tutorToStudentConversationPage.clickOnBackIcon();
		
		logger.info("Ending of clickOnTurnOnReplies method");
	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 30, description = "Click on Student Message Card to chech whether replies are turned on")
	public void clickOnSpecificTutorMessageCard4(String deviceName2, String udid2) {
		logger.info("Starting of clickOnSpecificTutorMessageCard method");

		studentToTutorConversationPage.clickOnSpecificTutorMessageCard();
		studentToTutorConversationPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Student.For.TurnOn.Operation"));
		//studentToTutorConversationPage.clickOnBackIcon();

		logger.info("Ending of clickOnSpecificTutorMessageCard method");
	}	
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 31, description = "Tutor tries to Attach Document File to Specific Student")
	public void clickOnAttachDocumentFileToStudent(String deviceName1, String udid1) {
		logger.info("Starting of clickOnAttachDocumentFile method");

		//tutorToStudentConversationPage.clickOnSpecificStudentMessageCard();
		tutorToStudentConversationPage.clickOnClearConversation();
		tutorToStudentConversationPage.clickOnAttachDocumentFile();
	//	tutorToStudentConversationPage.clickOnBackIcon();

		logger.info("Ending of clickOnAttachDocumentFile method");
	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 32, description = "Click on Document to view its content sent by pro tutor")
	public void clickOnDocumentFileStudentEnd(String deviceName2, String udid2) {
		logger.info("Starting of clickOnDocumentFile method");
		
		//studentToTutorConversationPage.clickOnSpecificTutorMessageCard();
		studentToTutorConversationPage.clickOnDocumentFile();
		studentToTutorConversationPage.clickOnClearConversation();
	//	studentToTutorConversationPage.clickOnBackIcon();

		logger.info("Ending of clickOnDocumentFile method");
	}

	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 33, description = "Student tries to Attach Document File to Specific Tutor")
	public void clickOnAttachDocumentFileToTutor(String deviceName2, String udid2) {
		logger.info("Starting of clickOnAttachDocumentFile method");

		//studentToTutorConversationPage.clickOnSpecificTutorMessageCard();
		studentToTutorConversationPage.clickOnClearConversation();
		studentToTutorConversationPage.clickOnAttachDocumentFile();
		//studentToTutorConversationPage.clickOnBackIcon();

		logger.info("Ending of clickOnAttachDocumentFile method");
	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 34, description = "Click on Document to view its content sent by Student")
	public void clickOnDocumentFileTutorEnd(String deviceName1, String udid1) {
		logger.info("Starting of clickOnDocumentFile method");
		
		//tutorToStudentConversationPage.clickOnSpecificStudentMessageCard();
		tutorToStudentConversationPage.clickOnDocumentFile();
		tutorToStudentConversationPage.clickOnClearConversation();
	//	tutorToStudentConversationPage.clickOnBackIcon();

		logger.info("Ending of clickOnDocumentFile method");

	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 35, description = "Tutor tries to Attach Image File to Specific Student")
	public void clickOnAttachImageFileToStudent(String deviceName1, String udid1) {
		logger.info("Starting of clickOnAttachImageFile method");

	//	tutorToStudentConversationPage.clickOnSpecificStudentMessageCard();
		tutorToStudentConversationPage.clickOnClearConversation();
		tutorToStudentConversationPage.clickOnAttachImageFile();
	//	tutorToStudentConversationPage.clickOnBackIcon();

		logger.info("Ending of clickOnAttachImageFile method");
	}
 
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 36, description = "Click on Image to view its pic sent by pro tutor")
	public void clickOnImageFileStudentEnd(String deviceName2, String udid2) {
		logger.info("Starting of clickOnDocumentFile method");

		//studentToTutorConversationPage.clickOnSpecificTutorMessageCard();
		studentToTutorConversationPage.clickOnImageFile();
		studentToTutorConversationPage.clickOnClearConversation();
		//studentToTutorConversationPage.clickOnBackIcon();

		logger.info("Ending of clickOnDocumentFile method");

	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 37, description = "Student tries to Attach Image File to Specific Tutor")
	public void clickOnAttachImageFileToTutor(String deviceName1, String udid1) {
		logger.info("Starting of clickOnAttachImageFile method");

		//studentToTutorConversationPage.clickOnSpecificTutorMessageCard();
		studentToTutorConversationPage.clickOnClearConversation();
		studentToTutorConversationPage.clickOnAttachImageFile();
		//studentToTutorConversationPage.clickOnBackIcon();

		logger.info("Ending of clickOnAttachImageFile method");
	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 38, description = "Click on Image to view its pic sent by Studentt")
	public void clickOnImageFileTutorEnd(String deviceName1, String udid1) {
		logger.info("Starting of clickOnDocumentFile method");
		
		//tutorToStudentConversationPage.clickOnSpecificStudentMessageCard();
		tutorToStudentConversationPage.clickOnImageFile();
		tutorToStudentConversationPage.clickOnClearConversation();
	//	tutorToStudentConversationPage.clickOnBackIcon();

		logger.info("Ending of clickOnDocumentFile method");

	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 39, description = "Tutor tries to Attach Audio File to Specific Student")
	public void clickOnAudioRecordButtonToStudent(String deviceName1, String udid1) {
		logger.info("Starting of clickOnAudioRecordButton method");

		//tutorToStudentConversationPage.clickOnSpecificStudentMessageCard();
		tutorToStudentConversationPage.clickOnClearConversation();
		tutorToStudentConversationPage.clickOnAudioRecordButton();
		//tutorToStudentConversationPage.clickOnBackIcon();
		
		logger.info("Ending of clickOnAudioRecordButton method");
	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 40, description = "Click on Audio to listen its content sent by pro tutor")
	public void clickOnAudioFileStudentEnd(String deviceName2, String udid2) {
		logger.info("Starting of clickOnDocumentFile method");
		
		//studentToTutorConversationPage.clickOnSpecificTutorMessageCard();
		studentToTutorConversationPage.clickOnAudioFile();
		studentToTutorConversationPage.clickOnClearConversation();
		//studentToTutorConversationPage.clickOnBackIcon();

		logger.info("Ending of clickOnDocumentFile method");

	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 41, description = "Student tries to Attach Audio File to Specific Tutor")
	public void clickOnAudioRecordButtonToTutor(String deviceName2, String udid2) {
		logger.info("Starting of clickOnAudioRecordButton method");
	
		//studentToTutorConversationPage.clickOnSpecificTutorMessageCard();
		studentToTutorConversationPage.clickOnClearConversation();
		studentToTutorConversationPage.clickOnAudioRecordButton();
		//studentToTutorConversationPage.clickOnBackIcon();

		logger.info("Ending of clickOnAudioRecordButton method");
	}

	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 42, description = "Click on Audio to listen its content sent by Student")
	public void clickOnAudioFileTutorEnd(String deviceName1, String udid1) {
		logger.info("Starting of clickOnDocumentFile method");

		//tutorToStudentConversationPage.clickOnSpecificStudentMessageCard();
		tutorToStudentConversationPage.clickOnAudioFile();
		tutorToStudentConversationPage.clickOnClearConversation();
	//	tutorToStudentConversationPage.clickOnBackIcon();

		logger.info("Ending of clickOnDocumentFile method");

	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 43, description = "Tutor tries to Cancel Button in Attach Icon")
	public void clickOnCancelButtonAtStudentPage(String deviceName1, String udid1) {
		logger.info("Starting of clickOnCancelButton method");
		
		//tutorToStudentConversationPage.clickOnSpecificStudentMessageCard();
		tutorToStudentConversationPage.clickOnCancelButton();
		tutorToStudentConversationPage.clickOnBackIcon();
		
		logger.info("Ending of clickOnCancelButton method");
	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 44, description = "Student tries to Cancel Button in Attach Icon")
	public void clickOnCancelButtonToTutor(String deviceName2, String udid2) {
		logger.info("Starting of clickOnCancelButton method");

	//	studentToTutorConversationPage.clickOnSpecificTutorMessageCard();
		studentToTutorConversationPage.clickOnCancelButton();
		studentToTutorConversationPage.clickOnBackIcon();

		logger.info("Ending of clickOnCancelButton method");
	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 45, description = "Student tries to MuteConversation for Specific Tutor")
	public void clickOnMuteConversationStudentEnd(String deviceName2, String udid2) {
		logger.info("Starting of clickOnMuteOrUnmuteConversation method");

		studentToTutorConversationPage.clickOnSpecificTutorMessageCard();
		studentToTutorConversationPage.clickOnMuteOrUnmuteConversation();
		studentToTutorConversationPage.clickOnBackIcon();
		
		logger.info("Ending of clickOnMuteOrUnmuteConversation method");
	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 46, description = "Click on Student Message Card to send message while mute conversation by Tutor")
	public void clickOnSpecificTutorMessageCard5(String deviceName1, String udid1) {
		logger.info("Starting of clickOnSpecificTutorMessageCard method");

		tutorToStudentConversationPage.clickOnSpecificStudentMessageCard();
		tutorToStudentConversationPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Tutor.For.Mute.Operation"));
		tutorToStudentConversationPage.clickOnBackIcon();

		logger.info("Ending of clickOnSpecificTutorMessageCard method");
	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 47, description = "Student tries to UnmuteConversation for Specific Tutor")
	public void clickOnUnmuteConversationStudentEnd(String deviceName2, String udid2) {
		logger.info("Starting of clickOnMuteOrUnmuteConversation method");

		studentToTutorConversationPage.clickOnSpecificTutorMessageCard();
		studentToTutorConversationPage.clickOnMuteOrUnmuteConversation();
		studentToTutorConversationPage.clickOnBackIcon();
		
		logger.info("Ending of clickOnMuteOrUnmuteConversation method");
	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 48, description = "Click on Student Message Card to send message while Unmute conversation by Tutor")
	public void clickOnSpecificTutorMessageCard6(String deviceName1, String udid1) {
		logger.info("Starting of clickOnSpecificTutorMessageCard method");

		tutorToStudentConversationPage.clickOnSpecificStudentMessageCard();
		tutorToStudentConversationPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Tutor.For.UnMute.Operation"));
		tutorToStudentConversationPage.clickOnBackIcon();

		logger.info("Ending of clickOnSpecificTutorMessageCard method");
	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 49, description = "Tutor tries to select Message To Copy")
	public void selectMessageToCopy(String deviceName1, String udid1) {
		logger.info("Starting of selectMessageToCopy method");

		tutorToStudentConversationPage.clickOnSearchUserInChatPage(testDataProp.getProperty("search.studentName"));
		tutorToStudentConversationPage.clickOnSpecificStudentMessageCard();
		tutorToStudentConversationPage.clickOnSendTextMessage(testDataProp.getProperty("sample.text"));
		tutorToStudentConversationPage.selectMessageToCopy(testDataProp.getProperty("send.copiedText"));

		logger.info("Ending of selectMessageToCopy method");
	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 50, description = " Tutor tries to select Message To Delete")
	public void selectMessageToDelete(String deviceName1, String udid1) {
		logger.info("Starting of selectMessageToDelete method");

		tutorToStudentConversationPage.selectMessageToDelete();
		tutorToStudentConversationPage.clickOnBackIcon();

		logger.info("Ending of selectMessageToDelete method");
	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 51, description = "click On ReportConversation at Student End")
	public void clickOnReportConversationStudentEnd(String deviceName2, String udid2) {
		logger.info("Starting of clickOnReportConversation method");

		studentToTutorConversationPage.clickOnSpecificTutorMessageCard();
		studentToTutorConversationPage.clickOnReportConversation();

		logger.info("Ending of clickOnReportConversation method");
	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 52, description = "click On Clea rConversation at Student End")
	public void clickOnClearConversationStudentEnd(String deviceName2, String udid2) {
		logger.info("Starting of clickOnClearConversation method");

		studentToTutorConversationPage.clickOnClearConversation();
		studentToTutorConversationPage.clickOnBackIcon();

		logger.info("Ending of clickOnClearConversation method");
	}

	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 53, description = " Tutor tries to select Batch for student profile chat")
	public void selectBatchNavigationProfileChat(String deviceName1, String udid1) {
		logger.info("Starting of selectMessageToDelete method");

		tutorToStudentConversationPage.clickOnBatchesIcon();
		tutorToStudentConversationPage.clickOnSearchForBatch();
		tutorToStudentConversationPage.clickOnSpecificBatch();
		tutorToStudentConversationPage.clickOnStudentsTab();
		tutorToStudentConversationPage.clickOnStudentProfile();
		tutorToStudentConversationPage.clickOnChatIconInProfile();
		tutorToStudentConversationPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Tutor.from.BaychProfileChat"));
		

		logger.info("Ending of selectMessageToDelete method");
	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 54, description = " Student tries to select Batch from Assignment Tab  to access talk to tutor chat")
	public void selectBatchNavigationTalkToTutorChat(String deviceName2, String udid2) {
		logger.info("Starting of selectMessageToDelete method");

		studentToTutorConversationPage.clickOnBatchesIcon();
		studentToTutorConversationPage.clickOnSearchForBatch();
		studentToTutorConversationPage.clickOnSpecificBatch();
		studentToTutorConversationPage.clickOnAssignmentTab();
		studentToTutorConversationPage.clickOnAssignment();
		studentToTutorConversationPage.clickOnTalkToTutor();
		studentToTutorConversationPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Student.from.AssignmentTab"));
		
		logger.info("Ending of selectMessageToDelete method");
	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 55, description = "Tutor tries to Delete Student Conversation")
	public void clickOnDeleteConversation(String deviceName1, String udid1) {
		logger.info("Starting of clickOnDeleteConversation method");

		tutorToStudentConversationPage.clickOnDeleteConversation();

		logger.info("Ending of clickOnDeleteConversation method");
	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 56, description = "Student tries to cofirm by clicking ok button to delete converszation")
	public void clickOnDeleteConversationStudentEnd(String deviceName2, String udid2) {
		logger.info("Starting of clickOnDeleteConversationStudentEnd method");

		studentToTutorConversationPage.clickOnDeleteConversationStudentEnd();

		logger.info("Ending of clickOnDeleteConversation method");
	}
	
	@AfterClass
	@Parameters({ "deviceName", "udid" })
	public void quitDriver(String deviceName, String udid) {
		logger.info("Starting of initClass method in ChatsLoginTest");
		
		try {
			quitMobileDriver(udid);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		logger.info("Starting of initClass method in ChatsLoginTest");
	}
	
/*	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 24, description = "Click on Document to view its content sent by pro tutor")
	public void clickOnDocumentFileStudentEnd(String deviceName2, String udid2) {
		logger.info("Starting of clickOnDocumentFile method");

		studentToTutorConversationPage.clickOnDocumentFile();

		logger.info("Ending of clickOnDocumentFile method");
	}
	

	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 25, description = "Click on Image to view its pic sent by pro tutor")
	public void clickOnImageFileStudentEnd(String deviceName2, String udid2) {
		logger.info("Starting of clickOnDocumentFile method");

		studentToTutorConversationPage.clickOnImageFile();

		logger.info("Ending of clickOnDocumentFile method");

	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 26, description = "Click on Audio to listen its content sent by pro tutor")
	public void clickOnAudioFileStudentEnd(String deviceName2, String udid2) {
		logger.info("Starting of clickOnDocumentFile method");

		studentToTutorConversationPage.clickOnAudioFile();

		logger.info("Ending of clickOnDocumentFile method");

	}
	
	 
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 33, description = "Click on Document to view its content sent by Student")
	public void clickOnDocumentFileTutorEnd(String deviceName1, String udid1) {
		logger.info("Starting of clickOnDocumentFile method");

		tutorToStudentConversationPage.clickOnDocumentFile();

		logger.info("Ending of clickOnDocumentFile method");

	}
	

	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 34, description = "Click on Image to view its pic sent by Studentt")
	public void clickOnImageFileTutorEnd(String deviceName1, String udid1) {
		logger.info("Starting of clickOnDocumentFile method");

		tutorToStudentConversationPage.clickOnImageFile();

		logger.info("Ending of clickOnDocumentFile method");

	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 35, description = "Click on Audio to listen its content sent by Student")
	public void clickOnAudioFileTutorEnd(String deviceName1, String udid1) {
		logger.info("Starting of clickOnDocumentFile method");

		tutorToStudentConversationPage.clickOnAudioFile();

		logger.info("Ending of clickOnDocumentFile method");

	}
	
		@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 16, description = "selectMessageToDelete")
	public void selectMessageToDelete(String deviceName1, String udid1) {
		logger.info("Starting of selectMessageToDelete method");

		tutorToStudentConversationPage.selectMessageToDelete();

		logger.info("Ending of selectMessageToDelete method");

	}
	
	*/
	

}





