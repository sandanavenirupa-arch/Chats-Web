package com.classplusapp.mobile.chat.tests.tutor;

import org.apache.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import com.classplusapp.mobile.chat.pages.login.StudentLoginPage;
import com.classplusapp.mobile.chat.pages.login.LoginPage;
import com.classplusapp.mobile.chat.pages.student.StudentConversationPage;
import com.classplusapp.mobile.chat.pages.tutor.TutorConversationPage;
import com.classplusapp.mobile.chat.tests.login.BaseMobileAutomationTest;
import com.classplusapp.vo.MobileConfigurationVO;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;

@Epic("Chats - One to One Conversation")
@Feature("Start a Conversation")
public class BiDirectionalTutorToStudentConversationTest extends BaseMobileAutomationTest {

	private TutorConversationPage tutorConversationPage = null;
	private StudentConversationPage studentConversationPage = null;
	private LoginPage tutorLoginPage = null;
	private LoginPage studentLoginPage = null;

	public static final Logger logger = Logger.getLogger(BiDirectionalTutorToStudentConversationTest.class.getName());

	@BeforeClass 
	@Parameters({ "deviceName1", "udid1", "platformName1", "platformVersion1", "deviceName2", "udid2", "platformName2", "platformVersion2"})
	public void initTutorToStudentConversationClass( String deviceName1, String udid1, String platformName1, String platformVersion1,String deviceName2,String udid2, String platformName2, String platformVersion2) throws Exception {
		logger.info("Starting of initClass method in ChatsLoginTest");

		MobileConfigurationVO mobileConfigurationVO1 = new MobileConfigurationVO(deviceName1, udid1, platformName1, platformVersion1);
		MobileConfigurationVO mobileConfigurationVO2 = new MobileConfigurationVO(deviceName2, udid2, platformName2, platformVersion2);

		this.initMobileDriver(mobileConfigurationVO1);
		this.initMobileDriver(mobileConfigurationVO2);

		this.tutorLoginPage = new LoginPage(this.getMobileDriver(udid1));
	    this.studentLoginPage = new LoginPage(this.getMobileDriver(udid2));
		this.tutorConversationPage = new TutorConversationPage(this.getMobileDriver(udid1));
	    this.studentConversationPage = new StudentConversationPage(this.getMobileDriver(udid2));

		logger.info("Ending of initClass method in ChatsLoginTest");
	}

	@Test(priority = 1, description = "Verify Change Environment in CLP-Staging")
	@Severity(SeverityLevel.BLOCKER)
	@Description("Test Description: Verify Change Environment in CLP-Staging.")
	@Story(" Verify Change Environment in CLP-Staging.")
	public void testChangeEnvironment() {
		logger.info("Starting of testChangeEnvironment method ");

		try {
			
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
			
		} catch (Exception e) {
			Assert.fail("Exception occured while testing  Change Environment : " + e.getMessage());
			logger.error("Error occured while testing Change Environment ",e);
		}
	
		logger.info("Ending of testChangeEnvironment method");
	}
	
