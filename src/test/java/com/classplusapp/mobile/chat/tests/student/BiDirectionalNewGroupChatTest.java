package com.classplusapp.mobile.chat.tests.student;

import org.apache.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.classplusapp.mobile.chat.pages.login.StudentLoginPage;
import com.classplusapp.mobile.chat.pages.login.LoginPage;
import com.classplusapp.mobile.chat.pages.student.StudentInNewGroupChatPage;
import com.classplusapp.mobile.chat.pages.student.StudentNewGroupChatPage;
import com.classplusapp.mobile.chat.pages.tutor.NewGroupChatPage;
import com.classplusapp.mobile.chat.tests.login.BaseMobileAutomationTest;
import com.classplusapp.mobile.chat.tests.login.BaseMobileAutomationTest.SCREEN_ID;
import com.classplusapp.vo.MobileConfigurationVO;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;

@Epic("Chats New group chat - Student End")
@Feature("New group chat")
public class BiDirectionalNewGroupChatTest  extends BaseMobileAutomationTest {
	
	public static final Logger logger = Logger.getLogger(BiDirectionalNewGroupChatTest.class.getName());

	private StudentLoginPage studentLoginPage = null;
	private StudentLoginPage student1LoginPage = null;
	private StudentNewGroupChatPage studentNewGroupChatPage = null;
	private StudentInNewGroupChatPage studentInNewGroupChatPage = null;
	
	@BeforeClass 
	@Parameters({ "deviceName1", "udid1", "platformName1", "platformVersion1", "deviceName2", "udid2", "platformName2", "platformVersion2"})
	public void initClass(String deviceName1, String udid1, String platformName1, String platformVersion1,String deviceName2,String udid2, String platformName2, String platformVersion2)throws Exception {
		logger.info("Starting of initClass method in NewGroupChatTest");

		MobileConfigurationVO mobileConfigurationVO1 = new MobileConfigurationVO(deviceName1, udid1, platformName1,platformVersion1);
		MobileConfigurationVO mobileConfigurationVO2 = new MobileConfigurationVO(deviceName2, udid2, platformName2,platformVersion2);
		
		this.initMobileDriver(mobileConfigurationVO1);
		this.initMobileDriver(mobileConfigurationVO2);
		
		this.studentLoginPage = new StudentLoginPage(this.getMobileDriver(udid1));
		this.student1LoginPage = new StudentLoginPage(this.getMobileDriver(udid2));
		this.studentNewGroupChatPage = new StudentNewGroupChatPage(this.getMobileDriver(udid1));
		this.studentInNewGroupChatPage =new StudentInNewGroupChatPage(this.getMobileDriver(udid2));

		logger.info("Ending of initClass method in NewGroupChatTest");
	}

	@Test(priority = 1, description = "Verify Change Environment in CLP-Staging")
	@Severity(SeverityLevel.BLOCKER)
	@Description("Test Description: Verify Change Environment in CLP-Staging.")
	@Story(" Verify Change Environment in CLP-Staging.")
	public void testChangeEnvironment() {
		logger.info("Starting of testChangeEnvironment method ");

		try {
			
			studentLoginPage.clickOnInformationIcon();

			/*
			 * // Assertion for 1-clp.staging Page Title String lblClpStaging =
			 * tutorLoginPage.assertChangeEnvironment(); Assert.assertEquals(lblClpStaging,
			 * expectedAssertionsProp.getProperty("1-clp.staging"));
			 */

			student1LoginPage.clickOnInformationIcon();

			/*
			 * // Assertion for 1-clp.staging Page Title String lblClpStaging1 =
			 * tutorLoginPage.assertChangeEnvironment(); Assert.assertEquals(lblClpStaging1,
			 * expectedAssertionsProp.getProperty("1-clp.staging"));
			 */
			studentLoginPage.clickOnChangeEnvironment();
			
			/*
			 * // Assertion for LoginOrSignUp Page Title String lblLoginOrSignUp =
			 * tutorLoginPage.assertLoginOrSignUp(); Assert.assertEquals(lblLoginOrSignUp,
			 * expectedAssertionsProp.getProperty("login.or.signup"));
			 */
			student1LoginPage.clickOnChangeEnvironment();

			/*
			 * // Assertion for LoginOrSignUp Page Title String lblLoginOrSignUp1 =
			 * tutorLoginPage.assertLoginOrSignUp(); Assert.assertEquals(lblLoginOrSignUp1,
			 * expectedAssertionsProp.getProperty("login.or.signup"));
			 */
			
		} catch (Exception e) {
			Assert.fail("Exception occured while testing  Change Environment : " + e.getMessage());
			logger.error("Error occured while testing Change Environment method");
		}
	
		logger.info("Ending of testChangeEnvironment method");
	}
	
	@Parameters({ "studentNumber","student2Number"})
	@Test(priority = 2, description = " Verify Login With Valid Number in Login or SignUp.")
	@Severity(SeverityLevel.BLOCKER)
	@Description("Test Description: Verify Login With Valid Number in Login or SignUp.") 
	@Story(" Verify Login With Valid Number in Login or SignUp.")
	public void testLoginWithValidNumber(String studentNumber,String student2Number) {
		logger.info("Starting of testLoginWithValidNumber method");

		try {
			studentLoginPage.setMobileNumber(studentNumber);
			
			/*
			 * //Assertion for Verify Your Mobile Number Page Title String lblverifyNumber =
			 * tutorLoginPage.assertVerifyYourMobileNumber();
			 * Assert.assertEquals(lblverifyNumber,
			 * expectedAssertionsProp.getProperty("verify.your.mobilenumber"));
			 */
			
			student1LoginPage.setMobileNumber(student2Number);
			
			/*
			 * //Assertion for Verify Your Mobile Number Page Title String lblverifyNumber1
			 * = tutorLoginPage.assertVerifyYourMobileNumber();
			 * Assert.assertEquals(lblverifyNumber1,
			 * expectedAssertionsProp.getProperty("verify.your.mobilenumber"));
			 */
		} catch (Exception e) {
			Assert.fail("Exception occured while testing  Login With ValidNumber : " + e.getMessage());
			logger.error("Error occured while testing LoginWithValidNumber method",e);
		}
		
		logger.info("Ending of testLoginWithValidNumber method");
	}

