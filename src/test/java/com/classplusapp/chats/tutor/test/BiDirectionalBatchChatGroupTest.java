package com.classplusapp.chats.tutor.test;

import org.apache.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import com.classplusapp.chats.login.pages.StudentLoginPage;
import com.classplusapp.chats.login.pages.TutorLoginPage;
import com.classplusapp.chats.login.test.BaseMobileAutomationTest;
import com.classplusapp.chats.login.test.StudentLoginTest;
import com.classplusapp.chats.student.pages.StudentInBatchChatGroupPage;
import com.classplusapp.chats.student.pages.StudentToTutorConversationPage;
import com.classplusapp.chats.tutor.pages.BatchChatGroupPage;
import com.classplusapp.chats.tutor.pages.TutorToStudentConversationPage;
import com.classplusapp.vo.MobileConfigurationVO;

public class BiDirectionalBatchChatGroupTest extends BaseMobileAutomationTest {

	private BatchChatGroupPage batchChatGroup = null;

	private StudentInBatchChatGroupPage studentInBatchChatGroupPage = null;

	private TutorLoginPage tutorLoginPage = null;

	private StudentLoginPage studentLoginPage = null;

	public static final Logger logger = Logger.getLogger(StudentLoginTest.class.getName());

	@BeforeClass
	@Parameters({ "deviceName1", "udid1", "platformName1", "platformVersion1", "deviceName2", "udid2", "platformName2",
			"platformVersion2" })
	public void initClass(String deviceName1, String udid1, String platformName1, String platformVersion1,
			String deviceName2, String udid2, String platformName2, String platformVersion2) throws Exception {
		logger.info("Starting of initClass method in ChatsLoginTest");

		MobileConfigurationVO mobileConfigurationVO1 = new MobileConfigurationVO(deviceName1, udid1, platformName1,
				platformVersion1);

		MobileConfigurationVO mobileConfigurationVO2 = new MobileConfigurationVO(deviceName2, udid2, platformName2,
				platformVersion2);

		this.initMobileDriver(mobileConfigurationVO1);

		this.initMobileDriver(mobileConfigurationVO2);

		this.tutorLoginPage = new TutorLoginPage(this.getMobileDriver(udid1));

		this.studentLoginPage = new StudentLoginPage(this.getMobileDriver(udid2));

		this.batchChatGroup = new BatchChatGroupPage(this.getMobileDriver(udid1));

		this.studentInBatchChatGroupPage = new StudentInBatchChatGroupPage(this.getMobileDriver(udid2));

		logger.info("Ending of initClass method in ChatsLoginTest");
	}

	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 1, description = "Click on None Of The Above Popup")
	public void noneOfTheAbovePopupTutor(String deviceName1, String udid1) {
		logger.info("Starting of noneOfTheAbovePopup method");

		tutorLoginPage.clickOnNoneOfTheAbove(SCREEN_ID.NONE_OF_THE_ABOVE, deviceName1);

		logger.info("Ending of noneOfTheAbovePopup method");
	}

	@Parameters({ "deviceName2", "udid2" })
	//@Test(priority = 2, description = "Click on None Of The Above Popup")
	public void noneOfTheAbovePopupStudent(String deviceName2, String udid2) {
		logger.info("Starting of noneOfTheAbovePopup method");

		studentLoginPage.clickOnNoneOfTheAbove(SCREEN_ID.NONE_OF_THE_ABOVE, deviceName2);

		logger.info("Ending of noneOfTheAbovePopup method");
	}

	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 2, description = "Click On clickOnInformationIcon Number")
	public void clickOnInformationIconTutorEnd(String deviceName1, String udid1) {
		logger.info("Starting of  method clickOnInformationIcon");

		tutorLoginPage.clickOnInformationIcon();

		logger.info("Ending of clickOnInformationIcon method");
	}

	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 3, description = "Click On clickOnInformationIcon Number")
	public void clickOnInformationIconStudentEnd(String deviceName2, String udid2) {
		logger.info("Starting of  method clickOnInformationIcon");

		studentLoginPage.clickOnInformationIcon();

		logger.info("Ending of clickOnInformationIcon method");
	}

	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 4, description = "Click On clickOnChangeEvironment Number")
	public void clickOnChangeEnvironmentTutorEnd(String deviceName1, String udid1) {
		logger.info("Starting of  method clickOnChangeEnvironment");

		tutorLoginPage.clickOnChangeEnvironment();
		 this.noneOfTheAbovePopupTutor(deviceName1, udid1);

		logger.info("Ending of clickOnChangeEnvironment method");
	}

	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 5, description = "Click On clickOnChangeEvironment Number")
	public void clickOnChangeEnvironmentStudentEnd(String deviceName2, String udid2) {
		logger.info("Starting of  method clickOnChangeEnvironment");

		studentLoginPage.clickOnChangeEnvironment();
		// this.noneOfTheAbovePopup(deviceName1, udid1);

		logger.info("Ending of clickOnChangeEnvironment method");
	}

	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 6, description = "Set Mobile number")
	public void loginWithMobileNumberTutorEnd(String deviceName1, String udid1) {
		logger.info("Starting of login method");

		tutorLoginPage.setMobileNumber(testDataProp.getProperty("login.chats.tutor.mobile.number"),
				SCREEN_ID.CLASSPLUS_LOGIN, deviceName1);

		String actualTitle = "Verify your mobile number";
		Assert.assertEquals(actualTitle, expectedAssertionsProp.getProperty("verify.otp.page.title"));

		logger.info("Ending of login method");
	}

	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 7, description = "Set Mobile number")
	public void loginWithMobileNumberStudentEnd(String deviceName2, String udid2) {
		logger.info("Starting of login method");

		studentLoginPage.setMobileNumber(testDataProp.getProperty("login.chats.student.mobile.number"),
				SCREEN_ID.CLASSPLUS_LOGIN, deviceName2);

		String actualTitle = "Verify your mobile number";
		Assert.assertEquals(actualTitle, expectedAssertionsProp.getProperty("verify.otp.page.title"));

		logger.info("Ending of login method");
	}

	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 8, description = "Verify your Mobile Number Page")
	public void verifyOTPTutorEnd(String deviceName, String udid) {
		logger.info("Starting of verifyOTP method");

		tutorLoginPage.verifyYourMobileNumberPage(testDataProp.getProperty("login.tutor.otp"),
				SCREEN_ID.VERIFY_MOBILE_NUMBER, deviceName);

		String actualTitle = "CLASSPLUS";
		Assert.assertEquals(actualTitle, expectedAssertionsProp.getProperty("dashboard.page.title"));

		logger.info("Ending of verifyOTP method");
	}

	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 9, description = "Verify your Mobile Number Page")
	public void verifyOTPStudentEnd(String deviceName2, String udid2) {
		logger.info("Starting of verifyOTP method");

		studentLoginPage.verifyYourMobileNumberPage(testDataProp.getProperty("login.student.otp"),
				SCREEN_ID.VERIFY_MOBILE_NUMBER, deviceName2);

		String actualTitle = "CLASSPLUS";
		Assert.assertEquals(actualTitle, expectedAssertionsProp.getProperty("dashboard.page.title"));

		logger.info("Ending of verifyOTP method");
	}

	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 10, description = "close popup")
	public void clickOnCloseTutorEnd(String deviceName1, String udid1) {
		logger.info("Starting of clickOnClose method");

		tutorLoginPage.clickOnClose();

		logger.info("Ending of clickOnClose method");
	}

	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 11, description = "clickonChats")
	public void clickOnChatsTutorEnd(String deviceName1, String udid1) {
		logger.info("Starting of clickOnChats method");

		batchChatGroup.clickOnChatsIcon();

		logger.info("Ending of clickOnChats method");
	}

	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 12, description = "clickonChats")
	public void clickOnChatsStudentEnd(String deviceName2, String udid2) {
		logger.info("Starting of clickOnChats method");

		studentInBatchChatGroupPage.clickOnChatsIcon();

		logger.info("Ending of clickOnChats method");
	}


	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 13, description = "Tutor tries to Search a batchGroupName ")
	public void clickOnSearchByNameTutorend(String deviceName1, String udid1) {
		logger.info("Starting of clickOnSearchByName method");

		batchChatGroup.clickOnSearchByName();

		logger.info("Ending of clickOnSearchByName method");
	}
	

	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 14, description = "ClearConversation in a Batch by Tutor")
	public void clickOnClearConversation(String deviceName1, String udid1) {
		logger.info("Starting of clickOnClearConversation method");

		batchChatGroup.clickOnClearConversation();

		logger.info("Ending of clickOnClearConversation method");

	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 15, description = "ReportConversation in a Batch by Tutor")
	public void clickOnReportConversation(String deviceName1, String udid1) {
		logger.info("Starting of clickOnReportConversation method");

		batchChatGroup.clickOnReportConversation();

		logger.info("Ending of clickOnReportConversation method");

	}
	
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 16, description = "Send Text Message in a Batch by Pro Tutor")
	public void clickOnSendTextMessageToStudent(String deviceName1, String udid1) {
		logger.info("Starting of clickOnSendTextMessage method");

		batchChatGroup.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Tutor"));

		logger.info("Ending of clickOnSendTextMessage method");

	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 17, description = "Back Navigation to Chat Page ")
	public void clickOnBackIconTutorPage(String deviceName1, String udid1) {
		logger.info("Starting of clickOnBackIcon method");

		batchChatGroup.clickOnBackIcon();

		logger.info("Ending of clickOnBackIcon method");

	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 18, description = "Click on BatchChat Message Card")
	public void clickOnSpecificBatchChatGroup1(String deviceName2, String udid2) {
		logger.info("Starting of clickOnSpecificBatchChatGroup method");

		studentInBatchChatGroupPage.clickOnSpecificBatchChatGroup();

		logger.info("Ending of clickOnSpecificBatchChatGroup method");

	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 19, description = "Send Text Message in BatchChat by Specific Student")
	public void clickOnSendTextMessageToTutor(String deviceName2, String udid2) {
		logger.info("Starting of clickOnSendTextMessage method");

		studentInBatchChatGroupPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Student"));

		logger.info("Ending of clickOnSendTextMessage method");

	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 20, description = "Back Navigation to Chat Page ")
	public void clickOnBackIconStudentPage(String deviceName2, String udid2) {
		logger.info("Starting of clickOnBackIcon method");

		studentInBatchChatGroupPage.clickOnBackIcon();

		logger.info("Ending of clickOnBackIcon method");

	}
	

	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 21, description = "Tutor tries to MuteConversation in BatchChatGroup")
	public void clickOnMuteConversation(String deviceName1, String udid1) {
		logger.info("Starting of clickOnMuteOrUnmuteConversation method");

		batchChatGroup.clickOnSpecificBatchChatGroup();
		batchChatGroup.clickOnMuteOrUnmuteConversation();
		batchChatGroup.clickOnBackIcon();
		
		logger.info("Ending of clickOnMuteOrUnmuteConversation method");

	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 22, description = "Click on Student Message Card to send message while mute conversation")
	public void clickOnSpecificBatchChatGroup2(String deviceName2, String udid2) {
		logger.info("Starting of clickOnSpecificTutorMessageCard method");

		studentInBatchChatGroupPage.clickOnSpecificBatchChatGroup();
		studentInBatchChatGroupPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Student.For.Mute.Operation"));
		studentInBatchChatGroupPage.clickOnBackIcon();

		logger.info("Ending of clickOnSpecificTutorMessageCard method");

	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 23, description = "Tutor tries to UnmuteConversation for Specific Student")
	public void clickOnUnmuteConversation(String deviceName1, String udid1) {
		logger.info("Starting of clickOnMuteOrUnmuteConversation method");

		batchChatGroup.clickOnSpecificBatchChatGroup();
		batchChatGroup.clickOnMuteOrUnmuteConversation();
		batchChatGroup.clickOnBackIcon();
		
		logger.info("Ending of clickOnMuteOrUnmuteConversation method");

	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 24, description = "Click on Student Message Card to send message while Unmute conversation")
	public void clickOnSpecificBatchChatGroup3(String deviceName2, String udid2) {
		logger.info("Starting of clickOnSpecificTutorMessageCard method");

		studentInBatchChatGroupPage.clickOnSpecificBatchChatGroup();
		studentInBatchChatGroupPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Student.For.UnMute.Operation"));
		studentInBatchChatGroupPage.clickOnBackIcon();

		logger.info("Ending of clickOnSpecificTutorMessageCard method");

	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 25, description = "Tutor tries to TurnOffReplies for Specific Student")
	public void clickOnTurnOffReplies(String deviceName1, String udid1) {
		logger.info("Starting of clickOnTurnOffReplies method");
		
		batchChatGroup.clickOnSpecificBatchChatGroup();
		batchChatGroup.clickOnTurnOffOnReplies();
		batchChatGroup.clickOnBackIcon();
		
		logger.info("Ending of clickOnTurnOffReplies method");

	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 26, description = "Click on Student Message Card to chech whether replies are turned off ")
	public void clickOnSpecificBatchChatGroup4(String deviceName2, String udid2) {
		logger.info("Starting of clickOnSpecificTutorMessageCard method");

		studentInBatchChatGroupPage.clickOnSpecificBatchChatGroup();
		studentInBatchChatGroupPage.clickOnBackIcon();

		logger.info("Ending of clickOnSpecificTutorMessageCard method");

	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 27, description = "Tutor tries to TurnOnReplies for Specific Student")
	public void clickOnTurnOnReplies(String deviceName1, String udid1) {
		logger.info("Starting of clickOnTurnOnReplies method");

		batchChatGroup.clickOnSpecificBatchChatGroup();
		batchChatGroup.clickOnTurnOffOnReplies();
		batchChatGroup.clickOnBackIcon();
		
		logger.info("Ending of clickOnTurnOnReplies method");

	}
	

	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 28, description = "Click on Student Message Card to chech whether replies are turned on")
	public void clickOnSpecificBatchChatGroup5(String deviceName2, String udid2) {
		logger.info("Starting of clickOnSpecificTutorMessageCard method");

		studentInBatchChatGroupPage.clickOnSpecificBatchChatGroup();
		studentInBatchChatGroupPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Student.For.TurnOn.Operation"));
		studentInBatchChatGroupPage.clickOnBackIcon();

		logger.info("Ending of clickOnSpecificTutorMessageCard method");

	}	
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 29, description = "BatchInformation")
	public void clickOnBatchInformation(String deviceName1, String udid1) {
		logger.info("Starting of clickOnBatchInformation method");

		batchChatGroup.clickOnSpecificBatchChatGroup();
		batchChatGroup.clickOnBatchInformation();
		//batchChatGroup.clickOnBackIcon();

		logger.info("Ending of clickOnBatchInformation method");

	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 30, description = "Search Participant For TurnOffReplies")
	public void clickOnSearchParticipant(String deviceName1, String udid1) {
		logger.info("Starting of clickOnSearchParticipant method");

		batchChatGroup.clickOnSearchParticipant(testDataProp.getProperty("search.For.Participant"));
		
		logger.info("Ending of clickOnSearchParticipant method");

	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 31, description = "Tutor tries to TurnOffReplies In Group information")
	public void clickOnTurnOffRepliesParticipant(String deviceName1, String udid1) {
		logger.info("Starting of clickOnTurnOffReplies method");
	
		batchChatGroup.clickOnIndividualTurnOffOnReplies();
		
		logger.info("Ending of clickOnTurnOffReplies method");

	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 32, description = "Click on NewGroupChat Group Message  Card to chech whether replies are turned on")
	public void clickOnSpecificBatchChatGroup6(String deviceName2, String udid2) {
		logger.info("Starting of clickOnSpecificTutorMessageCard method");

		studentInBatchChatGroupPage.clickOnSpecificBatchChatGroup();
		//studentInNewGroupChatPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Student.For.TurnOff.Operation"));
		studentInBatchChatGroupPage.clickOnBackIcon();

		logger.info("Ending of clickOnSpecificTutorMessageCard method");

	}	
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 33, description = "Tutor tries to TurnOnReplies In Group information")
	public void clickOnTurnOnRepliesParticipant(String deviceName1, String udid1) {
		logger.info("Starting of clickOnTurnOffReplies method");
	
		batchChatGroup.clickOnIndividualTurnOffOnReplies();
		batchChatGroup.clickOnBackIconInBatch();
		
		logger.info("Ending of clickOnTurnOffReplies method");

	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 34, description = "Click on NewGroupChat Group Message Card to chech whether replies are turned on")
	public void clickOnSpecificBatchChatGroup7(String deviceName2, String udid2) {
		logger.info("Starting of clickOnSpecificTutorMessageCard method");

		studentInBatchChatGroupPage.clickOnSpecificBatchChatGroup();
		studentInBatchChatGroupPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Student.For.TurnOn.Operation"));

		logger.info("Ending of clickOnSpecificTutorMessageCard method");

	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 35, description = "Tutor tries to Attach Document File to Specific Student")
	public void clickOnAttachDocumentFileToStudent(String deviceName1, String udid1) {
		logger.info("Starting of clickOnAttachDocumentFile method");

		batchChatGroup.clickOnSpecificBatchChatGroup();
		batchChatGroup.clickOnAttachDocumentFile();
		batchChatGroup.clickOnBackIcon();

		logger.info("Ending of clickOnAttachDocumentFile method");

	}
		
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 36, description = "Student tries to Attach Document File to Specific Tutor")
	public void clickOnAttachDocumentFileToTutor(String deviceName2, String udid2) {
		logger.info("Starting of clickOnAttachDocumentFile method");

		studentInBatchChatGroupPage.clickOnSpecificBatchChatGroup();
		studentInBatchChatGroupPage.clickOnAttachDocumentFile();
		studentInBatchChatGroupPage.clickOnBackIcon();


		logger.info("Ending of clickOnAttachDocumentFile method");

	}
	
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 37, description = "Tutor tries to Attach Image File to Specific Student")
	public void clickOnAttachImageFileToStudent(String deviceName1, String udid1) {
		logger.info("Starting of clickOnAttachImageFile method");

		batchChatGroup.clickOnSpecificBatchChatGroup();
		batchChatGroup.clickOnAttachImageFile();
		batchChatGroup.clickOnBackIcon();

		logger.info("Ending of clickOnAttachImageFile method");

	}
 

	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 38, description = "Student tries to Attach Image File to Specific Tutor")
	public void clickOnAttachImageFileToTutor(String deviceName1, String udid1) {
		logger.info("Starting of clickOnAttachImageFile method");

		studentInBatchChatGroupPage.clickOnSpecificBatchChatGroup();
		studentInBatchChatGroupPage.clickOnAttachImageFile();
		studentInBatchChatGroupPage.clickOnBackIcon();

		logger.info("Ending of clickOnAttachImageFile method");

	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 39, description = "Tutor tries to Attach Audio File to Specific Student")
	public void clickOnAudioRecordButtonToStudent(String deviceName1, String udid1) {
		logger.info("Starting of clickOnAudioRecordButton method");

		batchChatGroup.clickOnSpecificBatchChatGroup();
		batchChatGroup.clickOnAudioRecordButton();
		batchChatGroup.clickOnBackIcon();
		
		logger.info("Ending of clickOnAudioRecordButton method");

	}
	

	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 40, description = "Student tries to Attach Audio File to Specific Tutor")
	public void clickOnAudioRecordButtonToTutor(String deviceName2, String udid2) {
		logger.info("Starting of clickOnAudioRecordButton method");
	
		studentInBatchChatGroupPage.clickOnSpecificBatchChatGroup();
		studentInBatchChatGroupPage.clickOnAudioRecordButton();
		studentInBatchChatGroupPage.clickOnBackIcon();

		logger.info("Ending of clickOnAudioRecordButton method");

	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 41, description = "Tutor tries to Cancel Button in Attach Icon")
	public void clickOnCancelButtonAtStudentPage(String deviceName1, String udid1) {
		logger.info("Starting of clickOnCancelButton method");
		
		batchChatGroup.clickOnSpecificBatchChatGroup();
		batchChatGroup.clickOnCancelButton();
		batchChatGroup.clickOnBackIcon();
		

		logger.info("Ending of clickOnCancelButton method");

	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 42, description = "Student tries to Cancel Button in Attach Icon")
	public void clickOnCancelButtonToTutor(String deviceName2, String udid2) {
		logger.info("Starting of clickOnCancelButton method");

		studentInBatchChatGroupPage.clickOnSpecificBatchChatGroup();
		studentInBatchChatGroupPage.clickOnCancelButton();
		studentInBatchChatGroupPage.clickOnBackIcon();

		logger.info("Ending of clickOnCancelButton method");

	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 43, description = "Student tries to MuteConversation for Specific Tutor")
	public void clickOnMuteConversationStudentEnd(String deviceName2, String udid2) {
		logger.info("Starting of clickOnMuteOrUnmuteConversation method");

		studentInBatchChatGroupPage.clickOnSpecificBatchChatGroup();
		studentInBatchChatGroupPage.clickOnMuteOrUnmuteConversation();
		studentInBatchChatGroupPage.clickOnBackIcon();
		
		logger.info("Ending of clickOnMuteOrUnmuteConversation method");

	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 44, description = "Click on Student Message Card to send message while mute conversation by Tutor")
	public void clickOnSpecificBatchChatGroup8(String deviceName1, String udid1) {
		logger.info("Starting of clickOnSpecificTutorMessageCard method");

		batchChatGroup.clickOnSpecificBatchChatGroup();
		batchChatGroup.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Tutor.For.Mute.Operation"));
		batchChatGroup.clickOnBackIcon();

		logger.info("Ending of clickOnSpecificTutorMessageCard method");

	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 45, description = "Student tries to UnmuteConversation for Specific Tutor")
	public void clickOnUnmuteConversationStudentEnd(String deviceName2, String udid2) {
		logger.info("Starting of clickOnMuteOrUnmuteConversation method");

		studentInBatchChatGroupPage.clickOnSpecificBatchChatGroup();
		studentInBatchChatGroupPage.clickOnMuteOrUnmuteConversation();
		studentInBatchChatGroupPage.clickOnBackIcon();
		
		logger.info("Ending of clickOnMuteOrUnmuteConversation method");

	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 46, description = "Click on Student Message Card to send message while Unmute conversation by Tutor")
	public void clickOnSpecificBatchChatGroup(String deviceName1, String udid1) {
		logger.info("Starting of clickOnSpecificTutorMessageCard method");

		batchChatGroup.clickOnSpecificBatchChatGroup();
		batchChatGroup.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Tutor.For.UnMute.Operation"));
		batchChatGroup.clickOnBackIcon();

		logger.info("Ending of clickOnSpecificTutorMessageCard method");

	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 47, description = "clickO n ReportConversation at Student End")
	public void clickOnReportConversationStudentEnd(String deviceName2, String udid2) {
		logger.info("Starting of clickOnReportConversation method");

		studentInBatchChatGroupPage.clickOnSpecificBatchChatGroup();
		studentInBatchChatGroupPage.clickOnReportConversation();

		logger.info("Ending of clickOnReportConversation method");

	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 48, description = "click On Clea rConversation at Student End")
	public void clickOnClearConversationStudentEnd(String deviceName2, String udid2) {
		logger.info("Starting of clickOnClearConversation method");

		studentInBatchChatGroupPage.clickOnClearConversation();

		logger.info("Ending of clickOnClearConversation method");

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
	
	/*
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 15, description = "setSpecificGroup")
	public void setSpecificGroupTutorEnd(String deviceName1, String udid1) throws InterruptedException {
		logger.info("Starting of setSpecificGroup method");

		batchChatGroup.setSpecificGroup(testDataProp.getProperty("organic.text"));

		logger.info("Ending of setSpecificGroup method");
	}

	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 16, description = "clickOnOrganic2")
	public void clickOnOrganic2TutorEnd(String deviceName1, String udid1) {
		logger.info("Starting of clickOnOrganic2 method");

		batchChatGroup.clickOnOrganic();

		logger.info("Ending of clickOnOrganic2 method");
	}

	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 17, description = "clickOnOrganic")
	public void clickOnOrganicStudentEnd(String deviceName2, String udid2) {
		logger.info("Starting of clickOnOrganic method");

		studentInBatchChatGroupPage.clickOnOrganic();

		logger.info("Ending of clickOnOrganic method");
	}

	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 18, description = "clickOnTextMsg")
	public void clickOnTextMsgTutorEnd(String deviceName1, String udid1) {
		logger.info("Starting of clickOnTextMsg method");

		batchChatGroup.clickOnTextMsg();

		logger.info("Ending of clickOnTextMsg method");
	}

	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 19, description = "clickOnTextMsg")
	public void clickOnTextMsgStudentEnd(String deviceName2, String udid2) {
		logger.info("Starting of clickOnTextMsg method");

		studentInBatchChatGroupPage.clickOnTextMsg();

		logger.info("Ending of clickOnTextMsg method");
	}

	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 20, description = "clickOnSendMessage")
	public void clickOnSendMessageTutorEnd(String deviceName1, String udid1) {
		logger.info("Starting of clickOnSendMessage method");

		batchChatGroup.clickOnSendMessage();

		logger.info("Ending of clickOnSendMessage method");

	}

	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 21, description = "clickOnSendMessage")
	public void clickOnSendMessageStudentEnd(String deviceName2, String udid2) {
		logger.info("Starting of clickOnSendMessage method");

		studentInBatchChatGroupPage.clickOnSendMessage();

		logger.info("Ending of clickOnSendMessage method");

	}

	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 22, description = "clickOnAttachmentFile")
	public void clickOnAttachmentFileTutorPage(String deviceName1, String udid1) {
		logger.info("Starting of ClickOnattachementfile method");

		batchChatGroup.clickOnAttachementfile();

		logger.info("Ending of clickOnAttachmentFile method");
	}

	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 23, description = "clickOnAttachmentFile")
	public void clickOnAttachmentFileStudentEnd(String deviceName2, String udid2) {
		logger.info("Starting of ClickOnattachementfile method");

		studentInBatchChatGroupPage.clickOnAttachementfile();

		logger.info("Ending of clickOnAttachmentFile method");
	}

	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 24, description = "clickOnSelectDocument")
	public void clickOnSelectDocumentTutorEnd(String deviceName1, String udid1) {
		logger.info("Starting of clickOnSelectDocument method");

		batchChatGroup.clickOnSelectDocument();

		logger.info("Ending of clickOnSelectDocument method");
	}

	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 25, description = "clickOnSelectDocument")
	public void clickOnSelectDocumentStudentEnd(String deviceName2, String udid2) {
		logger.info("Starting of clickOnSelectDocument method");

		studentInBatchChatGroupPage.clickOnSelectDocument();

		logger.info("Ending of clickOnSelectDocument method");
	}

	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 26, description = "clickOnSelectPdf")
	public void clickOnSelectPdfTutorEnd(String deviceName1, String udid1) {
		logger.info("Starting of clickOnSelectPdf method");

		batchChatGroup.clickOnSelectPdf();

		logger.info("Ending of clickOnSelectPdf method");
	}

	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 27, description = "clickOnSelectPdf")
	public void clickOnSelectPdfStudentEnd(String deviceName2, String udid2) {
		logger.info("Starting of clickOnSelectPdf method");

		studentInBatchChatGroupPage.clickOnSelectPdf();

		logger.info("Ending of clickOnSelectPdf method");
	}

	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 28, description = "clickOnDoneButton")
	public void clickOnDoneButtonTutorEnd(String deviceName1, String udid1) {
		logger.info("Starting of clickOnDoneButton method");

		batchChatGroup.clickOnDoneButton1();

		logger.info("Ending of clickOnDoneButton method");
	}

	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 29, description = "clickOnDoneButton")
	public void clickOnDoneButtonStudentEnd(String deviceName2, String udid2) {
		logger.info("Starting of clickOnDoneButton method");

		studentInBatchChatGroupPage.clickOnDoneButton1();

		logger.info("Ending of clickOnDoneButton method");
	}

	@Parameters({ "deviceName1", "udid2" })
	@Test(priority = 30, description = "clickOnAttachment2File")
	public void clickOnAttachment2FileTutorEnd(String deviceName1, String udid1) {
		logger.info("Starting of ClickOnattachement2file method");

		batchChatGroup.clickOnAttachment2();

		logger.info("Ending of clickOnAttachment2File method");
	}

	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 31, description = "clickOnAttachment2File")
	public void clickOnAttachment2FileStudentEnd(String deviceName2, String udid2) {
		logger.info("Starting of ClickOnattachement2file method");

		studentInBatchChatGroupPage.clickOnAttachment2();

		logger.info("Ending of clickOnAttachment2File method");
	}

	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 32, description = "clickOnSelectImage")
	public void clickOnSelectImageTutorEnd(String deviceName1, String udid1) {
		logger.info("Starting of clickOnSelectImage method");

		batchChatGroup.clickOnSelectImage();

		logger.info("Ending of clickOnSelectImage method");
	}

	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 33, description = "clickOnSelectImage")
	public void clickOnSelectImageStudentEnd(String deviceName2, String udid2) {
		logger.info("Starting of clickOnSelectImage method");

		studentInBatchChatGroupPage.clickOnSelectImage();

		logger.info("Ending of clickOnSelectImage method");
	}

	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 34, description = "clickOnSelectaMedia")
	public void clickOnSelectaMediaTutorEnd(String deviceName1, String udid1) {
		logger.info("Starting of clickOnSelectaMedia method");

		batchChatGroup.clickOnSelectaMedia();

		logger.info("Ending of clickOnSelectaMedia method");
	}

	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 35, description = "clickOnSelectaMedia")
	public void clickOnSelectaMediaStudentEnd(String deviceName2, String udid2) {
		logger.info("Starting of clickOnSelectaMedia method");

		studentInBatchChatGroupPage.clickOnSelectaMedia();

		logger.info("Ending of clickOnSelectaMedia method");
	}

	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 36, description = "clickOnSelectFromMedia")
	public void clickOnSelectFromMediaTutorEnd(String deviceName1, String udid1) {
		logger.info("Starting of clickOnSelectFromMedia method");

		batchChatGroup.clickOnSelectFromMedia();

		logger.info("Ending of clickOnSelectFromMedia method");
	}

	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 37, description = "clickOnSelectFromMedia")
	public void clickOnSelectFromMediaStudentEnd(String deviceName2, String udid2) {
		logger.info("Starting of clickOnSelectFromMedia method");

		studentInBatchChatGroupPage.clickOnSelectFromMedia();

		logger.info("Ending of clickOnSelectFromMedia method");
	}

	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 38, description = "clickOnDoneButton1")
	public void clickOnDoneButton1TutorEnd(String deviceName1, String udid1) {
		logger.info("Starting of ClickOndoneButton1 method");

		batchChatGroup.clickOnDoneButton1();

		logger.info("Ending of clickOnDoneButton1 method");
	}

	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 39, description = "clickOnDoneButton1")
	public void clickOnDoneButton1StudentEnd(String deviceName2, String udid2) {
		logger.info("Starting of ClickOndoneButton1 method");

		studentInBatchChatGroupPage.clickOnDoneButton1();

		logger.info("Ending of clickOnDoneButton1 method");
	}

	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 40, description = "clickOnSendButton")
	public void clickOnSendButtonTutorEnd(String deviceName1, String udid1) {
		logger.info("Starting of clickOnSendButton method");

		batchChatGroup.clickOnSendButton();

		logger.info("Ending of clickOnSendButton method");
	}

	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 41, description = "clickOnSendButton")
	public void clickOnSendButtonStudentend(String deviceName2, String udid2) {
		logger.info("Starting of clickOnSendButton method");

		studentInBatchChatGroupPage.clickOnSendButton();

		logger.info("Ending of clickOnSendButton method");
	}

	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 42, description = "clickOnvoiceRecorder")
	public void clickOnvoiceRecorderTutorEnd(String deviceName1, String udid1) {
		logger.info("Starting of clickOnvoiceRecorder method");

		batchChatGroup.clickOnVoiceRecordButton();

		logger.info("Ending of clickOnvoiceRecorder method");
	}

	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 43, description = "clickOnvoiceRecorder")
	public void clickOnvoiceRecorderStudentEnd(String deviceName2, String udid2) {
		logger.info("Starting of clickOnvoiceRecorder method");

		studentInBatchChatGroupPage.clickOnVoiceRecordButton();

		logger.info("Ending of clickOnvoiceRecorder method");
	}

	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 44, description = "clickOntapAndHold")
	public void clickOntapAndHoldTutorEnd(String deviceName1, String udid1) {
		logger.info("Starting of clickOntapAndHold method");

		batchChatGroup.clickOntapAndHold();

		logger.info("Ending of clickOntapAndHold method");

	}

	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 45, description = "clickOntapAndHold")
	public void clickOntapAndHoldStudentEnd(String deviceName2, String udid2) {
		logger.info("Starting of clickOntapAndHold method");

		studentInBatchChatGroupPage.clickOntapAndHold();

		logger.info("Ending of clickOntapAndHold method");
	}

	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 46, description = "clickOnThreeDotsIcon")
	public void clickOnThreeDotsIconTutorEnd(String deviceName1, String udid1) {
		logger.info("Starting of clickOnThreeDotsIcon method");

		batchChatGroup.clickOnThreeDotsIcon();

		logger.info("Ending of clickOnThreeDotsIcon method");
	}

	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 47, description = "clickOnThreeDotsIcon")
	public void clickOnThreeDotsIconStudentEnd(String deviceName2, String udid2) {
		logger.info("Starting of clickOnThreeDotsIcon method");

		studentInBatchChatGroupPage.clickOnThreeDotsIcon();

		logger.info("Ending of clickOnThreeDotsIcon method");
	}

	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 48, description = "clickOnReportConversation")
	public void clickOnReportConversationTutorEnd(String deviceName1, String udid1) {
		logger.info("Starting of clickOnReportConversation method");

		batchChatGroup.clickOnReportConversation();

		logger.info("Ending of clickOnReportConversation method");
	}

	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 49, description = "clickOnReportConversation")
	public void clickOnReportConversationStudentEnd(String deviceName2, String udid2) {
		logger.info("Starting of clickOnReportConversation method");

		studentInBatchChatGroupPage.clickOnReportConversation();

		logger.info("Ending of clickOnReportConversation method");
	}

	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 50, description = "clickOnSelectCheckBox")
	public void clickOnSelectCheckBoxTutorEnd(String deviceName1, String udid1) {
		logger.info("Starting of clickOnSelectCheckBox method");

		batchChatGroup.clickOnSelectCheckBox();

		logger.info("Ending of clickOnSelectCheckBox method");
	}

	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 51, description = "clickOnSelectCheckBox")
	public void clickOnSelectCheckBoxStudentEnd(String deviceName2, String udid2) {
		logger.info("Starting of clickOnSelectCheckBox method");

		studentInBatchChatGroupPage.clickOnCheckBox();

		logger.info("Ending of clickOnSelectCheckBox method");
	}

	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 52, description = "clickOnSubmit")
	public void clickOnSubmitTutorEnd(String deviceName1, String udid1) {
		logger.info("Starting of clickOnSubmit method");

		batchChatGroup.clickOnSubmit();

		logger.info("Ending of clickOnSubmit method");
	}

	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 53, description = "clickOnSubmit")
	public void clickOnSubmitStudentEnd(String deviceName2, String udid2) {
		logger.info("Starting of clickOnSubmit method");

		studentInBatchChatGroupPage.clickOnSubmitButton();

		logger.info("Ending of clickOnSubmit method");
	}

	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 54, description = "clickOnThreeDotsIcon1")
	public void clickOnThreeDotsIcon1TutorEnd(String deviceName1, String udid1) {
		logger.info("Starting of clickOnThreeDotsIcon1 method");

		batchChatGroup.clickOnThreedotsIcon1();

		logger.info("Ending of clickOnThreeDotsIcon1 method");
	}

	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 55, description = "clickOnThreeDotsIcon1")
	public void clickOnThreeDotsIcon1StudentEnd(String deviceName2, String udid2) {
		logger.info("Starting of clickOnThreeDotsIcon1 method");

		studentInBatchChatGroupPage.clickOnThreeDotsIcon1();

		logger.info("Ending of clickOnThreeDotsIcon1 method");
	}

	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 56, description = "clickOnUnMuteConversation")
	public void clickOnUnMuteConversationTutorEnd(String deviceName1, String udid1) {
		logger.info("Starting of clickOnUnMuteConversation method");

		batchChatGroup.clickOnUnMuteConversation();

		logger.info("Ending of clickOnUnMuteConversation method");
	}

	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 57, description = "clickOnUnMuteConversation")
	public void clickOnUnMuteConversationStudentEnd(String deviceName2, String udid2) {
		logger.info("Starting of clickOnUnMuteConversation method");

		studentInBatchChatGroupPage.clickOnUnMuteConversation();

		logger.info("Ending of clickOnUnMuteConversation method");
	}

	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 58, description = "clickOnThreeDotsIcon2")
	public void clickOnThreeDotsIcon2TutorEnd(String deviceName1, String udid1) {
		logger.info("Starting of clickOnThreeDotsIcon2 method");

		batchChatGroup.clickOnThreedotsIcon2();

		logger.info("Ending of clickOnThreeDotsIcon2 method");
	}

	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 59, description = "clickOnBatchInformation")
	public void clickOnBatchInformationTutorEnd(String deviceName1, String udid1) {
		logger.info("Starting of clickOnBatchInformation method");

		batchChatGroup.clickOnBatchInformation();

		logger.info("Ending of clickOnBatchInformation method");
	}

	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 60, description = "clickOnHaish")
	public void clickOnHaishTutorEnd(String deviceName1, String udid1) {
		logger.info("Starting of clickOnHaish method");

		batchChatGroup.clickOnHarish();

		logger.info("Ending of clickOnHaish method");
	}
	*/

