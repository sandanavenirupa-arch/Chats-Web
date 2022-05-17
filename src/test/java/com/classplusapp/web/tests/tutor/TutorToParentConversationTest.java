package com.classplusapp.web.tests.tutor;

import static com.classplusapp.chat.util.Constants.*;
import static org.testng.Assert.assertTrue;

import org.apache.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.classplusapp.web.pages.ChatsPage;
import com.classplusapp.web.pages.tutor.TutorConversationPage;
import com.classplusapp.web.tests.CommonChatConversationTest;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;

@Epic("Start a conversation")
@Feature("Tutor to Parent Conversation")
public class TutorToParentConversationTest extends CommonChatConversationTest {

	private WebDriver tutorDriver = null;
	private WebDriver parentDriver = null;
	private ChatsPage tutorChatsPage = null;
	private ChatsPage parentChatsPage = null;
	private TutorConversationPage tutorConversationPage = null;

	private static final Logger logger = Logger.getLogger(TutorToStudentConversationTest.class.getName());

	@BeforeClass
	@Parameters({ "browser" })
	public void initClassplusSiteLogin(String browser) throws Exception {
		logger.info("Starting of initClassplusSiteLogin method in TutorConversationTest");

		this.tutorDriver = super.loginClassPlusSite(browser, ORG_CODE, TUTOR_MOBILENUMBER, EMAIL_ADDRESS,
				WEB_DRIVER.TUTOR_DRIVER_TEST);
		this.tutorChatsPage = new ChatsPage(this.tutorDriver);

		this.parentDriver = super.loginClassPlusSite(browser, ORG_CODE, PARENT_MOBILE_NUBMER, EMAIL_ADDRESS,
				WEB_DRIVER.PARENT_ONE_DRIVER_TEST);
		this.parentChatsPage = new ChatsPage(this.parentDriver);

		this.tutorConversationPage = new TutorConversationPage(this.tutorDriver);

		logger.info("Ending of initClassplusSiteLogin method in TutorConversationTest");
	}

