package com.classplusapp.mobile.chat.tests.tutor;

import org.apache.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import com.classplusapp.mobile.chat.pages.faculty.FacultyConversationPage;
import com.classplusapp.mobile.chat.pages.login.LoginPage;
import com.classplusapp.mobile.chat.pages.tutor.TutorConversationPage;
import com.classplusapp.mobile.chat.tests.login.BaseMobileAutomationTest;
import com.classplusapp.vo.MobileConfigurationVO;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;

@Epic("Chats - Start a Conversation")
@Feature("Tutor to Faculty Conversation")
public class BiDirectionalTutorToFacultyConversationTest extends BaseMobileAutomationTest {
	public static final Logger logger = Logger.getLogger(BiDirectionalTutorToStudentConversationTest.class.getName());

	private LoginPage tutorLoginPage, facultyLoginPage = null;
	private TutorConversationPage tutorConversationPage = null;
	private FacultyConversationPage facultyConversationPage = null;

	@BeforeClass
	@Parameters({ "deviceName1", "udid1", "platformName1", "platformVersion1", "deviceName2", "udid2", "platformName2",
			"platformVersion2" })
	public void initTutorToFacultyConversationClass(String deviceName1, String udid1, String platformName1,
			String platformVersion1, String deviceName2, String udid2, String platformName2, String platformVersion2)
			throws Exception {
		logger.info(
				"Starting of initTutorToFacultyConversationClass method in BiDirectionalTutorToFacultyConversationTest");

		MobileConfigurationVO mobileConfigurationVO1 = new MobileConfigurationVO(deviceName1, udid1, platformName1,
				platformVersion1);
		MobileConfigurationVO mobileConfigurationVO2 = new MobileConfigurationVO(deviceName2, udid2, platformName2,
				platformVersion2);

		this.initMobileDriver(mobileConfigurationVO1);
		this.initMobileDriver(mobileConfigurationVO2);

		this.tutorLoginPage = new LoginPage(this.getMobileDriver(udid1));
		this.facultyLoginPage = new LoginPage(this.getMobileDriver(udid2));
		this.tutorConversationPage = new TutorConversationPage(this.getMobileDriver(udid1));
		this.facultyConversationPage = new FacultyConversationPage(this.getMobileDriver(udid2));

		logger.info(
				"Ending of initTutorToFacultyConversationClass method in BiDirectionalTutorToFacultyConversationTest");
	}

	@Test(priority = 1, description = "Verify Change Environment in CLP-Staging")
	@Severity(SeverityLevel.BLOCKER)
	@Description("Test Description: Verify Change Environment in CLP-Staging")
	@Story("Verify Change Environment in CLP-Staging.")
	public void testChangeEnvironment() {
		logger.info("Starting of testChangeEnvironment method ");

		try {

			tutorLoginPage.clickOnImgInfo();

			// Assertion for 1-clp.staging Page Title
			String lblClpStaging = tutorLoginPage.assertChangeEnvironment();
			Assert.assertEquals(lblClpStaging, expectedAssertionsProp.getProperty("1-clp.staging"));

			facultyLoginPage.clickOnImgInfo();

			// Assertion for 1-clp.staging Page Title
			String lblClpStaging1 = tutorLoginPage.assertChangeEnvironment();
			Assert.assertEquals(lblClpStaging1, expectedAssertionsProp.getProperty("1-clp.staging"));

			tutorLoginPage.clickOnChangeEnvironmentButton();

			// Assertion for LoginOrSignUp Page Title
			String lblLoginOrSignUp = tutorLoginPage.assertLoginOrSignUp();
			Assert.assertEquals(lblLoginOrSignUp, expectedAssertionsProp.getProperty("login.or.signup"));

			facultyLoginPage.clickOnChangeEnvironmentButton();

			// Assertion for LoginOrSignUp Page Title
			String lblLoginOrSignUp1 = tutorLoginPage.assertLoginOrSignUp();
			Assert.assertEquals(lblLoginOrSignUp1, expectedAssertionsProp.getProperty("login.or.signup"));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Change Environment: " + e.getMessage());
			logger.error("Error occured while testing Change Environment", e);
		}

		logger.info("Ending of testChangeEnvironment method");
	}

