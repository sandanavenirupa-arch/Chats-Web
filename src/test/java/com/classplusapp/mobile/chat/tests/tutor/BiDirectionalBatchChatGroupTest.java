package com.classplusapp.mobile.chat.tests.tutor;

import org.apache.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.classplusapp.mobile.chat.pages.login.StudentLoginPage;
import com.classplusapp.mobile.chat.pages.login.LoginPage;
import com.classplusapp.mobile.chat.pages.student.StudentInBatchChatGroupPage;
import com.classplusapp.mobile.chat.pages.student.StudentConversationPage;
import com.classplusapp.mobile.chat.pages.tutor.BatchChatGroupPage;
import com.classplusapp.mobile.chat.pages.tutor.TutorConversationPage;
import com.classplusapp.mobile.chat.tests.login.BaseMobileAutomationTest;
import com.classplusapp.mobile.chat.tests.login.StudentLoginTest;
import com.classplusapp.vo.MobileConfigurationVO;

import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;

public class BiDirectionalBatchChatGroupTest extends BaseMobileAutomationTest {

	public static final Logger logger = Logger.getLogger(StudentLoginTest.class.getName());

	private LoginPage tutorLoginPage,studentLoginPage = null;
	
	private BatchChatGroupPage batchChatGroup = null;
	private StudentInBatchChatGroupPage studentInBatchChatGroupPage = null;

	@BeforeClass
	@Parameters({ "deviceName1", "udid1", "platformName1", "platformVersion1", "deviceName2", "udid2", "platformName2","platformVersion2" })
	public void initClass(String deviceName1, String udid1, String platformName1, String platformVersion1,String deviceName2, String udid2, String platformName2, String platformVersion2) throws Exception {
		logger.info("Starting of initClass method in ChatsLoginTest");

		MobileConfigurationVO mobileConfigurationVO1 = new MobileConfigurationVO(deviceName1, udid1, platformName1,platformVersion1);
		MobileConfigurationVO mobileConfigurationVO2 = new MobileConfigurationVO(deviceName2, udid2, platformName2,platformVersion2);

		this.initMobileDriver(mobileConfigurationVO1);
		this.initMobileDriver(mobileConfigurationVO2);

		this.tutorLoginPage = new LoginPage(this.getMobileDriver(udid1));
		this.studentLoginPage = new LoginPage(this.getMobileDriver(udid2));
		this.batchChatGroup = new BatchChatGroupPage(this.getMobileDriver(udid1));
		this.studentInBatchChatGroupPage = new StudentInBatchChatGroupPage(this.getMobileDriver(udid2));

		logger.info("Ending of initClass method in ChatsLoginTest");
	}

