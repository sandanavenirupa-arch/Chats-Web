package com.classplusapp.mobile.chat.tests.tutor;

import org.apache.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import com.classplusapp.mobile.chat.pages.login.LoginPage;
import com.classplusapp.mobile.chat.pages.parent.ParentConversationPage;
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
@Feature("Tutor to Parent Conversation")
public class BiDirectionalTutorToParentConversationTest extends BaseMobileAutomationTest {
	public static final Logger logger = Logger.getLogger(BiDirectionalTutorToParentConversationTest.class.getName());

	private TutorConversationPage tutorConversationPage = null;
	private ParentConversationPage parentConversationPage = null;
	private LoginPage tutorLoginPage, parentLoginPage = null;

	@BeforeClass
	@Parameters({ "deviceName1", "udid1", "platformName1", "platformVersion1", "deviceName2", "udid2", "platformName2",
			"platformVersion2" })
	public void initTutorToParentConversationClass(String deviceName1, String udid1, String platformName1,
			String platformVersion1, String deviceName2, String udid2, String platformName2, String platformVersion2)
			throws Exception {
		logger.info(
				"Starting of initTutorToStudentConversationClass method in BiDirectionalTutorToParentConversationTest");

		MobileConfigurationVO mobileConfigurationVO1 = new MobileConfigurationVO(deviceName1, udid1, platformName1,
				platformVersion1);
		MobileConfigurationVO mobileConfigurationVO2 = new MobileConfigurationVO(deviceName2, udid2, platformName2,
				platformVersion2);

		this.initMobileDriver(mobileConfigurationVO1);
		this.initMobileDriver(mobileConfigurationVO2);

		this.tutorLoginPage = new LoginPage(this.getMobileDriver(udid1));
		this.parentLoginPage = new LoginPage(this.getMobileDriver(udid2));
		this.tutorConversationPage = new TutorConversationPage(this.getMobileDriver(udid1));
		this.parentConversationPage = new ParentConversationPage(this.getMobileDriver(udid2));

		logger.info(
				"Ending of initTutorToStudentConversationClass method in BiDirectionalTutorToParentConversationTest");
	}

	@Test(priority = 1, description = "Verify Change Environment in CLP-Staging")
	@Severity(SeverityLevel.BLOCKER)
	@Description("Test Description:Verify Change Environment in CLP-Staging")
	@Story("Verify Change Environment in CLP-Staging")
	public void testChangeEnvironment() {
		logger.info("Starting of testChangeEnvironment method ");

		try {
			tutorLoginPage.clickOnImgInfo();

			// Assertion for 1-clp.staging Page Title
			String lblClpStaging = tutorLoginPage.assertChangeEnvironment();
			Assert.assertEquals(lblClpStaging, expectedAssertionsProp.getProperty("1-clp.staging"));

			parentLoginPage.clickOnImgInfo();

			// Assertion for 1-clp.staging Page Title
			String lblClpStaging1 = tutorLoginPage.assertChangeEnvironment();
			Assert.assertEquals(lblClpStaging1, expectedAssertionsProp.getProperty("1-clp.staging"));

			tutorLoginPage.clickOnChangeEnvironmentButton();

			// Assertion for LoginOrSignUp Page Title
			String lblLoginOrSignUp = tutorLoginPage.assertLoginOrSignUp();
			Assert.assertEquals(lblLoginOrSignUp, expectedAssertionsProp.getProperty("login.or.signup"));

			parentLoginPage.clickOnChangeEnvironmentButton();

			// Assertion for LoginOrSignUp Page Title
			String lblLoginOrSignUp1 = tutorLoginPage.assertLoginOrSignUp();
			Assert.assertEquals(lblLoginOrSignUp1, expectedAssertionsProp.getProperty("login.or.signup"));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Change Environment : " + e.getMessage());
			logger.error("Error occured while testing Change Environment ", e);
		}

		logger.info("Ending of testChangeEnvironment method");
	}

