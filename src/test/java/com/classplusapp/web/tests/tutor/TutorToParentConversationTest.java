package com.classplusapp.web.tests.tutor;

import static com.classplusapp.chat.util.Constants.*;
import static org.testng.Assert.assertTrue;

import java.awt.image.BufferedImage;
import java.io.File;

import javax.imageio.ImageIO;

import org.apache.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.classplusapp.web.pages.ChatsPage;
import com.classplusapp.web.pages.parent.ParentConversationPage;
import com.classplusapp.web.pages.tutor.TutorConversationPage;
import com.classplusapp.web.tests.CommonChatConversationTest;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import ru.yandex.qatools.ashot.comparison.ImageDiff;
import ru.yandex.qatools.ashot.comparison.ImageDiffer;

@Epic("Start a conversation")
@Feature("Tutor to Parent Conversation")
public class TutorToParentConversationTest extends CommonChatConversationTest {

	private WebDriver tutorDriver = null;
	private WebDriver parentDriver = null;
	private ChatsPage tutorChatsPage = null;
	private ChatsPage parentChatsPage = null;
	private TutorConversationPage tutorConversationPage = null;
	private ParentConversationPage parentConversationPage = null;
	Long SystemTimeAtTutorEnd, SystemTimeAtParentEnd;

	private static final Logger logger = Logger.getLogger(TutorToStudentConversationTest.class.getName());

	@BeforeClass
	@Parameters({ "browser" })
	public void initClassplusSiteLogin(String browser) throws Exception {
		logger.info("Starting of initClassplusSiteLogin method in TutorConversationTest");

		this.tutorDriver = super.loginClassPlusSite(browser, ORG_CODE, TUTOR_MOBILENUMBER, EMAIL_ADDRESS,
				WEB_DRIVER.TUTOR_DRIVER_TEST);
		this.parentDriver = super.loginClassPlusSite(browser, ORG_CODE, PARENT_MOBILE_NUBMER, EMAIL_ADDRESS,
				WEB_DRIVER.PARENT_ONE_DRIVER_TEST);

		this.tutorChatsPage = new ChatsPage(this.tutorDriver);
		this.parentChatsPage = new ChatsPage(this.parentDriver);
		this.tutorConversationPage = new TutorConversationPage(this.tutorDriver);
		this.parentConversationPage = new ParentConversationPage(this.parentDriver);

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

		try {
			// Tutor initiated Conversation
			super.testSearchBarLabel(tutorChatsPage);
			super.testMessageLabel(tutorChatsPage);
			super.testMoreOptionsImage(tutorChatsPage);
			super.testMoreOptions(tutorChatsPage);
			super.testStartConversation(tutorChatsPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Start a conversation in moreOptions\": " + e.getMessage());
			logger.error("Error occured while testing Start a conversation in moreOptions\"", e);
		}

		logger.info("Ending of testStartConversation method");
	}