	@Parameters({ "tutorNumber","studentNumber"})
	@Test(priority = 2, description = " Verify Login With Valid Number in Login or SignUp.")
	@Severity(SeverityLevel.BLOCKER)
	@Description("Test Description: Verify Login With Valid Number in Login or SignUp.") 
	@Story(" Verify Login With Valid Number in Login or SignUp.")
	public void testLoginWithValidNumber(String tutorNumber,String studentNumber) {
		logger.info("Starting of testLoginWithValidNumber method");

		try {
			tutorLoginPage.setMobileNumber(tutorNumber);
			
			//Assertion for Verify Your Mobile Number Page Title
			String lblverifyNumber = tutorLoginPage.assertVerifyYourMobileNumber();
			Assert.assertEquals(lblverifyNumber, expectedAssertionsProp.getProperty("verify.your.mobilenumber"));
			
			studentLoginPage.setMobileNumber(studentNumber);
			
			//Assertion for Verify Your Mobile Number Page Title
			String lblverifyNumber1 = tutorLoginPage.assertVerifyYourMobileNumber();
			Assert.assertEquals(lblverifyNumber1, expectedAssertionsProp.getProperty("verify.your.mobilenumber"));
			
		} catch (Exception e) {
			Assert.fail("Exception occured while testing  Login With ValidNumber : " + e.getMessage());
			logger.error("Error occured while testing Login With Valid Number",e);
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
			
		} catch (Exception e) {
			Assert.fail("Exception occured while testing Verify OTP : " + e.getMessage());
			logger.error("Error occured while testing  Verify OTP ",e);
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
			tutorConversationPage.clickOnChatsIcon();
			
			//Assertion for label Chats in Home Page
			String lblChats=tutorConversationPage.assertChatsButton();
			Assert.assertEquals(lblChats,expectedAssertionsProp.getProperty("bottomNavigation.lblChats"));		
			
			studentConversationPage.clickOnChatsIcon();
			
			//Assertion for label Chats in Home Page
			String lblChats1=studentConversationPage.assertChatsButton();
			Assert.assertEquals(lblChats1,expectedAssertionsProp.getProperty("bottomNavigation.lblChats"));	
			
		} catch (Exception e) {
			Assert.fail("Exception occured while testing  Bottom Navigation Chats : " + e.getMessage());
			logger.error("Error occured while testing  Bottom Navigation Chats",e);
		}
		
		logger.info("Ending of testBottomNavigationChats method");
	}
	
	@Test(priority = 5, description = "Verify Start a Conversation in More Options")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Start a Conversation in More Options.") 
	@Story(" Verify Start a Conversation.")
	public void testStartConversation() {
		logger.info("Starting of testStartConversationt method");
		
		try {
			tutorConversationPage.clickOnMoreOptionsIcon();	
			tutorConversationPage.clickOnStartConversation();
			
			//Assertion for label Chats in Home Page
			//String lblStartConversation=tutorConversationPage.assertStartConversation();
		//	Assert.assertEquals(lblStartConversation,expectedAssertionsProp.getProperty("bottomNavigation.lblChats.startConversation"));
			
		} catch (Exception e) {
			logger.error("Error occured while testing Start a Conversation",e);
		}
		
		logger.info("Ending of testStartConversationt method");
	}
	
	@Test(priority = 6, description = "Verify Tutor can able to send message in Chat Page")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Tutor can able to send message in Chat Page.") 
	@Story(" Verify Send Message By Tutor.")
	public void testSendMessageByTutor() {
		logger.info("Starting of testSendMessageByTutor method");
		
		try {
			tutorConversationPage.clickOnFiltersIcon();
			tutorConversationPage.chkSelectStudentRecipient();
			tutorConversationPage.setSearchForStudent(testDataProp.getProperty("search.studentName"));
			tutorConversationPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Tutor"));
		} catch (Exception e) {
			logger.error("Error occured while testing Send Message By Tutor",e);
		}
		
		logger.info("Ending of testSendMessageByTutor method");
	}
	
	@Test(priority = 7, description = "Verify Tutor can able to Clear Conversation in  Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to Clear Conversation in Chat Page.") 
	@Story(" Verify Clear Conversation At Tutor End.")
	public void testClearConversationTutorEnd() {
		logger.info("Starting of testClearConversationTutorEnd method");
		try {
			tutorConversationPage.clickOnClearConversation();
		} catch (Exception e) {
			logger.error("Error occured while testing Clear Conversation Tutor End",e);
		}
		
		logger.info("Ending of testClearConversationTutorEnd method");
	}
	
	@Test(priority = 8, description = "Verify Tutor can able to Report Conversation in  Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Tutor can able to Report Conversation in  Chat Page.") 
	@Story(" Verify Report Conversation At Tutor End.")
	public void testReportConversationTutorEnd() {
		logger.info("Starting of testReportConversationTutorEnd method");
		
		try {
			tutorConversationPage.clickOnReportConversation();
			tutorConversationPage.clickOnBackIcon();
		} catch (Exception e) {
			logger.error("Error occured while testing Repor tConversation Tutor End",e);
		}
		
		logger.info("Ending of testReportConversationTutorEnd method");
	}

