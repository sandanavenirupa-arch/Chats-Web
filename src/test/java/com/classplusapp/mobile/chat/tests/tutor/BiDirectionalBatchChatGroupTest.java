package com.classplusapp.mobile.chat.tests.tutor;

import org.apache.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.classplusapp.mobile.chat.pages.login.LoginPage;
import com.classplusapp.mobile.chat.pages.student.StudentInBatchChatGroupPage;
import com.classplusapp.mobile.chat.pages.tutor.BatchChatGroupPage;
import com.classplusapp.mobile.chat.tests.login.BaseMobileAutomationTest;
import com.classplusapp.vo.MobileConfigurationVO;

import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;

public class BiDirectionalBatchChatGroupTest extends BaseMobileAutomationTest {
	public static final Logger logger = Logger.getLogger(BiDirectionalBatchChatGroupTest.class.getName());

	private LoginPage tutorLoginPage, studentLoginPage = null;
	private BatchChatGroupPage batchChatGroup = null;
	private StudentInBatchChatGroupPage studentInBatchChatGroupPage = null;

	@BeforeClass
	@Parameters({ "deviceName1", "udid1", "platformName1", "platformVersion1", "deviceName2", "udid2", "platformName2",
			"platformVersion2" })
	public void initBiDirectionalBatchChatGroupClass(String deviceName1, String udid1, String platformName1,
			String platformVersion1, String deviceName2, String udid2, String platformName2, String platformVersion2)
			throws Exception {
		logger.info("Starting of initBiDirectionalBatchChatGroupClass method in BiDirectionalBatchChatGroupTest");

		MobileConfigurationVO mobileConfigurationVO1 = new MobileConfigurationVO(deviceName1, udid1, platformName1,
				platformVersion1);
		MobileConfigurationVO mobileConfigurationVO2 = new MobileConfigurationVO(deviceName2, udid2, platformName2,
				platformVersion2);

		this.initMobileDriver(mobileConfigurationVO1);
		this.initMobileDriver(mobileConfigurationVO2);

		this.tutorLoginPage = new LoginPage(this.getMobileDriver(udid1));
		this.studentLoginPage = new LoginPage(this.getMobileDriver(udid2));
		this.batchChatGroup = new BatchChatGroupPage(this.getMobileDriver(udid1));
		this.studentInBatchChatGroupPage = new StudentInBatchChatGroupPage(this.getMobileDriver(udid2));

		logger.info("Ending of initBiDirectionalBatchChatGroupClass method in BiDirectionalBatchChatGroupTest");
	}

	@Test(priority = 1, description = "Verify Change Environment in CLP-Staging")
	@Severity(SeverityLevel.BLOCKER)
	@Description("Test Description: Verify Change Environment in CLP-Staging")
	@Story("Verify Change Environment in CLP-Staging")
	public void testChangeEnvironment() {
		logger.info("Starting of testChangeEnvironment method ");

		try {
			tutorLoginPage.clickOnImgInfo();

			// Assertion for 1-clp.staging Page Title
			String lblClpStaging = tutorLoginPage.assertChangeEnvironment();
			Assert.assertEquals(lblClpStaging, expectedAssertionsProp.getProperty("1-clp.staging"));

			studentLoginPage.clickOnImgInfo();

			// Assertion for 1-clp.staging Page Title
			String lblClpStaging1 = tutorLoginPage.assertChangeEnvironment();
			Assert.assertEquals(lblClpStaging1, expectedAssertionsProp.getProperty("1-clp.staging"));

			tutorLoginPage.clickOnChangeEnvironmentButton();

			// Assertion for LoginOrSignUp Page Title
			String lblLoginOrSignUp = tutorLoginPage.assertLoginOrSignUp();
			Assert.assertEquals(lblLoginOrSignUp, expectedAssertionsProp.getProperty("login.or.signup"));

			studentLoginPage.clickOnChangeEnvironmentButton();

			// Assertion for LoginOrSignUp Page Title
			String lblLoginOrSignUp1 = tutorLoginPage.assertLoginOrSignUp();
			Assert.assertEquals(lblLoginOrSignUp1, expectedAssertionsProp.getProperty("login.or.signup"));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Change Environment" + e.getMessage());
			logger.error("Error occured while testing Change Environment", e);
		}

		logger.info("Ending of testChangeEnvironment method");
	}