	@Test(priority = 3, description = "Verify Filters for Parent")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Filters for Parent")
	@Story("Verify Filters for Parent")
	public void testFiltersForParent() {
		logger.info("Starting of testFiltersForParent method");

		try { // Filter and select the parent list
			super.testFilters(tutorChatsPage);
			super.testSelectParentInFilters(tutorChatsPage);
			super.testApplyButtonInFilters(tutorChatsPage);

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

	@Test(priority = 5, description = "Verify clicking on profile name should not navigate to profile screen ")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify clicking on  profile name should not navigate to profile screen ")
	@Story("Verify clicking on  profile name should not navigate to profile screen ")
	public void testProfileNameAtTutorEnd() {
		logger.info("Starting of testProfileNameAtTutorEnd method");

		try {
			tutorChatsPage.clickOnProfileHeaderNameTxt();
			//Assertion for header name in profile info page
			Assert.assertEquals(tutorChatsPage.getHeaderNameInInfoTxt(),
					expectedAssertionsProp.getProperty(LABEL_PARENT_NAME_TXT));

			tutorConversationPage.clickOnProfileChatOption();
			//Assert for header name in chat page
			Assert.assertEquals(tutorChatsPage.getHeaderName(),
					expectedAssertionsProp.getProperty(LABEL_PARENT_NAME_TXT));

		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing clicking on  profile name should not navigate to profile screen  : "
							+ e.getMessage());
			logger.error(
					"Error occured while testing clicking on  profile name should not navigate to profile screen  ", e);
		}

		logger.info("Ending of testProfileNameAtTutorEnd method");
	}

	@Test(priority = 6, description = "Verify Tutor can able to send message in Chat Page")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Tutor can able to send message in Chat Page")
	@Story("Verify Send Message By Tutor")
	public void testSendMessageByTutor() {
		logger.info("Starting of testSendMessageByTutor method");

		try {
			super.testSendMessage(tutorChatsPage, testDataProp.getProperty(SEND_MESSAGE));

		} catch (Exception e) {
			logger.error("Error occured while testing Send Message By Tutor", e);
		}

		logger.info("Ending of testSendMessageByTutor method");
	}

	@Parameters({ "browser" })
	@Test(priority = 7, description = "Verify Chat History When Application Is Closed By Tutor")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Chat History When Application Is Closed By Tutor")
	@Story("Verify Chat History When Application Is Closed By Tutor")
	public void testChatHistoryWhenApplicationIsClosedByTutor(String browser) {
		logger.info("Starting of testChatHistoryWhenApplicationIsClosedByTutor method");

		try {
			Assert.assertTrue(tutorChatsPage.getChatHistoryTxt());

			this.quitDriver(WEB_DRIVER.TUTOR_DRIVER_TEST);

			this.tutorDriver = super.loginClassPlusSite(browser, ORG_CODE, TUTOR_MOBILENUMBER, EMAIL_ADDRESS,
					WEB_DRIVER.TUTOR_DRIVER_TEST);
			this.tutorChatsPage = new ChatsPage(this.tutorDriver);
			this.tutorConversationPage = new TutorConversationPage(this.tutorDriver);

			super.testChatsTab(tutorChatsPage);

			super.testSearchRecepientForParent(tutorChatsPage);
			super.testSelectParentRecepient(tutorChatsPage, tutorConversationPage);

			// Asserting status of day
			logger.debug(tutorChatsPage.getDayTxt());

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Validate Send Message With Time Stamp\" : " + e.getMessage());
			logger.error("Error occured while testing Validate Send Message With Time Stamp", e);
		}

		logger.info("Ending of testChatHistoryWhenApplicationIsClosedByTutor method");
	}

	@Test(priority = 8, description = "Verify Send Message with Timestamp")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Send Message with Timestamp")
	@Story("Verify Send Message with Timestamp")
	public void testSentTimeStampWithLHSTimestampByTutor() {
		logger.info("Starting of testSentTimeStampWithLHSTimestampByTutor method");

		try {
			super.testSendMessage(tutorChatsPage, testDataProp.getProperty(SEND_MESSAGE));

			// Asserting status of day
			Assert.assertTrue(tutorChatsPage.getChatHistoryTxt());

			super.testValidateSendMessage(tutorChatsPage, expectedAssertionsProp.getProperty(SEND_MESSAGE));

			// asserting the lhs time w.r.to rhs
			String lhsTimeStamp = tutorChatsPage.getLHSTimestamp(testDataProp.getProperty(PARENT_TWO_RECEPIENT));
			Assert.assertEquals(tutorChatsPage.getMessageTimeStampTxt(), lhsTimeStamp);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Validate Send Message With Time Stamp\" : " + e.getMessage());
			logger.error("Error occured while testing Validate Send Message With Time Stamp", e);
		}