	@Parameters({ "tutorNumber", "studentNumber" })
	@Test(priority = 2, description = "Verify Login With Valid Number in Login or SignUp")
	@Severity(SeverityLevel.BLOCKER)
	@Description("Test Description: Verify Login With Valid Number in Login or SignUp")
	@Story("Verify Login With Valid Number in Login or SignUp")
	public void testLoginWithValidNumber(String tutorNumber, String studentNumber) {
		logger.info("Starting of testLoginWithValidNumber method");

		try {
			tutorLoginPage.setMobileNumber(tutorNumber);

			// Assertion for Verify Your Mobile Number Page Title
			String lblverifyNumber = tutorLoginPage.assertVerifyYourMobileNumber();
			Assert.assertEquals(lblverifyNumber, expectedAssertionsProp.getProperty("verify.your.mobilenumber"));

			facultyLoginPage.setMobileNumber(studentNumber);

			// Assertion for Verify Your Mobile Number Page Title
			String lblverifyNumber1 = tutorLoginPage.assertVerifyYourMobileNumber();
			Assert.assertEquals(lblverifyNumber1, expectedAssertionsProp.getProperty("verify.your.mobilenumber"));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Login With Valid Number: " + e.getMessage());
			logger.error("Error occured while testing Login With Valid Number", e);
		}

		logger.info("Ending of testLoginWithValidNumber method");
	}

	@Parameters({ "otp" })
	@Test(priority = 3, description = "Verify OTP")
	@Severity(SeverityLevel.BLOCKER)
	@Description("Test Description: Verify OTP")
	@Story("Verify OTP")
	public void testVerifyOTP(String otp) {
		logger.info("Starting of testOTPVerify method");

		try {
			tutorLoginPage.setOTP(otp);

			// Assertion for CongratesInfo PopUp Page Info
			String lblCongratesInfoPopUp = tutorLoginPage.assertCongratesPopup();
			Assert.assertEquals(lblCongratesInfoPopUp, expectedAssertionsProp.getProperty("congratesInfo.popup"));

			tutorLoginPage.clickOnCloseButton();

			// Assertion for btnClose in PopUp Page Info
			String btnClose1 = tutorLoginPage.assertCloseButton();
			Assert.assertEquals(btnClose1, expectedAssertionsProp.getProperty("homePage.title"));

			facultyLoginPage.setOTP(otp);

			// Assertion for btnClose in PopUp Page Info
			String btnClose = tutorLoginPage.assertCloseButton();
			Assert.assertEquals(btnClose, expectedAssertionsProp.getProperty("homePage.title"));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Verify OTP: " + e.getMessage());
			logger.error("Error occured while testing Verify OTP", e);
		}

		logger.info("Ending of testOTPVerify method");
	}

	@Test(priority = 4, description = "Verify Chats in Home Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Chats in Home Page")
	@Story("Verify Chats in Home Page")
	public void testBottomNavigationChats() {
		logger.info("Starting of testBottomNavigationChats method");

		try {

			tutorConversationPage.clickOnChatsTab();

			// Assertion for label Chats in Home Page
			String lblChats = tutorConversationPage.assertChatsButton();
			Assert.assertEquals(lblChats, expectedAssertionsProp.getProperty("bottomNavigation.lblChats"));

			facultyConversationPage.clickOnChatsIcon();

			// Assertion for label Chats in Home Page
			// String lblChats1=parentConversationPage.assertChatsButton();
			// Assert.assertEquals(lblChats1,expectedAssertionsProp.getProperty("bottomNavigation.lblChats"));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Bottom Navigation Chats: " + e.getMessage());
			logger.error("Error occured while testing Bottom Navigation Chats", e);
		}

		logger.info("Ending of testBottomNavigationChats method");
	}

	@Test(priority = 5, description = "Verify Start a Conversation in More Options")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Start a Conversation in More Options")
	@Story("Verify Start a Conversation")
	public void testStartConversationt() {
		logger.info("Starting of testStartConversationt method");

		try {

			tutorConversationPage.clickOnMoreOptionsFAB();
			tutorConversationPage.clickOnStartConversation();

			// Assertion for label Chats in Home Page
			// String lblStartConversation=tutorConversationPage.assertStartConversation();
			// Assert.assertEquals(lblStartConversation,expectedAssertionsProp.getProperty("bottomNavigation.lblChats.startConversation"));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Start Conversationt: " + e.getMessage());
			logger.error("Error occured while testing Start Conversationt", e);
		}

		logger.info("Ending of testStartConversationt method");
	}

