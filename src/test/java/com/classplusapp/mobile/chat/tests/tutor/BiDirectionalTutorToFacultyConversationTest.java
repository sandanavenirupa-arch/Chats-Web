package com.classplusapp.mobile.chat.tests.tutor;

import org.apache.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import com.classplusapp.mobile.chat.pages.faculty.FacultyConversationPage;
import com.classplusapp.mobile.chat.pages.login.FacultyLoginPage;
import com.classplusapp.mobile.chat.pages.login.LoginPage;
import com.classplusapp.mobile.chat.pages.tutor.TutorConversationPage;
import com.classplusapp.mobile.chat.pages.tutor.TutorToFacultyConversationPage;
import com.classplusapp.mobile.chat.tests.login.BaseMobileAutomationTest;
import com.classplusapp.vo.MobileConfigurationVO;

import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;

public class BiDirectionalTutorToFacultyConversationTest extends BaseMobileAutomationTest {

	public static final Logger logger = Logger.getLogger(BiDirectionalTutorToStudentConversationTest.class.getName());

	private LoginPage tutorLoginPage,facultyLoginPage = null;
	private TutorConversationPage tutorConversationPage = null;
	private FacultyConversationPage facultyConversationPage = null;
		
	@BeforeClass 
	@Parameters({ "deviceName1", "udid1", "platformName1", "platformVersion1", "deviceName2", "udid2", "platformName2", "platformVersion2"})
	public void initClass(String deviceName1, String udid1, String platformName1, String platformVersion1,String deviceName2,String udid2, String platformName2, String platformVersion2)throws Exception {
		logger.info("Starting of initClass method in ChatsLoginTest");

		MobileConfigurationVO mobileConfigurationVO1 = new MobileConfigurationVO(deviceName1, udid1, platformName1,platformVersion1);
		MobileConfigurationVO mobileConfigurationVO2 = new MobileConfigurationVO(deviceName2, udid2, platformName2,	platformVersion2);

		this.initMobileDriver(mobileConfigurationVO1);
		this.initMobileDriver(mobileConfigurationVO2);

		this.tutorLoginPage = new LoginPage(this.getMobileDriver(udid1));
		this.facultyLoginPage = new LoginPage(this.getMobileDriver(udid2));
		this.tutorConversationPage = new TutorConversationPage(this.getMobileDriver(udid1));
		this.facultyConversationPage = new FacultyConversationPage(this.getMobileDriver(udid2));

		logger.info("Ending of initClass method in ChatsLoginTest");
	}
	