	@Test(priority = 9, description = "Verify Tutor can able to send message in Chat Page")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Tutor can able to send message in Chat Page.") 
	@Story(" Verify Send Message By Student.")
	public void testSendMessageByStudent() {
		logger.info("Starting of testSendMessageByStudent method");
		
		try {
			studentConversationPage.clickOnSpecificTutorMessageCard();
			studentConversationPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Student"));
			studentConversationPage.clickOnBackIcon();
		} catch (Exception e) {
			logger.error("Error occured while testing Send Message By Student",e);
		}
		
		logger.info("Ending of testSendMessageByStudent method");
	}
	
	@Test(priority = 10, description = "Verify Tutor can able to Mute Conversation for a Student Conversation")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to Mute Conversation for a Student Conversation.") 
	@Story(" Verify Mute Conversation At Tutor End.")
	public void testMuteConversationAtTutorEnd(){
		logger.info("Starting of testMuteConversationAtTutorEnd method");
		
		try {
			tutorConversationPage.clickOnSpecificStudentMessageCard();
			tutorConversationPage.clickOnMuteOrUnmuteConversation();
			tutorConversationPage.clickOnBackIcon();
		} catch (Exception e) {
			logger.error("Error occured while testing Mute Conversation At Tutor End",e);
		}
		
		logger.info("Ending of testMuteConversationAtTutorEnd method");
	}
	
	@Test(priority = 11, description = "Validating the Mute Conversation by sending message from Student end")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Validating the Mute Conversation by sending message from Student end.") 
	@Story("Validate Mute Conversation At Tutor End.")
	public void testValidateMuteConversationTutorEnd(){
		logger.info("Starting of testValidateMuteConversationTutorEnd method");
		
		try {
			studentConversationPage.clickOnSpecificTutorMessageCard();
			studentConversationPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Student.For.Mute.Operation"));
			studentConversationPage.clickOnBackIcon();
					
		} catch (Exception e) {
			logger.error("Error occured while testing Validate Mute Conversation Tutor End",e);
		}
		
		logger.info("Ending of testValidateMuteConversationTutorEnd method");
	}
	
	@Test(priority = 12, description = "Verify Tutor can able to UnMute Conversation for a Student Conversation")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to UnMute Conversation for a Student Conversation.") 
	@Story(" Verify UnMute Conversation At Tutor End.")
	public void testUnMuteConversationAtTutorEnd(){
		logger.info("Starting of testUnMuteConversationAtTutorEnd method");
		
		try {
			tutorConversationPage.clickOnSpecificStudentMessageCard();
			tutorConversationPage.clickOnMuteOrUnmuteConversation();
			tutorConversationPage.clickOnBackIcon();
		} catch (Exception e) {
			logger.error("Error occured while testing UnMute Conversation At Tutor End",e);
		}
		
		logger.info("Ending of testUnMuteConversationAtTutorEnd method");
	}
	
	@Test(priority = 13, description = "Validating the UnMute Conversation by sending message from Student end")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Validating the UnMute Conversation by sending message in Student end.") 
	@Story(" Validate UnMute Conversation At Tutor End.")
	public void testValidateUnMuteConversationAtTutorEnd(){
		logger.info("Starting of testValidateUnMuteConversationAtTutorEnd method");
		
		try {
			studentConversationPage.clickOnSpecificTutorMessageCard();
			studentConversationPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Student.For.UnMute.Operation"));
			studentConversationPage.clickOnBackIcon();
		} catch (Exception e) {
			logger.error("Error occured while testing Validate UnMute Conversation At TutorEnd",e);
		}
		
		logger.info("Ending of testValidateUnMuteConversationAtTutorEnd method");
	}
	
	@Test(priority = 14, description = "Verify Tutor can able to TurnOffReplies for a Student Conversation")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Tutor can able to TurnOffReplies for a Student Conversation.") 
	@Story(" Verify TurnOffReplies.")
	public void testTurnOffReplies(){
		logger.info("Starting of testTurnOffReplies method");
		
		try {
			tutorConversationPage.clickOnSpecificStudentMessageCard();
			tutorConversationPage.clickOnTurnOffOnReplies();
			tutorConversationPage.clickOnBackIcon();
			
			//Assertion for label Chats in Home Page
			String lblTurnOffReplies=tutorConversationPage.assertTurnOffReplies();
			Assert.assertEquals(lblTurnOffReplies,expectedAssertionsProp.getProperty("mnuVerticalIcon.turnOffReplies.info"));	
					
			tutorConversationPage.clickOnBackIcon();
			
		} catch (Exception e) {
			logger.error("Error occured while testing TurnOffReplies",e);
		}
		
		logger.info("Ending of testTurnOffReplies method");
	}
	