	@Parameters({ "tutorNumber", "studentNumber" })
	@Test(priority = 2, description = " Verify Login With Valid Number in Login or SignUp")
	@Severity(SeverityLevel.BLOCKER)
	@Description("Test Description: Verify Login With Valid Number in Login or SignUp")
	@Story(" Verify Login With Valid Number in Login or SignUp")
	public void testLoginWithValidNumber(String tutorNumber, String studentNumber) {
		logger.info("Starting of testLoginWithValidNumber method");

		try {
			tutorLoginPage.setMobileNumber(tutorNumber);

			// Assertion for Verify Your Mobile Number Page Title
			String lblverifyNumber = tutorLoginPage.assertVerifyYourMobileNumber();
			Assert.assertEquals(lblverifyNumber, expectedAssertionsProp.getProperty("verify.your.mobilenumber"));

			studentLoginPage.setMobileNumber(studentNumber);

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

			studentLoginPage.setOTP(otp);

			// Assertion for btnClose in PopUp Page Info
			String btnClose = tutorLoginPage.assertCloseButton();
			Assert.assertEquals(btnClose, expectedAssertionsProp.getProperty("homePage.title"));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Verify OTP" + e.getMessage());
			logger.error("Error occured while testing Verify OTP", e);
		}

		logger.info("Ending of testOTPVerify method");
	}

	@Test(priority = 4, description = "Verify Chats in Home Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Chats in Home Page.")
	@Story(" Verify Chats in Home Page.")
	public void testBottomNavigationChats() {
		logger.info("Starting of testBottomNavigationChats method");

		try {
			batchChatGroup.clickOnChatsIcon();

			// Assertion for label Chats in Home Page
			// String lblChats=batchChatGroup.assertChatsButton();
			// Assert.assertEquals(lblChats,expectedAssertionsProp.getProperty("bottomNavigation.lblChats"));

			studentInBatchChatGroupPage.clickOnChatsIcon();

			// Assertion for label Chats in Home Page
			// String lblChats1=studentInBatchChatGroupPage.assertChatsButton();
			// Assert.assertEquals(lblChats1,expectedAssertionsProp.getProperty("bottomNavigation.lblChats"));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Bottom Navigation Chats" + e.getMessage());
			logger.error("Error occured while testing testBottom Navigation Chats", e);
		}

		logger.info("Ending of testBottomNavigationChats method");
	}

	@Test(priority = 5, description = "Verify Tutor can able to send messages in New group chat Page")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Tutor can able to send messages in New group chat Page.")
	@Story(" Verify Send Message By Tutor.")
	public void testSearchBatchNameTutorEnd() {
		logger.info("Starting of testSendMessageByTutor method");

		try {
			batchChatGroup.clickOnSearchByName();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Search Batch Name Tutor End " + e.getMessage());
			logger.error("Error occured while testing Search Batch Name Tutor End", e);
		}

		logger.info("Ending of testSendMessageByTutor method");
	}

	@Test(priority = 6, description = "Verify Tutor can able to send messages in New group chat Page")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Tutor can able to send messages in New group chat Page.")
	@Story(" Verify Send Message By Tutor.")
	public void testSendMessageByTutor() {
		logger.info("Starting of testSendMessageByTutor method");

		try {
			batchChatGroup.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Tutor"));
			batchChatGroup.clickOnBackIcon();
			batchChatGroup.clickOnCloseBtn();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Send Message By Tutor: " + e.getMessage());
			logger.error("Error occured while testing Send Message By Tutor", e);
		}

		logger.info("Ending of testSendMessageByTutor method");
	}