	@Test(priority = 1, description = "Verify Change Environment in CLP-Staging")
	@Severity(SeverityLevel.BLOCKER)
	@Description("Test Description: Verify Change Environment in CLP-Staging.")
	@Story("Verify Change Environment in CLP-Staging.")
	public void testChangeEnvironment() {
		logger.info("Starting of testChangeEnvironment method ");

		tutorLoginPage.clickOnInformationIcon();

		// Assertion for 1-clp.staging Page Title
		String lblClpStaging = tutorLoginPage.assertChangeEnvironment();
		Assert.assertEquals(lblClpStaging, expectedAssertionsProp.getProperty("1-clp.staging"));

		studentLoginPage.clickOnInformationIcon();

		// Assertion for 1-clp.staging Page Title
		String lblClpStaging1 = tutorLoginPage.assertChangeEnvironment();
		Assert.assertEquals(lblClpStaging1, expectedAssertionsProp.getProperty("1-clp.staging"));

		tutorLoginPage.clickOnChangeEnvironment();

		// Assertion for LoginOrSignUp Page Title
		String lblLoginOrSignUp = tutorLoginPage.assertLoginOrSignUp();
		Assert.assertEquals(lblLoginOrSignUp, expectedAssertionsProp.getProperty("login.or.signup"));

		studentLoginPage.clickOnChangeEnvironment();

		// Assertion for LoginOrSignUp Page Title
		String lblLoginOrSignUp1 = tutorLoginPage.assertLoginOrSignUp();
		Assert.assertEquals(lblLoginOrSignUp1, expectedAssertionsProp.getProperty("login.or.signup"));

		logger.info("Ending of testChangeEnvironment method");
	}
	
	
	@Parameters({ "tutorNumber","studentNumber"})
	@Test(priority = 2, description = " Verify Login With Valid Number in Login or SignUp.")
	@Severity(SeverityLevel.BLOCKER)
	@Description("Test Description: Verify Login With Valid Number in Login or SignUp.") 
	@Story(" Verify Login With Valid Number in Login or SignUp.")
	public void testLoginWithValidNumber(String tutorNumber,String studentNumber) {
		logger.info("Starting of testLoginWithValidNumber method");

		tutorLoginPage.setMobileNumber(tutorNumber);
		
		//Assertion for Verify Your Mobile Number Page Title
		String lblverifyNumber = tutorLoginPage.assertVerifyYourMobileNumber();
		Assert.assertEquals(lblverifyNumber, expectedAssertionsProp.getProperty("verify.your.mobilenumber"));
		
		studentLoginPage.setMobileNumber(studentNumber);
		
		//Assertion for Verify Your Mobile Number Page Title
		String lblverifyNumber1 = tutorLoginPage.assertVerifyYourMobileNumber();
		Assert.assertEquals(lblverifyNumber1, expectedAssertionsProp.getProperty("verify.your.mobilenumber"));


		logger.info("Ending of testLoginWithValidNumber method");
	}

	@Parameters({"otp"})
	@Test(priority = 3, description = "Verify OTP.")
	@Severity(SeverityLevel.BLOCKER)
	@Description("Test Description: Verify OTP.") 
	@Story(" Verify OTP.")
	public void testVerifyOTP(String otp) {
		logger.info("Starting of testOTPVerify method");

		tutorLoginPage.verifyYourMobileNumberPage(otp);

		//Assertion for CongratesInfo PopUp  Page Info
		String lblCongratesInfoPopUp = tutorLoginPage.assertCongratesPopup();
		Assert.assertEquals(lblCongratesInfoPopUp, expectedAssertionsProp.getProperty("congratesInfo.popup"));
		
		tutorLoginPage.clickOnCloseButton();
		
		//Assertion for btnClose in PopUp Page Info
		String btnClose1=tutorLoginPage.assertCloseButton();
		Assert.assertEquals(btnClose1,expectedAssertionsProp.getProperty("homePage.title"));
		
		studentLoginPage.verifyYourMobileNumberPage(otp);
		
		//Assertion for btnClose in PopUp Page Info
		String btnClose=tutorLoginPage.assertCloseButton();
		Assert.assertEquals(btnClose,expectedAssertionsProp.getProperty("homePage.title"));
				
		logger.info("Ending of testOTPVerify method");
	}
	
	@Test(priority = 4, description = "Verify Chats in Home Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Chats in Home Page.") 
	@Story(" Verify Chats in Home Page.")
	public void testBottomNavigationChats() {
		logger.info("Starting of testBottomNavigationChats method");
		
		batchChatGroup.clickOnChatsIcon();
		
		//Assertion for label Chats in Home Page
		//String lblChats=batchChatGroup.assertChatsButton();
	//	Assert.assertEquals(lblChats,expectedAssertionsProp.getProperty("bottomNavigation.lblChats"));		
		
		studentInBatchChatGroupPage.clickOnChatsIcon();
		
		//Assertion for label Chats in Home Page
		//String lblChats1=studentInBatchChatGroupPage.assertChatsButton();
	//	Assert.assertEquals(lblChats1,expectedAssertionsProp.getProperty("bottomNavigation.lblChats"));		
		
		logger.info("Ending of testBottomNavigationChats method");
	}
	