	@Test(priority = 15, description = "Validating the TurnOffReplies by sending message from Student end")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Validating the TurnOffReplies by sending message from Student end.") 
	@Story(" Validate TurnOffReplies.")
	public void testValidateTurnOffReplies(){
		logger.info("Starting of testValidateTurnOffReplies method");
		
		try {
			studentConversationPage.clickOnSpecificTutorMessageCard();
			studentConversationPage.clickOnBackIcon();
		} catch (Exception e) {
			logger.error("Error occured while testing Validate TurnOffReplies ",e);
		}
		
		logger.info("Ending of testValidateTurnOffReplies method");
	}
	
	@Test(priority = 16, description = "Verify Tutor can able to TurnOnReplies for a Student Conversation")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Tutor can able to TurnOnReplies for a Student Conversation.") 
	@Story(" Verify TurnOnReplies.")
	public void testTurnOnReplies(){
		logger.info("Starting of testTurnOnReplies method");
		
		try {
			tutorConversationPage.clickOnSpecificStudentMessageCard();
			tutorConversationPage.clickOnTurnOffOnReplies();
		} catch (Exception e) {
			logger.error("Error occured while testing TurnOnReplies",e);
		}
		
		logger.info("Ending of testTurnOnReplies method");
	}
	
	@Test(priority = 17, description = "Validating the TurnOffReplies by sending message from Student end.")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:  Validating the TurnOffReplies by sending message from Student end..") 
	@Story("Validate TurnOnReplies.")
	public void testValidateTurnOnReplies(){
		logger.info("Starting of testValidateTurnOnReplies method");
		
		try {
			studentConversationPage.clickOnSpecificTutorMessageCard();
			studentConversationPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Student.For.TurnOn.Operation"));
			studentConversationPage.clickOnClearConversation();

		} catch (Exception e) {
			logger.error("Error occured while testing Validate TurnOnReplies",e);
		}
		
		logger.info("Ending of testValidateTurnOnReplies method");
	}

	@Test(priority = 18, description = "Verify Tutor can able to send Document in Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:  Verify Tutor can able to send Document in Chat Page.") 
	@Story(" Verify Attach Document File By Tutor.")
	public void testAttachDocumentFileByTutor(){
		logger.info("Starting of testAttachDocumentFileByTutor method");
		
		try {
			tutorConversationPage.clickOnAttachDocumentFile();
		} catch (Exception e) {
			logger.error("Error occured while testing Attach Document File By Tutor",e);
		}
		
		logger.info("Ending of testAttachDocumentFileByTutor method");
	}
	
	@Test(priority = 19, description = "Verify Student can able to view Document in  Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:  Verify student can able to view Document in Chat Page.") 
	@Story(" Verify Viewing the Document File By Student.")
	public void testViewDocumentFileByStudent(){
		logger.info("Starting of testViewDocumentFileByStudent method");
		
		try {
			studentConversationPage.clickOnDocumentFile();
			studentConversationPage.clickOnClearConversation();
			
		} catch (Exception e) {
			logger.error("Error occured while testing View Document File By Student",e);
		}
		
		logger.info("Ending of testViewDocumentFileByStudent method");
	}
	
	@Test(priority = 20, description = "Verify Student can able to send Document in Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Student can able to send Document in Chat Page.") 
	@Story(" Verify Attach Document File By Student.")
	public void testAttachDocumentFileByStudent(){
		logger.info("Starting of testAttachDocumentFileByStudent method");
		
		try {
			studentConversationPage.clickOnAttachDocumentFile();
		} catch (Exception e) {
			logger.error("Error occured while testing Attach Document File By Student",e);
		}
		
		logger.info("Ending of testAttachDocumentFileByStudent method");
	}
	