	// assertion for received messages
	@Test(priority = 7, description = "Verify Student can able to send messages in New group chat Page")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Student can able to send messages in New group chat Page.")
	@Story(" Verify Send Message By Student.")
	public void testSendMessageByStudent() {
		logger.info("Starting of testSendMessageByStudent method");

		try {
			studentInBatchChatGroupPage.clickOnSpecificBatchChatGroup();
			studentInBatchChatGroupPage
					.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Student"));
			studentInBatchChatGroupPage.clickOnBackIcon();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Send Message By Student " + e.getMessage());
			logger.error("Error occured while testing Send Message By Student", e);
		}

		logger.info("Ending of testSendMessageByStudent method");
	}

	@Test(priority = 8, description = "Verify Tutor can able to send Document in New group chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:  Verify Tutor can able to send Document in New group chat Page.")
	@Story(" Verify Attach Document File By Tutor.")
	public void testAttachDocumentFileByTutor() {
		logger.info("Starting of testAttachDocumentFileByTutor method");

		try {
			batchChatGroup.clickOnAttachDocumentFile();
		} catch (Exception e) {
			Assert.fail("Exception occured while testing test Attach Documen tFile By Tutor: " + e.getMessage());
			logger.error("Error occured while testing Attach Document File By Tutor", e);
		}

		logger.info("Ending of testAttachDocumentFileByTutor method");
	}

	@Test(priority = 9, description = "Verify Student can able to send Document in New group chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Student can able to send Document in New group chat Page.")
	@Story(" Verify Attach Document File By Student.")
	public void testAttachDocumentFileByStudent() {
		logger.info("Starting of testAttachDocumentFileByStudent method");

		try {
			studentInBatchChatGroupPage.clickOnAttachDocumentFile();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Attach Document File By Student: " + e.getMessage());
			logger.error("Error occured while testing Attach Document File By Student", e);
		}

		logger.info("Ending of testAttachDocumentFileByStudent method");
	}

	@Test(priority = 10, description = "Verify Tutor can able to send Image in New group chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to send Image in New group chat Page.")
	@Story(" Verify Attach Image File By Tutor.")
	public void testAttachImageFileByTutor() {
		logger.info("Starting of testAttachImageFileByTutor method");

		try {
			batchChatGroup.clickOnAttachImageFile();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing test Attach Image File By Tutor: " + e.getMessage());
			logger.error("Error occured while testing Attach Image File By Tutor", e);
		}

		logger.info("Ending of testAttachImageFileByTutor method");
	}

	@Test(priority = 11, description = "Verify Student can able to send Image File in New group chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Student can able to send Image File in New group chat Page.")
	@Story(" Verify Attach Image File By Student.")
	public void testAttachImageFileByStudent() {
		logger.info("Starting of testAttachImageFileByStudent method");

		try {
			studentInBatchChatGroupPage.clickOnAttachImageFile();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Attach Image File By Student: " + e.getMessage());
			logger.error("Error occured while testing Attach Image File By Student", e);
		}

		logger.info("Ending of testAttachImageFileByStudent method");
	}

	@Test(priority = 12, description = "Verify Tutor can able to send Document File in New group chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to send Document File in New group chat Page")
	@Story(" Verify Attach Audio File By Tutor.")
	public void testAttachAudioFileByTutor() {
		logger.info("Starting of testAttachAudioFileByTutor method");

		try {
			batchChatGroup.clickOnAudioRecordButton();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Attach Audio File By Tutor: " + e.getMessage());
			logger.error("Error occured while testing Attach Audio File By Tutor", e);
		}

		logger.info("Ending of testAttachAudioFileByTutor method");
	}