	@Parameters({"otp"})
	@Test(priority = 3, description = "Verify OTP.")
	@Severity(SeverityLevel.BLOCKER)
	@Description("Test Description: Verify OTP.") 
	@Story(" Verify OTP.")
	public void testVerifyOTP(String otp){
		logger.info("Starting of testOTPVerify method");

		try {
			studentLoginPage.verifyYourMobileNumberPage(otp);

			/*
			 * //Assertion for CongratesInfo PopUp Page Info String lblCongratesInfoPopUp =
			 * tutorLoginPage.assertCongratesPopup();
			 * Assert.assertEquals(lblCongratesInfoPopUp,
			 * expectedAssertionsProp.getProperty("congratesInfo.popup"));
			 */
		
			student1LoginPage.verifyYourMobileNumberPage(otp);
			
			/*
			 * //Assertion for btnClose in PopUp Page Info String
			 * btnClose=tutorLoginPage.assertCloseButton();
			 * Assert.assertEquals(btnClose,expectedAssertionsProp.getProperty(
			 * "homePage.title"));
			 */
			
		} catch (Exception e) {
			Assert.fail("Exception occured while testing Verify OTP : " + e.getMessage());
			logger.error("Error occured while testing  Verify OTP method",e);
		}
		
		logger.info("Ending of testOTPVerify method");
	}
	
	@Test(priority = 4, description = "Verify Chats in Home Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Chats in Home Page.") 
	@Story(" Verify Chats in Home Page.")
	public void testBottomNavigationChats(){
		logger.info("Starting of testBottomNavigationChats method");
		
		try {
			studentNewGroupChatPage.clickOnChatsIcon();
			
			/*
			 * //Assertion for label Chats in Home Page String
			 * lblChats=newGroupChatPage.assertChatsButton();
			 * Assert.assertEquals(lblChats,expectedAssertionsProp.getProperty(
			 * "bottomNavigation.lblChats"));
			 */
			studentInNewGroupChatPage.clickOnChatsIcon();
			
			/*
			 * //Assertion for label Chats in Home Page String
			 * lblChats1=studentInNewGroupChatPage.assertChatsButton();
			 * Assert.assertEquals(lblChats1,expectedAssertionsProp.getProperty(
			 * "bottomNavigation.lblChats"));
			 */
			
		} catch (Exception e) {
			Assert.fail("Exception occured while testing  Bottom Navigation Chats : " + e.getMessage());
			logger.error("Error occured while testing  Bottom Navigation Chats method",e);
		}
		
		logger.info("Ending of testBottomNavigationChats method");
	}
	
	@Test(priority = 5, description = "Verify New group chat in More Options")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify New group chat in More Options.") 
	@Story(" Verify New group chat.")
	public void testNewGroupChat() {
		logger.info("Starting of testNewGroupChat method");
		
		try {
			studentNewGroupChatPage.clickOnMoreOptionsIcon();
			studentNewGroupChatPage.clickOnNewGroupChat();
			
		} catch (Exception e) {
			logger.error("Error occured while testing NewGroupChat",e);
		}
		
		logger.info("Ending of testNewGroupChat method");
	}
	
	@Test(priority = 6, description = "Verify Add Participants to a New group chat")
	@Severity(SeverityLevel.MINOR)
	@Description("Verify Add Participants to a New group chat.") 
	@Story(" Verify Add Participants.")
	public void testAddParticipants() {
		logger.info("Starting of testAddParticipants method");
		
		try {
			studentNewGroupChatPage.clickOnAddParticipantCheckBox(testDataProp.getProperty("search.studentName.for.newGroupChat.student1"),testDataProp.getProperty("search.studentName.for.newGroupChat.student2"));
			studentNewGroupChatPage.clickOnNextButton();
		} catch (Exception e) {
			logger.error("Error occured while testing Add Participants",e);
		}
		
		logger.info("Ending of testAddParticipants method");
	}
	
	@Test(priority = 7, description = "Verify Creation of New group chat by Tutor")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Creation of New group chat by Tutor.") 
	@Story(" Verify Crete New group chat.")
	public void testCreateNewGroupChat() {
		logger.info("Starting of testCreateNewGroupChat method");
		try {
		
			studentNewGroupChatPage.clickOnEnterGroupName(testDataProp.getProperty("enter.group.name.for.studentCreatedNewGroupChat"));
			studentNewGroupChatPage.clickOnCreateGroup();
		} catch (Exception e) {
			logger.error("Error occured while testing Create New Group Chat",e);
		}
		
		logger.info("Ending of testCreateNewGroupChat method");
	}
		
	@Test(priority = 8, description = "Verify Report Conversation in New group chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Report Conversation in New group chat Page.") 
	@Story(" Verify Report Conversation.")
	public void testReportConversation() {
		logger.info("Starting of testReportConversation method");
		try {
			studentNewGroupChatPage.clickOnReportConversation();
		} catch (Exception e) {
			logger.error("Error occured while testing Report Conversation",e);
		}
		
		logger.info("Ending of testReportConversation method");
	}
		
	@Test(priority = 9, description = "Verify Tutor can able to send messages in New group chat Page")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Tutor can able to send messages in New group chat Page.") 
	@Story(" Verify Send Message By Tutor.")
	public void testSendMessageByTutor() {
		logger.info("Starting of testSendMessageByTutor method");
		try {
			studentNewGroupChatPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.In.Group.by.Student"));
			//newGroupChatPage.clickOnBackIcon();
		} catch (Exception e) {
			logger.error("Error occured while testing Send Message By Tutor",e);
		}
		
		logger.info("Ending of testSendMessageByTutor method");
	}
		
	@Test(priority = 10, description = "Verify Student can able to send messages in New group chat Page")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Student can able to send messages in New group chat Page.") 
	@Story(" Verify Send Message By Student.")
	public void testSendMessageByStudent(){
		logger.info("Starting of testSendMessageByStudent method");
		
		try {
			studentInNewGroupChatPage.clickOnNewGroupChatCreatedByStudent();
			studentInNewGroupChatPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.In.Group.by.Student"));
		//	studentInNewGroupChatPage.clickOnBackIcon();
			
		} catch (Exception e) {
			logger.error("Error occured while testing Send Message By Student",e);
		}
		
		logger.info("Ending of testSendMessageByStudent method");
	}

	@Test(priority = 11, description = "Verify Tutor can able to send Document in Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:  Verify Tutor can able to send Document in Chat Page.") 
	@Story(" Verify Attach Document File By Tutor.")
	public void testAttachDocumentFileByTutor(){
		logger.info("Starting of testAttachDocumentFileByTutor method");
		
		try {
			studentNewGroupChatPage.clickOnAttachDocumentFile();
		} catch (Exception e) {
			logger.error("Error occured while testing Attach Document File By Tutor",e);
		}
		
		logger.info("Ending of testAttachDocumentFileByTutor method");
	}
	