	@Test(priority = 21, description = "Verify Tutor can able to view Document in Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:  Verify Tutor can able to view Document in Chat Page.") 
	@Story(" Verify Viewing the  Document File By Tutor.")
	public void testViewDocumentFileByTutor(){
		logger.info("Starting of testViewDocumentFileByTutor method");
		
		try {
			tutorConversationPage.clickOnDocumentFile();
			tutorConversationPage.clickOnClearConversation();
		} catch (Exception e) {
			logger.error("Error occured while testing View Document File By Tutor",e);
		}
		
		logger.info("Ending of testViewDocumentFileByTutor method");
	}
	
	@Test(priority = 22, description = "Verify Tutor can able to send Image in Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to send Image in Chat Page.") 
	@Story(" Verify Attach Image File By Tutor.")
	public void testAttachImageFileByTutor(){
		logger.info("Starting of testAttachImageFileByTutor method");
	
		try {
			tutorConversationPage.clickOnAttachImageFile();

		} catch (Exception e) {
			logger.error("Error occured while testing Attach Image File By Tutor ",e);
		}
		
		logger.info("Ending of testAttachImageFileByTutor method");
	}
	
	@Test(priority = 23, description = "Verify student can able to view Image in Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:  Verify student can able to view Image in Chat Page.") 
	@Story(" Verify Viewing the Image File By Student.")
	public void testViewImageFileByStudent(){
		logger.info("Starting of testViewImageFileByStudent method");
		
		try {
			studentConversationPage.clickOnImageFile();
			studentConversationPage.clickOnClearConversation();
			
		} catch (Exception e) {
			logger.error("Error occured while testing View Image File By Student",e);
		}
		
		logger.info("Ending of testViewImageFileByStudent method");
	}
	
	@Test(priority = 24, description = "Verify Student can able to send Image File in Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Student can able to send Image File in Chat Page.") 
	@Story(" Verify Attach Image File By Student.")
	public void testAttachImageFileByStudent(){
		logger.info("Starting of testAttachImageFileByStudent method");
		
		try {
			studentConversationPage.clickOnAttachImageFile();
		} catch (Exception e) {
			logger.error("Error occured while testing Attach Image File By Student ",e);
		}
		
		logger.info("Ending of testAttachImageFileByStudent method");
	}
	
	@Test(priority = 25, description = "Verify Tutor can able to view Image in Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:  Verify Tutor can able to view Image in Chat Page.") 
	@Story(" Verify Viewing the Image File By Tutor.")
	public void testViewImageFileByTutor(){
		logger.info("Starting of testViewImageFileByTutor method");
		
		try {
			tutorConversationPage.clickOnImageFile();
			tutorConversationPage.clickOnClearConversation();
		} catch (Exception e) {
			logger.error("Error occured while testing View Image File By Tutor",e);
		}
		
		logger.info("Ending of testViewImageFileByTutor method");
	}
	
	@Test(priority = 26, description = "Verify Tutor can able to send Audio File in Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to send Audio File in Chat Page") 
	@Story(" Verify Attach Audio File By Tutor.")
	public void testAttachAudioFileByTutor(){
		logger.info("Starting of testAttachAudioFileByTutor method");
	
		try {
			tutorConversationPage.clickOnAudioRecordButton();
		} catch (Exception e) {
			logger.error("Error occured while testing Attach Audio File By Tutor",e);
		}

		logger.info("Ending of testAttachAudioFileByTutor method");
	}
	
	@Test(priority = 27, description = "Verify Student can able to view Audio File in Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:  Verify Tutor can able to view Audio File in Chat Page.") 
	@Story(" Verify Viewing the Audio File By Student.")
	public void testViewAudioFileByStudent(){
		logger.info("Starting of testViewAudioFileByStudent method");
		
		try {
			studentConversationPage.clickOnAudioFile();
			studentConversationPage.clickOnClearConversation();
		} catch (Exception e) {
			logger.error("Error occured while testing View Audio File By Student ",e);
		}
		
		logger.info("Ending of testViewAudioFileByStudent method");
	}
	