	@Test(priority = 13, description = "Verify Student can able to send Audio File in New group chat  Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Student can able to send Audio File in New group chat Pagee.")
	@Story(" Verify Attach Audio File By Student.")
	public void testAttachAudioFileByStudent() {
		logger.info("Starting of testAttachAudioFileByStudent method");

		try {
			studentInBatchChatGroupPage.clickOnAudioRecordButton();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Attach Audio ile By Student: " + e.getMessage());
			logger.error("Error occured while testing Attach Audio File By Student", e);
		}

		logger.info("Ending of testAttachAudioFileByStudent method");
	}

	@Test(priority = 14, description = "Verify Tutor can able to Mute Conversation for a New group chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to Mute Conversation for a New group chat Page.")
	@Story(" Verify Mute Conversation At TutorEnd.")
	public void testMuteConversationAtTutorEnd() {
		logger.info("Starting of testMuteConversationAtTutorEnd method");

		try {
			batchChatGroup.clickOnSpecificBatchChatGroup();
			batchChatGroup.clickOnMuteOrUnmuteConversation();
			batchChatGroup.clickOnBackIcon();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Mute Conversation At Tutor End: " + e.getMessage());
			logger.error("Error occured while testing Mute Conversation At Tutor End", e);
		}

		logger.info("Ending of testMuteConversationAtTutorEnd method");
	}

	@Test(priority = 15, description = "Validating the Mute Conversation by sending message in a group")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Validating the Mute Conversation by sending message in a group.")
	@Story(" Verify Validate Mute Conversation.")
	public void testValidateMuteConversation() {
		logger.info("Starting of testValidateMuteConversation method");

		try {
			studentInBatchChatGroupPage.clickOnSpecificBatchChatGroup();
			studentInBatchChatGroupPage.clickOnSendTextMessage(
					testDataProp.getProperty("send.Text.Message.by.Student.For.Mute.Operation"));
			studentInBatchChatGroupPage.clickOnBackIcon();
		} catch (Exception e) {
			Assert.fail("Exception occured while testing Validate Mute Conversation: " + e.getMessage());
			logger.error("Error occured while testing Validate Mute Conversation", e);
		}

		logger.info("Ending of testValidateMuteConversation method");
	}

	@Test(priority = 16, description = "Verify Tutor can able to UnMute Conversation for a New group chat")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to UnMute Conversation for a New group chat.")
	@Story(" Verify UnMute Conversation At Tutor End.")
	public void testUnMuteConversationAtTutorEnd() {
		logger.info("Starting of testUnMuteConversationAtTutorEnd method");

		try {
			batchChatGroup.clickOnSpecificBatchChatGroup();
			batchChatGroup.clickOnMuteOrUnmuteConversation();
			batchChatGroup.clickOnBackIcon();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Validate Mute Conversation: " + e.getMessage());
			logger.error("Error occured while testing Validate Mute Conversation", e);
		}

		logger.info("Ending of testUnMuteConversationAtTutorEnd method");
	}

	@Test(priority = 17, description = "Validating the UnMute Conversation by sending message in a group")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Validating the UnMute Conversation by sending message in a group.")
	@Story("Validate UnMute Conversation.")
	public void testValidateUnMuteConversation() {
		logger.info("Starting of testValidateUnMuteConversation method");

		try {
			studentInBatchChatGroupPage.clickOnSpecificBatchChatGroup();
			studentInBatchChatGroupPage.clickOnSendTextMessage(
					testDataProp.getProperty("send.Text.Message.by.Student.For.UnMute.Operation"));
			studentInBatchChatGroupPage.clickOnBackIcon();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing ValidateUn Mute Conversation: " + e.getMessage());
			logger.error("Error occured while testing Validate UnMute Conversation", e);
		}

		logger.info("Ending of testValidateUnMuteConversation method");
	}