	@Test(priority = 1, description = "Verify Tutor and Parent can able to click Chats Tab ")
	@Description("Test Description:Verify Tutor and Parent can able to click Chats Tab")
	@Severity(SeverityLevel.MINOR)
	@Story("Verify Tutor and Parent can able to click Chats Tab")
	public void testChatsTabAtTutorAndParentEnd() {
		logger.info("Starting of testChatsTabAtTutorAndParentEnd method");

		try {
			// Tutor End
			super.testChatsTab(tutorChatsPage);
			super.testMoreOptionsImage(tutorChatsPage);
			super.testSearchBarLabel(tutorChatsPage);
			super.testMessageLabel(tutorChatsPage);

			// Parent End
			super.testChatsTab(parentChatsPage);
			super.testSearchBarLabel(parentChatsPage);
			super.testMessageLabel(parentChatsPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Chats Tab: " + e.getMessage());
			logger.error("Error occured while testing Chats Tab", e);
		}

		logger.info("Ending of testChatsTabAtTutorAndParentEnd method");
	}

	@Test(priority = 2, description = "Verify Start a conversation in moreOptions")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Start a conversation in moreOptions")
	@Story("Verify Start a conversation in moreOptions")
	public void testStartConversationByTutor() {
		logger.info("Starting of testStartConversation method");

		// Tutor initiated Conversation
		super.testStartConversation(tutorChatsPage);

		logger.info("Ending of testStartConversation method");
	}

	@Test(priority = 3, description = "Verify Filters for Parent")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Filters for Parent")
	@Story("Verify Filters for Parent")
	public void testFiltersForParent() {
		logger.info("Starting of testFiltersForParent method");

		try {
			// Filter and select the parent list
			super.testFilters(tutorChatsPage);
			super.testSelectParentInFilters(tutorChatsPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Filters: " + e.getMessage());
			logger.error("Error occured while testing Filters", e);
		}

		logger.info("Ending of testFiltersForParent method");
	}

	@Test(priority = 4, description = "Verify Search and Select Recipient")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Search and Select Recipient")
	@Story("Verify Search and Select Recipient")
	public void testSearchAndSelectRecipientByTutor() {
		logger.info("Starting of testSearchAndSelectRecipientByTutor method");

		try {
			// Tutor Search and select the Parent Recepient
			super.testSearchRecepientForParent(tutorChatsPage);
			super.testSelectParentRecepient(tutorChatsPage, tutorConversationPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Search Recipient : " + e.getMessage());
			logger.error("Error occured while testing Search Recipient", e);
		}

		logger.info("Ending of testSearchAndSelectRecipientByTutor method");
	}

	@Test(priority = 5, description = "Verify Tutor can able to send message in Chat Page")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Tutor can able to send message in Chat Page")
	@Story("Verify Send Message By Tutor")
	public void testSendMessageByTutor() {
		logger.info("Starting of testSendMessageByTutor method");

		try {
			super.testSendMessage(tutorChatsPage);

		} catch (Exception e) {
			logger.error("Error occured while testing Send Message By Tutor", e);
		}

		logger.info("Ending of testSendMessageByTutor method");
	}

	@Test(priority = 6, description = "Verify Select Recipient")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Select Recipient")
	@Story("Verify Select Recipient")
	public void testSearchAndSelectRecipientByParent() {
		logger.info("Starting of testSearchAndSelectRecipientByParent method");

		try {
			super.testSearchRecepientForTutor(parentChatsPage);
			super.testSelectTutorRecepient(parentChatsPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Search Recipient : " + e.getMessage());
			logger.error("Error occured while testing Search Recipient", e);
		}

		logger.info("Ending of testSearchAndSelectRecipientByParent method");
	}

	@Test(priority = 7, description = "Verify Parent can able to send message in Chat Page")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Parent can able to send message in Chat Page")
	@Story("Verify Send Message By Parent")
	public void testSendMessageByParent() {
		logger.info("Starting of testSendMessageByParent method");
		try {

			super.testSendMessage(parentChatsPage);

		} catch (Exception e) {
			logger.error("Error occured while testing Send Message By Tutor", e);
		}

		logger.info("Ending of testSendMessageByParent method");
	}

	@Test(priority = 8, description = "Verify Send Message With Blank Space By Parent")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Send Message With Blank Space By Parent")
	@Story("Verify Send Message With Blank Space By Parent")
	public void testSendMessageWithBlankSpaceByParentEnd() {
		logger.info("Starting of testSendMessageWithBlankSpaceByParentEnd method");

		try {
			assertTrue(parentChatsPage.getWriteSomethingHereTxt());
			parentChatsPage.clickOnClearQueryInWriteSomethingHere();
			parentChatsPage.clickOnWriteSomeThingHereLabel(testDataProp.getProperty(SEND_MESSAGE_WITH_BLANK_SPACE));
			parentChatsPage.clickOnEnterKeyUsingKeyBoard();

			super.testBlankMessage(parentChatsPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Send Message With Blank Space \" : " + e.getMessage());
			logger.error("Error occured while testing test Send Message With Blank Space", e);
		}

		logger.info("Ending of testSendMessageWithBlankSpaceByParentEnd method");
	}

	@DataProvider(name = "testDataForChatBox")
	public Object[] getDataFromDataprovider() {

		return new Object[] { "Hai1234Everyone", "123456789",
				"https://webp-gcp.classplusapp.com/messages/details?convId=626f62e42cf76e001256a30f",
				"someone@gmail.com", "@$%$##&*", "   Good  to  see     you",
				"à¦¹à¦¾à¦‡ à¦•à§�à¦²à¦¾à¦¸à¦ªà§�à¦²à¦¾à¦¸à§‡ à¦¸à¦¬à¦¾à¦‡à¦•à§‡ à¦¸à§�à¦¬à¦¾à¦—à¦¤à¦®" };

	}

	@Test(priority = 9, description = "Verify Parent Can Send HyperLink URL Or Not", dataProvider = "testDataForChatBox")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Parent Can Send HyperLink URL Or Not")
	@Story("Verify Parent Can Send HyperLink URL Or Not,  ")
	public void testSendMessageWithDifferentDataInChatBoxByParent(String testDataForChatBox) {
		logger.info("Starting of testSendMessageWithDifferentDataInChatBoxByParent method");

		try {
			super.testSendMessageWithDifferentValues(parentChatsPage, testDataForChatBox);

			String sentMessageTxt = parentChatsPage.getSendMessageTxt();
			String sentMrssage = sentMessageTxt.substring(0, sentMessageTxt.length() - 9);

			Assert.assertEquals(sentMrssage, testDataForChatBox);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing with different data sent  By Parent : " + e.getMessage());
			logger.error("Error occured while testing with different data sent By Parent", e);
		}

		logger.info("Ending of testSendMessageWithDifferentDataInChatBoxByParent method");
	}

	@Test(priority = 10, description = "Verify Send Message while clicking on enter key of keyboard")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Send Message while clicking on enter key of keyboard")
	@Story("Verify Send Message while clicking on enter key of keyboard")
	public void testSendMessageWithEnterKey() {
		logger.info("Starting of testSendMessageWithEnterKey method");

		try {
			assertTrue(parentChatsPage.getWriteSomethingHereTxt());
			parentChatsPage.clickOnClearQueryInWriteSomethingHere();
			parentChatsPage.clickOnWriteSomeThingHereLabel(testDataProp.getProperty(SEND_MESSAGE));
			parentChatsPage.clickOnEnterKeyUsingKeyBoard();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Send Message by clicking on enter key of keyboard \" : "
					+ e.getMessage());
			logger.error("Error occured while testing test Send Message by clicking on enter key of keyboard ", e);
		}

		logger.info("Ending of testSendMessageWithEnterKey method");
	}

	@Test(priority = 11, description = "Verify Add Document")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Add Document")
	@Story("Verify Add Document")
	public void testAddDocumentFileByTutorAndParent() {
		logger.info("Starting of testAddDocumentFileByTutorAndParent method");

		try {
			super.testAddDocumentFile(tutorChatsPage);
			super.testAddDocumentFile(parentChatsPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Add Document File : " + e.getMessage());
			logger.error("Error occured while testing Add Document File", e);
		}

		logger.info("Ending of testAddDocumentFileByTutorAndParent method");
	}

	@Test(priority = 12, description = "Verify Add Image")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Add Image")
	@Story("Verify Add Image")
	public void testAddImageFileByTutorAndParent() {
		logger.info("Starting of testAddImageFileByTutorAndParent method");

		try {
			super.testAddImageFile(tutorChatsPage);
			super.testAddImageFile(parentChatsPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Add Image File  : " + e.getMessage());
			logger.error("Error occured while testing Add Image File ", e);
		}

		logger.info("Ending of testAddImageFileByTutorAndParent method");
	}

	@Test(priority = 13, description = "Verify Tutor can able to Mute and UnMute Conversation for a Parent Conversation", invocationCount = 2)
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to Mute and UnMute Conversation for a Parent Conversation")
	@Story("Verify Mute and Unmute Conversation At Tutor End")
	public void testMuteOrUnmuteConversationByTutor() {
		logger.info("Starting of testMuteOrUnmuteConversationByTutor method");

		try {
			tutorChatsPage.clickOnMenuVerticalIcon();
			try {
				if (tutorChatsPage.isDisplayedImageMute()) {
					tutorChatsPage.clickOnMuteConversation();

					String muteConversationStudentEnd = tutorChatsPage.getMuteConversationTxt();
					Assert.assertEquals(muteConversationStudentEnd,
							expectedAssertionsProp.getProperty("toast.message.mute.conversation"));

					// Validating the mute conversation
					// assertTrue(tutorChatsPage.getImgMuteIcon(testDataProp.getProperty(STUDENT_RECEPIENT)));
				}
			} catch (Exception e) {

				tutorChatsPage.clickOnUnmuteConversation();

				String unmuteConversationStudentEnd = tutorChatsPage.getUnmuteConversationTxt();
				Assert.assertEquals(unmuteConversationStudentEnd,
						expectedAssertionsProp.getProperty("toast.message.unmute.conversation"));
			}

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Mute and Unmute Conversation By Tutor : " + e.getMessage());
			logger.error("Error occured while testing Mute and Unmute Conversation By Tutor", e);
		}

		logger.info("Ending of testMuteOrUnmuteConversationByTutor method");
	}

	@Test(priority = 14, description = "Verify Parent can able to Mute Conversation for a Tutor Conversation", invocationCount = 2)
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Parent can able to Mute Conversation for a Tutor Conversation")
	@Story("Verify Mute and Unmute Conversation At Parent End")
	public void testMuteOrUnmuteConversationByParent() {
		logger.info("Starting of testMuteOrUnmuteConversationByParent method");

		try {
			parentChatsPage.clickOnMenuVerticalIcon();
			try {
				if (parentChatsPage.isDisplayedImageMute()) {
					parentChatsPage.clickOnMuteConversation();

					String muteConversationStudentEnd = parentChatsPage.getMuteConversationTxt();
					Assert.assertEquals(muteConversationStudentEnd,
							expectedAssertionsProp.getProperty("toast.message.mute.conversation"));

					// Validating the mute conversation
					// assertTrue(parentChatsPage.getImgMuteIcon(testDataProp.getProperty(STUDENT_RECEPIENT)));
				}
			} catch (Exception e) {

				parentChatsPage.clickOnUnmuteConversation();

				String unmuteConversationStudentEnd = parentChatsPage.getUnmuteConversationTxt();
				Assert.assertEquals(unmuteConversationStudentEnd,
						expectedAssertionsProp.getProperty("toast.message.unmute.conversation"));
			}

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Mute and Unmute Conversation By Parent : " + e.getMessage());
			logger.error("Error occured while testing Mute and Unmute Conversation By Parent", e);
		}

		logger.info("Ending of testMuteOrUnmuteConversationByParent method");
	}

	@Test(priority = 15, description = "Verify Tutor can able to TurnOffOnReplies for a Parent Conversation", invocationCount = 2)
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Tutor can able to TurnOffOnReplies for a Parent Conversation")
	@Story("Verify TurnOffOnReplies")
	public void testTurnOffOnRepliesByTutor() {
		logger.info("Starting of testTurnOffOnRepliesByTutor method");

		try {
			tutorChatsPage.clickOnMenuVerticalIcon();
			try {
				if (tutorChatsPage.isDisplayedImgTurnOffReplies()) {
					tutorChatsPage.clickOnTurnOffReplies();

					String turnOffReplies = tutorChatsPage.getTurnedOffRepliesTxt();
					Assert.assertEquals(turnOffReplies,
							expectedAssertionsProp.getProperty("toast.message.replies.turnedOff"));

					String lblInfoTutorEnd = tutorChatsPage.getTurnedOffRepliesInfoTxt();
					Assert.assertEquals(lblInfoTutorEnd, expectedAssertionsProp.getProperty(TURN_OFF_REPLIES_INFO_TXT));

					String lblInfoStudentEnd = tutorChatsPage.getTurnedOffRepliesInfoTxt();
					Assert.assertEquals(lblInfoStudentEnd,
							expectedAssertionsProp.getProperty(VALIDATE_TURN_OFF_REPLIES));
				}
			} catch (Exception e) {
				tutorChatsPage.clickOnTurnOnReplies();

				String turnOnReplies = tutorChatsPage.getTurnedOnRepliesTxt();
				Assert.assertEquals(turnOnReplies,
						expectedAssertionsProp.getProperty("toast.message.replies.turnedOn"));

				super.testSendMessage(tutorChatsPage);
			}

		} catch (Exception e) {
			Assert.fail("Exception occured while testing TurnOffOnReplies By Tutor: " + e.getMessage());
			logger.error("Error occured while testing TurnOffOnReplies By Tutor", e);
		}

		logger.info("Ending of testTurnOffOnRepliesByTutor method");
	}

	@Test(priority = 16, description = "Verify Report Conversation in  Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Report Conversation in  Chat Page")
	@Story("Verify Report Conversation")
	public void testReportConversationByTutorAndParent() {
		logger.info("Starting of testReportConversationByTutorAndParent method");

		try {
			super.testReportConversation(tutorChatsPage);
			super.testReportConversation(parentChatsPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Report Conversation By Tutor and Parent : " + e.getMessage());
			logger.error("Error occured while testing Repor Conversation By Tutor and Parent", e);
		}

		logger.info("Ending of testReportConversationByTutorAndParent method");
	}

	@Test(priority = 17, description = "Verify Clear Conversation in  Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Clear Conversation in Chat Page.")
	@Story(" Verify Clear Conversation")
	public void testClearConversationByTutorAndParent() {
		logger.info("Starting of testClearConversationByTutorAndParent method");

		try {
			super.testClearConversation(tutorChatsPage);
			super.testClearConversation(parentChatsPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Clear Conversation By Tutor and Parent : " + e.getMessage());
			logger.error("Error occured while testing Clear Conversation  By Tutor and Parent", e);
		}

		logger.info("Ending of testClearConversationByTutorAndParent method");
	}

	@AfterClass
	public void quitDriver() {
		logger.info("Starting of quitDriver method");

		try {
			if (tutorDriver != null && parentDriver != null) {
				Thread.sleep(5000);
				this.loginPage.clickOnLogOut();
				this.quitDriver(WEB_DRIVER.TUTOR_DRIVER_TEST);
				this.quitDriver(WEB_DRIVER.PARENT_ONE_DRIVER_TEST);
				logger.info("Driver quit successfully");
			}
		} catch (Exception ex) {
			logger.error(ex.getMessage());
		}

		logger.info("Ending of quitDriver method");
	}

}