	@Parameters({ "tutorNumber", "parentNumber" })
	@Test(priority = 2, description = " Verify Login With Valid Number in Login or SignUp")
	@Severity(SeverityLevel.BLOCKER)
	@Description("Test Description:Verify Login With Valid Number in Login or SignUp")
	@Story("Verify Login With Valid Number in Login or SignUp")
	public void testLoginWithValidNumber(String tutorNumber, String parentNumber) {
		logger.info("Starting of testLoginWithValidNumber method");

		try {
			tutorLoginPage.setMobileNumber(tutorNumber);

			// Assertion for Verify Your Mobile Number Page Title
			String lblverifyNumber = tutorLoginPage.assertVerifyYourMobileNumber();
			Assert.assertEquals(lblverifyNumber, expectedAssertionsProp.getProperty("verify.your.mobilenumber"));

			parentLoginPage.setMobileNumber(parentNumber);

			// Assertion for Verify Your Mobile Number Page Title
			String lblverifyNumber1 = tutorLoginPage.assertVerifyYourMobileNumber();
			Assert.assertEquals(lblverifyNumber1, expectedAssertionsProp.getProperty("verify.your.mobilenumber"));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Login With Valid Number : " + e.getMessage());
			logger.error("Error occured while testing Login With Valid Number ", e);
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

			parentLoginPage.setOTP(otp);

			// Assertion for btnClose in PopUp Page Info
			String btnClose = tutorLoginPage.assertCloseButton();
			Assert.assertEquals(btnClose, expectedAssertionsProp.getProperty("homePage.title"));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Verify OTP : " + e.getMessage());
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
			parentConversationPage.clickOnChatsIcon();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Bottom Navigation Chats : " + e.getMessage());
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

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Start Conversationt : " + e.getMessage());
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
			tutorConversationPage.setSearchForParent(testDataProp.getProperty("search.parentName"));
			tutorConversationPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Tutor"));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Send Message By Tutor : " + e.getMessage());
			logger.error("Error occured while testing Send Message By Tutor ", e);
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
			Assert.fail("Exception occured while testing Clear Conversation Tutor End :" + e.getMessage());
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
			Assert.fail("Exception occured while testing Report Conversation Tutor End :" + e.getMessage());
			logger.error("Error occured while testing Report Conversation Tutor End", e);
		}