	@Test(priority = 18, description = "Verify Tutor can able to TurnOffReplies to NewGroupChat")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to TurnOffReplies to NewGroupChat.")
	@Story(" Verify TurnOffReplies.")
	public void testTurnOffReplies() {
		logger.info("Starting of testTurnOffReplies method");

		try {
			batchChatGroup.clickOnSpecificBatchChatGroup();
			batchChatGroup.clickOnTurnOffOnReplies();
			batchChatGroup.clickOnBackIcon();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing TurnOffReplies: " + e.getMessage());
			logger.error("Error occured while testing TurnOffReplies", e);
		}

		logger.info("Ending of testTurnOffReplies method");
	}

	@Test(priority = 19, description = "Validating the TurnOffReplies by sending message in a group")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Validating the TurnOffReplies by sending message in a group.")
	@Story("Validate TurnOffReplies.")
	public void testValidateTurnOffReplies() {
		logger.info("Starting of testValidateTurnOffReplies method");

		try {
			studentInBatchChatGroupPage.clickOnSpecificBatchChatGroup();
			studentInBatchChatGroupPage.clickOnBackIcon();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Validate TurnOffReplies: " + e.getMessage());
			logger.error("Error occured while testing Validate TurnOffReplies", e);
		}

		logger.info("Ending of testValidateTurnOffReplies method");
	}

	@Test(priority = 20, description = "Verify Tutor can able to TurnOnReplies to New group chat")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Tutor can able to TurnOnReplies to New group chat.")
	@Story(" Verify TurnOnReplies.")
	public void testTurnOnReplies() {
		logger.info("Starting of testTurnOnReplies method");

		try {
			batchChatGroup.clickOnSpecificBatchChatGroup();
			batchChatGroup.clickOnTurnOffOnReplies();
			batchChatGroup.clickOnBackIcon();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing TurnOnReplies: " + e.getMessage());
			logger.error("Error occured while testing TurnOnReplies", e);
		}

		logger.info("Ending of testTurnOnReplies method");
	}

	@Test(priority = 21, description = "Validating the TurnOffReplies by sending message in a group.")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:  Validating the TurnOffReplies by sending message in a group.")
	@Story("Validate TurnOnReplies.")
	public void testValidateTurnOnReplies() {
		logger.info("Starting of testValidateTurnOnReplies method");

		try {
			studentInBatchChatGroupPage.clickOnSpecificBatchChatGroup();
			studentInBatchChatGroupPage.clickOnSendTextMessage(
					testDataProp.getProperty("send.Text.Message.by.Student.For.TurnOn.Operation"));
			studentInBatchChatGroupPage.clickOnBackIcon();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Validate TurnOnReplies: " + e.getMessage());
			logger.error("Error occured while testing Validate TurnOnReplies", e);
		}

		logger.info("Ending of testValidateTurnOnReplies method");
	}

	@Test(priority = 22, description = "Verify Tutor can able to view Group Information")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to view Group Information.")
	@Story(" Verify Group Information.")
	public void testBatchInformation() {
		logger.info("Starting of testGroupInformation method");

		try {
			batchChatGroup.clickOnSpecificBatchChatGroup();
			batchChatGroup.clickOnBatchInformation();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Batch Information: " + e.getMessage());
			logger.error("Error occured while testing Batch Information", e);
		}

		logger.info("Ending of testGroupInformation method");
	}

	@Test(priority = 23, description = "Verify Tutor can able to search a participant in group Information")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Tutor can able to search a participant in group Information.")
	@Story(" Verify Search Participant in Group Information.")
	public void testSearchParticipantInBatchInformation() {
		logger.info("Starting of testSearchParticipantInGroupInformation method");

		try {
			batchChatGroup.clickOnSearchParticipant(testDataProp.getProperty("search.For.Participant"));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing tSearch Participant InBatch Information: " + e.getMessage());
			logger.error("Error occured while testing Search Participant In Batch Information", e);
		}

		logger.info("Ending of testSearchParticipantInGroupInformation method");
	}