	@Test(priority = 6, description = "Verify Tutor can able to send message in Chat Page")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Tutor can able to send message in Chat Page")
	@Story("Verify Send Message By Tutor")
	public void testSendMessageByTutor() {
		logger.info("Starting of testSendMessageByTutor method");

		try {
			tutorConversationPage.clickOnFiltersIcon();
			tutorConversationPage.chkSelectFacultyRecipient();
			tutorConversationPage.setSearchForFaculty(testDataProp.getProperty("search.faculty"));
			tutorConversationPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Tutor"));
		} catch (Exception e) {
			Assert.fail("Exception occured while testing Send Message By Tutor: " + e.getMessage());
			logger.error("Error occured while testing Send Message By Tutor", e);
		}

		logger.info("Ending of testSendMessageByTutor method");
	}

	@Test(priority = 7, description = "Verify Tutor can able to Clear Conversation in  Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to Clear Conversation in Chat Page")
	@Story("Verify Clear Conversation At Tutor End")
	public void testClearConversationTutorEnd() {
		logger.info("Starting of testClearConversationTutorEnd method");

		try {
			tutorConversationPage.clickOnClearConversation();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Clear Conversation Tutor End: " + e.getMessage());
			logger.error("Error occured while testing Clear Conversation Tutor End", e);
		}

		logger.info("Ending of testClearConversationTutorEnd method");
	}

	@Test(priority = 8, description = "Verify Tutor can able to Report Conversation in  Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Tutor can able to Report Conversation in  Chat Page")
	@Story("Verify Report Conversation At Tutor End")
	public void testReportConversationTutorEnd() {
		logger.info("Starting of testReportConversationTutorEnd method");

		try {
			tutorConversationPage.clickOnReportConversation();
			tutorConversationPage.clickOnBtnBack();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Report Conversation Tutor End: " + e.getMessage());
			logger.error("Error occured while testing Report Conversation Tutor End", e);
		}

		logger.info("Ending of testReportConversationTutorEnd method");
	}

	@Test(priority = 9, description = "Verify Faculty can able to send message in Chat Page")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Faculty can able to send message in Chat Page")
	@Story("Verify Send Message By Faculty")
	public void testSendMessageByFacultyt() {
		logger.info("Starting of testSendMessageByStudent method");

		try {
			facultyConversationPage.clickOnSpecificTutorMessageCard();
			facultyConversationPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Parent"));
			facultyConversationPage.clickOnBackIcon();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Send Message By Faculty: " + e.getMessage());
			logger.error("Error occured while testing test Send Message By Faculty", e);
		}

		logger.info("Ending of testSendMessageByStudent method");
	}

	@Test(priority = 10, description = "Verify Tutor can able to Mute Conversation for a Faculty Conversation")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to Mute Conversation for a Faculty Conversation")
	@Story("Verify Mute Conversation At Tutor End")
	public void testMuteConversationAtTutorEnd() {
		logger.info("Starting of testMuteConversationAtTutorEnd method");

		try {
			tutorConversationPage.clickOnSpecificFacultyMessageCard();
			tutorConversationPage.clickOnMuteOrUnmuteConversation();
			tutorConversationPage.clickOnBtnBack();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Mute Conversation At Tutor End: " + e.getMessage());
			logger.error("Error occured while testing Mute Conversation At Tutor End", e);
		}

		logger.info("Ending of testMuteConversationAtTutorEnd method");
	}

	@Test(priority = 11, description = "Validating the Mute Conversation by sending message from Faculty end")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Validating the Mute Conversation by sending message from Faculty end")
	@Story("Validate Mute Conversation At Tutor End")
	public void testValidateMuteConversationTutorEnd() {
		logger.info("Starting of testValidateMuteConversationTutorEnd method");
		try {
			facultyConversationPage.clickOnSpecificTutorMessageCard();
			facultyConversationPage.clickOnSendTextMessage(
					testDataProp.getProperty("send.Text.Message.by.Student.For.Mute.Operation"));
			facultyConversationPage.clickOnBackIcon();
		} catch (Exception e) {
			Assert.fail("Exception occured while testing Validate Mute Conversation Tutor End : " + e.getMessage());
			logger.error("Error occured while testing Validate Mute Conversation Tutor End", e);
		}

		logger.info("Ending of testValidateMuteConversationTutorEnd method");
	}

