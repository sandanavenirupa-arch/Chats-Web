package com.classplusapp.web.tests.tutor;

import static com.classplusapp.chat.util.Constants.*;
import static org.testng.Assert.assertTrue;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.classplusapp.web.pages.ChatsPage;
import com.classplusapp.web.pages.ClassplusLoginPage;
import com.classplusapp.web.pages.student.StudentConversationPage;
import com.classplusapp.web.pages.tutor.TutorConversationPage;
import com.classplusapp.web.tests.CommonChatConversationTest;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;

@Epic("Batch-Chat-Group")
@Feature("Batch Group Convewrsation")
public class BatchChatGroupTest extends CommonChatConversationTest {

	private WebDriver tutorDriver = null;
	private WebDriver studentDriver = null;
	private ChatsPage tutorChatsPage = null;
	private ChatsPage studChatsPage = null;
	private ClassplusLoginPage loginPage = null;
	private TutorConversationPage tutorConversationPage = null;
	private StudentConversationPage studentConversationPage = null;

	private static final Logger logger = Logger.getLogger(BatchChatGroupTest.class.getName());

	@BeforeClass
	@Parameters({ "browser" })
	public void initClassplusSiteLogin(String browser) throws Exception {
		logger.info("Starting of initClassplusSiteLogin method in BatchChatGroupTest");

		this.tutorDriver = super.loginClassPlusSite(browser, ORG_CODE, TUTOR_MOBILENUMBER, EMAIL_ADDRESS,
				WEB_DRIVER.TUTOR_DRIVER_TEST);
		this.tutorChatsPage = new ChatsPage(this.tutorDriver);

		this.studentDriver = super.loginClassPlusSite(browser, ORG_CODE, STUDENTONE_MOBILE_NUMBER, EMAIL_ADDRESS,
				WEB_DRIVER.STUDENT_ONE_DRIVER_TEST);
		this.studChatsPage = new ChatsPage(this.studentDriver);

		this.loginPage = new ClassplusLoginPage(tutorDriver);
		this.tutorConversationPage = new TutorConversationPage(this.tutorDriver);
		this.studentConversationPage = new StudentConversationPage(this.studentDriver);

		logger.info("Ending of initClassplusSiteLogin method in BatchChatGroupTest");
	}

	@Test(priority = 1, description = "Verify Tutor can able to Search a Batch and Start a Conversation in it ")
	@Description("Test Description:Verify Tutor can able to Search a Batch and Start a Conversation in it ")
	@Severity(SeverityLevel.MINOR)
	@Story("Verify Search For Tutor Created Specify Batch")
	public void testSearchAndSelectForBatch() {
		logger.info("Starting of testSearchAndSelectForBatch method");

		try {
			// Tutor End
			super.testChatsTab(tutorChatsPage);

			tutorChatsPage.clickOnSearchRecipients(testDataProp.getProperty(SEARCH_FOR_BATCH));

			tutorChatsPage.clickOnBatchChatGroup(testDataProp.getProperty(SEARCH_FOR_BATCH));

			// Assertion for Batch label
			String LblBatchGroupHeaderName = tutorChatsPage.getBatchGroupHeaderNameTxt();
			Assert.assertEquals(LblBatchGroupHeaderName, expectedAssertionsProp.getProperty(BATCH_NAME_TXT));

			// Student End

			super.testChatsTab(studChatsPage);

			studChatsPage.clickOnSearchRecipients(testDataProp.getProperty(SEARCH_FOR_BATCH));

			studChatsPage.clickOnBatchChatGroup(testDataProp.getProperty(SEARCH_FOR_BATCH));

			// Assertion for Batch label String LblStudentEndBatchGroupHeaderName =

			String LblStudentEndBatchGroupHeaderName = studChatsPage.getBatchGroupHeaderNameTxt();
			Assert.assertEquals(LblStudentEndBatchGroupHeaderName, expectedAssertionsProp.getProperty(BATCH_NAME_TXT));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Search For Batch: " + e.getMessage());
			logger.error("Error occured while testing Search For Batch", e);
		}

		logger.info("Ending of testSearchAndSelectForBatch method");
	}