	@Test(priority = 24, description = "Verify Tutor can able to TurnOffReplies for a participant in group Information")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Tutor can able to TurnOffReplies for a participant in group Information.")
	@Story(" Verify Individual TurnOffReplies Participant.")
	public void testIndividualTurnOffRepliesParticipant() {
		logger.info("Starting of testIndividualTurnOffRepliesParticipant method");

		try {
			batchChatGroup.clickOnIndividualTurnOffOnReplies();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Individual TurnOffReplies Participant: " + e.getMessage());
			logger.error("Error occured while testing Individual TurnOffReplies ParticipantP", e);
		}

		logger.info("Ending of testIndividualTurnOffRepliesParticipant method");
	}

	@Test(priority = 26, description = "Validating  Individual TurnOffReplies by sending messages in Group Chat")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Validating  Individual TurnOffReplies by sending messages in Group Chat.")
	@Story(" Validate Individual TurnOffReplies Participant.")
	public void testValidateIndividualTurnOffRepliesParticipant() {
		logger.info("Starting of testValidateIndividualTurnOffRepliesParticipant method");

		try {
			studentInBatchChatGroupPage.clickOnSpecificBatchChatGroup();
			studentInBatchChatGroupPage.clickOnBackIcon();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Validate Individual TurnOffReplies Participant: " + e.getMessage());
			logger.error("Error occured while testing Validate Individual TurnOffReplies Participant", e);
		}

		logger.info("Ending of testValidateIndividualTurnOffRepliesParticipant method");
	}

	@Test(priority = 27, description = "Verify Tutor can able to TurnOnReplies for a participant in group Information")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to TurnOnReplies for a participant in group Information.")
	@Story(" Verify Individual TurnOnReplies Participant.")
	public void testIndividualTurnOnRepliesParticipant() {
		logger.info("Starting of testIndividualTurnOnRepliesParticipant method");

		try {
			batchChatGroup.clickOnIndividualTurnOffOnReplies();
			batchChatGroup.clickOnBackIconInBatch();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Individual TurnOnReplies Participant: " + e.getMessage());
			logger.error("Error occured while testing Individual TurnOnReplies Participant", e);
		}

		logger.info("Ending of testIndividualTurnOnRepliesParticipant method");
	}

	@Test(priority = 28, description = "Validating  Individual TurnOnReplies by sending messages in Group Chat")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Validating  Individual TurnOnReplies by sending messages in Group Chat.")
	@Story(" Validate Individual TurnOnReplies Participant.")
	public void testValidateIndividualTurnOnRepliesParticipant() {
		logger.info("Starting of testValidateIndividualTurnOnRepliesParticipant method");

		try {
			studentInBatchChatGroupPage.clickOnSpecificBatchChatGroup();
			studentInBatchChatGroupPage.clickOnSendTextMessage(
					testDataProp.getProperty("send.Text.Message.by.Student.For.TurnOn.Operation"));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Validate Individual TurnOnReplies Participant: " + e.getMessage());
			logger.error("Error occured while testing Validate Individual TurnOnReplies Participant", e);
		}

		logger.info("Ending of testValidateIndividualTurnOnRepliesParticipant method");
	}

	@Test(priority = 29, description = "Verify Tutor can able to Mute Conversation .")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to Mute Conversation .")
	@Story(" Verify Mute Conversation At Student End.")
	public void testMuteConversationAtStudentEnd() {
		logger.info("Starting of testMuteConversationAtStudentEnd method");

		try {
			studentInBatchChatGroupPage.clickOnSpecificBatchChatGroup();
			studentInBatchChatGroupPage.clickOnMuteOrUnmuteConversation();
			studentInBatchChatGroupPage.clickOnBackIcon();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing test Mute Conversation At Student End: " + e.getMessage());
			logger.error("Error occured while testing Mute Conversation At Student End", e);
		}

		logger.info("Ending of testMuteConversationAtStudentEnd method");
	}