	@Test(priority = 1, description = "Verify Change Environment in CLP-Staging")
	@Severity(SeverityLevel.BLOCKER)
	@Description("Test Description: Verify Change Environment in CLP-Staging.")
	@Story(" Verify Change Environment in CLP-Staging.")
	public void testChangeEnvironment() {
		logger.info("Starting of testChangeEnvironment method ");

		tutorLoginPage.clickOnInformationIcon();

		// Assertion for 1-clp.staging Page Title
		String lblClpStaging = tutorLoginPage.assertChangeEnvironment();
		Assert.assertEquals(lblClpStaging, expectedAssertionsProp.getProperty("1-clp.staging"));

		facultyLoginPage.clickOnInformationIcon();

		// Assertion for 1-clp.staging Page Title
		String lblClpStaging1 = tutorLoginPage.assertChangeEnvironment();
		Assert.assertEquals(lblClpStaging1, expectedAssertionsProp.getProperty("1-clp.staging"));

		tutorLoginPage.clickOnChangeEnvironment();

		// Assertion for LoginOrSignUp Page Title
		String lblLoginOrSignUp = tutorLoginPage.assertLoginOrSignUp();
		Assert.assertEquals(lblLoginOrSignUp, expectedAssertionsProp.getProperty("login.or.signup"));

		facultyLoginPage.clickOnChangeEnvironment();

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
		
		facultyLoginPage.setMobileNumber(studentNumber);
		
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
	public void testVerifyOTP(String otp){
		logger.info("Starting of testOTPVerify method");

		tutorLoginPage.verifyYourMobileNumberPage(otp);

		//Assertion for CongratesInfo PopUp  Page Info
		String lblCongratesInfoPopUp = tutorLoginPage.assertCongratesPopup();
		Assert.assertEquals(lblCongratesInfoPopUp, expectedAssertionsProp.getProperty("congratesInfo.popup"));
		
		tutorLoginPage.clickOnCloseButton();
		
		//Assertion for btnClose in PopUp Page Info
		String btnClose1=tutorLoginPage.assertCloseButton();
		Assert.assertEquals(btnClose1,expectedAssertionsProp.getProperty("homePage.title"));
		
		facultyLoginPage.verifyYourMobileNumberPage(otp);
		
		//Assertion for btnClose in PopUp Page Info
		String btnClose=tutorLoginPage.assertCloseButton();
		Assert.assertEquals(btnClose,expectedAssertionsProp.getProperty("homePage.title"));
				
		logger.info("Ending of testOTPVerify method");
	}
	
	@Test(priority = 4, description = "Verify Chats in Home Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Chats in Home Page.") 
	@Story(" Verify Chats in Home Page.")
	public void testBottomNavigationChats(){
		logger.info("Starting of testBottomNavigationChats method");
		
		tutorConversationPage.clickOnChatsIcon();
		
		//Assertion for label Chats in Home Page
		String lblChats=tutorConversationPage.assertChatsButton();
		Assert.assertEquals(lblChats,expectedAssertionsProp.getProperty("bottomNavigation.lblChats"));		
		
		facultyConversationPage.clickOnChatsIcon();
		
		//Assertion for label Chats in Home Page
	//	String lblChats1=parentConversationPage.assertChatsButton();
	//	Assert.assertEquals(lblChats1,expectedAssertionsProp.getProperty("bottomNavigation.lblChats"));		
		
		logger.info("Ending of testBottomNavigationChats method");
	}
	
	
	@Test(priority = 5, description = "Verify Start a Conversation in More Options")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Start a Conversation in More Options.") 
	@Story(" Verify Start a Conversation.")
	public void testStartConversationt() {
		logger.info("Starting of testStartConversationt method");
		
		tutorConversationPage.clickOnMoreOptionsIcon();	
		tutorConversationPage.clickOnStartConversation();
		
		//Assertion for label Chats in Home Page
		//String lblStartConversation=tutorConversationPage.assertStartConversation();
	//	Assert.assertEquals(lblStartConversation,expectedAssertionsProp.getProperty("bottomNavigation.lblChats.startConversation"));	
		
		logger.info("Ending of testStartConversationt method");
	}
	
	@Test(priority = 6, description = "Verify Tutor can able to send message in Chat Page")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Tutor can able to send message in Chat Page.") 
	@Story(" Verify Send Message By Tutor.")
	public void testSendMessageByTutor() {
		logger.info("Starting of testSendMessageByTutor method");
		
		tutorConversationPage.clickOnFiltersIcon();
		tutorConversationPage.chkSelectFacultyRecipient();
		tutorConversationPage.setSearchForFaculty(testDataProp.getProperty("search.faculty"));
		tutorConversationPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Tutor"));
		
		logger.info("Ending of testSendMessageByTutor method");
	}
	
	@Test(priority = 7, description = "Verify Tutor can able to Clear Conversation in  Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to Clear Conversation in Chat Page.") 
	@Story(" Verify Clear Conversation At Tutor End.")
	public void testClearConversationTutorEnd() {
		logger.info("Starting of testClearConversationTutorEnd method");
		
		tutorConversationPage.clickOnClearConversation();
		
		logger.info("Ending of testClearConversationTutorEnd method");
	}
	
	@Test(priority = 8, description = "Verify Tutor can able to Report Conversation in  Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Tutor can able to Report Conversation in  Chat Page.") 
	@Story(" Verify Report Conversation At Tutor End.")
	public void testReportConversationTutorEnd() {
		logger.info("Starting of testReportConversationTutorEnd method");
		
		tutorConversationPage.clickOnReportConversation();
		tutorConversationPage.clickOnBackIcon();
		
		logger.info("Ending of testReportConversationTutorEnd method");
	}

	@Test(priority = 9, description = "Verify Tutor can able to send message in Chat Page")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Tutor can able to send message in Chat Page.") 
	@Story(" Verify Send Message By Student.")
	public void testSendMessageByStudent() {
		logger.info("Starting of testSendMessageByStudent method");
		
		facultyConversationPage.clickOnSpecificTutorMessageCard();
		facultyConversationPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Parent"));
		facultyConversationPage.clickOnBackIcon();
		
		logger.info("Ending of testSendMessageByStudent method");
	}
		
	@Test(priority = 10, description = "Verify Tutor can able to Mute Conversation for a Student Conversation")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to Mute Conversation for a Student Conversation.") 
	@Story(" Verify Mute Conversation At Tutor End.")
	public void testMuteConversationAtTutorEnd(){
		logger.info("Starting of testMuteConversationAtTutorEnd method");
		
		tutorConversationPage.clickOnSpecificFacultyMessageCard();
		tutorConversationPage.clickOnMuteOrUnmuteConversation();
		tutorConversationPage.clickOnBackIcon();
		
		logger.info("Ending of testMuteConversationAtTutorEnd method");
	}
	
	@Test(priority = 11, description = "Validating the Mute Conversation by sending message from Student end")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Validating the Mute Conversation by sending message from Student end.") 
	@Story("Validate Mute Conversation At Tutor End.")
	public void testValidateMuteConversationTutorEnd(){
		logger.info("Starting of testValidateMuteConversationTutorEnd method");
		
		facultyConversationPage.clickOnSpecificTutorMessageCard();
		facultyConversationPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Student.For.Mute.Operation"));
		facultyConversationPage.clickOnBackIcon();
				
		logger.info("Ending of testValidateMuteConversationTutorEnd method");
	}
	
	@Test(priority = 12, description = "Verify Tutor can able to UnMute Conversation for a Student Conversation")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to UnMute Conversation for a Student Conversation.") 
	@Story(" Verify UnMute Conversation At Tutor End.")
	public void testUnMuteConversationAtTutorEnd(){
		logger.info("Starting of testUnMuteConversationAtTutorEnd method");
		
		tutorConversationPage.clickOnSpecificFacultyMessageCard();
		tutorConversationPage.clickOnMuteOrUnmuteConversation();
		//tutorConversationPage.clickOnBackIcon();
		
		
		logger.info("Ending of testUnMuteConversationAtTutorEnd method");
	}
	
	@Test(priority = 13, description = "Validating the UnMute Conversation by sending message from Student end")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Validating the UnMute Conversation by sending message in Student end.") 
	@Story(" Validate UnMute Conversation At Tutor End.")
	public void testValidateUnMuteConversationAtTutorEnd(){
		logger.info("Starting of testValidateUnMuteConversationAtTutorEnd method");
		
		facultyConversationPage.clickOnSpecificTutorMessageCard();
		facultyConversationPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Student.For.UnMute.Operation"));
		//facultyConversationPage.clickOnBackIcon();
		
		logger.info("Ending of testValidateUnMuteConversationAtTutorEnd method");
	}

	
	
	@Test(priority = 18, description = "Verify Tutor can able to send Document in Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:  Verify Tutor can able to send Document in Chat Page.") 
	@Story(" Verify Attach Document File By Tutor.")
	public void testAttachDocumentFileByTutor(){
		logger.info("Starting of testAttachDocumentFileByTutor method");
		
		//tutorToParentConversationPage.clickOnSpecificStudentMessageCard();
		tutorConversationPage.clickOnAttachDocumentFile();
	//	tutorToParentConversationPage.clickOnBackIcon();
		
		logger.info("Ending of testAttachDocumentFileByTutor method");
	}
	
	@Test(priority = 19, description = "Verify Student can able to view Document in  Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:  Verify student can able to view Document in Chat Page.") 
	@Story(" Verify Viewing the Document File By Student.")
	public void testViewDocumentFileByStudent(){
		logger.info("Starting of testViewDocumentFileByStudent method");
		
		facultyConversationPage.clickOnDocumentFile();
		facultyConversationPage.clickOnClearConversation();
		
		logger.info("Ending of testViewDocumentFileByStudent method");
	}
	
	@Test(priority = 20, description = "Verify Student can able to send Document in Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Student can able to send Document in Chat Page.") 
	@Story(" Verify Attach Document File By Student.")
	public void testAttachDocumentFileByStudent(){
		logger.info("Starting of testAttachDocumentFileByStudent method");
		
		//parentToTutorConversationPage.clickOnSpecificTutorMessageCard();
		facultyConversationPage.clickOnAttachDocumentFile();
		//parentToTutorConversationPage.clickOnBackIcon();

		logger.info("Ending of testAttachDocumentFileByStudent method");
	}
	
	@Test(priority = 21, description = "Verify Tutor can able to view Document in Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:  Verify Tutor can able to view Document in Chat Page.") 
	@Story(" Verify Viewing the  Document File By Tutor.")
	public void testViewDocumentFileByTutor(){
		logger.info("Starting of testViewDocumentFileByTutor method");
		
		tutorConversationPage.clickOnDocumentFile();
		tutorConversationPage.clickOnClearConversation();
		
		logger.info("Ending of testViewDocumentFileByTutor method");
	}
	
	@Test(priority = 22, description = "Verify Tutor can able to send Image in Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to send Image in Chat Page.") 
	@Story(" Verify Attach Image File By Tutor.")
	public void testAttachImageFileByTutor(){
		logger.info("Starting of testAttachImageFileByTutor method");
	
	//	tutorToParentConversationPage.clickOnSpecificStudentMessageCard();
		tutorConversationPage.clickOnAttachImageFile();
	//	tutorToParentConversationPage.clickOnBackIcon();

		logger.info("Ending of testAttachImageFileByTutor method");
	}
	
	@Test(priority = 23, description = "Verify student can able to view Image in Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:  Verify student can able to view Image in Chat Page.") 
	@Story(" Verify Viewing the Image File By Student.")
	public void testViewImageFileByStudent(){
		logger.info("Starting of testViewImageFileByStudent method");
		
		facultyConversationPage.clickOnImageFile();
		facultyConversationPage.clickOnClearConversation();
		
		logger.info("Ending of testViewImageFileByStudent method");
	}
	
	@Test(priority = 24, description = "Verify Student can able to send Image File in Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Student can able to send Image File in Chat Page.") 
	@Story(" Verify Attach Image File By Student.")
	public void testAttachImageFileByStudent(){
		logger.info("Starting of testAttachImageFileByStudent method");
		
		//parentToTutorConversationPage.clickOnSpecificTutorMessageCard();
		facultyConversationPage.clickOnAttachImageFile();
		//parentToTutorConversationPage.clickOnBackIcon();
		
		logger.info("Ending of testAttachImageFileByStudent method");
	}
	
	@Test(priority = 25, description = "Verify Tutor can able to view Image in Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:  Verify Tutor can able to view Image in Chat Page.") 
	@Story(" Verify Viewing the Image File By Tutor.")
	public void testViewImageFileByTutor(){
		logger.info("Starting of testViewImageFileByTutor method");
		
		tutorConversationPage.clickOnImageFile();
		tutorConversationPage.clickOnClearConversation();
		
		logger.info("Ending of testViewImageFileByTutor method");
	}
	
	@Test(priority = 26, description = "Verify Tutor can able to send Audio File in Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to send Audio File in Chat Page") 
	@Story(" Verify Attach Audio File By Tutor.")
	public void testAttachAudioFileByTutor(){
		logger.info("Starting of testAttachAudioFileByTutor method");
	
		//tutorToParentConversationPage.clickOnSpecificStudentMessageCard();
		tutorConversationPage.clickOnAudioRecordButton();
	//	tutorToParentConversationPage.clickOnBackIcon();

		logger.info("Ending of testAttachAudioFileByTutor method");
	}
	
	@Test(priority = 27, description = "Verify Student can able to view Audio File in Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:  Verify Tutor can able to view Audio File in Chat Page.") 
	@Story(" Verify Viewing the Audio File By Student.")
	public void testViewAudioFileByStudent(){
		logger.info("Starting of testViewAudioFileByStudent method");
		
		facultyConversationPage.clickOnAudioFile();
		facultyConversationPage.clickOnClearConversation();
		
		logger.info("Ending of testViewAudioFileByStudent method");
	}
	
	@Test(priority = 28, description = "Verify Student can able to send Audio File in Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Student can able to send Audio File in Chat Pagee.") 
	@Story(" Verify Attach Audio File By Student.")
	public void testAttachAudioFileByStudent(){
		logger.info("Starting of testAttachAudioFileByStudent method");
		
		//parentToTutorConversationPage.clickOnSpecificTutorMessageCard();
		facultyConversationPage.clickOnAudioRecordButton();
	//	parentToTutorConversationPage.clickOnBackIcon();

		
		logger.info("Ending of testAttachAudioFileByStudent method");
	}

	@Test(priority = 29, description = "Verify Tutor can able to view Audio File in Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:  Verify Tutor can able to view Audio File in Chat Page.") 
	@Story(" Verify Viewing the Document File By Tutor.")
	public void testViewAudioFileByTutor(){
		logger.info("Starting of testViewAudioFileByTutor method");
		
		tutorConversationPage.clickOnAudioFile();
		tutorConversationPage.clickOnClearConversation();
		
		logger.info("Ending of testViewAudioFileByTutor method");
	}
	
	@Test(priority = 30, description = "Verify Tutor can able to edit an image with some changes like Croping an Image Text on the image and using Drawmarker to an image")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to edit an image with some changes like Croping an Image Text on the image and using Drawmarker to an image.") 
	@Story(" Verify Doodling An Image.")
	public void testDoodlingAnImage(){
		logger.info("Starting of testDoodlingAnImage method");
		
		tutorConversationPage.clickOnAttachImageFile();
		tutorConversationPage.clickOnDoddulingButton();
		
		logger.info("Ending of testDoodlingAnImage method");
	}
	
	@Test(priority = 31, description = "Verify Tutor can able to Resend Doddled Image")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to Resend Doddled Image.") 
	@Story(" Verify ReSending Doodled Image.")
	public void testDoodleForDoodledImage(){
		logger.info("Starting of testDoodleForDoodledImage method");
		
		tutorConversationPage.clickOnDoddulingButton();
		tutorConversationPage.clickOnBackIcon();
		
		logger.info("Ending of testDoodleForDoodledImage method");
	}
	
	@Test(priority = 32, description = "Verify Tutor can able to Mute Conversation .")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to Mute Conversation .") 
	@Story(" Verify Mute Conversation At Student End.")
	public void testMuteConversationAtStudentEnd(){
		logger.info("Starting of testMuteConversationAtStudentEnd method");
		
		facultyConversationPage.clickOnSpecificTutorMessageCard();
		facultyConversationPage.clickOnMuteOrUnmuteConversation();
		facultyConversationPage.clickOnBackIcon();
		
		logger.info("Ending of testMuteConversationAtStudentEnd method");
	}
	
	@Test(priority = 33, description = "Validating the Mute Conversation by sending message from Tutor end")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Validating the Mute Conversation by sending message from Tutor end.") 
	@Story("Validate Mute Conversation.")
	public void testValidateMuteConversationAtStudentEnd(){
		logger.info("Starting of testValidateMuteConversationAtStudentEnd method");
		
		tutorConversationPage.clickOnSpecificFacultyMessageCard();
		tutorConversationPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Tutor.For.Mute.Operation"));
		tutorConversationPage.clickOnBackIcon();
				
		logger.info("Ending of testValidateMuteConversationAtStudentEnd method");
	}
	
	@Test(priority = 34, description = "Verify Tutor can able to UnMute Conversation ")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to UnMute Conversation .") 
	@Story(" Verify UnMute Conversation At Student End.")
	public void testUnMuteConversationAtStudentEnd(){
		logger.info("Starting of testUnMuteConversationAtStudentEnd method");
		
		facultyConversationPage.clickOnSpecificTutorMessageCard();
		facultyConversationPage.clickOnMuteOrUnmuteConversation();
		facultyConversationPage.clickOnBackIcon();
		
		
		logger.info("Ending of testUnMuteConversationAtStudentEnd method");
	}
	
	@Test(priority = 35, description = "Validating the UnMute Conversation by sending message from Tutor end ")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Validating the UnMute Conversation by sending message from Tutor end.") 
	@Story(" Validate UnMute Conversation At Student End.")
	public void testValidateUnMuteConversationAtStudentEnd(){
		logger.info("Starting of testValidateUnMuteConversationAtStudentEnd method");
		
		tutorConversationPage.clickOnSpecificFacultyMessageCard();
		tutorConversationPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Tutor.For.UnMute.Operation"));
		tutorConversationPage.clickOnBackIcon();

		logger.info("Ending of testValidateUnMuteConversationAtStudentEnd method");
	}
	
	@Test(priority = 36, description = "Verify Tutor can able to Chat with the existing user")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Tutor can able to Chat with the existing user.") 
	@Story(" Verify Search For Existing User.")
	public void testSearchForExistingUser(){
		logger.info("Starting of testSearchForExistingUser method");
		
		tutorConversationPage.clickOnSearchUserInChatPage(testDataProp.getProperty("search.FacultyName"));
		tutorConversationPage.clickOnSpecificParentMessageCard();

		logger.info("Ending of testSearchForExistingUser method");
	}
	
	@Test(priority = 37, description = "Verify Tutor can able to copy a message in a chat body")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to copy a message in a chat body .") 
	@Story(" Verify Copy Message.")
	public void testCopyMessage(){
		logger.info("Starting of testCopyMessage method");
		
		tutorConversationPage.clickOnSendTextMessage(testDataProp.getProperty("sample.text"));
		tutorConversationPage.selectMessageToCopy(testDataProp.getProperty("send.copiedText"));

		logger.info("Ending of testCopyMessage method");
	}
	
	@Test(priority = 38, description = "Verify Tutor can able to delete single message in a chat body")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to delete single message in a chat body.") 
	@Story(" Verify Delete Single Message.")
	public void testDeleteSingleMessage(){
		logger.info("Starting of testDeleteSingleMessage method");
		
		tutorConversationPage.selectMessageToDelete();
		tutorConversationPage.clickOnBackIcon();
		tutorConversationPage.clickonClearQuery();

		logger.info("Ending of testDeleteSingleMessage method");
	}
	
	@Test(priority = 39, description = "Verify Student can able to Report Conversation")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Student can able to Report Conversation.") 
	@Story(" Verify Report Conversation Student End .")
	public void testReportConversationStudentEnd(){
		logger.info("Starting of testReportConversationStudentEnd method");
		
		facultyConversationPage.clickOnSpecificTutorMessageCard();
		facultyConversationPage.clickOnReportConversation();

		logger.info("Ending of testReportConversationStudentEnd method");
	}

	@Test(priority = 40, description = "Verify Student can able to Clear Conversation")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Student can able to Clear Conversation\"") 
	@Story(" Verify Clear Conversation Student End.")
	public void testClearConversationStudentEnd(){
		logger.info("Starting of testClearConversationStudentEnd method");
		
		facultyConversationPage.clickOnClearConversation();

		logger.info("Ending of testClearConversationStudentEnd method");
	}
	
	
	@Test(priority = 43, description = "Verify Tutor can able to Delete Conversation")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Tutor can able to Delete Conversation.") 
	@Story(" Verify Delete Conversation.")
	public void testDeleteConversation(){
		logger.info("Starting of testDeleteConversation method");
		
		tutorConversationPage.clickOnSpecificFacultyMessageCard();
		tutorConversationPage.clickOnDeleteConversation();


		logger.info("Ending of testDeleteConversation method");
	}
	
/*
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 1, description = "Click On clickOnInformationIcon  at Tutor Page")
	public void clickOnInformationIconTutorEnd(String deviceName1, String udid1) {
		logger.info("Starting of  method clickOnInformationIcon");

		tutorLoginPage.clickOnInformationIcon();
		
		logger.info("Ending of clickOnInformationIcon method");
	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 2, description = "Click On clickOnInformationIcon at StudentPage")
	public void clickOnInformationIconFacultyEnd(String deviceName2, String udid2) {
		logger.info("Starting of  method clickOnInformationIcon");

		facultyLoginPage.clickOnInformationIcon();
		
		logger.info("Ending of clickOnInformationIcon method");
	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 3, description = "Click On clickOnChangeEvironment at Tutor Page")
	public void clickOnChangeEnvironmentTutorEnd(String deviceName1, String udid1) {
		logger.info("Starting of  method clickOnChanTutorEndgeEnvironment");

		tutorLoginPage.clickOnChangeEnvironment();
		
		logger.info("Ending of clickOnChangeEnvironment method");
	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 4, description = "Click On clickOnChangeEvironment at Student Page")
	public void clickOnChangeEnvironmentFacultyEnd(String deviceName2, String udid2) {
		logger.info("Starting of  method clickOnChanTutorEndgeEnvironment");

		facultyLoginPage.clickOnChangeEnvironment();
		
		logger.info("Ending of clickOnChangeEnvironment method");
	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 5, description = "Set Mobile number atTutor Page")
	public void loginWithMobileNumberTutorEnd(String deviceName1, String udid1) {
		logger.info("Starting of login method");

		tutorLoginPage.setMobileNumber(testDataProp.getProperty("login.chats.tutor.mobile.number"));

		String actualTitle = "Verify your mobile number";
		Assert.assertEquals(actualTitle, expectedAssertionsProp.getProperty("verify.otp.page.title"));

		logger.info("Ending of login method");
	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 6, description = "Set Mobile number at Student Page")
	public void loginWithMobileNumberFacultyEnd(String deviceName2, String udid2) {
		logger.info("Starting of login method");

		facultyLoginPage.setMobileNumber(testDataProp.getProperty("login.chats.faculty.mobile.number"));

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
	public void verifyOTPFacultyEnd(String deviceName2, String udid2) {
		logger.info("Starting of verifyOTP method");

		facultyLoginPage.verifyYourMobileNumberPage(testDataProp.getProperty("login.faculty.otp"));

		String actualTitle = "CLASSPLUS";
		Assert.assertEquals(actualTitle, expectedAssertionsProp.getProperty("dashboard.page.title"));

		logger.info("Ending of verifyOTP method");
	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 9, description = "close popup at Tutor Page")
	public void clickOnCloseTutorEnd(String deviceName1, String udid1) {
		logger.info("Starting of clickOnClose method");

		tutorLoginPage.clickOnCloseButton();

		logger.info("Ending of clickOnClose method");
	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 10, description = "Click on Chats at Tutor Page ")
	public void clickOnChatsTutorEnd(String deviceName1, String udid1) {
		logger.info("Starting of clickOnChats method");

		tutorToFacultyConversationPage.clickOnChatsIcon();

		logger.info("Ending of clickOnChats method");
	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 11, description = "Click On MoreOptionsIcon at Tutor Page")
	public void clickOnMoreOptionsIcon(String deviceName1, String udid1) {
		logger.info("Starting of clickOnMoreOptionsIcon method");

		tutorToFacultyConversationPage.clickOnMoreOptionsIcon();

		logger.info("Ending of clickOnMoreOptionsIcon method");
	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 12, description = "Start Conversation at Tutor Page")
	public void clickOnStartConversation(String deviceName1, String udid1) {
		logger.info("Starting of clickOnStartConversation method");

		tutorToFacultyConversationPage.clickOnStartConversation();

		logger.info("Ending of clickOnStartConversation method");
	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 13, description = "clickOnFiltersIcon at Tutor Page")
	public void clickOnFiltersIcon(String deviceName1, String udid1) {
		logger.info("Starting of clickOnFiltersIcon method");

		tutorToFacultyConversationPage.clickOnFiltersIcon();

		logger.info("Ending of clickOnFiltersIcon method");
	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 14, description = "Search For a Faculty at Tutor Page")
	public void clickOnSearchForFaculty(String deviceName1, String udid1) {
		logger.info("Starting of clickOnSearchForFaculty method");

		tutorToFacultyConversationPage.clickOnSearchForFaculty(testDataProp.getProperty("search.faculty"));

		logger.info("Ending of clickOnSearchForFaculty method");
	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 15, description = "clickOnClearConversation")
	public void clickOnClearConversation(String deviceName1, String udid1) {
		logger.info("Starting of clickOnClearConversation method");

		tutorToFacultyConversationPage.clickOnClearConversation();

		logger.info("Ending of clickOnClearConversation method");
	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 16, description = "clickOnReportConversation")
	public void clickOnReportConversation(String deviceName1, String udid1) {
		logger.info("Starting of clickOnReportConversation method");

		tutorToFacultyConversationPage.clickOnReportConversation();

		logger.info("Ending of clickOnReportConversation method");
	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 17, description = "Send Text Message to Specific Faculty by Pro Tutor")
	public void clickOnSendTextMessageToFaculty(String deviceName1, String udid1) {
		logger.info("Starting of clickOnSendTextMessage method");

		tutorToFacultyConversationPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Tutor"));

		logger.info("Ending of clickOnSendTextMessage method");
	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 18, description = "Back Navigation to Chat Page ")
	public void clickOnBackIconTutorPage(String deviceName1, String udid1) {
		logger.info("Starting of clickOnBackIcon method");

		tutorToFacultyConversationPage.clickOnBackIcon();

		logger.info("Ending of clickOnBackIcon method");
	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 19, description = "Click on Chats at Faculty Page")
	public void clickOnChatsFacultyEnd(String deviceName2, String udid2) {
		logger.info("Starting of clickOnChats method");

		facultyToTutorConversationPage.clickOnChatsIcon();

		logger.info("Ending of clickOnChats method");
	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 20, description = "Click on Tutor Message Card")
	public void clickOnSpecificTutorMessageCard(String deviceName2, String udid2) {
		logger.info("Starting of clickOnSpecificTutorMessageCard method");

		facultyToTutorConversationPage.clickOnSpecificTutorMessageCard();

		logger.info("Ending of clickOnSpecificTutorMessageCard method");
	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 21, description = "Send Text Message to Tutor by Specific Faculty")
	public void clickOnSendTextMessageToTutor(String deviceName2, String udid2) {
		logger.info("Starting of clickOnSendTextMessage method");

		facultyToTutorConversationPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.faculty"));

		logger.info("Ending of clickOnSendTextMessage method");
	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 22, description = "Back Navigation to Chat Page ")
	public void clickOnBackIconStudentPage(String deviceName1, String udid1) {
		logger.info("Starting of clickOnBackIcon method");

		facultyToTutorConversationPage.clickOnBackIcon();

		logger.info("Ending of clickOnBackIcon method");
	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 23, description = "Tutor tries to MuteConversation for Specific Faculty")
	public void clickOnMuteConversation(String deviceName1, String udid1) {
		logger.info("Starting of clickOnMuteOrUnmuteConversation method");

		tutorToFacultyConversationPage.clickOnSpecificStudentMessageCard();
		tutorToFacultyConversationPage.clickOnMuteOrUnmuteConversation();
		tutorToFacultyConversationPage.clickOnBackIcon();
		
		logger.info("Ending of clickOnMuteOrUnmuteConversation method");
	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 24, description = "Click on Tutor Message Card to send message while mute conversation")
	public void clickOnSpecificTutorMessageCard1(String deviceName2, String udid2) {
		logger.info("Starting of clickOnSpecificTutorMessageCard method");

		facultyToTutorConversationPage.clickOnSpecificTutorMessageCard();
		facultyToTutorConversationPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Faculty.For.Mute.Operation"));
		facultyToTutorConversationPage.clickOnBackIcon();

		logger.info("Ending of clickOnSpecificTutorMessageCard method");
	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 25, description = "Tutor tries to UnmuteConversation for Specific Student")
	public void clickOnUnmuteConversation(String deviceName1, String udid1) {
		logger.info("Starting of clickOnMuteOrUnmuteConversation method");

		tutorToFacultyConversationPage.clickOnSpecificStudentMessageCard();
		tutorToFacultyConversationPage.clickOnMuteOrUnmuteConversation();
		tutorToFacultyConversationPage.clickOnBackIcon();
		
		logger.info("Ending of clickOnMuteOrUnmuteConversation method");
	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 27, description = "Click on Tutor Message Card to send message while Unmute conversation")
	public void clickOnSpecificTutorMessageCard2(String deviceName2, String udid2) {
		logger.info("Starting of clickOnSpecificTutorMessageCard method");

		facultyToTutorConversationPage.clickOnSpecificTutorMessageCard();
		facultyToTutorConversationPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Faculty.For.UnMute.Operation"));
		facultyToTutorConversationPage.clickOnBackIcon();

		logger.info("Ending of clickOnSpecificTutorMessageCard method");
	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 26, description = "Tutor tries to Attach Document File to Specific Student")
	public void clickOnAttachDocumentFileToStudent(String deviceName1, String udid1) {
		logger.info("Starting of clickOnAttachDocumentFile method");

		tutorToFacultyConversationPage.clickOnSpecificStudentMessageCard();
		tutorToFacultyConversationPage.clickOnAttachDocumentFile();
		tutorToFacultyConversationPage.clickOnBackIcon();

		logger.info("Ending of clickOnAttachDocumentFile method");
	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 27, description = "Student tries to Attach Document File to Specific Tutor")
	public void clickOnAttachDocumentFileToTutor(String deviceName2, String udid2) {
		logger.info("Starting of clickOnAttachDocumentFile method");

		facultyToTutorConversationPage.clickOnSpecificTutorMessageCard();
		facultyToTutorConversationPage.clickOnAttachDocumentFile();
		facultyToTutorConversationPage.clickOnBackIcon();
		
		logger.info("Ending of clickOnAttachDocumentFile method");
	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 28, description = "Tutor tries to Attach Image File to Specific Student")
	public void clickOnAttachImageFileToStudent(String deviceName1, String udid1) {
		logger.info("Starting of clickOnAttachImageFile method");

		tutorToFacultyConversationPage.clickOnSpecificStudentMessageCard();
		tutorToFacultyConversationPage.clickOnAttachImageFile();
		tutorToFacultyConversationPage.clickOnBackIcon();

		logger.info("Ending of clickOnAttachImageFile method");
	}
 
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 29, description = "Student tries to Attach Image File to Specific Tutor")
	public void clickOnAttachImageFileToTutor(String deviceName1, String udid1) {
		logger.info("Starting of clickOnAttachImageFile method");

		facultyToTutorConversationPage.clickOnSpecificTutorMessageCard();
		facultyToTutorConversationPage.clickOnAttachImageFile();
		facultyToTutorConversationPage.clickOnBackIcon();

		logger.info("Ending of clickOnAttachImageFile method");
	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 30, description = "Tutor tries to Attach Audio File to Specific Student")
	public void clickOnAudioRecordButtonToStudent(String deviceName1, String udid1) {
		logger.info("Starting of clickOnAudioRecordButton method");

		tutorToFacultyConversationPage.clickOnSpecificStudentMessageCard();
		tutorToFacultyConversationPage.clickOnAudioRecordButton();
		tutorToFacultyConversationPage.clickOnBackIcon();
		
		logger.info("Ending of clickOnAudioRecordButton method");
	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 31, description = "Student tries to Attach Audio File to Specific Tutor")
	public void clickOnAudioRecordButtonToTutor(String deviceName2, String udid2) {
		logger.info("Starting of clickOnAudioRecordButton method");
	
		facultyToTutorConversationPage.clickOnSpecificTutorMessageCard();
		facultyToTutorConversationPage.clickOnAudioRecordButton();
		facultyToTutorConversationPage.clickOnBackIcon();

		logger.info("Ending of clickOnAudioRecordButton method");
	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 32, description = "Tutor tries to Cancel Button in Attach Icon")
	public void clickOnCancelButtonAtStudentPage(String deviceName1, String udid1) {
		logger.info("Starting of clickOnCancelButton method");
		
		tutorToFacultyConversationPage.clickOnSpecificStudentMessageCard();
		tutorToFacultyConversationPage.clickOnCancelButton();
		tutorToFacultyConversationPage.clickOnBackIcon();
		
		logger.info("Ending of clickOnCancelButton method");
	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 33, description = "Student tries to Cancel Button in Attach Icon")
	public void clickOnCancelButtonToTutor(String deviceName2, String udid2) {
		logger.info("Starting of clickOnCancelButton method");

		facultyToTutorConversationPage.clickOnSpecificTutorMessageCard();
		facultyToTutorConversationPage.clickOnCancelButton();
		facultyToTutorConversationPage.clickOnBackIcon();

		logger.info("Ending of clickOnCancelButton method");
	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 34, description = "Student tries to MuteConversation for Specific Tutor")
	public void clickOnMuteConversationStudentEnd(String deviceName2, String udid2) {
		logger.info("Starting of clickOnMuteOrUnmuteConversation method");

		facultyToTutorConversationPage.clickOnSpecificTutorMessageCard();
		facultyToTutorConversationPage.clickOnMuteOrUnmuteConversation();
		facultyToTutorConversationPage.clickOnBackIcon();
		
		logger.info("Ending of clickOnMuteOrUnmuteConversation method");
	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 35, description = "Click on Student Message Card to send message while mute conversation by Tutor")
	public void clickOnSpecificTutorMessageCard5(String deviceName1, String udid1) {
		logger.info("Starting of clickOnSpecificTutorMessageCard method");

		tutorToFacultyConversationPage.clickOnSpecificStudentMessageCard();
		tutorToFacultyConversationPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Tutor.For.Mute.Operation"));
		tutorToFacultyConversationPage.clickOnBackIcon();

		logger.info("Ending of clickOnSpecificTutorMessageCard method");
	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 36, description = "Student tries to UnmuteConversation for Specific Tutor")
	public void clickOnUnmuteConversationStudentEnd(String deviceName2, String udid2) {
		logger.info("Starting of clickOnMuteOrUnmuteConversation method");

		facultyToTutorConversationPage.clickOnSpecificTutorMessageCard();
		facultyToTutorConversationPage.clickOnMuteOrUnmuteConversation();
		facultyToTutorConversationPage.clickOnBackIcon();
		
		logger.info("Ending of clickOnMuteOrUnmuteConversation method");
	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 37, description = "Click on Student Message Card to send message while Unmute conversation by Tutor")
	public void clickOnSpecificTutorMessageCard6(String deviceName1, String udid1) {
		logger.info("Starting of clickOnSpecificTutorMessageCard method");

		tutorToFacultyConversationPage.clickOnSpecificStudentMessageCard();
		tutorToFacultyConversationPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Tutor.For.UnMute.Operation"));
		tutorToFacultyConversationPage.clickOnBackIcon();

		logger.info("Ending of clickOnSpecificTutorMessageCard method");
	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 38, description = "clickO n ReportConversation at Student End")
	public void clickOnReportConversationStudentEnd(String deviceName2, String udid2) {
		logger.info("Starting of clickOnReportConversation method");

		facultyToTutorConversationPage.clickOnSpecificTutorMessageCard();
		facultyToTutorConversationPage.clickOnReportConversation();

		logger.info("Ending of clickOnReportConversation method");
	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 39, description = "click On Clea rConversation at Student End")
	public void clickOnClearConversationStudentEnd(String deviceName2, String udid2) {
		logger.info("Starting of clickOnClearConversation method");

		facultyToTutorConversationPage.clickOnClearConversation();

		logger.info("Ending of clickOnClearConversation method");
	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 40, description = "Tutor tries to Delete Student Conversation")
	public void clickOnDeleteConversation(String deviceName1, String udid1) {
		logger.info("Starting of clickOnDeleteConversation method");

		tutorToFacultyConversationPage.clickOnSpecificStudentMessageCard();
		tutorToFacultyConversationPage.clickOnDeleteConversation();

		logger.info("Ending of clickOnDeleteConversation method");
	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 41, description = "Student tries to cofirm by clicking ok button")
	public void clickOnDeleteConversationStudentEnd(String deviceName2, String udid2) {
		logger.info("Starting of clickOnDeleteConversationStudentEnd method");

		facultyToTutorConversationPage.clickOnDeleteConversationStudentEnd();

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
}