	@Test(priority = 5, description = "Verify Tutor can able to send messages in New group chat Page")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Tutor can able to send messages in New group chat Page.") 
	@Story(" Verify Send Message By Tutor.")
	public void testSearchBatchNameTutorEnd() {
		logger.info("Starting of testSendMessageByTutor method");
		
		batchChatGroup.clickOnSearchByName();
		
		logger.info("Ending of testSendMessageByTutor method");
	}
	
	@Test(priority = 6, description = "Verify Tutor can able to send messages in New group chat Page")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Tutor can able to send messages in New group chat Page.") 
	@Story(" Verify Send Message By Tutor.")
	public void testSendMessageByTutor() {
		logger.info("Starting of testSendMessageByTutor method");
		
		batchChatGroup.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Tutor"));
		batchChatGroup.clickOnBackIcon();
		batchChatGroup.clickOnCloseBtn();
		
		logger.info("Ending of testSendMessageByTutor method");
	}
		//assertion for received messages
	@Test(priority = 7, description = "Verify Student can able to send messages in New group chat Page")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Student can able to send messages in New group chat Page.") 
	@Story(" Verify Send Message By Student.")
	public void testSendMessageByStudent(){
		logger.info("Starting of testSendMessageByStudent method");
		
		studentInBatchChatGroupPage.clickOnSpecificBatchChatGroup();
		studentInBatchChatGroupPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Student"));
		studentInBatchChatGroupPage.clickOnBackIcon();
		
		logger.info("Ending of testSendMessageByStudent method");
	}
	
	@Test(priority = 8, description = "Verify Tutor can able to send Document in New group chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:  Verify Tutor can able to send Document in New group chat Page.") 
	@Story(" Verify Attach Document File By Tutor.")
	public void testAttachDocumentFileByTutor(){
		logger.info("Starting of testAttachDocumentFileByTutor method");
		
		batchChatGroup.clickOnAttachDocumentFile();
		
		logger.info("Ending of testAttachDocumentFileByTutor method");
	}
	
	@Test(priority = 9, description = "Verify Student can able to send Document in New group chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Student can able to send Document in New group chat Page.") 
	@Story(" Verify Attach Document File By Student.")
	public void testAttachDocumentFileByStudent(){
		logger.info("Starting of testAttachDocumentFileByStudent method");
		
		studentInBatchChatGroupPage.clickOnAttachDocumentFile();
		
		logger.info("Ending of testAttachDocumentFileByStudent method");
	}
	
	@Test(priority = 10, description = "Verify Tutor can able to send Image in New group chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to send Image in New group chat Page.") 
	@Story(" Verify Attach Image File By Tutor.")
	public void testAttachImageFileByTutor(){
		logger.info("Starting of testAttachImageFileByTutor method");
	
		batchChatGroup.clickOnAttachImageFile();

		logger.info("Ending of testAttachImageFileByTutor method");
	}
	
	@Test(priority = 11, description = "Verify Student can able to send Image File in New group chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Student can able to send Image File in New group chat Page.") 
	@Story(" Verify Attach Image File By Student.")
	public void testAttachImageFileByStudent(){
		logger.info("Starting of testAttachImageFileByStudent method");
		
		studentInBatchChatGroupPage.clickOnAttachImageFile();
		
		logger.info("Ending of testAttachImageFileByStudent method");
	}
	
	@Test(priority = 12, description = "Verify Tutor can able to send Document File in New group chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to send Document File in New group chat Page") 
	@Story(" Verify Attach Audio File By Tutor.")
	public void testAttachAudioFileByTutor(){
		logger.info("Starting of testAttachAudioFileByTutor method");
	
		batchChatGroup.clickOnAudioRecordButton();
		
		logger.info("Ending of testAttachAudioFileByTutor method");
	}
	