	@Test(priority = 12, description = "Verify Tutor can able to UnMute Conversation for a Faculty Conversation")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to UnMute Conversation for a Faculty Conversation")
	@Story("Verify UnMute Conversation At Tutor End")
	public void testUnMuteConversationAtTutorEnd() {
		logger.info("Starting of testUnMuteConversationAtTutorEnd method");

		try {
			tutorConversationPage.clickOnSpecificFacultyMessageCard();
			tutorConversationPage.clickOnMuteOrUnmuteConversation();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing UnMute Conversation At Tutor End: " + e.getMessage());
			logger.error("Error occured while testing UnMute Conversation At Tutor End", e);
		}

		logger.info("Ending of testUnMuteConversationAtTutorEnd method");
	}

	@Test(priority = 13, description = "Validating the UnMute Conversation by sending message from Student end")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Validating the UnMute Conversation by sending message in Student end")
	@Story("Validate UnMute Conversation At Tutor End")
	public void testValidateUnMuteConversationAtTutorEnd() {
		logger.info("Starting of testValidateUnMuteConversationAtTutorEnd method");

		try {
			facultyConversationPage.clickOnSpecificTutorMessageCard();
			facultyConversationPage.clickOnSendTextMessage(
					testDataProp.getProperty("send.Text.Message.by.Student.For.UnMute.Operation"));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Validate UnMute Conversation At Tutor End: " + e.getMessage());
			logger.error("Error occured while testing Validate UnMute Conversation At Tutor End", e);
		}

		logger.info("Ending of testValidateUnMuteConversationAtTutorEnd method");
	}

	@Test(priority = 18, description = "Verify Tutor can able to send Document in Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:  Verify Tutor can able to send Document in Chat Page")
	@Story("Verify Attach Document File By Tutor")
	public void testAttachDocumentFileByTutor() {
		logger.info("Starting of testAttachDocumentFileByTutor method");

		try {
			tutorConversationPage.clickOnAttachDocumentFile();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Attach Document File By Tutor: " + e.getMessage());
			logger.error("Error occured while testing Attach Document File By Tutor", e);
		}

		logger.info("Ending of testAttachDocumentFileByTutor method");
	}

	@Test(priority = 19, description = "Verify Student can able to view Document in  Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:  Verify student can able to view Document in Chat Page")
	@Story("Verify Viewing the Document File By Student.")
	public void testViewDocumentFileByFaculty() {
		logger.info("Starting of testViewDocumentFileByStudent method");

		try {
			facultyConversationPage.clickOnDocumentFile();
			facultyConversationPage.clickOnClearConversation();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing View Document File By Faculty: " + e.getMessage());
			logger.error("Error occured while testing View Document File By Faculty", e);
		}

		logger.info("Ending of testViewDocumentFileByStudent method");
	}

	@Test(priority = 20, description = "Verify Student can able to send Document in Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Student can able to send Document in Chat Page")
	@Story("Verify Attach Document File By Student")
	public void testAttachDocumentFileByFaculty() {
		logger.info("Starting of testAttachDocumentFileByStudent method");

		try {
			facultyConversationPage.clickOnAttachDocumentFile();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Attach Document File By Faculty : " + e.getMessage());
			logger.error("Error occured while testing Attach Document File By Faculty", e);
		}

		logger.info("Ending of testAttachDocumentFileByStudent method");
	}

	@Test(priority = 21, description = "Verify Tutor can able to view Document in Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:  Verify Tutor can able to view Document in Chat Page")
	@Story("Verify Viewing the  Document File By Tutor")
	public void testViewDocumentFileByTutor() {
		logger.info("Starting of testViewDocumentFileByTutor method");

		try {
			tutorConversationPage.clickOnViewDocumentFile();
			tutorConversationPage.clickOnClearConversation();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing View Document File By Tutor: " + e.getMessage());
			logger.error("Error occured while testing View Document File By TutorP", e);
		}

		logger.info("Ending of testViewDocumentFileByTutor method");
	}

	@Test(priority = 22, description = "Verify Tutor can able to send Image in Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to send Image in Chat Page")
	@Story("Verify Attach Image File By Tutor")
	public void testAttachImageFileByTutor() {
		logger.info("Starting of testAttachImageFileByTutor method");

		try {
			tutorConversationPage.clickOnAttachImageFile();
		
		} catch (Exception e) {
			Assert.fail("Exception occured while testing Attach Image File By Tutor: " + e.getMessage());
			logger.error("Error occured while testing Attach Image File By Tutor", e);
		}

		logger.info("Ending of testAttachImageFileByTutor method");
	}