	@Test(priority = 28, description = "Verify Student can able to send Audio File in Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Student can able to send Audio File in Chat Pagee.") 
	@Story(" Verify Attach Audio File By Student.")
	public void testAttachAudioFileByStudent(){
		logger.info("Starting of testAttachAudioFileByStudent method");
		
		try {
			studentConversationPage.clickOnAudioRecordButton();
		} catch (Exception e) {
			logger.error("Error occured while testing Attach AudioFile By Student",e);
		}
		
		logger.info("Ending of testAttachAudioFileByStudent method");
	}

	@Test(priority = 29, description = "Verify Tutor can able to view Audio File in Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:  Verify Tutor can able to view Audio File in Chat Page.") 
	@Story(" Verify Viewing the Document File By Tutor.")
	public void testViewAudioFileByTutor(){
		logger.info("Starting of testViewAudioFileByTutor method");
		
		try {
			tutorConversationPage.clickOnAudioFile();
			tutorConversationPage.clickOnClearConversation();
			
		} catch (Exception e) {
			logger.error("Error occured while testing View Audio File By Tutor",e);
		}
		
		logger.info("Ending of testViewAudioFileByTutor method");
	}
	
	@Test(priority = 30, description = "Verify Tutor can able to edit an image with some changes like Croping an Image Text on the image and using Drawmarker to an image")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to edit an image with some changes like Croping an Image Text on the image and using Drawmarker to an image.") 
	@Story(" Verify Doodling An Image.")
	public void testDoodlingAnImage(){
		logger.info("Starting of testDoodlingAnImage method");
		
		try {
			tutorConversationPage.clickOnAttachImageFile();
			tutorConversationPage.clickOnDoddulingButton();
			
		} catch (Exception e) {
			logger.error("Error occured while testing DoodlingAnImage",e);
		}
		
		logger.info("Ending of testDoodlingAnImage method");
	}
	
	@Test(priority = 31, description = "Verify Tutor can able to Resend Doddled Image")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to Resend Doddled Image.") 
	@Story(" Verify ReSending Doodled Image.")
	public void testDoodleForDoodledImage(){
		logger.info("Starting of testDoodleForDoodledImage method");
		
		try {
			tutorConversationPage.clickOnDoddulingButton();
			tutorConversationPage.clickOnBackIcon();
			
		} catch (Exception e) {
			logger.error("Error occured while testing Doodle For DoodledImage",e);
		}
		
		logger.info("Ending of testDoodleForDoodledImage method");
	}
	
	@Test(priority = 32, description = "Verify Tutor can able to Mute Conversation .")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to Mute Conversation .") 
	@Story(" Verify Mute Conversation At Student End.")
	public void testMuteConversationAtStudentEnd(){
		logger.info("Starting of testMuteConversationAtStudentEnd method");
		
		try {
			studentConversationPage.clickOnSpecificTutorMessageCard();
			studentConversationPage.clickOnMuteOrUnmuteConversation();
			studentConversationPage.clickOnBackIcon();
			
		} catch (Exception e) {
			logger.error("Error occured while testing Mute Conversation At Student End",e);	
		}
		
		logger.info("Ending of testMuteConversationAtStudentEnd method");
	}
	
	@Test(priority = 33, description = "Validating the Mute Conversation by sending message from Tutor end")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Validating the Mute Conversation by sending message from Tutor end.") 
	@Story("Validate Mute Conversation.")
	public void testValidateMuteConversationAtStudentEnd(){
		logger.info("Starting of testValidateMuteConversationAtStudentEnd method");
		
		try {
			tutorConversationPage.clickOnSpecificStudentMessageCard();
			tutorConversationPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Tutor.For.Mute.Operation"));
			tutorConversationPage.clickOnBackIcon();
			
		} catch (Exception e) {
			logger.error("Error occured while testing Validate Mute Conversation At Student End",e);
		}
				
		logger.info("Ending of testValidateMuteConversationAtStudentEnd method");
	}
	