	@Test(priority = 30, description = "Validating the Mute Conversation by sending message from Tutor end")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Validating the Mute Conversation by sending message from Tutor end.")
	@Story("Validate Mute Conversation.")
	public void testValidateMuteConversationAtStudentEnd() {
		logger.info("Starting of testValidateMuteConversationAtStudentEnd method");

		try {
			batchChatGroup.clickOnSpecificBatchChatGroup();
			batchChatGroup
					.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Tutor.For.Mute.Operation"));
			batchChatGroup.clickOnBackIcon();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Validate Mute Conversation At Student End: " + e.getMessage());
			logger.error("Error occured while testing Validate Mute Conversation At Student End", e);
		}

		logger.info("Ending of testValidateMuteConversationAtStudentEnd method");
	}

	@Test(priority = 31, description = "Verify Tutor can able to UnMute Conversation ")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to UnMute Conversation .")
	@Story(" Verify UnMute Conversation At Student End.")
	public void testUnMuteConversationAtStudentEnd() {
		logger.info("Starting of testUnMuteConversationAtStudentEnd method");

		try {
			studentInBatchChatGroupPage.clickOnSpecificBatchChatGroup();
			studentInBatchChatGroupPage.clickOnMuteOrUnmuteConversation();
			studentInBatchChatGroupPage.clickOnBackIcon();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Validate Mute Conversation At Student End: " + e.getMessage());
			logger.error("Error occured while testing Validate Mute Conversation At Student End", e);
		}

		logger.info("Ending of testUnMuteConversationAtStudentEnd method");
	}

	@Test(priority = 32, description = "Validating the UnMute Conversation by sending message from Tutor end ")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Validating the UnMute Conversation by sending message from Tutor end.")
	@Story(" Validate UnMute Conversation At Student End.")
	public void testValidateUnMuteConversationAtStudentEnd() {
		logger.info("Starting of testValidateUnMuteConversationAtStudentEnd method");

		try {
			batchChatGroup.clickOnSpecificBatchChatGroup();
			batchChatGroup.clickOnSendTextMessage(
					testDataProp.getProperty("send.Text.Message.by.Tutor.For.UnMute.Operation"));
			batchChatGroup.clickOnBackIcon();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Validate UnMute Conversation At Student End: " + e.getMessage());
			logger.error("Error occured while testing Validate UnMute Conversation At Student End", e);
		}

		logger.info("Ending of testValidateUnMuteConversationAtStudentEnd method");
	}

	@Test(priority = 33, description = "Verify Tutor can able to Cleat conversation in New group chat")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to Cleat conversation in New group chat")
	@Story(" Verify Clear Conversation.")
	public void testClearConversation() {
		logger.info("Starting of testClearConversation method");

		try {
			studentInBatchChatGroupPage.clickOnClearConversation();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Clear Conversation: " + e.getMessage());
			logger.error("Error occured while testing Clear Conversation", e);
		}

		logger.info("Ending of testClearConversation method");
	}

	@Test(priority = 34, description = "Verify Tutor can able to Cleat conversation in New group chat")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to Cleat conversation in New group chat")
	@Story(" Verify Clear Conversation.")
	public void testReportConversation() {
		logger.info("Starting of testClearConversation method");

		try {
			studentInBatchChatGroupPage.clickOnReportConversation();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Report Conversation: " + e.getMessage());
			logger.error("Error occured while testing Report Conversation", e);
		}

		logger.info("Ending of testClearConversation method");
	}

	@AfterClass
	@Parameters({ "udid1", "udid2" })
	public void quitDriver(String udid1, String udid2) {
		logger.info("Starting of quitDriver method in BiDirectionalBatchChatGroupTest");

		try {
			quitMobileDriver(udid1);
			quitMobileDriver(udid2);
		} catch (Exception e) {
			logger.error("Error occured while quitDriver", e);
		}

		logger.info("Starting of quitDriver method in BiDirectionalBatchChatGroupTest");
	}
}