	@Test(priority = 23, description = "Verify Faculty can able to view Image in Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:  Verify Faculty can able to view Image in Chat Page")
	@Story("Verify Viewing the Image File By Faculty")
	public void testViewImageFileByFaculty() {
		logger.info("Starting of testViewImageFileByStudent method");

		try {
			facultyConversationPage.clickOnImageFile();
			facultyConversationPage.clickOnClearConversation();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing View Image File By Faculty:" + e.getMessage());
			logger.error("Error occured while testing View Image File By Faculty", e);
		}

		logger.info("Ending of testViewImageFileByStudent method");
	}

	@Test(priority = 24, description = "Verify Student can able to send Image File in Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Student can able to send Image File in Chat Page")
	@Story("Verify Attach Image File By Student")
	public void testAttachImageFileByFaculty() {
		logger.info("Starting of testAttachImageFileByStudent method");
		try {
			facultyConversationPage.clickOnAttachImageFile();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Attach Image File By Faculty: " + e.getMessage());
			logger.error("Error occured while testing Attach Image File By Faculty", e);
		}

		logger.info("Ending of testAttachImageFileByStudent method");
	}

	@Test(priority = 25, description = "Verify Tutor can able to view Image in Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to view Image in Chat Page")
	@Story("Verify Viewing the Image File By Tutor")
	public void testViewImageFileByTutor() {
		logger.info("Starting of testViewImageFileByTutor method");

		try {
			tutorConversationPage.clickOnViewImageFile();
			tutorConversationPage.clickOnClearConversation();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing testViewImageFileByTutor: " + e.getMessage());
			logger.error("Error occured while testing View Image File By Tutor", e);
		}

		logger.info("Ending of testViewImageFileByTutor method");
	}

	@Test(priority = 26, description = "Verify Tutor can able to send Audio File in Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to send Audio File in Chat Page")
	@Story("Verify Attach Audio File By Tutor")
	public void testAttachAudioFileByTutor() {
		logger.info("Starting of testAttachAudioFileByTutor method");

		try {
			tutorConversationPage.clickOnAudioRecordButton();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Attach Audio File By Tutor: " + e.getMessage());
			logger.error("Error occured while testing Attach Audio File By Tutor", e);
		}

		logger.info("Ending of testAttachAudioFileByTutor method");
	}

	@Test(priority = 27, description = "Verify Student can able to view Audio File in Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:  Verify Tutor can able to view Audio File in Chat Page")
	@Story("Verify Viewing the Audio File By Student")
	public void testViewAudioFileByStudent() {
		logger.info("Starting of testViewAudioFileByStudent method");

		try {
			facultyConversationPage.clickOnAudioFile();
			facultyConversationPage.clickOnClearConversation();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Attach Audio File By Tutor: " + e.getMessage());
			logger.error("Error occured while testing Attach Audio File By Tutor", e);
		}

		logger.info("Ending of testViewAudioFileByStudent method");
	}

	@Test(priority = 28, description = "Verify Faculty can able to send Audio File in Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Faculty can able to send Audio File in Chat Pagee")
	@Story("Verify Attach Audio File By Faculty")
	public void testAttachAudioFileByFaculty() {
		logger.info("Starting of testAttachAudioFileByStudent method");

		try {

			facultyConversationPage.clickOnAudioRecordButton();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Attach Audio File By Faculty: " + e.getMessage());
			logger.error("Error occured while testing Attach Audio File By Faculty", e);
		}

		logger.info("Ending of testAttachAudioFileByStudent method");
	}

	@Test(priority = 29, description = "Verify Tutor can able to view Audio File in Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:  Verify Tutor can able to view Audio File in Chat Page")
	@Story("Verify Viewing the Document File By Tutor")
	public void testViewAudioFileByTutor() {
		logger.info("Starting of testViewAudioFileByTutor method");

		try {
			tutorConversationPage.clickOnViewAudioFile();
			tutorConversationPage.clickOnClearConversation();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing View Audio File By Tutor: " + e.getMessage());
			logger.error("Error occured while testing View Audio File By Tutor", e);
		}

		logger.info("Ending of testViewAudioFileByTutor method");
	}