	@Test(priority = 12, description = "Verify Student can able to view Document in  Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:  Verify student can able to view Document in Chat Page.") 
	@Story(" Verify Viewing the Document File By Student.")
	public void testViewDocumentFileByStudent(){
		logger.info("Starting of testViewDocumentFileByStudent method");
		
		try {
			studentInNewGroupChatPage.clickOnDocumentFile();
			studentInNewGroupChatPage.clickOnClearConversation();
			
		} catch (Exception e) {
			logger.error("Error occured while testing View Document File By Student",e);
		}
		
		logger.info("Ending of testViewDocumentFileByStudent method");
	}
	
	@Test(priority = 13, description = "Verify Student can able to send Document in Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Student can able to send Document in Chat Page.") 
	@Story(" Verify Attach Document File By Student.")
	public void testAttachDocumentFileByStudent(){
		logger.info("Starting of testAttachDocumentFileByStudent method");
		
		try {
			studentInNewGroupChatPage.clickOnAttachDocumentFile();
		} catch (Exception e) {
			logger.error("Error occured while testing Attach Document File By Student",e);
		}
		
		logger.info("Ending of testAttachDocumentFileByStudent method");
	}
	
	@Test(priority = 14, description = "Verify Tutor can able to view Document in Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:  Verify Tutor can able to view Document in Chat Page.") 
	@Story(" Verify Viewing the  Document File By Tutor.")
	public void testViewDocumentFileByTutor(){
		logger.info("Starting of testViewDocumentFileByTutor method");
		
		try {
			studentNewGroupChatPage.clickOnDocumentFile();
			studentNewGroupChatPage.clickOnClearConversation();
		} catch (Exception e) {
			logger.error("Error occured while testing View Document File By Tutor",e);
		}
		
		logger.info("Ending of testViewDocumentFileByTutor method");
	}
	
	@Test(priority = 15, description = "Verify Tutor can able to send Image in Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to send Image in Chat Page.") 
	@Story(" Verify Attach Image File By Tutor.")
	public void testAttachImageFileByTutor(){
		logger.info("Starting of testAttachImageFileByTutor method");
	
		try {
			studentNewGroupChatPage.clickOnAttachImageFile();

		} catch (Exception e) {
			logger.error("Error occured while testing Attach Image File By Tutor ",e);
		}
		
		logger.info("Ending of testAttachImageFileByTutor method");
	}
	
	@Test(priority = 16, description = "Verify student can able to view Image in Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:  Verify student can able to view Image in Chat Page.") 
	@Story(" Verify Viewing the Image File By Student.")
	public void testViewImageFileByStudent(){
		logger.info("Starting of testViewImageFileByStudent method");
		
		try {
			studentInNewGroupChatPage.clickOnImageFile();
			studentInNewGroupChatPage.clickOnClearConversation();
			
		} catch (Exception e) {
			logger.error("Error occured while testing View Image File By Student",e);
		}
		
		logger.info("Ending of testViewImageFileByStudent method");
	}
	
	@Test(priority = 17, description = "Verify Student can able to send Image File in Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Student can able to send Image File in Chat Page.") 
	@Story(" Verify Attach Image File By Student.")
	public void testAttachImageFileByStudent(){
		logger.info("Starting of testAttachImageFileByStudent method");
		
		try {
			studentInNewGroupChatPage.clickOnAttachImageFile();
		} catch (Exception e) {
			logger.error("Error occured while testing Attach Image File By Student ",e);
		}
		
		logger.info("Ending of testAttachImageFileByStudent method");
	}
	
	@Test(priority = 18, description = "Verify Tutor can able to view Image in Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:  Verify Tutor can able to view Image in Chat Page.") 
	@Story(" Verify Viewing the Image File By Tutor.")
	public void testViewImageFileByTutor(){
		logger.info("Starting of testViewImageFileByTutor method");
		
		try {
			studentNewGroupChatPage.clickOnImageFile();
			studentNewGroupChatPage.clickOnClearConversation();
		} catch (Exception e) {
			logger.error("Error occured while testing View Image File By Tutor",e);
		}
		
		logger.info("Ending of testViewImageFileByTutor method");
	}
	
	@Test(priority = 19, description = "Verify Tutor can able to send Audio File in Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to send Audio File in Chat Page") 
	@Story(" Verify Attach Audio File By Tutor.")
	public void testAttachAudioFileByTutor(){
		logger.info("Starting of testAttachAudioFileByTutor method");
	
		try {
			studentNewGroupChatPage.clickOnAudioRecordButton();
		} catch (Exception e) {
			logger.error("Error occured while testing Attach Audio File By Tutor",e);
		}

		logger.info("Ending of testAttachAudioFileByTutor method");
	}
	
	@Test(priority = 20, description = "Verify Student can able to view Audio File in Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:  Verify Tutor can able to view Audio File in Chat Page.") 
	@Story(" Verify Viewing the Audio File By Student.")
	public void testViewAudioFileByStudent(){
		logger.info("Starting of testViewAudioFileByStudent method");
		
		try {
			studentInNewGroupChatPage.clickOnAudioFile();
			studentInNewGroupChatPage.clickOnClearConversation();
		} catch (Exception e) {
			logger.error("Error occured while testing View Audio File By Student ",e);
		}
		
		logger.info("Ending of testViewAudioFileByStudent method");
	}
	
	@Test(priority = 21, description = "Verify Student can able to send Audio File in Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Student can able to send Audio File in Chat Pagee.") 
	@Story(" Verify Attach Audio File By Student.")
	public void testAttachAudioFileByStudent(){
		logger.info("Starting of testAttachAudioFileByStudent method");
		
		try {
			studentInNewGroupChatPage.clickOnAudioRecordButton();
			studentInNewGroupChatPage.clickOnBackIcon();
		} catch (Exception e) {
			logger.error("Error occured while testing Attach AudioFile By Student",e);
		}
		
		logger.info("Ending of testAttachAudioFileByStudent method");
	}

	@Test(priority = 22, description = "Verify Tutor can able to view Audio File in Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:  Verify Tutor can able to view Audio File in Chat Page.") 
	@Story(" Verify Viewing the Document File By Tutor.")
	public void testViewAudioFileByTutor(){
		logger.info("Starting of testViewAudioFileByTutor method");
		
		try {
			studentNewGroupChatPage.clickOnAudioFile();
			studentNewGroupChatPage.clickOnClearConversation();
			studentNewGroupChatPage.clickOnBackIcon();
			
		} catch (Exception e) {
			logger.error("Error occured while testing View Audio File By Tutor",e);
		}
		
		logger.info("Ending of testViewAudioFileByTutor method");
	}
	