	@Test(priority = 2, description = "Verify Three dots Vertical Menu Options")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Three dots Vertical Menu Options")
	@Story("Verify Three dots Vertical Menu Options")
	public void testVerticalThreedotedMenu() {
		logger.info("Starting of testVerticalThreedotedMenu method");

		try {
			tutorChatsPage.clickOnMenuVerticalIcon();

			super.testClearConversation(tutorChatsPage);
			super.testLabelReportConversation(tutorChatsPage);
			super.testLabelBatchInformation(tutorChatsPage, tutorConversationPage);
			super.testLabelTurnOnOffReplies(tutorChatsPage);
			super.testLabelMuteAndUnmuteConversation(tutorChatsPage);

			this.loginPage.clickOutside();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing vertical three doted menu  : " + e.getMessage());
			logger.error("Error occured while testing vertical three doted menu ", e);
		}

		logger.info("Ending of testVerticalThreedotedMenu method");
	}

	@Test(priority = 2, description = "Verify Send Message With Blank Space")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Send Message With Blank Space")
	@Story("Verify Send Message With Blank Space")
	public void testSendMessageWithBlankSpaceByTutor() {
		logger.info("Starting of testSendMessageWithBlankSpaceByTutor method");

		try {
			assertTrue(tutorChatsPage.getWriteSomethingHereTxt());
			tutorChatsPage.clickOnClearQueryInWriteSomethingHere();
			tutorChatsPage.clickOnWriteSomeThingHereLabel(testDataProp.getProperty(SEND_MESSAGE_WITH_BLANK_SPACE));
			tutorChatsPage.clickOnEnterKeyUsingKeyBoard();

			String systemTime = this.currentSystemTime();
			String msgTimeStamp = tutorChatsPage.getMessageTimeStampTxt();
			logger.debug(msgTimeStamp);

			Assert.assertNotEquals(msgTimeStamp, systemTime);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Send Message With Blank Space \" : " + e.getMessage());
			logger.error("Error occured while testing test Send Message With Blank Space", e);
		}