	@Test(priority = 34, description = "Verify Tutor can able to UnMute Conversation ")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to UnMute Conversation .") 
	@Story(" Verify UnMute Conversation At Student End.")
	public void testUnMuteConversationAtStudentEnd(){
		logger.info("Starting of testUnMuteConversationAtStudentEnd method");
		
		try {
			studentConversationPage.clickOnSpecificTutorMessageCard();
			studentConversationPage.clickOnMuteOrUnmuteConversation();
			studentConversationPage.clickOnBackIcon();
			
		} catch (Exception e) {
			logger.error("Error occured while testing UnMute Conversation At Student End",e);
		}
		
		logger.info("Ending of testUnMuteConversationAtStudentEnd method");
	}
	
	@Test(priority = 35, description = "Validating the UnMute Conversation by sending message from Tutor end ")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Validating the UnMute Conversation by sending message from Tutor end.") 
	@Story(" Validate UnMute Conversation At Student End.")
	public void testValidateUnMuteConversationAtStudentEnd(){
		logger.info("Starting of testValidateUnMuteConversationAtStudentEnd method");
		
		try {
			tutorConversationPage.clickOnSpecificStudentMessageCard();
			tutorConversationPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Tutor.For.UnMute.Operation"));
			tutorConversationPage.clickOnBackIcon();
		} catch (Exception e) {
			logger.error("Error occured while testing Validate UnMute Conversation At Student End",e);
		}
	
		logger.info("Ending of testValidateUnMuteConversationAtStudentEnd method");
	}
	
	@Test(priority = 36, description = "Verify Tutor can able to Chat with the existing user")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Tutor can able to Chat with the existing user.") 
	@Story(" Verify Search For Existing User.")
	public void testSearchForExistingUser(){
		logger.info("Starting of testSearchForExistingUser method");
		
		try {
			tutorConversationPage.clickOnSearchUserInChatPage(testDataProp.getProperty("search.studentName"));
			tutorConversationPage.clickOnSpecificStudentMessageCard();

		} catch (Exception e) {
			logger.error("Error occured while testing Search For Existing User",e);
		}
		
		logger.info("Ending of testSearchForExistingUser method");
	}
	
	@Test(priority = 37, description = "Verify Tutor can able to copy a message in a chat body")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to copy a message in a chat body .") 
	@Story(" Verify Copy Message.")
	public void testCopyMessage(){
		logger.info("Starting of testCopyMessage method");
		
		try {
			tutorConversationPage.clickOnSendTextMessage(testDataProp.getProperty("sample.text"));
			tutorConversationPage.selectMessageToCopy(testDataProp.getProperty("send.copiedText"));

		} catch (Exception e) {
			logger.error("Error occured while testing Copy Message",e);
		}
		
		logger.info("Ending of testCopyMessage method");
	}
	
	@Test(priority = 38, description = "Verify Tutor can able to delete single message in a chat body")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to delete single message in a chat body.") 
	@Story(" Verify Delete Single Message.")
	public void testDeleteSingleMessage(){
		logger.info("Starting of testDeleteSingleMessage method");
		
		try {
			tutorConversationPage.selectMessageToDelete();
			tutorConversationPage.clickOnBackIcon();
			tutorConversationPage.clickonClearQuery();
			
		} catch (Exception e) {
			logger.error("Error occured while testing Delete Single Message",e);
		}

		logger.info("Ending of testDeleteSingleMessage method");
	}
	
	@Test(priority = 39, description = "Verify Student can able to Report Conversation")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Student can able to Report Conversation.") 
	@Story(" Verify Report Conversation Student End .")
	public void testReportConversationStudentEnd(){
		logger.info("Starting of testReportConversationStudentEnd method");
		
		try {
			studentConversationPage.clickOnSpecificTutorMessageCard();
			studentConversationPage.clickOnReportConversation();
			
		} catch (Exception e) {
			logger.error("Error occured while testing Report Conversation Student End",e);
		}

		logger.info("Ending of testReportConversationStudentEnd method");
	}