	@Test(priority = 13, description = "Verify Student can able to send Audio File in New group chat  Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Student can able to send Audio File in New group chat Pagee.") 
	@Story(" Verify Attach Audio File By Student.")
	public void testAttachAudioFileByStudent(){
		logger.info("Starting of testAttachAudioFileByStudent method");
		
		studentInBatchChatGroupPage.clickOnAudioRecordButton();
		
		logger.info("Ending of testAttachAudioFileByStudent method");
	}
	
	@Test(priority = 14, description = "Verify Tutor can able to Mute Conversation for a New group chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to Mute Conversation for a New group chat Page.") 
	@Story(" Verify Mute Conversation At TutorEnd.")
	public void testMuteConversationAtTutorEnd(){
		logger.info("Starting of testMuteConversationAtTutorEnd method");
		
		batchChatGroup.clickOnSpecificBatchChatGroup();
		batchChatGroup.clickOnMuteOrUnmuteConversation();
		batchChatGroup.clickOnBackIcon();
		
		logger.info("Ending of testMuteConversationAtTutorEnd method");
	}
	
	@Test(priority = 15, description = "Validating the Mute Conversation by sending message in a group")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Validating the Mute Conversation by sending message in a group.") 
	@Story(" Verify Validate Mute Conversation.")
	public void testValidateMuteConversation(){
		logger.info("Starting of testValidateMuteConversation method");
		
		studentInBatchChatGroupPage.clickOnSpecificBatchChatGroup();
		studentInBatchChatGroupPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Student.For.Mute.Operation"));
		studentInBatchChatGroupPage.clickOnBackIcon();
		
		logger.info("Ending of testValidateMuteConversation method");
	}
	
	@Test(priority = 16, description = "Verify Tutor can able to UnMute Conversation for a New group chat")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to UnMute Conversation for a New group chat.") 
	@Story(" Verify UnMute Conversation At Tutor End.")
	public void testUnMuteConversationAtTutorEnd(){
		logger.info("Starting of testUnMuteConversationAtTutorEnd method");
		
		batchChatGroup.clickOnSpecificBatchChatGroup();
		batchChatGroup.clickOnMuteOrUnmuteConversation();
		batchChatGroup.clickOnBackIcon();
		
		logger.info("Ending of testUnMuteConversationAtTutorEnd method");
	}
	
	@Test(priority = 17, description = "Validating the UnMute Conversation by sending message in a group")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Validating the UnMute Conversation by sending message in a group.") 
	@Story("Validate UnMute Conversation.")
	public void testValidateUnMuteConversation(){
		logger.info("Starting of testValidateUnMuteConversation method");
		
		studentInBatchChatGroupPage.clickOnSpecificBatchChatGroup();
		studentInBatchChatGroupPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Student.For.UnMute.Operation"));
		studentInBatchChatGroupPage.clickOnBackIcon();
		
		logger.info("Ending of testValidateUnMuteConversation method");
	}
	
	@Test(priority = 18, description = "Verify Tutor can able to TurnOffReplies to NewGroupChat")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to TurnOffReplies to NewGroupChat.") 
	@Story(" Verify TurnOffReplies.")
	public void testTurnOffReplies(){
		logger.info("Starting of testTurnOffReplies method");
		
		batchChatGroup.clickOnSpecificBatchChatGroup();
		batchChatGroup.clickOnTurnOffOnReplies();
		batchChatGroup.clickOnBackIcon();
		
		logger.info("Ending of testTurnOffReplies method");
	}
	
	@Test(priority = 19, description = "Validating the TurnOffReplies by sending message in a group")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Validating the TurnOffReplies by sending message in a group.") 
	@Story("Validate TurnOffReplies.")
	public void testValidateTurnOffReplies(){
		logger.info("Starting of testValidateTurnOffReplies method");
		
		studentInBatchChatGroupPage.clickOnSpecificBatchChatGroup();
		studentInBatchChatGroupPage.clickOnBackIcon();

		logger.info("Ending of testValidateTurnOffReplies method");
	}
	