	@Test(priority = 23, description = "Verify Tutor can able to Mute Conversation for a New group chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to Mute Conversation for a New group chat Page.") 
	@Story(" Verify Mute Conversation At TutorEnd.")
	public void testMuteConversationAtTutorEnd(){
		logger.info("Starting of testMuteConversationAtTutorEnd method");
		
		try {
			studentNewGroupChatPage.clickOnNewGroupChatCreatedByStudent();
			studentNewGroupChatPage.clickOnMuteOrUnmuteConversation();
			studentNewGroupChatPage.clickOnBackIcon();
		} catch (Exception e) {
			logger.error("Error occured while testing Mute Conversation At TutorEnd",e);
		}
		
		logger.info("Ending of testMuteConversationAtTutorEnd method");
	}
	
	@Test(priority = 24, description = "Validating the Mute Conversation by sending message in a group")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Validating the Mute Conversation by sending message in a group.") 
	@Story(" Verify Validate Mute Conversation.")
	public void testValidateMuteConversation(){
		logger.info("Starting of testValidateMuteConversation method");
		
		try {
			studentInNewGroupChatPage.clickOnNewGroupChatCreatedByStudent();
			studentInNewGroupChatPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Student.For.Mute.Operation"));
			studentInNewGroupChatPage.clickOnBackIcon();
	
		} catch (Exception e) {
			logger.error("Error occured while testing  Validate Mute Conversation",e);
		}
	
		logger.info("Ending of testValidateMuteConversation method");
	}
	
	@Test(priority = 25, description = "Verify Tutor can able to UnMute Conversation for a New group chat")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to UnMute Conversation for a New group chat.") 
	@Story(" Verify UnMute Conversation At Tutor End.")
	public void testUnMuteConversationAtTutorEnd(){
		logger.info("Starting of testUnMuteConversationAtTutorEnd method");
		
		try {
			studentNewGroupChatPage.clickOnNewGroupChatCreatedByStudent();
			studentNewGroupChatPage.clickOnMuteOrUnmuteConversation();
			studentNewGroupChatPage.clickOnBackIcon();
			
		} catch (Exception e) {
			logger.error("Error occured while testing UnMute Conversation At TutorEnd",e);
		}
		
		logger.info("Ending of testUnMuteConversationAtTutorEnd method");
	}
	
	@Test(priority = 26, description = "Validating the UnMute Conversation by sending message in a group")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Validating the UnMute Conversation by sending message in a group.") 
	@Story("Validate UnMute Conversation.")
	public void testValidateUnMuteConversation(){
		logger.info("Starting of testValidateUnMuteConversation method");
		
		try {
			studentInNewGroupChatPage.clickOnNewGroupChatCreatedByStudent();
			studentInNewGroupChatPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Student.For.UnMute.Operation"));
			studentInNewGroupChatPage.clickOnBackIcon();
		} catch (Exception e) {
			logger.error("Error occured while testing Validate UnMute Conversation",e);
		}
		
		logger.info("Ending of testValidateUnMuteConversation method");
	}
	
	@Test(priority = 27, description = "Verify Tutor can able to TurnOffReplies to NewGroupChat")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to TurnOffReplies to NewGroupChat.") 
	@Story(" Verify TurnOffReplies.")
	public void testTurnOffReplies(){
		logger.info("Starting of testTurnOffReplies method");
		
		try {
			studentNewGroupChatPage.clickOnNewGroupChatCreatedByStudent();
			studentNewGroupChatPage.clickOnTurnOffOnReplies();
			studentNewGroupChatPage.clickOnBackIcon();
		} catch (Exception e) {
			logger.error("Error occured while testing TurnOffReplies",e);
		}
			
		logger.info("Ending of testTurnOffReplies method");
	}
	
	@Test(priority = 28, description = "Validating the TurnOffReplies by sending message in a group")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Validating the TurnOffReplies by sending message in a group.") 
	@Story("Validate TurnOffReplies.")
	public void testValidateTurnOffReplies(){
		logger.info("Starting of testValidateTurnOffReplies method");
		
		try {
			studentInNewGroupChatPage.clickOnNewGroupChatCreatedByStudent();
			studentInNewGroupChatPage.clickOnBackIcon();
		} catch (Exception e) {
			logger.error("Error occured while testing Validate TurnOffReplies",e);
		}
	
		logger.info("Ending of testValidateTurnOffReplies method");
	}
	
	@Test(priority = 29, description = "Verify Tutor can able to TurnOnReplies to New group chat")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Tutor can able to TurnOnReplies to New group chat.") 
	@Story(" Verify TurnOnReplies.")
	public void testTurnOnReplies(){
		logger.info("Starting of testTurnOnReplies method");
		
		try {
			studentNewGroupChatPage.clickOnNewGroupChatCreatedByStudent();
			studentNewGroupChatPage.clickOnTurnOffOnReplies();
			studentNewGroupChatPage.clickOnBackIcon();
		} catch (Exception e) {
			logger.error("Error occured while testing TurnOnReplies",e);
		}
		
		logger.info("Ending of testTurnOnReplies method");
	}
	
	@Test(priority = 30, description = "Validating the TurnOffReplies by sending message in a group.")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:  Validating the TurnOffReplies by sending message in a group.") 
	@Story("Validate TurnOnReplies.")
	public void testValidateTurnOnReplies(){
		logger.info("Starting of testValidateTurnOnReplies method");
		
		try {
			studentInNewGroupChatPage.clickOnNewGroupChatCreatedByStudent();
			studentInNewGroupChatPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Student.For.TurnOn.Operation"));
			studentInNewGroupChatPage.clickOnBackIcon();
		} catch (Exception e) {
			logger.error("Error occured while testing Validate TurnOnReplies",e);
		}
	
		logger.info("Ending of testValidateTurnOnReplies method");
	}

	@Test(priority = 31, description = "Verify Tutor can able to view Group Information")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to view Group Information.") 
	@Story(" Verify Group Information.")
	public void testGroupInformation(){
		logger.info("Starting of testGroupInformation method");
		
		try {
			studentNewGroupChatPage.clickOnNewGroupChatCreatedByStudent();
			studentNewGroupChatPage.clickOnGroupInformation();	
		} catch (Exception e) {
			logger.error("Error occured while testing Group Information",e);
		}
	
		logger.info("Ending of testGroupInformation method");
	}
	