	@Test(priority = 30, description = "Verify Tutor can able to edit an image with some changes like Croping an Image Text on the image and using Drawmarker to an image")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to edit an image with some changes like Croping an Image Text on the image and using Drawmarker to an image")
	@Story("Verify Doodling An Image.")
	public void testDoodlingAnImage() {
		logger.info("Starting of testDoodlingAnImage method");

		try {
			tutorConversationPage.clickOnAttachImageFile();
			tutorConversationPage.clickOnDoddulingButton();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Doodling An Image : " + e.getMessage());
			logger.error("Error occured while testing Doodling An Image", e);
		}

		logger.info("Ending of testDoodlingAnImage method");
	}

	@Test(priority = 31, description = "Verify Tutor can able to Resend Doddled Image")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to Resend Doddled Image")
	@Story("Verify ReSending Doodled Image")
	public void testDoodleForDoodledImage() {
		logger.info("Starting of testDoodleForDoodledImage method");

		try {
			tutorConversationPage.clickOnDoddulingButton();
			tutorConversationPage.clickOnBtnBack();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Doodle For Doodled Image: " + e.getMessage());
			logger.error("Error occured while testing Doodle For Doodled Image", e);
		}

		logger.info("Ending of testDoodleForDoodledImage method");
	}

	@Test(priority = 32, description = "Verify Faculty can able to Mute Conversation")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Faculty can able to Mute Conversation")
	@Story("Verify Mute Conversation At Faculty End")
	public void testMuteConversationAtFacultyEnd() {
		logger.info("Starting of testMuteConversationAtStudentEnd method");

		try {
			facultyConversationPage.clickOnSpecificTutorMessageCard();
			facultyConversationPage.clickOnMuteOrUnmuteConversation();
			facultyConversationPage.clickOnBackIcon();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Mute Conversation At Faculty End: " + e.getMessage());
			logger.error("Error occured while testing MuteConversation At Faculty End", e);
		}

		logger.info("Ending of testMuteConversationAtStudentEnd method");
	}

	@Test(priority = 33, description = "Validating the Mute Conversation by sending message from Tutor end")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Validating the Mute Conversation by sending message from Tutor end")
	@Story("Validate Mute Conversation")
	public void testValidateMuteConversationAtTutorEnd() {
		logger.info("Starting of testValidateMuteConversationAtStudentEnd method");

		try {
			tutorConversationPage.clickOnSpecificFacultyMessageCard();
			tutorConversationPage
					.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Tutor.For.Mute.Operation"));
			tutorConversationPage.clickOnBtnBack();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Validate Mute Conversation At Tutor End: " + e.getMessage());
			logger.error("Error occured while testing Validate Mute Conversation At Tutor End", e);
		}

		logger.info("Ending of testValidateMuteConversationAtStudentEnd method");
	}

	@Test(priority = 34, description = "Verify Faculty can able to UnMute Conversation ")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Faculty can able to UnMute Conversation")
	@Story("Verify UnMute Conversation At Faculty End")
	public void testUnMuteConversationAtFacultyEnd() {
		logger.info("Starting of testUnMuteConversationAtStudentEnd method");

		try {
			facultyConversationPage.clickOnSpecificTutorMessageCard();
			facultyConversationPage.clickOnMuteOrUnmuteConversation();
			facultyConversationPage.clickOnBackIcon();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing UnMute Conversation At Faculty End: " + e.getMessage());
			logger.error("Error occured while testing UnMute Conversation At Faculty End", e);
		}

		logger.info("Ending of testUnMuteConversationAtStudentEnd method");
	}

	@Test(priority = 35, description = "Validating the UnMute Conversation by sending message from Tutor end")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Validating the UnMute Conversation by sending message from Tutor end")
	@Story("Validate UnMute Conversation At Faculty End")
	public void testValidateUnMuteConversationAtFacultyEnd() {
		logger.info("Starting of testValidateUnMuteConversationAtStudentEnd method");

		try {
			tutorConversationPage.clickOnSpecificFacultyMessageCard();
			tutorConversationPage.clickOnSendTextMessage(
					testDataProp.getProperty("send.Text.Message.by.Tutor.For.UnMute.Operation"));
			tutorConversationPage.clickOnBtnBack();

		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing Validate UnMute Conversation At Faculty End: " + e.getMessage());
			logger.error("Error occured while testing Validate UnMute Conversation At Faculty End", e);
		}

		logger.info("Ending of testValidateUnMuteConversationAtStudentEnd method");
	}