	@Test(priority = 20, description = "Verify Tutor can able to TurnOnReplies to New group chat")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Tutor can able to TurnOnReplies to New group chat.") 
	@Story(" Verify TurnOnReplies.")
	public void testTurnOnReplies(){
		logger.info("Starting of testTurnOnReplies method");
		
		batchChatGroup.clickOnSpecificBatchChatGroup();
		batchChatGroup.clickOnTurnOffOnReplies();
		batchChatGroup.clickOnBackIcon();
		
		logger.info("Ending of testTurnOnReplies method");
	}
	
	@Test(priority = 21, description = "Validating the TurnOffReplies by sending message in a group.")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:  Validating the TurnOffReplies by sending message in a group.") 
	@Story("Validate TurnOnReplies.")
	public void testValidateTurnOnReplies(){
		logger.info("Starting of testValidateTurnOnReplies method");
		
		studentInBatchChatGroupPage.clickOnSpecificBatchChatGroup();
		studentInBatchChatGroupPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Student.For.TurnOn.Operation"));
		studentInBatchChatGroupPage.clickOnBackIcon();
		
		logger.info("Ending of testValidateTurnOnReplies method");
	}

	@Test(priority = 22, description = "Verify Tutor can able to view Group Information")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to view Group Information.") 
	@Story(" Verify Group Information.")
	public void testBatchInformation(){
		logger.info("Starting of testGroupInformation method");
		
		batchChatGroup.clickOnSpecificBatchChatGroup();
		batchChatGroup.clickOnBatchInformation();
		
		logger.info("Ending of testGroupInformation method");
	}

	@Test(priority = 23, description = "Verify Tutor can able to search a participant in group Information")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Tutor can able to search a participant in group Information.") 
	@Story(" Verify Search Participant in Group Information.")
	public void testSearchParticipantInBaychInformation(){
		logger.info("Starting of testSearchParticipantInGroupInformation method");
		
		batchChatGroup.clickOnSearchParticipant(testDataProp.getProperty("search.For.Participant"));
		
		logger.info("Ending of testSearchParticipantInGroupInformation method");
	}
	
	@Test(priority = 24, description = "Verify Tutor can able to TurnOffReplies for a participant in group Information")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Tutor can able to TurnOffReplies for a participant in group Information.") 
	@Story(" Verify Individual TurnOffReplies Participant.")
	public void testIndividualTurnOffRepliesParticipant(){
		logger.info("Starting of testIndividualTurnOffRepliesParticipant method");
		
		batchChatGroup.clickOnIndividualTurnOffOnReplies();
		
		logger.info("Ending of testIndividualTurnOffRepliesParticipant method");
	}

	@Test(priority = 26, description = "Validating  Individual TurnOffReplies by sending messages in Group Chat")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Validating  Individual TurnOffReplies by sending messages in Group Chat.") 
	@Story(" Validate Individual TurnOffReplies Participant.")
	public void testValidateIndividualTurnOffRepliesParticipant(){
		logger.info("Starting of testValidateIndividualTurnOffRepliesParticipant method");
		
		studentInBatchChatGroupPage.clickOnSpecificBatchChatGroup();
		studentInBatchChatGroupPage.clickOnBackIcon();
		
		logger.info("Ending of testValidateIndividualTurnOffRepliesParticipant method");
	}
	
	@Test(priority = 27, description = "Verify Tutor can able to TurnOnReplies for a participant in group Information")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to TurnOnReplies for a participant in group Information.") 
	@Story(" Verify Individual TurnOnReplies Participant.")
	public void testIndividualTurnOnRepliesParticipant(){
		logger.info("Starting of testIndividualTurnOnRepliesParticipant method");
		
		batchChatGroup.clickOnIndividualTurnOffOnReplies();
		batchChatGroup.clickOnBackIconInBatch();
		
		logger.info("Ending of testIndividualTurnOnRepliesParticipant method");
	}