	@Test(priority = 40, description = "Verify Student can able to Clear Conversation")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Student can able to Clear Conversation\"") 
	@Story(" Verify Clear Conversation Student End.")
	public void testClearConversationStudentEnd(){
		logger.info("Starting of testClearConversationStudentEnd method");
		
		try {
			studentConversationPage.clickOnClearConversation();
			studentConversationPage.clickOnBackIcon();
			
		} catch (Exception e) {
			logger.error("Error occured while testing Clear Conversation Student End",e);
		}
	
		logger.info("Ending of testClearConversationStudentEnd method");
	}
	
	@Test(priority = 41, description = "Verify Tutor can able to Navigate from BatchProfileChat for Student Conversation")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Tutor can able to Navigate from BatchProfileChat for Student Conversation.") 
	@Story(" Verify Tutor Batch Navigation Student Profile Chat.")
	public void testTutorBatchNavigationStudentProfileChat(){
		logger.info("Starting of testTutorBatchNavigationStudentProfileChat method");
		
		try {
			tutorConversationPage.clickOnBatchesIcon();
			tutorConversationPage.clickOnSearchForBatch();
			tutorConversationPage.clickOnSpecificBatch();
			tutorConversationPage.clickOnStudentsTab();
			tutorConversationPage.clickOnStudentProfile();
			tutorConversationPage.clickOnChatIconInProfile();
			tutorConversationPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Tutor.from.BaychProfileChat"));
			tutorConversationPage.backToHome();
			
		} catch (Exception e) {
			logger.error("Error occured while testing Tutor Batch Navigation Student Profile Chat",e);
		}
	
		logger.info("Ending of testTutorBatchNavigationStudentProfileChat method");
	}
	
	@Test(priority = 42, description = "Verify Student can able to Navigate from Assignment to TalkToTutor ")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Student can able to Navigate from Assignment to TalkToTutor.") 
	@Story(" Verify Student Batch Navigation Talk To Tutor Chat.")
	public void testStudentBatchNavigationTalkToTutorChat(){
		logger.info("Starting of testStudentBatchNavigationTalkToTutorChat method");
		
		try {
			studentConversationPage.clickOnBatchesIcon();
			studentConversationPage.clickOnSearchForBatch();
			studentConversationPage.clickOnSpecificBatch();
			studentConversationPage.clickOnAssignmentTab();
			studentConversationPage.clickOnAssignment();
			studentConversationPage.clickOnTalkToTutor();
			studentConversationPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Student.from.AssignmentTab"));
			studentConversationPage.backToHome();
			
		} catch (Exception e) {
			logger.error("Error occured while testing Student Batch Navigation Talk To Tutor Chat",e);
		}
	
		logger.info("Ending of testStudentBatchNavigationTalkToTutorChat method");
	}
	
	@Test(priority = 43, description = "Verify Tutor can able to Delete Conversation")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Tutor can able to Delete Conversation.") 
	@Story(" Verify Delete Conversation.")
	public void testDeleteConversation(){
		logger.info("Starting of testDeleteConversation method");
		
		try {
			tutorConversationPage.clickOnChatsIcon();
			tutorConversationPage.clickOnSpecificStudentMessageCard();
			tutorConversationPage.clickOnDeleteConversation();
			
		} catch (Exception e) {
			logger.error("Error occured while Delete conversation",e);
		}
		
		logger.info("Ending of testDeleteConversation method");
	}
	
	@Test(priority = 44, description = "Verify Student can able to Delete conversation with Confirmation by clicking okay button ")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Student can able to Delete conversation with Confirmation by clicking okay button ") 
	@Story(" Verify Delete Confirmation.")
	public void testDeleteConfirmation(){
		logger.info("Starting of testDeleteConfirmation method");
		
		try {
			studentConversationPage.clickOnChatsIcon();
			studentConversationPage.clickOnSpecificTutorMessageCard();
			studentConversationPage.clickOnDeleteConversationStudentEnd();

		} catch (Exception e) {
			logger.info("Error occured while While Delete Confirmation",e);
		}
		
		logger.info("Ending of testDeleteConfirmation method");
	}
	
	@AfterClass
	@Parameters({ "udid1","udid2"})
	public void quitDriver(String udid1,String udid2) {
		logger.info("Starting of initClass method in ChatsLoginTest");
		
		try {
			quitMobileDriver(udid1);
			quitMobileDriver(udid2);
		} catch (Exception e) {
			logger.error("Error occured while quitDriver",e);
		}
		
		logger.info("Starting of initClass method in ChatsLoginTest");
	}
}