	@Test(priority = 32, description = "Verify Tutor can able to edit the group name")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to edit the group name.") 
	@Story(" Verify Edit GroupName.")
	public void testEditGroupName(){
		logger.info("Starting of testEditGroupName method");
		
		try {
			studentNewGroupChatPage.clickOnEditGroupName(testDataProp.getProperty("edit.groupName.with.newGroupName"));
		} catch (Exception e) {
			logger.error("Error occured while testing Edit Group Name",e);
		}
		
		logger.info("Ending of testEditGroupName method");
	}

	@Test(priority = 33, description = "Verify Tutor can able to search a participant in group Information")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Tutor can able to search a participant in group Information.") 
	@Story(" Verify Search Participant in Group Information.")
	public void testSearchParticipantInGroupInformation(){
		logger.info("Starting of testSearchParticipantInGroupInformation method");
		
		try {
			studentNewGroupChatPage.clickOnSearchParticipant(testDataProp.getProperty("search.For.Participant"));
		} catch (Exception e) {
			logger.error("Error occured while testing Search Participant In Group Information",e);
		}
		
		logger.info("Ending of testSearchParticipantInGroupInformation method");
	}
	
	@Test(priority = 34, description = "Verify Tutor can able to TurnOffReplies for a participant in group Information")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Tutor can able to TurnOffReplies for a participant in group Information.") 
	@Story(" Verify Individual TurnOffReplies Participant.")
	public void testIndividualTurnOffRepliesParticipant(){
		logger.info("Starting of testIndividualTurnOffRepliesParticipant method");
		
		try {
			studentNewGroupChatPage.clickOnIndividualTurnOffOnReplies();
		} catch (Exception e) {
			logger.error("Error occured while testing Individual TurnOffReplies Participant",e);
		}	
		logger.info("Ending of testIndividualTurnOffRepliesParticipant method");
	}

	@Test(priority = 35, description = "Validating  Individual TurnOffReplies by sending messages in Group Chat")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Validating  Individual TurnOffReplies by sending messages in Group Chat.") 
	@Story(" Validate Individual TurnOffReplies Participant.")
	public void testValidateIndividualTurnOffRepliesParticipant(){
		logger.info("Starting of testValidateIndividualTurnOffRepliesParticipant method");
		
		try {
			studentInNewGroupChatPage.clickOnEditedNewGroupChatCreatedByStudent();
			studentInNewGroupChatPage.clickOnBackIcon();
		} catch (Exception e) {
			logger.error("Error occured while testing Validate Individual TurnOffReplies Participant",e);
		}
	
		logger.info("Ending of testValidateIndividualTurnOffRepliesParticipant method");
	}
	
	@Test(priority = 31, description = "Verify Tutor can able to TurnOnReplies for a participant in group Information")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to TurnOnReplies for a participant in group Information.") 
	@Story(" Verify Individual TurnOnReplies Participant.")
	public void testIndividualTurnOnRepliesParticipant(){
		logger.info("Starting of testIndividualTurnOnRepliesParticipant method");
		
		try {
			studentNewGroupChatPage.clickOnIndividualTurnOffOnReplies();
			studentNewGroupChatPage.clickOnBackIconInGroup();
		} catch (Exception e) {
			logger.error("Error occured while testing Individual TurnOnReplies Participant",e);
		}
		
		logger.info("Ending of testIndividualTurnOnRepliesParticipant method");
	}

	@Test(priority = 32, description = "Validating  Individual TurnOnReplies by sending messages in Group Chat")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Validating  Individual TurnOnReplies by sending messages in Group Chat.") 
	@Story(" Validate Individual TurnOnReplies Participant.")
	public void testValidateIndividualTurnOnRepliesParticipant(){
		logger.info("Starting of testValidateIndividualTurnOnRepliesParticipant method");
	
		try {
			studentInNewGroupChatPage.clickOnEditedNewGroupChatCreatedByStudent();
			studentInNewGroupChatPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Student.For.TurnOn.Operation"));
			
		} catch (Exception e) {
			logger.error("Error occured while testing Validate Individual TurnOnReplies Participant",e);
		}
		
		logger.info("Ending of testValidateIndividualTurnOnRepliesParticipant method");
	}
	
	@Test(priority = 33, description = "Verify Tutor can able to Cleat conversation in New group chat")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to Cleat conversation in New group chat") 
	@Story(" Verify Clear Conversation.")
	public void testClearConversation(){
		logger.info("Starting of testClearConversation method");
	
		try {
			studentNewGroupChatPage.clickOnClearConversation();
		} catch (Exception e) {
			logger.error("Error occured while testing Clear Conversation",e);
		}
		
		logger.info("Ending of testClearConversation method");
	}
	
	@Test(priority = 34, description = "Verify Tutor can able to Delete conversation in New group chat")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Tutor can able to Delete conversation in New group chat") 
	@Story(" Verify Delete Group.")
	public void testDeleteGroup(){
		logger.info("Starting of testDeleteGroup method");
	
		try {
			studentNewGroupChatPage.clickOnDeleteGroup();
		} catch (Exception e) {
			logger.error("Error occured while testing Delete Group",e);
		}
		
		logger.info("Ending of testDeleteGroup method");
	}
	