	@Test(priority = 28, description = "Validating  Individual TurnOnReplies by sending messages in Group Chat")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Validating  Individual TurnOnReplies by sending messages in Group Chat.") 
	@Story(" Validate Individual TurnOnReplies Participant.")
	public void testValidateIndividualTurnOnRepliesParticipant(){
		logger.info("Starting of testValidateIndividualTurnOnRepliesParticipant method");
		
		studentInBatchChatGroupPage.clickOnSpecificBatchChatGroup();
		studentInBatchChatGroupPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Student.For.TurnOn.Operation"));
		
		logger.info("Ending of testValidateIndividualTurnOnRepliesParticipant method");
	}
	
	@Test(priority = 29, description = "Verify Tutor can able to Mute Conversation .")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to Mute Conversation .") 
	@Story(" Verify Mute Conversation At Student End.")
	public void testMuteConversationAtStudentEnd(){
		logger.info("Starting of testMuteConversationAtStudentEnd method");
		
		studentInBatchChatGroupPage.clickOnSpecificBatchChatGroup();
		studentInBatchChatGroupPage.clickOnMuteOrUnmuteConversation();
		studentInBatchChatGroupPage.clickOnBackIcon();
		
		logger.info("Ending of testMuteConversationAtStudentEnd method");
	}
	
	@Test(priority = 30, description = "Validating the Mute Conversation by sending message from Tutor end")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Validating the Mute Conversation by sending message from Tutor end.") 
	@Story("Validate Mute Conversation.")
	public void testValidateMuteConversationAtStudentEnd(){
		logger.info("Starting of testValidateMuteConversationAtStudentEnd method");
		
		batchChatGroup.clickOnSpecificBatchChatGroup();
		batchChatGroup.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Tutor.For.Mute.Operation"));
		batchChatGroup.clickOnBackIcon();
				
		logger.info("Ending of testValidateMuteConversationAtStudentEnd method");
	}
	
	@Test(priority = 31, description = "Verify Tutor can able to UnMute Conversation ")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to UnMute Conversation .") 
	@Story(" Verify UnMute Conversation At Student End.")
	public void testUnMuteConversationAtStudentEnd(){
		logger.info("Starting of testUnMuteConversationAtStudentEnd method");
		
		studentInBatchChatGroupPage.clickOnSpecificBatchChatGroup();
		studentInBatchChatGroupPage.clickOnMuteOrUnmuteConversation();
		studentInBatchChatGroupPage.clickOnBackIcon();
		
		logger.info("Ending of testUnMuteConversationAtStudentEnd method");
	}
	
	@Test(priority = 32, description = "Validating the UnMute Conversation by sending message from Tutor end ")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Validating the UnMute Conversation by sending message from Tutor end.") 
	@Story(" Validate UnMute Conversation At Student End.")
	public void testValidateUnMuteConversationAtStudentEnd(){
		logger.info("Starting of testValidateUnMuteConversationAtStudentEnd method");
		

		batchChatGroup.clickOnSpecificBatchChatGroup();
		batchChatGroup.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Tutor.For.UnMute.Operation"));
		batchChatGroup.clickOnBackIcon();
		logger.info("Ending of testValidateUnMuteConversationAtStudentEnd method");
	}
	
	
	@Test(priority = 33, description = "Verify Tutor can able to Cleat conversation in New group chat")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to Cleat conversation in New group chat") 
	@Story(" Verify Clear Conversation.")
	public void testClearConversation(){
		logger.info("Starting of testClearConversation method");
	
		studentInBatchChatGroupPage.clickOnClearConversation();
		
		logger.info("Ending of testClearConversation method");
	}

	@Test(priority = 34, description = "Verify Tutor can able to Cleat conversation in New group chat")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to Cleat conversation in New group chat") 
	@Story(" Verify Clear Conversation.")
	public void testReportConversation(){
		logger.info("Starting of testClearConversation method");
	
		studentInBatchChatGroupPage.clickOnReportConversation();
		
		logger.info("Ending of testClearConversation method");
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
	