	@Test(priority = 36, description = "Verify Tutor can able to Chat with the existing user")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Tutor can able to Chat with the existing user")
	@Story("Verify Search For Existing User.")
	public void testSearchForExistingUser() {
		logger.info("Starting of testSearchForExistingUser method");

		try {
			tutorConversationPage.clickOnSearchUserInChatPage(testDataProp.getProperty("search.FacultyName"));
			tutorConversationPage.clickOnSpecificParentMessageCard();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Search For Existing User: " + e.getMessage());
			logger.error("Error occured while testing Search For Existing User", e);
		}

		logger.info("Ending of testSearchForExistingUser method");
	}

	@Test(priority = 37, description = "Verify Tutor can able to copy a message in a chat body")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to copy a message in a chat body")
	@Story("Verify Copy Message.")
	public void testCopyMessage() {
		logger.info("Starting of testCopyMessage method");

		try {
			tutorConversationPage.clickOnSendTextMessage(testDataProp.getProperty("sample.text"));
			tutorConversationPage.selectMessageToCopy(testDataProp.getProperty("send.copiedText"));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Copy Message:" + e.getMessage());
			logger.error("Error occured while testing Copy Message", e);
		}

		logger.info("Ending of testCopyMessage method");
	}

	@Test(priority = 38, description = "Verify Tutor can able to delete single message in a chat body")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to delete single message in a chat body")
	@Story("Verify Delete Single Message.")
	public void testDeleteSingleMessage() {
		logger.info("Starting of testDeleteSingleMessage method");

		try {
			tutorConversationPage.selectMessageToDelete();
			tutorConversationPage.clickOnBtnBack();
			tutorConversationPage.clickonClearQuery();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Delete Single Message: " + e.getMessage());
			logger.error("Error occured while testing Delete Single Message", e);
		}

		logger.info("Ending of testDeleteSingleMessage method");
	}

	@Test(priority = 39, description = "Verify Faculty can able to Report Conversation")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Faculty can able to Report Conversation")
	@Story("Verify Report Conversation Faculty End .")
	public void testReportConversationFacultyEnd() {
		logger.info("Starting of testReportConversationStudentEnd method");

		try {
			facultyConversationPage.clickOnSpecificTutorMessageCard();
			facultyConversationPage.clickOnReportConversation();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Report Conversation Faculty End: " + e.getMessage());
			logger.error("Error occured while testing Report Conversation Faculty End", e);
		}

		logger.info("Ending of testReportConversationStudentEnd method");
	}

	@Test(priority = 40, description = "Verify Faculty can able to Clear Conversation")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Faculty can able to Clear Conversation")
	@Story("Verify Clear Conversation Student End.")
	public void testClearConversationFacultyEnd() {
		logger.info("Starting of testClearConversationStudentEnd method");

		try {
			facultyConversationPage.clickOnClearConversation();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Clear Conversation Faculty End: " + e.getMessage());
			logger.error("Error occured while testing Clear Conversation Faculty End", e);
		}

		logger.info("Ending of testClearConversationStudentEnd method");
	}

	@Test(priority = 43, description = "Verify Tutor can able to Delete Conversation")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Tutor can able to Delete Conversation")
	@Story(" Verify Delete Conversation.")
	public void testDeleteConversation() {
		logger.info("Starting of testDeleteConversation method");

		try {
			tutorConversationPage.clickOnSpecificFacultyMessageCard();
			tutorConversationPage.clickOnDeleteConversation();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Delete Conversation: " + e.getMessage());
			logger.error("Error occured while testing test Delete Conversation", e);
		}

		logger.info("Ending of testDeleteConversation method");
	}

	@AfterClass
	@Parameters({ "udid1", "udid2" })
	public void quitDriver(String udid1, String udid2) {
		logger.info("Starting of quitDriver method in BiDirectionalTutorToFacultyConversationTest");

		try {
			quitMobileDriver(udid1);
			quitMobileDriver(udid2);
		} catch (Exception e) {
			logger.error("Error occured while quitDriver", e);
		}

		logger.info("Starting of quitDriver method in BiDirectionalTutorToFacultyConversationTest");
	}

}