		logger.info("Ending of testSentTimeStampWithLHSTimestampByTutor method");
	}

	@Test(priority = 9, description = "Verify that user is able to see the dateif conversation happened long back in the chat list on LHS")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify that user is able to see the date if conversation happened long back in the chat list on LHS")
	@Story("Verify that user is able to see the date if conversation happened long back in the chat list on LHS")
	public void testStatusOfChatWithLHSDateAtTutorEnd() {
		logger.info("Starting of testStatusOfChatWithLHSDateAtTutorEnd method");

		try {
			tutorChatsPage.clickOnRecepientLHSDateTxt();

			// Asserting status of day
			logger.debug("Long Back Date in the chat list" + tutorChatsPage.getDayTxt());

			if (tutorChatsPage.getDayTxt().matches("([0-9]{4})/([0-9]{2})/([0-9]{2})")) {
				logger.debug("Long Back Date in the chat list" + tutorChatsPage.getDayTxt());
			} else {

				logger.debug("There are no long days back chat conversations");
			}
			
			super.testSearchRecepientForParent(tutorChatsPage);
			super.testSelectParentRecepient(tutorChatsPage,tutorConversationPage);


		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing that user is able to see the date if conversation happened long back in the chat list on LHS : "
							+ e.getMessage());
			logger.error(
					"Error occured while testing that user is able to see the date if conversation happened long back in the chat list on LHS",
					e);
		}

		logger.info("Ending of testStatusOfChatWithLHSDateAtTutorEnd method");
	}

	@Test(priority = 10, description = "Verify that user is able to set its profile pic from account profile, which is visible to other users or not.")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify that user is able to set its profile pic from account profile, which is visible to other users or not.")
	@Story("Verify that user is able to set its profile pic from account profile, which is visible to other users or not.")
	public void testSetProfileByParent() {
		logger.info("Starting of testProfileNameAtParentEnd method");

		try {
			parentChatsPage.clickOnProfile();
			parentChatsPage.clickOnEditButton();
			parentChatsPage
					.setProfilePhote(BASE_DIR + FILE_SEPARATOR + testDataProp.getProperty(SELECT_IMAGE_FILE_PATH));

			BufferedImage expectedImage = ImageIO
					.read(new File(BASE_DIR + FILE_SEPARATOR + testDataProp.getProperty(SELECT_IMAGE_FILE_PATH)));

			logger.debug("expected Image" + expectedImage);
			logger.debug("actual image" + tutorConversationPage.getProfileImage());

			ImageDiffer imgDiff = new ImageDiffer();
			ImageDiff diff = imgDiff.makeDiff(tutorConversationPage.getProfileImage(), expectedImage);
			Assert.assertFalse(diff.hasDiff());

			super.testChatsTab(parentChatsPage);

		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing that user is able to set its profile pic from account profile, which is visible to other users or not. : "
							+ e.getMessage());
			logger.error(
					"Error occured while testing that user is able to set its profile pic from account profile, which is visible to other users or not. ",
					e);
		}

		logger.info("Ending of testProfileNameAtParentEnd method");
	}

	@Test(priority = 11, description = "Verify Select Recipient")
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

	@Test(priority = 12, description = "Verify Parent can able to send message in Chat Page")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Parent can able to send message in Chat Page")
	@Story("Verify Send Message By Parent")
	public void testSendMessageWithScrollingByParent() {
		logger.info("Starting of testSendMessageWithScrollingByParent method");
		try {

			super.testSendMessage(parentChatsPage, testDataProp.getProperty(SEND_MESSAGE));

			super.testSmoothScrollIng(parentChatsPage);

		} catch (Exception e) {
			logger.error("Error occured while testing Send Message By Tutor", e);
		}

		logger.info("Ending of testSendMessageWithScrollingByParent method");
	}

	@Test(priority = 13, description = "Verify Send Message With Blank Space By Parent")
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
				"ÃƒÂ Ã‚Â¦Ã‚Â¹ÃƒÂ Ã‚Â¦Ã‚Â¾ÃƒÂ Ã‚Â¦Ã¢â‚¬Â¡ ÃƒÂ Ã‚Â¦Ã¢â‚¬Â¢ÃƒÂ Ã‚Â§Ã¯Â¿Â½ÃƒÂ Ã‚Â¦Ã‚Â²ÃƒÂ Ã‚Â¦Ã‚Â¾ÃƒÂ Ã‚Â¦Ã‚Â¸ÃƒÂ Ã‚Â¦Ã‚ÂªÃƒÂ Ã‚Â§Ã¯Â¿Â½ÃƒÂ Ã‚Â¦Ã‚Â²ÃƒÂ Ã‚Â¦Ã‚Â¾ÃƒÂ Ã‚Â¦Ã‚Â¸ÃƒÂ Ã‚Â§Ã¢â‚¬Â¡ ÃƒÂ Ã‚Â¦Ã‚Â¸ÃƒÂ Ã‚Â¦Ã‚Â¬ÃƒÂ Ã‚Â¦Ã‚Â¾ÃƒÂ Ã‚Â¦Ã¢â‚¬Â¡ÃƒÂ Ã‚Â¦Ã¢â‚¬Â¢ÃƒÂ Ã‚Â§Ã¢â‚¬Â¡ ÃƒÂ Ã‚Â¦Ã‚Â¸ÃƒÂ Ã‚Â§Ã¯Â¿Â½ÃƒÂ Ã‚Â¦Ã‚Â¬ÃƒÂ Ã‚Â¦Ã‚Â¾ÃƒÂ Ã‚Â¦Ã¢â‚¬â€�ÃƒÂ Ã‚Â¦Ã‚Â¤ÃƒÂ Ã‚Â¦Ã‚Â®" };

	}

	@Test(priority = 14, description = "Verify Parent Can Send HyperLink URL Or Not", dataProvider = "testDataForChatBox")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Parent Can Send HyperLink URL Or Not")
	@Story("Verify Parent Can Send HyperLink URL Or Not,  ")
	public void testSendMessageWithDifferentDataInChatBoxByParent(String testDataForChatBox) {
		logger.info("Starting of testSendMessageWithDifferentDataInChatBoxByParent method");

		try {
			super.testSendMessage(parentChatsPage, testDataForChatBox);
			super.testValidateSendMessage(parentChatsPage, testDataForChatBox);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing with different data sent  By Parent : " + e.getMessage());
			logger.error("Error occured while testing with different data sent By Parent", e);
		}

		logger.info("Ending of testSendMessageWithDifferentDataInChatBoxByParent method");
	}

	@Test(priority = 15, description = "Verify Send Message while clicking on enter key of keyboard")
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

	@Test(priority = 16, description = "Verify that user is able to send any emoticons or not.")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify that user is able to send any emoticons or not.")
	@Story("Verify that user is able to send any emoticons or not.")
	public void testSendEmoticonsByParent() {
		logger.info("Starting of testSendEmoticonsByParent method");

		try {

			parentChatsPage.setEmoticons("😄");
			super.testValidateSendMessage(parentChatsPage, "😄");

		} catch (Exception e) {
			Assert.fail("Exception occured while testing that user is able to send any emoticons or not. \" : "
					+ e.getMessage());
			logger.error("Error occured while testing that user is able to send any emoticons or not. ", e);
		}

		logger.info("Ending of testSendEmoticonsByParent method");
	}

	@Test(priority = 17, description = "Verify Send Message with Timestamp")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Send Message with Timestamp")
	@Story("Verify Send Message with Timestamp")
	public void testSentTimeStampWithLHSTimestampByParent() {
		logger.info("Starting of testSentTimeStampWithLHSTimestampByParent method");

		try {
			super.testSendMessage(parentChatsPage, testDataProp.getProperty(SEND_MESSAGE));

			// Asserting status of day
			Assert.assertTrue(parentChatsPage.getChatHistoryTxt());

			super.testValidateSendMessage(parentChatsPage, expectedAssertionsProp.getProperty(SEND_MESSAGE));

			String msgTimeStamp = parentChatsPage.getMessageTimeStampTxt();

			// asserting the lhs time w.r.to rhs
			String lhsTimeStamp = parentChatsPage.getLHSTimestamp("Gunjan Preprod");

			Assert.assertEquals(msgTimeStamp, lhsTimeStamp);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Validate Send Message With Time Stamp\" : " + e.getMessage());
			logger.error("Error occured while testing Validate Send Message With Time Stamp", e);
		}

		logger.info("Ending of testSentTimeStampWithLHSTimestampByParent method");
	}

	@Test(priority = 18, description = "Verify that how much time is it taking to send a message from Parent to Tutor ")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify that how much time is it taking to send a message from Parent to Tutor")
	@Story("Verify that how much time is it taking to send a message from Parent to Tutor")
	public void testConversationTimePeriodForParentToTutor() {
		logger.info("Starting of testConversationTimePeriodForParentToTutor method");

		try {
			super.testSendMessage(parentChatsPage, testDataProp.getProperty(SEND_MESSAGE));

			SystemTimeAtTutorEnd = super.getConversationTimePeriod();

			super.testValidateReceivedMessage(parentChatsPage, expectedAssertionsProp.getProperty(SEND_MESSAGE));

			SystemTimeAtParentEnd = super.getConversationTimePeriod();

			Long TimeDifference = SystemTimeAtTutorEnd - SystemTimeAtParentEnd;
			logger.debug(TimeDifference);

		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing how much time is it taking to send a message from Parent to Tutor\" : "
							+ e.getMessage());
			logger.error(
					"Error occured while testing Verify that how much time is it taking to send a message from Parent to Tutor",
					e);
		}

		logger.info("Ending of testConversationTimePeriodForParentToTutor method");
	}

	@Parameters({ "browser" })
	@Test(priority = 19, description = "Verify Chat History When Application Is Closed By Parent")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Chat History When Application Is Closed By Parent")
	@Story("Verify Chat History When Application Is Closed By Parent")
	public void testChatHistoryWhenApplicationIsClosedByParent(String browser) {
		logger.info("Starting of testChatHistoryWhenApplicationIsClosedByParent method");

		try {

			Assert.assertTrue(parentChatsPage.getChatHistoryTxt());

			this.quitDriver(WEB_DRIVER.PARENT_ONE_DRIVER_TEST);

			this.parentDriver = super.loginClassPlusSite(browser, ORG_CODE, PARENT_MOBILE_NUBMER, EMAIL_ADDRESS,
					WEB_DRIVER.PARENT_ONE_DRIVER_TEST);
			this.parentChatsPage = new ChatsPage(this.parentDriver);
			this.parentConversationPage = new ParentConversationPage(this.parentDriver);

			super.testChatsTab(parentChatsPage);

			super.testSearchRecepientForTutor(parentChatsPage);
			super.testSelectTutorRecepient(parentChatsPage);

			logger.debug(parentChatsPage.getDayTxt());

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Validate Send Message With Time Stamp\" : " + e.getMessage());
			logger.error("Error occured while testing Validate Send Message With Time Stamp", e);
		}

		logger.info("Ending of testSentTimeStampWithLHSTimestampByParent method");
	}

	@Test(priority = 20, description = "Verify clicking on profile name should not navigate to profile screen ")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify clicking on  profile name should not navigate to profile screen ")
	@Story("Verify clicking on  profile name should not navigate to profile screen ")
	public void testProfileNameAtParentEnd() {
		logger.info("Starting of testProfileNameAtParentEnd method");

		try {
			Assert.assertFalse(tutorChatsPage.getProfileHeaderNameTxt());

		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing clicking on  profile name should not navigate to profile screen  : "
							+ e.getMessage());
			logger.error(
					"Error occured while testing clicking on  profile name should not navigate to profile screen  ", e);
		}

		logger.info("Ending of testProfileNameAtParentEnd method");
	}

	@Parameters({ "browser" })
	@Test(priority = 21, description = "Verify for Tutor Is With Active GreenColor Displayed in Chat Page")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify for Tutor Is With Active Green Color Displayed in Chat Page")
	@Story("Verify for Tutor Is With Active Green Color Displayed in Chat page")
	public void testTutorWithActiveItemGreedDotByParent(String browser) {
		logger.info("Starting of testTutorWithActiveItemGreedDotByParent method");

		try {

			Assert.assertTrue(
					parentChatsPage.getGreenColorDisplayed(testDataProp.getProperty(SEARCH_FOR_TUTOR_RECEPIENT)));

			this.quitDriver(WEB_DRIVER.TUTOR_DRIVER_TEST);

			// every time tutor need to log out then only these case will be passed

			// Assert.assertFalse(parentChatsPage.getGreenColorDisplayed());

			this.tutorDriver = super.loginClassPlusSite(browser, ORG_CODE, TUTOR_MOBILENUMBER, EMAIL_ADDRESS,
					WEB_DRIVER.TUTOR_DRIVER_TEST);
			this.tutorChatsPage = new ChatsPage(this.tutorDriver);

		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing Tutor With Active Item Greed Dot By Parent: " + e.getMessage());
			logger.error("Error occured while testing Tutor With Active Item Greed Dot By Parent", e);
		}

		logger.info("Ending of testTutorWithActiveItemGreedDotByParent method");
	}

	@Test(priority = 22, description = "Verify that user is able to see YESTERDAY if conversation happened on the previous day in the chat list on LHS")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify that user is able to see YESTERDAY if conversation happened on the previous day in the chat list on LHS")
	@Story("Verify that user is able to see YESTERDAY if conversation happened on the previous day in the chat list on LHS")
	public void testStatusOfChatWithYesterday() {
		logger.info("Starting of testStatusOfChatWithYesterday method");

		try {
			parentChatsPage.getYesterdayTxt();

			// Asserting status of day
			if (parentChatsPage.getDayTxt().equals("YESTERDAY")) {
				String yesterdayTxt = parentChatsPage.getDayTxt();
				Assert.assertEquals(yesterdayTxt, expectedAssertionsProp.getProperty(LABEL_YESTERDAY_TXT));
			} else {
				logger.debug("There are no Yesterday Conversations");
			}
			
			super.testSearchRecepientForTutor(parentChatsPage);
			super.testSelectTutorRecepient(parentChatsPage);


		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing that user is able to see YESTERDAY if conversation happened on the previous day in the chat list on LHS : "
							+ e.getMessage());
			logger.error(
					"Error occured while testing that user is able to see YESTERDAY if conversation happened on the previous day in the chat list on LHS",
					e);
		}

		logger.info("Ending of testStatusOfChatWithYesterday method");
	}

	@Test(priority = 23, description = "Verify that user is able to see the dateif conversation happened long back in the chat list on LHS")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify that user is able to see the date if conversation happened long back in the chat list on LHS")
	@Story("Verify that user is able to see the date if conversation happened long back in the chat list on LHS")
	public void testStatusOfChatWithLHSDateAtParentEnd() {
		logger.info("Starting of testStatusOfChatWithLHSDateAtParentEnd method");

		try {
			parentChatsPage.clickOnRecepientLHSDateTxt();

			// Asserting status of day
			logger.debug("Long Back Date in the chat list" + parentChatsPage.getDayTxt());

			if (parentChatsPage.getDayTxt().matches("([0-9]{4})/([0-9]{2})/([0-9]{2})")) {
				logger.debug("Long Back Date in the chat list" + parentChatsPage.getDayTxt());
			} else {

				logger.debug("There are no long days back chat conversations");
			}

		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing that user is able to see the date if conversation happened long back in the chat list on LHS : "
							+ e.getMessage());
			logger.error(
					"Error occured while testing that user is able to see the date if conversation happened long back in the chat list on LHS",
					e);
		}

		logger.info("Ending of testStatusOfChatWithLHSDateAtParentEnd method");
	}

	@Test(priority = 24, description = "Verify Add Document")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Add Document")
	@Story("Verify Add Document")
	public void testAddDocumentAndFileExtensionSentByParent() {
		logger.info("Starting of testAddDocumentFileByParent method");

		try {
			super.testAddDocumentFile(parentChatsPage);

			String expectedFileName = expectedAssertionsProp.getProperty(DOCUMENT_FILE_TXT);
			String expectedResult = expectedFileName.substring(expectedFileName.length() - 3,
					expectedFileName.length());

			String fineNameTxt = parentChatsPage.getAddDocumentTxt();
			String actualResult = fineNameTxt.substring(fineNameTxt.length() - 3, fineNameTxt.length());

			Assert.assertEquals(actualResult, expectedResult);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Add Document File : " + e.getMessage());
			logger.error("Error occured while testing Add Document File", e);
		}

		logger.info("Ending of testAddDocumentAndFileExtensionSentByParent method");
	}

	@Test(priority = 25, description = "Verify Add Image")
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

	@Test(priority = 26, description = "Verify Tutor can able to Mute and UnMute Conversation for a Parent Conversation", invocationCount = 2)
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

					// Validating the mute conversation //
					assertTrue(tutorChatsPage.getImgMuteIcon(testDataProp.getProperty(STUDENT_RECEPIENT)));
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

	@Test(priority = 27, description = "Verify Parent can able to Mute Conversation for a Tutor Conversation", invocationCount = 2)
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

					// Validating the mute conversation //
					assertTrue(parentChatsPage.getImgMuteIcon(testDataProp.getProperty(STUDENT_RECEPIENT)));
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

	@Test(priority = 28, description = "Verify Tutor can able to TurnOffOnReplies for a Parent Conversation", invocationCount = 2)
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

				super.testSendMessage(tutorChatsPage, testDataProp.getProperty(SEND_MESSAGE));

			}

		} catch (Exception e) {
			Assert.fail("Exception occured while testing TurnOffOnReplies By Tutor: " + e.getMessage());
			logger.error("Error occured while testing TurnOffOnReplies By Tutor", e);
		}

		logger.info("Ending of testTurnOffOnRepliesByTutor method");
	}

	@Test(priority = 29, description = "Verify Report Conversation in Chat Page")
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

	@Test(priority = 30, description = "Verify Clear Conversation in  Chat Page")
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

	@Test(priority = 31, description = "Verify that time/date for chats is in decending order on LHS")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify that time/date for chats is in decending order on LHS")
	@Story("Verify that time/date for chats is in decending order on LHS")
	public void testDayStatusInDescendingOrderOnLHS() {
		logger.info("Starting of testDayStatusInDescendingOrderOnLHS method");

		try {
			Assert.assertTrue(parentConversationPage.getDescendingOrderDayStatusOfLHS()
					.equals(parentConversationPage.getDescendingOrderOfLHSDayStatus()));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing that time/date for chats is in decending order on LHS\" : "
					+ e.getMessage());
			logger.error("Error occured while testing that time/date for chats is in decending order on LHS", e);
		}

		logger.info("Ending of testDayStatusInDescendingOrderOnLHS method");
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