		logger.info("Ending of testSendMessageWithBlankSpaceByTutor method");
	}
	
	@Test(priority = 3, description = "Verify Send Message With Blank Space")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Send Message With Blank Space")
	@Story("Verify Send Message With Blank Space")
	public void testSendMessageWithBlankSpaceByStudent() {
		logger.info("Starting of testSendMessageWithBlankSpaceByStudent method");

		try {
			assertTrue(studChatsPage.getWriteSomethingHereTxt());
			
			studChatsPage.clickOnClearQueryInWriteSomethingHere();
			studChatsPage.clickOnWriteSomeThingHereLabel(testDataProp.getProperty(SEND_MESSAGE_WITH_BLANK_SPACE));
			studChatsPage.clickOnEnterKeyUsingKeyBoard();

			Assert.assertNotEquals(studChatsPage.getMessageTimeStampTxt(),  this.currentSystemTime());

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Send Message With Blank Space \" : " + e.getMessage());
			logger.error("Error occured while testing test Send Message With Blank Space", e);
		}

		logger.info("Ending of testSendMessageWithBlankSpaceByTutor method");
	}

	@Test(priority = 4, description = "Verify Send Message using Enter Keyboard Button")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Send Message using Enter Keyboard Button")
	@Story("Verify Send Message using Enter Keyboard Button")
	public void testSendMessageWithEnterKeyByTutor() {
		logger.info("Starting of testSendMessageWithEnterKeyByTutor method");

		try {
			assertTrue(tutorChatsPage.getWriteSomethingHereTxt());
			tutorChatsPage.clickOnWriteSomeThingHereLabel(testDataProp.getProperty(SEND_MESSAGE));
			tutorChatsPage.clickOnEnterKeyUsingKeyBoard();

		} catch (Exception e) {
			Assert.fail("Exception occured while Send Message With Enter Key\" : " + e.getMessage());
			logger.error("Error occured while Send Message With Enter Key", e);
		}

		logger.info("Ending of testSendMessageWithEnterKeyByTutor method");
	}

	@Test(priority = 5, description = "Verify Send Message with Tinestamp")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Send Message with Tinestamp")
	@Story("Verify Send Message with Tinestamp")
	public void testValidateSendMessageWithTimeStamp() {
		logger.info("Starting of testValidateSendMessageWithTimeStamp method");

		try {
			super.testValidateSendMessage(tutorChatsPage, expectedAssertionsProp.getProperty(SEND_MESSAGE));

			String systemTime = this.currentSystemTime();
			String msgTimeStamp = tutorChatsPage.getMessageTimeStampTxt();
			logger.debug(msgTimeStamp);

			Assert.assertEquals(msgTimeStamp, systemTime);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Validate Send Message With Time Stamp\" : " + e.getMessage());
			logger.error("Error occured while testing Validate Send Message With Time Stamp", e);
		}

		logger.info("Ending of testValidateSendMessageWithTimeStamp method");
	}

	@Test(priority = 6, description = "Verify User is in Online or Active")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify User is in Online or Active")
	@Story("Verify User is in Online or Active")
	public void testChatTabWithGreenDot() {
		logger.info("Starting of testChatTabWithGreenDot method");

		try {
			tutorChatsPage.clickOnBatchsTab();

			assertTrue(studChatsPage.getWriteSomethingHereTxt());
			studChatsPage.clickOnWriteSomeThingHereLabel(testDataProp.getProperty(SEND_MESSAGE));
			studChatsPage.clickOnSendButton();

			// Testing Chat is in Active
			super.testChatsTab(tutorChatsPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Video Added In Batch\" : " + e.getMessage());
			logger.error("Error occured while testing Video Added In Batch", e);
		}

		logger.info("Ending of testChatTabWithGreenDot method");
	}

	@Test(priority = 7, description = "Verify Send Short And Long Message")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Send Short And Long Message")
	@Story("Verify Send Short And Long Message")
	public void testSendShortAndLongMessageByStudent() {
		logger.info("Starting of testSendShortAndLongMessageByStudent method");

		try {
			assertTrue(studChatsPage.getWriteSomethingHereTxt());

			// sending long message
			studChatsPage.clickOnWriteSomeThingHereLabel(testDataProp.getProperty(SEND_MESSAGE));
			studChatsPage.clickOnSendButton();

			// sending long message
			studChatsPage.clickOnWriteSomeThingHereLabel(testDataProp.getProperty(SEND_LONG_MESSAGE));
			studChatsPage.clickOnSendButton();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Send Short And Long Message\" : " + e.getMessage());
			logger.error("Error occured while testing  Send Short And Long Message", e);
		}

		logger.info("Ending of testSendShortAndLongMessageByStudent method");
	}

	@Test(priority = 8, description = "Verify Tutor can able to TurnOffOnReplies for a BatchChatGroup", invocationCount = 2)
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Tutor can able to TurnOffOnReplies for a BatchChatGroup")
	@Story("Verify TurnOffOnReplies for Batch-Chat-Group")
	public void testTurnOffOnRepliesByTutor() {
		logger.info("Starting of testTurnOffOnRepliesByTutor method");

		try {
			tutorChatsPage.clickOnSearchRecipients(testDataProp.getProperty(SEARCH_FOR_BATCH));

			tutorChatsPage.clickOnBatchChatGroup(testDataProp.getProperty(SEARCH_FOR_BATCH));

			// Assertion for Batch label
			String LblBatchGroupHeaderName = tutorChatsPage.getBatchGroupHeaderNameTxt();
			Assert.assertEquals(LblBatchGroupHeaderName, expectedAssertionsProp.getProperty(BATCH_NAME_TXT));

			tutorChatsPage.clickOnMenuVerticalIcon();
			try {
				if (tutorChatsPage.isDisplayedImgTurnOffReplies()) {
					tutorChatsPage.clickOnTurnOffReplies();

					String turnOffReplies = tutorChatsPage.getTurnedOffRepliesTxt();
					Assert.assertEquals(turnOffReplies, expectedAssertionsProp.getProperty(TOAST_FOR_TURNED_OFF_TXT));

					String lblInfoTutorEnd = tutorChatsPage.getTurnedOffRepliesInfoTxt();
					Assert.assertEquals(lblInfoTutorEnd,
							expectedAssertionsProp.getProperty(TURN_OFF_REPLIES_IN_BATCH_CHAT_GROUP_INFO_TXT));

					String lblInfoStudentEnd = studChatsPage.getTurnedOffRepliesInfoTxt();
					Assert.assertEquals(lblInfoStudentEnd,
							expectedAssertionsProp.getProperty(TURN_OFF_REPLIES_IN_BATCH_CHAT_GROUP_INFO_TXT));
				}
			} catch (Exception e) {
				tutorChatsPage.clickOnTurnOnReplies();

				String turnOnReplies = tutorChatsPage.getTurnedOnRepliesTxt();
				Assert.assertEquals(turnOnReplies, expectedAssertionsProp.getProperty(TOAST_FOR_TURNED_ON_TXT));

				super.testSendMessage(tutorChatsPage, testDataProp.getProperty(SEND_MESSAGE));

			}

		} catch (Exception e) {
			Assert.fail("Exception occured while testing TurnOffOnReplies By Tutor : " + e.getMessage());
			logger.error("Error occured while testing TurnOffOnReplies By Tutor ", e);
		}

		logger.info("Ending of testTurnOffOnRepliesByTutor method");
	}

	@Test(priority = 9, description = "Verify Tutor can able to View Batch Information")
	@Description("Test Description:Verify Tutor can able to View Batch Information")
	@Severity(SeverityLevel.MINOR)
	@Story("Verify Tutor can able to View Batch Information")
	public void testBatchInformation() {
		logger.info("Starting of testBatchInformation method");

		try {
			tutorChatsPage.clickOnMenuVerticalIcon();
			tutorConversationPage.clickOnBatchInformation();

			// Assertion for Batch label
			String LblBatchGroupHeaderName = tutorConversationPage.getGroupNameInBatchInformation();
			Assert.assertEquals(LblBatchGroupHeaderName, expectedAssertionsProp.getProperty(BATCH_NAME_TXT));

			// Assertion for Batch label
			Assert.assertEquals(tutorChatsPage.getParticipantCountTxt(),
					tutorChatsPage.getListOfParticipantsCountTxt());

			// tutorConversationPage.clickOnBackInGroupInformation();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing View and Edit Batch Group Name: " + e.getMessage());
			logger.error("Error occured while testing View and Edit Batch Group Name", e);
		}

		logger.info("Ending of testBatchInformation method");
	}

	@Test(priority = 10, description = "Verify Tutor can able to TurnOnOffReplies for a participant in Batch Information", invocationCount = 2)
	@Description("Test Description:Verify Tutor can able to TurnOnOffReplies for a participant in Batch Information")
	@Severity(SeverityLevel.MINOR)
	@Story("Verify Tutor can able to TurnOnOffReplies for a participant in Batch Information")
	public void testIndividualTurnOnOffRepliesInBatchGroup() {
		logger.info("Starting of testIndividualTurnOnOffRepliesInBatchGroup method");

		try {
			tutorChatsPage.clickOnIndividualMenuVerticalIcon(testDataProp.getProperty(STUDENT_RECEPIENT));

			if (tutorChatsPage.getTurnOffRepliesTxt().contains(" Turn off replies")) {
				tutorChatsPage.clickOnIndividualTurnOnOffReplies();

				String turnOffReplies = tutorChatsPage.getIndividualTurnedOnOffRepliesTxt();
				Assert.assertEquals(turnOffReplies,
						expectedAssertionsProp.getProperty(TOAST_FOR_INDIVIDUAL_TURNED_OFF_TXT));

				this.studChatsPage.refresh();

				String lblInfoStudentEnd = studChatsPage.getTurnedOffRepliesInfoTxt();
				Assert.assertEquals(lblInfoStudentEnd, expectedAssertionsProp.getProperty(VALIDATE_TURN_OFF_REPLIES));
			} else {
				tutorChatsPage.clickOnIndividualTurnOnOffReplies();

				String turnOnReplies = tutorChatsPage.getIndividualTurnedOnOffRepliesTxt();
				Assert.assertEquals(turnOnReplies,
						expectedAssertionsProp.getProperty(TOAST_FOR_INDIVIDUAL_TURNED_OFF_TXT));

				this.studChatsPage.refresh();

				super.testSendMessage(studChatsPage, testDataProp.getProperty(SEND_MESSAGE));

			}

		} catch (Exception e) {
			// Assert.fail("Exception occured while testing Individual TurnOnOffReplies In
			// Batch Group: " + e.getMessage());
			logger.error("Error occured while testing Individual TurnOnOffReplies In Batch Group", e);
		}

		logger.info("Ending of testIndividualTurnOnOffRepliesInBatchGroup method");
	}

	@Test(priority = 11, description = "Verify Back Navigation From BatchInformation")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Back Navigation From BatchInformation")
	@Story("Verify Back Navigation From BatchInformation")
	public void testBackNavigationFromBatchInformation() {
		logger.info("Starting of testBackNavigationFromBatchInformation method");

		try {
			tutorChatsPage.clickOnBackInGroupInformation();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Back Navigation from BatchInformation : " + e.getMessage());
			logger.error("Error occured while testing  Back Navigation from BatchInformation", e);
		}

		logger.info("Ending of testBackNavigationFromBatchInformation method");
	}

	@Test(priority = 12, description = "Verify Tutor can able to Mute and UnMute Conversation for a BatchChatGroup", invocationCount = 2)
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to Mute and UnMute Conversation for a BatchChatGroup")
	@Story("Verify Mute and Unmute Conversation for a BatchChatGroup")
	public void testMuteOrUnmuteConversationByTutor() {
		logger.info("Starting of testMuteOrUnmuteConversationByTutor method");

		try {
			tutorChatsPage.clickOnMenuVerticalIcon();

			try {
				if (tutorChatsPage.isDisplayedImageMute()) {

					tutorChatsPage.clickOnMuteConversation();

					String muteConversationStudentEnd = tutorChatsPage.getMuteConversationTxt();
					Assert.assertEquals(muteConversationStudentEnd,
							expectedAssertionsProp.getProperty(TOAST_FOR_MUTE_CONVERSATION_TXT));

					// Validating the mute conversation
					assertTrue(tutorChatsPage.getImgMuteIcon(testDataProp.getProperty(STUDENT_RECEPIENT)));
				}
			} catch (Exception e) {

				tutorChatsPage.clickOnUnmuteConversation();

				String unmuteConversationStudentEnd = tutorChatsPage.getUnmuteConversationTxt();
				Assert.assertEquals(unmuteConversationStudentEnd,
						expectedAssertionsProp.getProperty(TOAST_FOR_UNMUTE_CONVERSATION_TXT));
			}

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Mute and Unmute Conversation By Tutor for a Batch Group : "
					+ e.getMessage());
			logger.error("Error occured while testing Mute and Unmute Conversation By Tutor for a Batch Group", e);
		}

		logger.info("Ending of testMuteOrUnmuteConversationByTutor method");
	}

	@Test(priority = 13, description = "Verify Student can able to Mute and UnMute Conversation for a BatchChatGroup", invocationCount = 2)
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Student can able to Mute and UnMute Conversation for a BatchChatGroup")
	@Story("Verify Student can able to Mute and UnMute Conversation for a BatchChatGroup")
	public void testMuteOrUnmuteConversationByStudent() {
		logger.info("Starting of testMuteOrUnmuteConversationByStudent method");

		try {
			studChatsPage.clickOnMenuVerticalIcon();
			try {
				if (studChatsPage.isDisplayedImageMute()) {
					studChatsPage.clickOnMuteConversation();

					String muteConversationStudentEnd = studChatsPage.getMuteConversationTxt();
					Assert.assertEquals(muteConversationStudentEnd,
							expectedAssertionsProp.getProperty(TOAST_FOR_MUTE_CONVERSATION_TXT));

					// Validating the mute conversation
					assertTrue(studChatsPage.getImgMuteIcon(testDataProp.getProperty(SEARCH_FOR_TUTOR_RECEPIENT)));
				}
			} catch (Exception e) {

				studChatsPage.clickOnUnmuteConversation();

				String unmuteConversationStudentEnd = studChatsPage.getUnmuteConversationTxt();
				Assert.assertEquals(unmuteConversationStudentEnd,
						expectedAssertionsProp.getProperty(TOAST_FOR_UNMUTE_CONVERSATION_TXT));

			}

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Mute and Unmute Conversation By Student : " + e.getMessage());
			logger.error("Error occured while testing Mute and Unmute Conversation By Student", e);
		}

		logger.info("Ending of testMuteOrUnmuteConversationByStudent method");
	}

	@Test(priority = 14, description = "Verify Tutor can able to send message in Batch Group Chat Page")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Tutor can able to send message in Batch Group Chat Page")
	@Story("Verify Send Message By Tutor in Batch Group")
	public void testSendMessageByTutorInBatchGroup() {
		logger.info("Starting of testSendMessageByTutorInBatchGroup method");

		try {
			super.testSendMessage(tutorChatsPage, testDataProp.getProperty(SEND_MESSAGE));

			super.testValidateReceivedMessage(studChatsPage, expectedAssertionsProp.getProperty(SEND_MESSAGE));

		} catch (Exception e) {
			logger.error("Error occured while testing Send Message in Batch Group  By Tutor", e);
		}

		logger.info("Ending of testSendMessageByTutorInBatchGroup method");
	}

	@Test(priority = 15, description = "Verify Student can able to send message in Batch Group Chat Page")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Student can able to send message in Batch Group Chat Page")
	@Story("Verify Send Message By Student in Batch Group")
	public void testSendMessageByStudentInBatchGroup() {
		logger.info("Starting of testSendMessageByStudentInBatchGroup method");

		try {
			super.testSendMessage(studChatsPage, testDataProp.getProperty(SEND_MESSAGE));

			super.testValidateReceivedMessage(tutorChatsPage, expectedAssertionsProp.getProperty(SEND_MESSAGE));

		} catch (Exception e) {
			logger.error("Error occured while testing Send Message in Batch Group  By Student", e);
		}

		logger.info("Ending of testSendMessageByStudentInBatchGroup method");
	}

	@Test(priority = 16, description = "Verify Report Conversation in Batch Group")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Report Conversation in Batch Group")
	@Story("Verify Report Conversation")
	public void testReportConversationByTutorAndStudent() {
		logger.info("Starting of testReportConversationByTutorAndStudent method");

		try {
			super.testReportConversation(tutorChatsPage);
			super.testReportConversation(studChatsPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Report Conversation By Tutor and Student : " + e.getMessage());
			logger.error("Error occured while testing Repor Conversation By Tutor and Student", e);
		}

		logger.info("Ending of testReportConversationByTutorAndStudent method");
	}

	@Test(priority = 17, description = "Verify Clear Conversation in Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Clear Conversation in Chat Page.")
	@Story(" Verify Clear Conversation")
	public void testClearConversationByTutorAndStudent() {
		logger.info("Starting of testClearConversationByTutorAndStudent method");

		try {
			super.testClearConversation(tutorChatsPage);
			super.testClearConversation(studChatsPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Clear Conversation By Tutor and Student : " + e.getMessage());
			logger.error("Error occured while testing Clear Conversation  By Tutor and Studen", e);
		}

		logger.info("Ending of testClearConversationByTutorAndStudent method");
	}

	@Test(priority = 18, description = "Verify Add Document")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Add Document")
	@Story("Verify Add Document")
	public void testAddDocumentFileByTutorAndStudent() {
		logger.info("Starting of testAddDocumentFileByTutor method");

		try {
			super.testAddDocumentFile(tutorChatsPage);
			super.testAddDocumentFile(studChatsPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Add Document File : " + e.getMessage());
			logger.error("Error occured while testing Add Document File", e);
		}

		logger.info("Ending of testAddDocumentFileByTutor method");
	}

	@Test(priority = 19, description = "Verify Add Image in Batch Group")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Add Image in Batch Group")
	@Story("Verify Add Image")
	public void testAddImageFileByTutorAndStudent() {
		logger.info("Starting of testAddImageFileByTutor method");

		try {
			super.testAddImageFile(tutorChatsPage);
			super.testAddImageFile(studChatsPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Add Image File  : " + e.getMessage());
			logger.error("Error occured while testing Add Image File ", e);
		}

		logger.info("Ending of testAddImageFileByTutor method");
	}

	@Test(priority = 20, description = "Verify Tutor a can able to copy a message in a batch chat group ")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to copy a message in a batch chat group ")
	@Story("Verify Copy Message in Batch Chat Group")
	public void testCopyMessageByTutor() {
		logger.info("Starting of testCopyMessageByTutor method");

		try {
			super.testCopyMessage(tutorChatsPage);
			super.testCopyMessage(studChatsPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Copy Single Message By Tutor and Student : " + e.getMessage());
			logger.error("Error occured while testing Copy Message By Tutor and Student", e);
		}

		logger.info("Ending of testCopyMessageByTutor method");
	}

	@Test(priority = 21, description = "Verify Tutor can able to delete single message in a batch chat group")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to delete single message in a batch chat group")
	@Story("Verify Delete Single Message in Batch Chat Group")
	public void testDeleteSingleMessageByTutor() {
		logger.info("Starting of testDeleteSingleMessageByTutor method");

		try {
			super.testDeleteSingleMessage(tutorChatsPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Delete Single Message By Tutor : " + e.getMessage());
			logger.error("Error occured while testing Delete Single Message  By Tutor", e);
		}

		logger.info("Ending of testDeleteSingleMessageByTutor method");
	}

	@AfterClass
	public void quitDriver() {
		logger.info("Starting of quitDriver method");

		try {
			if (tutorDriver != null && studentDriver != null) {
				Thread.sleep(5000);
				this.loginPage.clickOnLogOut();
				this.quitDriver(WEB_DRIVER.TUTOR_DRIVER_TEST);
				this.quitDriver(WEB_DRIVER.STUDENT_ONE_DRIVER_TEST);

				logger.info("Driver quit successfully");
			}
		} catch (Exception ex) {
			logger.error(ex.getMessage());
		}

		logger.info("Ending of quitDriver method");
	}
}