	@Test(priority = 35, description = "Verify Student can able to accept for deleting the conversation in New group chat")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Student can able to accept for deleting the conversation in New group chat.") 
	@Story(" Verify Delete Conversation At Student End.")
	public void testDeleteConversationAtStudentEnd(){
		logger.info("Starting of testDeleteConversationAtStudentEnd method");
	
		try {
			studentInNewGroupChatPage.clickOnDeleteConversation();
			
		} catch (Exception e) {
			logger.error("Error occured while testing Delete Conversation At Student End",e);
		}
		
		logger.info("Ending of testDeleteConversationAtStudentEnd method");
	}

	
	/*
	@Test(priority = 1, description = "Click On clickOnInformationIcon  at Student1 Page")
	public void clickOnInformationIconStudent1End() {
		logger.info("Starting of  method clickOnInformationIcon");

		studentLoginPage.clickOnInformationIcon();
		
		logger.info("Ending of clickOnInformationIcon method");
	}

	@Test(priority = 2, description = "Click On clickOnInformationIcon at Student2 page")
	public void clickOnInformationIconStudent2End() {
		logger.info("Starting of  method clickOnInformationIcon");

		student1LoginPage.clickOnInformationIcon();
		
		logger.info("Ending of clickOnInformationIcon method");
	}
	
	@Test(priority = 3, description = "Click On clickOnChangeEvironment at Student1 Page")
	public void clickOnChangeEnvironmentStudent1End() {
		logger.info("Starting of  method clickOnChanTutorEndgeEnvironment");

		studentLoginPage.clickOnChangeEnvironment();
		
		logger.info("Ending of clickOnChangeEnvironment method");
	}
	
	@Test(priority = 4, description = "Click On clickOnChangeEvironment at Student2 Page")
	public void clickOnChangeEnvironmentStudent2End() {
		logger.info("Starting of  method clickOnChanTutorEndgeEnvironment");

		student1LoginPage.clickOnChangeEnvironment();
		
		logger.info("Ending of clickOnChangeEnvironment method");
	}
	
	@Test(priority = 5, description = "Set Mobile number to Student1 Page")
	public void loginWithMobileNumberStudent1End() {
		logger.info("Starting of login method");

		studentLoginPage.setMobileNumber(testDataProp.getProperty("login.chats.student1.mobile.number"));

		String actualTitle = "Verify your mobile number";
		Assert.assertEquals(actualTitle, expectedAssertionsProp.getProperty("verify.otp.page.title"));

		logger.info("Ending of login method");
	}
	
	@Test(priority = 6, description = "Set Mobile number at Student2 Page")
	public void loginWithMobileNumberStudent2End() {
		logger.info("Starting of login method");

		student1LoginPage.setMobileNumber(testDataProp.getProperty("login.chats.student2.mobile.number"));

		String actualTitle = "Verify your mobile number";
		Assert.assertEquals(actualTitle, expectedAssertionsProp.getProperty("verify.otp.page.title"));

		logger.info("Ending of login method");
	}

	@Test(priority = 7, description = "Verify your Mobile Number at Student1 Page")
	public void verifyOTPStudent1End() {
		logger.info("Starting of verifyOTP method");

		studentLoginPage.verifyYourMobileNumberPage(testDataProp.getProperty("login.student.otp"));

		String actualTitle = "CLASSPLUS";
		Assert.assertEquals(actualTitle, expectedAssertionsProp.getProperty("dashboard.page.title"));

		logger.info("Ending of verifyOTP method");
	}
	
	@Test(priority = 8, description = "Verify your Mobile Number at Student2 Page")
	public void verifyOTPStudent2End() {
		logger.info("Starting of verifyOTP method");

		student1LoginPage.verifyYourMobileNumberPage(testDataProp.getProperty("login.student.otp"));

		String actualTitle = "CLASSPLUS";
		Assert.assertEquals(actualTitle, expectedAssertionsProp.getProperty("dashboard.page.title"));

		logger.info("Ending of verifyOTP method");
	}
	
	@Test(priority = 9, description = "Click on Chats at Student1 Page ")
	public void clickOnChatsStudent1End() {
		logger.info("Starting of clickOnChats method");

		studentNewGroupChatPage.clickOnChatsIcon();

		logger.info("Ending of clickOnChats method");
	}
	
	@Test(priority = 10, description = "Click On MoreOptionsIcon at Student1 Page")
	public void clickOnMoreOptionsIcon() {
		logger.info("Starting of clickOnMoreOptionsIcon method");

		studentNewGroupChatPage.clickOnMoreOptionsIcon();

		logger.info("Ending of clickOnMoreOptionsIcon method");
	}

	@Test(priority = 11, description = "Click on NewGroupChat in Student1 Page")
	public void clickOnNewGroupChat() {
		logger.info("Starting of clickOnNewGroupChat method");

		studentNewGroupChatPage.clickOnNewGroupChat();

		logger.info("Ending of clickOnNewGroupChat method");
	}
	
	@Test(priority = 12, description = "Add Participants in a Group")
	public void clickOnAddParticipant() {
		logger.info("Starting of clickOnAddParticipant method");

		studentNewGroupChatPage.clickOnAddParticipantCheckBox(testDataProp.getProperty("search.studentName.for.newGroupChat.student1"),testDataProp.getProperty("search.studentName.for.newGroupChat.student2"));
		
		logger.info("Ending of clickOnAddParticipant method");
	}

	@Test(priority = 13, description = "click on Next Button")
	public void clickOnNextButton() {
		logger.info("Starting of clickOnNextButton method");

		studentNewGroupChatPage.clickOnNextButton();

		logger.info("Ending of clickOnNextButton method");
	}
	
	@Test(priority = 14, description = "Enter Group Name")
	public void clickOnEnterGroupName() {
		logger.info("Starting of clickOnEnterGroupName method");

		studentNewGroupChatPage.clickOnEnterGroupName(testDataProp.getProperty("enter.group.name.for.studentCreatedNewGroupChat"));

		logger.info("Ending of clickOnEnterGroupName method");
	}

	@Test(priority = 15, description = "Group Created by Student")
	public void clickOnCreateGroup() {
		logger.info("Starting of clickOnCreateGroup method");

		studentNewGroupChatPage.clickOnCreateGroup();

		logger.info("Ending of clickOnCreateGroup method");
	}
	
	@Test(priority = 16, description = "ReportConversation in a Group  by Student1")
	public void clickOnReportConversation() {
		logger.info("Starting of clickOnReportConversation method");

		studentNewGroupChatPage.clickOnReportConversation();

		logger.info("Ending of clickOnReportConversation method");
	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 17, description = "Send Text Message in a Group by Student1")
	public void clickOnSendTextMessageInGroup1() {
		logger.info("Starting of clickOnSendTextMessage method");

		studentNewGroupChatPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.In.Group.by.Student1"));
		studentNewGroupChatPage.clickOnBackIcon();
		
		logger.info("Ending of clickOnSendTextMessage method");
	}
	
	@Test(priority = 18, description = "Click on Chats at Student Page")
	public void clickOnChatsStudent2End() {
		logger.info("Starting of clickOnChats method");

		studentInNewGroupChatPage.clickOnChatsIcon();

		logger.info("Ending of clickOnChats method");
	}
	
	@Test(priority = 19, description = "Click on NewGroupChat created by Tutor")
	public void clickOnNewGroupChatCreatedByStudent() {
		logger.info("Starting of clickOnSpecificTutorMessageCard method");

		studentInNewGroupChatPage.clickOnNewGroupChatCreatedByStudent();

		logger.info("Ending of clickOnSpecificTutorMessageCard method");
	}
	
	@Test(priority = 20, description = "Send Text Message in a Group by Student")
	public void clickOnSendTextMessageInGroup() {
		logger.info("Starting of clickOnSendTextMessage method");

		studentInNewGroupChatPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.In.Group.by.Student2"));
		studentInNewGroupChatPage.clickOnBackIcon();
		
		logger.info("Ending of clickOnSendTextMessage method");
	}
	
	@Test(priority = 21, description = "Tutor tries to Attach Document File to Specific Student")
	public void clickOnAttachDocumentFileToStudent2() {
		logger.info("Starting of clickOnAttachDocumentFile method");

		studentNewGroupChatPage.clickOnNewGroupChatCreatedByStudent();
		studentNewGroupChatPage.clickOnAttachDocumentFile();
		studentNewGroupChatPage.clickOnBackIcon();

		logger.info("Ending of clickOnAttachDocumentFile method");
	}
	
	@Test(priority = 22, description = "Student1 tries to Attach Document File to Specific Tutor")
	public void clickOnAttachDocumentFileToStudent1() {
		logger.info("Starting of clickOnAttachDocumentFile method");

		studentInNewGroupChatPage.clickOnNewGroupChatCreatedByStudent();
		studentInNewGroupChatPage.clickOnAttachDocumentFile();
		studentInNewGroupChatPage.clickOnBackIcon();

		logger.info("Ending of clickOnAttachDocumentFile method");
	}
	
	@Test(priority = 23, description = "Student2 tries to Attach Image File to Specific Student")
	public void clickOnAttachImageFileToStudent2() {
		logger.info("Starting of clickOnAttachImageFile method");

		studentNewGroupChatPage.clickOnNewGroupChatCreatedByStudent();
		studentNewGroupChatPage.clickOnAttachImageFile();
		studentNewGroupChatPage.clickOnBackIcon();

		logger.info("Ending of clickOnAttachImageFile method");
	}
 
	@Test(priority = 24, description = "Student tries to Attach Image File to Specific Tutor")
	public void clickOnAttachImageFileToStudent1() {
		logger.info("Starting of clickOnAttachImageFile method");

		studentInNewGroupChatPage.clickOnNewGroupChatCreatedByStudent();
		studentInNewGroupChatPage.clickOnAttachImageFile();
		studentInNewGroupChatPage.clickOnBackIcon();

		logger.info("Ending of clickOnAttachImageFile method");
	}

	@Test(priority = 25, description = "Tutor tries to Attach Audio File to Specific Student")
	public void clickOnAudioRecordButtonToStudent2() {
		logger.info("Starting of clickOnAudioRecordButton method");

		studentNewGroupChatPage.clickOnNewGroupChatCreatedByStudent();
		studentNewGroupChatPage.clickOnAudioRecordButton();
		studentNewGroupChatPage.clickOnBackIcon();
		
		logger.info("Ending of clickOnAudioRecordButton method");
	}
	
	@Test(priority = 26, description = "Student tries to Attach Audio File to Specific Tutor")
	public void clickOnAudioRecordButtonToStudent1() {
		logger.info("Starting of clickOnAudioRecordButton method");
	
		studentInNewGroupChatPage.clickOnNewGroupChatCreatedByStudent();
		studentInNewGroupChatPage.clickOnAudioRecordButton();
		studentInNewGroupChatPage.clickOnBackIcon();

		logger.info("Ending of clickOnAudioRecordButton method");
	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 27, description = "Tutor tries to Cancel Button in Attach Icon")
	public void clickOnCancelButtonAtStudent1Page(String deviceName1, String udid1) {
		logger.info("Starting of clickOnCancelButton method");
		
		studentNewGroupChatPage.clickOnNewGroupChatCreatedByStudent();
		studentNewGroupChatPage.clickOnCancelButton();
		studentNewGroupChatPage.clickOnBackIcon();
	
		logger.info("Ending of clickOnCancelButton method");
	}
	
	@Test(priority = 28, description = "Student tries to Cancel Button in Attach Icon")
	public void clickOnCancelButtonAtStudentPage2() {
		logger.info("Starting of clickOnCancelButton method");

		studentInNewGroupChatPage.clickOnNewGroupChatCreatedByStudent();
		studentInNewGroupChatPage.clickOnCancelButton();
		studentInNewGroupChatPage.clickOnBackIcon();

		logger.info("Ending of clickOnCancelButton method");
	}
	
	@Test(priority = 29, description = "Student tries to MuteConversation in Group Participants")
	public void clickOnMuteConversation() {
		logger.info("Starting of clickOnMuteOrUnmuteConversation method");

		studentNewGroupChatPage.clickOnNewGroupChatCreatedByStudent();
		studentNewGroupChatPage.clickOnMuteOrUnmuteConversation();
		studentNewGroupChatPage.clickOnBackIcon();
		
		logger.info("Ending of clickOnMuteOrUnmuteConversation method");
	}

	@Test(priority = 30, description = "Click on NewGroupChat Group Message Card to send message while mute conversation by Student")
	public void clickOnSpecificStudent2MessageCard1() {
		logger.info("Starting of clickOnSpecificTutorMessageCard method");

		studentInNewGroupChatPage.clickOnNewGroupChatCreatedByStudent();
		studentInNewGroupChatPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Student.For.Mute.Operation"));
		studentInNewGroupChatPage.clickOnBackIcon();

		logger.info("Ending of clickOnSpecificTutorMessageCard method");
	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 31, description = "Student1 tries to UnmuteConversation in Group Participants")
	public void clickOnUnmuteConversation() {
		logger.info("Starting of clickOnMuteOrUnmuteConversation method"); 

		studentNewGroupChatPage.clickOnNewGroupChatCreatedByStudent();
		studentNewGroupChatPage.clickOnMuteOrUnmuteConversation();
		studentNewGroupChatPage.clickOnBackIcon();
		
		logger.info("Ending of clickOnMuteOrUnmuteConversation method");
	}

	@Test(priority = 32, description = "Click on NewGroupChat Group Message Card to send message while Unmute conversation by Student")
	public void clickOnSpecificStudent2MessageCard2() {
		logger.info("Starting of clickOnSpecificTutorMessageCard method");

		studentInNewGroupChatPage.clickOnNewGroupChatCreatedByStudent();
		studentInNewGroupChatPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Student.For.UnMute.Operation"));
		studentInNewGroupChatPage.clickOnBackIcon();

		logger.info("Ending of clickOnSpecificTutorMessageCard method");
	}

	@Test(priority = 33, description = "Student tries to TurnOffReplies in Group Participants")
	public void clickOnTurnOffReplies() {
		logger.info("Starting of clickOnTurnOffReplies method");
		
		studentNewGroupChatPage.clickOnNewGroupChatCreatedByStudent();
		studentNewGroupChatPage.clickOnTurnOffOnReplies();
		studentNewGroupChatPage.clickOnBackIcon();
		
		logger.info("Ending of clickOnTurnOffReplies method");
	}
	
	@Test(priority = 34, description = "Click on NewGroupChat Group Message Card to chech whether replies are turned off ")
	public void clickOnSpecificStudent2rMessageCard3() {
		logger.info("Starting of clickOnSpecificTutorMessageCard method");

		studentInNewGroupChatPage.clickOnNewGroupChatCreatedByStudent();
		studentInNewGroupChatPage.clickOnBackIcon();

		logger.info("Ending of clickOnSpecificTutorMessageCard method");
	}
	
	
	@Test(priority = 35, description = "Tutor tries to TurnOnReplies in Group Participants")
	public void clickOnTurnOnReplies() {
		logger.info("Starting of clickOnTurnOnReplies method");

		studentNewGroupChatPage.clickOnNewGroupChatCreatedByStudent();
		studentNewGroupChatPage.clickOnTurnOffOnReplies();
		studentNewGroupChatPage.clickOnBackIcon();
		
		logger.info("Ending of clickOnTurnOnReplies method");
	}
	

	@Test(priority = 36, description = "Click on NewGroupChat Group Message Card to chech whether replies are turned on")
	public void clickOnSpecificTutorMessageCard4() {
		logger.info("Starting of clickOnSpecificTutorMessageCard method");

		studentInNewGroupChatPage.clickOnNewGroupChatCreatedByStudent();
		studentInNewGroupChatPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Student.For.TurnOn.Operation"));
		studentInNewGroupChatPage.clickOnBackIcon();

		logger.info("Ending of clickOnSpecificTutorMessageCard method");
	}	

	@Test(priority = 37, description = "Click On GroupInformation by Tutor")
	public void clickOnGroupInformation() {
		logger.info("Starting of clickOnGroupInformation method");

		studentNewGroupChatPage.clickOnNewGroupChatCreatedByStudent();
		studentNewGroupChatPage.clickOnGroupInformation();
		
		logger.info("Ending of clickOnGroupInformation method");
	}

	@Test(priority = 38, description = "Tutor tries to Edit Group Name with new ones")
	public void clickOnEditGroupName() {
		logger.info("Starting of clickOnGroupInformation method");

		studentNewGroupChatPage.clickOnEditGroupName(testDataProp.getProperty("edit.groupName.with.newGroupName.studentEnd"));
		
		logger.info("Ending of clickOnGroupInformation method");
	}

	@Test(priority = 39, description = "Search Participant For TurnOffReplies")
	public void clickOnSearchParticipant() {
		logger.info("Starting of clickOnSearchParticipant method");

		studentNewGroupChatPage.clickOnSearchParticipant(testDataProp.getProperty("search.studentName.for.newGroupChat.student1"));
		
		logger.info("Ending of clickOnSearchParticipant method");
	}
	
	@Test(priority = 40, description = "Tutor tries to TurnOffReplies In Group information")
	public void clickOnTurnOffRepliesParticipant() {
		logger.info("Starting of clickOnTurnOffReplies method");
	
		studentNewGroupChatPage.clickOnIndividualTurnOffOnReplies();
		
		logger.info("Ending of clickOnTurnOffReplies method");
	}
	
	@Test(priority = 41, description = "Click on NewGroupChat Group Message  Card to chech whether replies are turned on")
	public void clickOnSpecificTutorMessageCard5() {
		logger.info("Starting of clickOnSpecificTutorMessageCard method");

		studentInNewGroupChatPage.clickOnNewGroupChatCreatedByStudent();
		studentInNewGroupChatPage.clickOnBackIcon();

		logger.info("Ending of clickOnSpecificTutorMessageCard method");
	}	
	
	@Test(priority = 42, description = "Tutor tries to TurnOnReplies In Group information")
	public void clickOnTurnOnRepliesParticipant() {
		logger.info("Starting of clickOnTurnOffReplies method");
	
		studentNewGroupChatPage.clickOnIndividualTurnOffOnReplies();
		studentNewGroupChatPage.clickOnBackIconInGroup();
		
		logger.info("Ending of clickOnTurnOffReplies method");
	}

	@Test(priority = 43, description = "Click on NewGroupChat Group Message Card to chech whether replies are turned on")
	public void clickOnSpecificTutorMessageCard6() {
		logger.info("Starting of clickOnSpecificTutorMessageCard method");

		studentInNewGroupChatPage.clickOnNewGroupChatCreatedByStudent();
		studentInNewGroupChatPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Student.For.TurnOn.Operation"));

		logger.info("Ending of clickOnSpecificTutorMessageCard method");
	}	
	
	@Test(priority = 44, description = "ClearConversation in a Group  by Tutor")
	public void clickOnClearConversation() {
		logger.info("Starting of clickOnClearConversation method");

		studentNewGroupChatPage.clickOnClearConversation();

		logger.info("Ending of clickOnClearConversation method");
	}
	
	@Test(priority = 45, description = "Tutor tries to DeleteGroup")
	public void clickOnDeleteGroup() {
		logger.info("Starting of clickOnDeleteGroup method");

		studentNewGroupChatPage.clickOnDeleteGroup();

		logger.info("Ending of clickOnDeleteGroup method");
	}

	@Test(priority = 46, description = "Student tries to confirm by clicking ok button to DeleteGroup")
	public void clickOnDeleteConversationStudentEnd(){
		logger.info("Starting of clickOnDeleteConversationStudentEnd method");

		studentInNewGroupChatPage.clickOnDeleteConversation();

		logger.info("Ending of clickOnDeleteConversation method");
	}


*/
	@AfterClass
	@Parameters({ "deviceName", "udid" })
	public void quitDriver(String deviceName, String udid) {
		try {
			quitMobileDriver(udid);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	

/*	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 31, description = "clickOnRemoveParticipant")
	public void clickOnRemoveParticipant(String deviceName2, String udid2) {
		logger.info("Starting of clickOnRemoveParticipant method");

		newGroupChatPage.clickOnRemoveParticipant();
		newGroupChatPage.clickOnBackIcon();

		logger.info("Ending of clickOnRemoveParticipant method");

	}	
	
	*/
}