		logger.info("Ending of testReportConversationTutorEnd method");
	}

	@Test(priority = 9, description = "Verify Parent can able to send message in Chat Page")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Parent can able to send message in Chat Page")
	@Story("Verify Send Message By Parent")
	public void testSendMessageByParentEnd() {
		logger.info("Starting of testSendMessageByParentEnd method");

		try {
			parentConversationPage.clickOnSpecificTutorMessageCard();
			parentConversationPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Parent"));
			parentConversationPage.clickOnBackIcon();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Send Message By Parent End :" + e.getMessage());
			logger.error("Error occured while testing Send Message By Parent End", e);
		}

		logger.info("Ending of testSendMessageByParentEnd method");
	}

	@Test(priority = 10, description = "Verify Tutor can able to Mute Conversation for a Parent Conversation")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to Mute Conversation for a Parent Conversation")
	@Story("Verify Mute Conversation At Tutor End")
	public void testMuteConversationAtTutorEnd() {
		logger.info("Starting of testMuteConversationAtTutorEnd method");

		try {
			tutorConversationPage.clickOnSpecificParentMessageCard();
			tutorConversationPage.clickOnMuteOrUnmuteConversation();
			tutorConversationPage.clickOnBtnBack();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Mute Conversation At Tutor End :" + e.getMessage());
			logger.error("Error occured while testing Mute Conversation At Tutor End", e);
		}

		logger.info("Ending of testMuteConversationAtTutorEnd method");
	}

	@Test(priority = 11, description = "Validating the Mute Conversation by sending message from Parent end")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Validating the Mute Conversation by sending message from Parent end")
	@Story("Validate Mute Conversation At Parent End")
	public void testValidateMuteConversationParentEnd() {
		logger.info("Starting of testValidateMuteConversationParentEnd method");

		try {
			parentConversationPage.clickOnSpecificTutorMessageCard();
			parentConversationPage.clickOnSendTextMessage(
					testDataProp.getProperty("send.Text.Message.by.Student.For.Mute.Operation"));
			parentConversationPage.clickOnBackIcon();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Validate Mute Conversation Parent End :" + e.getMessage());
			logger.error("Error occured while testing Validate Mute Conversation Parent End", e);
		}

		logger.info("Ending of testValidateMuteConversationParentEnd method");
	}

	@Test(priority = 12, description = "Verify Tutor can able to UnMute Conversation for a Parent Conversation")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to UnMute Conversation for a Parent Conversation")
	@Story("Verify UnMute Conversation At Tutor End")
	public void testUnMuteConversationAtTutorEnd() {
		logger.info("Starting of testUnMuteConversationAtTutorEnd method");

		try {
			tutorConversationPage.clickOnSpecificParentMessageCard();
			tutorConversationPage.clickOnMuteOrUnmuteConversation();
			tutorConversationPage.clickOnBtnBack();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing UnMute Conversation At Tutor End :" + e.getMessage());
			logger.error("Error occured while testing test UnMute Conversation At Tutor End", e);
		}

		logger.info("Ending of testUnMuteConversationAtTutorEnd method");
	}

	@Test(priority = 13, description = "Validating the UnMute Conversation by sending message from Parent end")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Validating the UnMute Conversation by sending message in Parent end")
	@Story("Validate UnMute Conversation At Parent End")
	public void testValidateUnMuteConversationAtTutorEnd() {
		logger.info("Starting of testValidateUnMuteConversationAtTutorEnd method");

		try {
			parentConversationPage.clickOnSpecificTutorMessageCard();
			parentConversationPage.clickOnSendTextMessage(
					testDataProp.getProperty("send.Text.Message.by.Student.For.UnMute.Operation"));
			parentConversationPage.clickOnBackIcon();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Validate UnMute Conversation At Tutor End :" + e.getMessage());
			logger.error("Error occured while testing Validate UnMute Conversation At Tutor End", e);
		}

		logger.info("Ending of testValidateUnMuteConversationAtTutorEnd method");
	}

	@Test(priority = 14, description = "Verify Tutor can able to TurnOffReplies for a Parent Conversation")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Tutor can able to TurnOffReplies for a Parent Conversation")
	@Story("Verify TurnOffReplies")
	public void testTurnOffReplies() {
		logger.info("Starting of testTurnOffReplies method");

		try {
			tutorConversationPage.clickOnSpecificParentMessageCard();
			tutorConversationPage.clickOnTurnOffOnReplies();
			tutorConversationPage.clickOnBtnBack();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing TurnOffReplies :" + e.getMessage());
			logger.error("Error occured while testing TurnOffReplies", e);
		}

		logger.info("Ending of testTurnOffReplies method");
	}

	@Test(priority = 15, description = "Validating the TurnOffReplies by sending message from Parent end")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Validating the TurnOffReplies by sending message from Parent end")
	@Story("Validate TurnOffReplies")
	public void testValidateTurnOffReplies() {
		logger.info("Starting of testValidateTurnOffReplies method");

		try {
			parentConversationPage.clickOnSpecificTutorMessageCard();
			parentConversationPage.clickOnBackIcon();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Validate TurnOffReplies :" + e.getMessage());
			logger.error("Error occured while testing Validate TurnOffReplies", e);
		}

		logger.info("Ending of testValidateTurnOffReplies method");
	}

	@Test(priority = 16, description = "Verify Tutor can able to TurnOnReplies for a Parent Conversation")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Tutor can able to TurnOnReplies for a Parent Conversation")
	@Story("Verify TurnOnReplies")
	public void testTurnOnReplies() {
		logger.info("Starting of testTurnOnReplies method");

		try {
			tutorConversationPage.clickOnSpecificParentMessageCard();
			tutorConversationPage.clickOnTurnOffOnReplies();
			tutorConversationPage.clickOnBtnBack();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing TurnOnReplies :" + e.getMessage());
			logger.error("Error occured while testing TurnOnReplies", e);
		}

		logger.info("Ending of testTurnOnReplies method");
	}

	@Test(priority = 17, description = "Validating the TurnOffReplies by sending message from Parent end")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:  Validating the TurnOffReplies by sending message from Parent end")
	@Story("Validate TurnOnReplies")
	public void testValidateTurnOnReplies() {
		logger.info("Starting of testValidateTurnOnReplies method");

		try {
			parentConversationPage.clickOnSpecificTutorMessageCard();
			parentConversationPage.clickOnSendTextMessage(
					testDataProp.getProperty("send.Text.Message.by.Student.For.TurnOn.Operation"));
			parentConversationPage.clickOnBackIcon();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Validate TurnOnReplies : " + e.getMessage());
			logger.error("Error occured while testing Validate TurnOnReplies", e);
		}

		logger.info("Ending of testValidateTurnOnReplies method");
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
			Assert.fail("Exception occured while testing Attach DocumentFile By Tutor :" + e.getMessage());
			logger.error("Error occured while testing Attach DocumentFile By Tutor ", e);
		}

		logger.info("Ending of testAttachDocumentFileByTutor method");
	}

	@Test(priority = 19, description = "Verify Parent can able to view Document in  Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:  Verify Parent can able to view Document in Chat Page")
	@Story("Verify Viewing the Document File By Parent")
	public void testViewDocumentFileByParent() {
		logger.info("Starting of testViewDocumentFileByParent method");

		try {
			parentConversationPage.clickOnDocumentFile();
			parentConversationPage.clickOnClearConversation();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing View DocumentFile By Parent :" + e.getMessage());
			logger.error("Error occured while testing View DocumentFile By Parent", e);
		}

		logger.info("Ending of testViewDocumentFileByParent method");
	}

	@Test(priority = 20, description = "Verify Parent can able to send Document in Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Parent can able to send Document in Chat Page")
	@Story("Verify Attach Document File By Parent")
	public void testAttachDocumentFileByParent() {
		logger.info("Starting of testAttachDocumentFileByParent method");

		try {
			parentConversationPage.clickOnAttachDocumentFile();

		} catch (Exception e) {
			Assert.fail("Exception occured while testng Attach DocumentFile By Parent :" + e.getMessage());
			logger.error("Error occured while testing Attach DocumentFile By Parent", e);
		}

		logger.info("Ending of testAttachDocumentFileByParent method");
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
			Assert.fail("Exception occured while testing View DocumentFile By Tutor :" + e.getMessage());
			logger.error("Error occured while testing View DocumentFile By Tutor", e);
		}

		logger.info("Ending of testViewDocumentFileByTutor method");
	}

	@Test(priority = 22, description = "Verify Tutor can able to send Image in Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to send Image in Chat Page")
	@Story("Verify Attach Image File By Tutor.")
	public void testAttachImageFileByTutor() {
		logger.info("Starting of testAttachImageFileByTutor method");

		try {
			tutorConversationPage.clickOnAttachImageFile();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Attach ImageFile By Tutor :" + e.getMessage());
			logger.error("Error occured while testing Attach ImageFile By Tutor", e);
		}

		logger.info("Ending of testAttachImageFileByTutor method");
	}

	@Test(priority = 23, description = "Verify Parent can able to view Image in Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:  Verify Parent can able to view Image in Chat Page")
	@Story("Verify Viewing the Image File By Parent")
	public void testViewImageFileByParent() {
		logger.info("Starting of testViewImageFileByParent method");

		try {
			parentConversationPage.clickOnImageFile();
			parentConversationPage.clickOnClearConversation();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing View ImageFile By Parent :" + e.getMessage());
			logger.error("Error occured while testing View ImageFile By Parent", e);
		}

		logger.info("Ending of testViewImageFileByParent method");
	}

	@Test(priority = 24, description = "Verify Parent can able to send Image File in Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Parent can able to send Image File in Chat Page")
	@Story("Verify Attach Image File By Parent")
	public void testAttachImageFileByParent() {
		logger.info("Starting of testAttachImageFileByParent method");

		try {
			parentConversationPage.clickOnAttachImageFile();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Attach ImageFile By Parent :" + e.getMessage());
			logger.error("Error occured while testing Attach ImageFile By Parent", e);
		}

		logger.info("Ending of testAttachImageFileByParent method");
	}

	@Test(priority = 25, description = "Verify Tutor can able to view Image in Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:  Verify Tutor can able to view Image in Chat Page")
	@Story("Verify Viewing the Image File By Tutor")
	public void testViewImageFileByTutor() {
		logger.info("Starting of testViewImageFileByTutor method");

		try {
			tutorConversationPage.clickOnViewImageFile();
			tutorConversationPage.clickOnClearConversation();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing View ImageFile By Tutor :" + e.getMessage());
			logger.error("Error occured while testing View ImageFile By Tutor", e);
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
			Assert.fail("Exception occured while testing Attach Audio File By Tutor :" + e.getMessage());
			logger.error("Error occured while testing Attach AudioFile By Tutor", e);
		}

		logger.info("Ending of testAttachAudioFileByTutor method");
	}

	@Test(priority = 27, description = "Verify Parent can able to view Audio File in Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:  Verify Parent can able to view Audio File in Chat Page")
	@Story("Verify Viewing the Audio File By Parent")
	public void testViewAudioFileByParent() {
		logger.info("Starting of testViewAudioFileByParent method");

		try {
			parentConversationPage.clickOnAudioFile();
			parentConversationPage.clickOnClearConversation();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing View AudioFile By Parent: " + e.getMessage());
			logger.error("Error occured while testing View AudioFile By Parent", e);
		}

		logger.info("Ending of testViewAudioFileByParent method");
	}

	@Test(priority = 28, description = "Verify Parent can able to send Audio File in Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Parent can able to send Audio File in Chat Page")
	@Story("Verify Attach Audio File By Parent")
	public void testAttachAudioFileByParent() {
		logger.info("Starting of testAttachAudioFileByParent method");

		try {
			parentConversationPage.clickOnAudioRecordButton();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing View AudioFile By Parent: " + e.getMessage());
			logger.error("Error occured while testing View AudioFile By Parent", e);
		}

		logger.info("Ending of testAttachAudioFileByParent method");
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
			Assert.fail("Exception occured while testing View AudioFile By Tutor: " + e.getMessage());
			logger.error("Error occured while testing View AudioFile By Tutor ", e);
		}

		logger.info("Ending of testViewAudioFileByTutor method");
	}

	@Test(priority = 30, description = "Verify Tutor can able to edit an image with some changes like Croping an Image,Text on the image and using Drawmarker to an image")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to edit an image with some changes like Croping an Image,Text on the image and using Drawmarker to an image")
	@Story("Verify Doodling An Image")
	public void testDoodlingAnImage() {
		logger.info("Starting of testDoodlingAnImage method");

		try {
			tutorConversationPage.clickOnAttachImageFile();
			tutorConversationPage.clickOnDoddulingButton();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Doodling An Image: " + e.getMessage());
			logger.error("Error occured while testing Doodling An Image ", e);
		}

		logger.info("Ending of testDoodlingAnImage method");
	}

	@Test(priority = 31, description = "Verify Tutor can able to Resend Doddled Image")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Tutor can able to Resend Doddled Image")
	@Story("Verify ReSending Doodled Image")
	public void testDoodleForDoodledImage() {
		logger.info("Starting of testDoodleForDoodledImage method");

		try {
			tutorConversationPage.clickOnDoddulingButton();
			tutorConversationPage.clickOnBtnBack();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Doodle For Doodled Image:" + e.getMessage());
			logger.error("Error occured while testing Doodle For Doodled Image", e);
		}

		logger.info("Ending of testDoodleForDoodledImage method");
	}

	@Test(priority = 32, description = "Verify Tutor can able to Mute Conversation")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to Mute Conversation")
	@Story("Verify Mute Conversation At Student End")
	public void testMuteConversationAtParentEnd() {
		logger.info("Starting of testMuteConversationAtParentEnd method");

		try {
			parentConversationPage.clickOnSpecificTutorMessageCard();
			parentConversationPage.clickOnMuteOrUnmuteConversation();
			parentConversationPage.clickOnBackIcon();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Mute Conversation At ParentEnd :" + e.getMessage());
			logger.error("Error occured while testing Mute Conversation At Parent End", e);
		}

		logger.info("Ending of testMuteConversationAtParentEnd method");
	}

	@Test(priority = 33, description = "Validating the Mute Conversation by sending message from Tutor end")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Validating the Mute Conversation by sending message from Tutor end")
	@Story("Validate Mute Conversation")
	public void testValidateMuteConversationAtParentEnd() {
		logger.info("Starting of testValidateMuteConversationAtParentEnd method");

		try {

			tutorConversationPage.clickOnSpecificParentMessageCard();
			tutorConversationPage
					.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Tutor.For.Mute.Operation"));
			tutorConversationPage.clickOnBtnBack();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Validate Mute Conversation At Parent End:" + e.getMessage());
			logger.error("Error occured while testing Validate Mute Conversation At Parent End", e);
		}

		logger.info("Ending of testValidateMuteConversationAtParentEnd method");
	}

	@Test(priority = 34, description = "Verify Tutor can able to UnMute Conversation")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to UnMute Conversation")
	@Story("Verify UnMute Conversation At Student End")
	public void testUnMuteConversationAtParentEnd() {
		logger.info("Starting of testUnMuteConversationAtStudentEnd method");

		try {

			parentConversationPage.clickOnSpecificTutorMessageCard();
			parentConversationPage.clickOnMuteOrUnmuteConversation();
			parentConversationPage.clickOnBackIcon();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing test UnMute Conversation At Parent End:" + e.getMessage());
			logger.error("Error occured while testing UnMute Conversation At Parent End", e);
		}

		logger.info("Ending of testUnMuteConversationAtStudentEnd method");
	}

	@Test(priority = 35, description = "Validating the UnMute Conversation by sending message from Tutor end ")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Validating the UnMute Conversation by sending message from Tutor end")
	@Story("Validate UnMute Conversation At Student End")
	public void testValidateUnMuteConversationAtParentEnd() {
		logger.info("Starting of testValidateUnMuteConversationAtParentEnd method");

		try {
			tutorConversationPage.clickOnSpecificParentMessageCard();
			tutorConversationPage.clickOnSendTextMessage(
					testDataProp.getProperty("send.Text.Message.by.Tutor.For.UnMute.Operation"));
			tutorConversationPage.clickOnBtnBack();

		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing Validate UnMute Conversation At Parent End: " + e.getMessage());
			logger.error("Error occured while testing Validate UnMute Conversation At Parent End", e);
		}

		logger.info("Ending of testValidateUnMuteConversationAtParentEnd method");
	}

	@Test(priority = 36, description = "Verify Tutor can able to Chat with the existing user")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Tutor can able to Chat with the existing user")
	@Story("Verify Search For Existing User")
	public void testSearchForExistingUser() {
		logger.info("Starting of testSearchForExistingUser method");

		try {
			tutorConversationPage.clickOnSearchUserInChatPage(testDataProp.getProperty("search.studentName"));
			tutorConversationPage.clickOnSpecificParentMessageCard();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Login With Verify OTP: " + e.getMessage());
			logger.error("Error occured while testing Verify OTP", e);
		}

		logger.info("Ending of testSearchForExistingUser method");
	}

	@Test(priority = 37, description = "Verify Tutor can able to copy a message in a chat body")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to copy a message in a chat body")
	@Story("Verify Copy Message")
	public void testCopyMessage() {
		logger.info("Starting of testCopyMessage method");

		try {
			tutorConversationPage.clickOnSendTextMessage(testDataProp.getProperty("sample.text"));
			tutorConversationPage.selectMessageToCopy(testDataProp.getProperty("send.copiedText"));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Copy Message: " + e.getMessage());
			logger.error("Error occured while testing Copy Message", e);
		}

		logger.info("Ending of testCopyMessage method");
	}

	@Test(priority = 38, description = "Verify Tutor can able to delete single message in a chat body")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to delete single message in a chat body")
	@Story("Verify Delete Single Message")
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

	@Test(priority = 39, description = "Verify Parent can able to Report Conversation")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Parent can able to Report Conversation")
	@Story("Verify Report Conversation Parent End")
	public void testReportConversationParentEnd() {
		logger.info("Starting of testReportConversationParentEnd method");

		try {
			parentConversationPage.clickOnSpecificTutorMessageCard();
			parentConversationPage.clickOnReportConversation();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Report Conversation Parent End: " + e.getMessage());
			logger.error("Error occured while testing Report Conversation Parent End", e);
		}

		logger.info("Ending of testReportConversationParentEnd method");
	}

	@Test(priority = 40, description = "Verify Parent can able to Clear Conversation")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Parent can able to Clear Conversation")
	@Story("Verify Clear Conversation Parent End")
	public void testClearConversationParenEnd() {
		logger.info("Starting of testClearConversationParenEnd method");

		try {
			parentConversationPage.clickOnClearConversation();
		} catch (Exception e) {
			Assert.fail("Exception occured while testing Clear Conversation Parent End: " + e.getMessage());
			logger.error("Error occured while testing Clear ConversationParent End", e);
		}

		logger.info("Ending of testClearConversationParenEnd method");
	}

	@Test(priority = 43, description = "Verify Tutor can able to Delete Conversation")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Tutor can able to Delete Conversation")
	@Story("Verify Delete Conversation")
	public void testDeleteConversation() {
		logger.info("Starting of testDeleteConversation method");

		try {
			tutorConversationPage.clickOnSpecificParentMessageCard();
			tutorConversationPage.clickOnDeleteConversation();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Delete Conversation: " + e.getMessage());
			logger.error("Error occured while testing Delete Conversation", e);
		}

		logger.info("Ending of testDeleteConversation method");
	}

	@Test(priority = 44, description = "Verify Parent can able to Delete conversation with Confirmation by clicking okay button")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Parent can able to Delete conversation with Confirmation by clicking okay button")
	@Story("Verify Delete Confirmation.")
	public void testDeleteConfirmation() {
		logger.info("Starting of testDeleteConfirmation method");

		try {
			parentConversationPage.clickOnDeleteConversationStudentEnd();
		} catch (Exception e) {
			Assert.fail("Exception occured while testing Delete Confirmation: " + e.getMessage());
			logger.error("Error occured while testing Delete Confirmation", e);
		}

		logger.info("Ending of testDeleteConfirmation method");
	}

	@AfterClass
	@Parameters({ "udid1", "udid2" })
	public void quitDriver(String udid1, String udid2) {
		logger.info("Starting of quitDriver method in BiDirectionalTutorToParentConversationTest");

		try {
			quitMobileDriver(udid1);
			quitMobileDriver(udid2);
		} catch (Exception e) {
			logger.error("Error occured while quitDriver", e);
		}

		logger.info("Starting of quitDriver method in BiDirectionalTutorToParentConversationTest");
	}
}
