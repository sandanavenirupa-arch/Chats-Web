package com.classplusapp.web.tests.tutor;

import static com.classplusapp.chat.util.Constants.*;
import static org.testng.Assert.assertTrue;

import java.awt.image.BufferedImage;
import java.io.File;

import javax.imageio.ImageIO;

import org.apache.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.classplusapp.web.pages.ChatsPage;
import com.classplusapp.web.pages.student.StudentConversationPage;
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
@Feature("Tutor to Student Conversation")
public class TutorToStudentConversationTest extends CommonChatConversationTest {

	private WebDriver tutorDriver = null;
	private WebDriver studentDriver = null;
	private ChatsPage tutorChatsPage = null;
	private ChatsPage studChatsPage = null;
	private TutorConversationPage tutorConversationPage = null;
	private StudentConversationPage studentConversationPage = null;

	Long SystemTimeAtTutorEnd, SystemTimeAtStudentEnd;

	private static final Logger logger = Logger.getLogger(TutorToStudentConversationTest.class.getName());

	@BeforeClass
	@Parameters({ "browser" })
	public void initClassplusSiteLogin(String browser) throws Exception {
		logger.info("Starting of initClassplusSiteLogin method in TutorConversationTest");

		this.tutorDriver = super.loginClassPlusSite(browser, ORG_CODE, TUTOR_MOBILENUMBER, EMAIL_ADDRESS,
				WEB_DRIVER.TUTOR_DRIVER_TEST);
		this.tutorChatsPage = new ChatsPage(this.tutorDriver);

		this.studentDriver = super.loginClassPlusSite(browser, ORG_CODE, STUDENTONE_MOBILE_NUMBER, EMAIL_ADDRESS,
				WEB_DRIVER.STUDENT_ONE_DRIVER_TEST);
		this.studChatsPage = new ChatsPage(this.studentDriver);

		this.tutorConversationPage = new TutorConversationPage(this.tutorDriver);
		this.studentConversationPage = new StudentConversationPage(this.studentDriver);

		logger.info("Ending of initClassplusSiteLogin method in TutorConversationTest");
	}

	@Test(priority = 1, description = "Verify Tutor and Student can able to click Chats Tab ")
	@Description("Test Description:Verify Tutor and Student can able to click Chats Tab")
	@Severity(SeverityLevel.MINOR)
	@Story("Verify Tutor and Student can able to click Chats Tab")
	public void testChatsTabAtTutorAndStudentEnd() {
		logger.info("Starting of testChatsTabAtTutorAndStudentEnd method");

		try {
			// Tutor End
			super.testChatsTab(tutorChatsPage);
			// Student End
			super.testChatsTab(studChatsPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Chats Tab: " + e.getMessage());
			logger.error("Error occured while testing Chats Tab", e);
		}

		logger.info("Ending of testChatsTabAtTutorAndStudentEnd method");
	}

	@Test(priority = 2, description = "Verify that time/date for chats is in decending order on LHS")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify that time/date for chats is in decending order on LHS")
	@Story("Verify that time/date for chats is in decending order on LHS")
	public void testDayStatusInDescendingOrderOnLHSInTutorEnd() {
		logger.info("Starting of testDayStatusInDescendingOrderOnLHSInTutorEnd method");

		try {

			logger.debug("UI" + tutorChatsPage.getDescendingOrderDayStatusOfLHS());

			logger.debug("Expected" + tutorChatsPage.getDescendingOrder());
			Assert.assertTrue(
					tutorChatsPage.getDescendingOrderDayStatusOfLHS().equals(tutorChatsPage.getDescendingOrder()));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing that time/date for chats is in decending order on LHS\" : "
					+ e.getMessage());
			logger.error("Error occured while testing that time/date for chats is in decending order on LHS", e);
		}

		logger.info("Ending of testDayStatusInDescendingOrderOnLHSInTutorEnd method");
	}

	@Test(priority = 3, description = "Verify Start a conversation in moreOptions")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Start a conversation in moreOptions")
	@Story("Verify Start a conversation in moreOptions")
	public void testStartConversationByTutor() {
		logger.info("Starting of testStartConversation method");

		try {
			// Tutor initiated Conversation
			super.testMoreOptionsImage(tutorChatsPage);
			super.testSearchBarLabel(tutorChatsPage);
			super.testMessageLabel(tutorChatsPage);
			super.testMoreOptions(tutorChatsPage);
			super.testStartConversation(tutorChatsPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Start a conversation in moreOptions\": " + e.getMessage());
			logger.error("Error occured while testing Start a conversation in moreOptions\"", e);
		}

		logger.info("Ending of testStartConversation method");
	}

	@Test(priority = 4, description = "Verify Filters for Students")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Filters for Students")
	@Story("Verify Filters for Students")
	public void testFiltersForStudents() {
		logger.info("Starting of testFiltersForStudents method");

		try {
			// Filter and select the students list
			super.testFilters(tutorChatsPage);
			super.testSelectStudentInFilters(tutorChatsPage);
			super.testApplyButtonInFilters(tutorChatsPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Filters: " + e.getMessage());
			logger.error("Error occured while testing Filters", e);
		}

		logger.info("Ending of testFiltersForStudents method");
	}

	@Test(priority = 5, description = "Verify Search and Select Recipient")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Search and Select Recipient")
	@Story("Verify Search and Select Recipient")
	public void testSearchAndSelectRecipientByTutor() {
		logger.info("Starting of testSearchAndSelectRecipientByTutor method");

		try {
			// Tutor Search and select the Student Recepient
			super.testSearchBar(tutorChatsPage);
			super.testSearchRecepientForStudent(tutorChatsPage);
			super.testSelectStudentRecepient(tutorChatsPage, tutorConversationPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Search Recipient : " + e.getMessage());
			logger.error("Error occured while testing Search Recipient", e);
		}

		logger.info("Ending of testSearchAndSelectRecipientByTutor method");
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

	@Test(priority = 7, description = "Verify that user is able to set its profile pic from account profile, which is visible to other users or not.")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify that user is able to set its profile pic from account profile, which is visible to other users or not.")
	@Story("Verify that user is able to set its profile pic from account profile, which is visible to other users or not.")
	public void testSetProfileByTutor() {
		logger.info("Starting of testSetProfileByTutor method");

		try {
			tutorChatsPage.clickOnProfile();
			tutorChatsPage.clickOnEditButton();
			tutorChatsPage
					.setProfilePhote(BASE_DIR + FILE_SEPARATOR + testDataProp.getProperty(SELECT_IMAGE_FILE_PATH));

			BufferedImage expectedImage = ImageIO
					.read(new File(BASE_DIR + FILE_SEPARATOR + testDataProp.getProperty(SELECT_IMAGE_FILE_PATH)));

			logger.debug("expected Image" + expectedImage);
			logger.debug("actual image" + studChatsPage.getProfileImage());

			ImageDiffer imgDiff = new ImageDiffer();

			ImageDiff diff = imgDiff.makeDiff(studChatsPage.getProfileImage(), expectedImage);
			Assert.assertFalse(diff.hasDiff());

			super.testChatsTab(tutorChatsPage);
			// Tutor Search and select the Student Recepient

			super.testSearchBar(tutorChatsPage);

			super.testSearchRecepientForStudent(tutorChatsPage);
			super.testSelectStudentRecepient(tutorChatsPage, tutorConversationPage);

		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing that user is able to set its profile pic from account profile, which is visible to other users or not. : "
							+ e.getMessage());
			logger.error(
					"Error occured while testing that user is able to set its profile pic from account profile, which is visible to other users or not. ",
					e);
		}

		logger.info("Ending of testSetProfileByTutor method");
	}

	@Test(priority = 8, description = "Verify Select Recipient")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Select Recipient")
	@Story("Verify Select Recipient")
	public void testSearchAndSelectRecipientByStudent() {
		logger.info("Starting of testSearchAndSelectRecipientByStudent method");

		try {
			super.testSearchRecepientForTutor(studChatsPage);
			super.testSelectTutorRecepient(studChatsPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Search Recipient : " + e.getMessage());
			logger.error("Error occured while testing Search Recipient", e);
		}

		logger.info("Ending of testSearchAndSelectRecipientByStudent method");
	}

/*	@Test(priority = 9, description = "Verify Student can able to send message in Chat Page")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Student can able to send message in Chat Page")
	@Story("Verify Send Message By Student")
	public void testSendMessageUsingKeyEnterByStudent() {
		logger.info("Starting of testSendMessageUsingKeyEnterByStudent method");

		try {
			assertTrue(studChatsPage.getWriteSomethingHereTxt());
			studChatsPage.clickOnWriteSomeThingHereLabel(testDataProp.getProperty(SEND_MESSAGE));
			studChatsPage.clickOnEnterKeyUsingKeyBoard();

			super.testSmoothScrollIng(studChatsPage);

		} catch (Exception e) {
			logger.error("Error occured while testing Send Message By Tutor", e);
		}

		logger.info("Ending of testSendMessageUsingKeyEnterByStudent method");
	}

	@Test(priority = 10, description = "Verify Add Document")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Add Document")
	@Story("Verify Add Document")
	public void testAddDocumentAndFileExtensionSentByTutor() {
		logger.info("Starting of testAddDocumentAndFileExtensionSentByTutor method");

		try {
			super.testAddDocumentFile(tutorChatsPage);

			String expectedFileName = expectedAssertionsProp.getProperty(DOCUMENT_FILE_TXT);
			String expectedResult = expectedFileName.substring(expectedFileName.length() - 3,
					expectedFileName.length());

			String fineNameTxt = tutorChatsPage.getAddDocumentTxt();
			String actualResult = fineNameTxt.substring(fineNameTxt.length() - 3, fineNameTxt.length());

			Assert.assertEquals(actualResult, expectedResult);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Add Document File : " + e.getMessage());
			logger.error("Error occured while testing Add Document File", e);
		}

		logger.info("Ending of testAddDocumentAndFileExtensionSentByTutor method");
	}

	@Test(priority = 11, description = "Verify that how much time is it taking to send a message from Tutor to Student ")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify that how much time is it taking to send a message from Tutor to Student")
	@Story("Verify that how much time is it taking to send a message from Tutor to Student")
	public void testConversationTimePeriodForTutorToStudent() {
		logger.info("Starting of testConversationTimePeriodForTutorToStudent method");

		try {
			super.testSendMessage(tutorChatsPage, testDataProp.getProperty(SEND_MESSAGE));

			SystemTimeAtTutorEnd = super.getConversationTimePeriod();

			// super.testValidateReceivedMessage(tutorChatsPage,
			// expectedAssertionsProp.getProperty(SEND_MESSAGE));

			String systemTime = this.currentSystemTime();

			String msgTimeStamp = tutorChatsPage.getMessageTimeStampTxt();
			logger.debug(msgTimeStamp);
			Assert.assertEquals(msgTimeStamp, systemTime);

			SystemTimeAtStudentEnd = super.getConversationTimePeriod();

			Long TimeDifference = SystemTimeAtTutorEnd - SystemTimeAtStudentEnd;
			logger.debug(TimeDifference);

		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing how much time is it taking to send a message from Tutor to Student\" : "
							+ e.getMessage());
			logger.error(
					"Error occured while testing Verify that how much time is it taking to send a message from Tutor to Student",
					e);
		}

		logger.info("Ending of testConversationTimePeriodForTutorToStudent method");
	}

	@Test(priority = 12, description = "Verify how long a chat can be saved at parent end")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify how long a chat can be saved at parent end")
	@Story("Verify how long a chat can be saved at parent end")
	public void testHowLongChatSavedAtTutorEnd() {
		logger.info("Starting of testHowLongChatSavedAtTutorEnd method");

		try {
			super.testHowlongChatSaved(tutorChatsPage);
			logger.debug("Last chat was on :" + testHowlongChatSaved(tutorChatsPage) + "Done");

		} catch (Exception e) {
			Assert.fail("Exception occured while testing how long a chat saved\" : " + e.getMessage());
			logger.error("Error occured while testing how long a chat saved", e);
		}

		logger.info("Ending of testHowLongChatSavedAtTutorEnd method");

	}

	@Test(priority = 13, description = "Verify that user is able to see YESTERDAY if conversation happened on the previous day in the chat list on LHS")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify that user is able to see YESTERDAY if conversation happened on the previous day in the chat list on LHS")
	@Story("Verify that user is able to see YESTERDAY if conversation happened on the previous day in the chat list on LHS")
	public void testStatusOfChatWithYesterdayAtTutorEnd() {
		logger.info("Starting of testStatusOfChatWithYesterdayAtTutorEnd method");

		try {
			tutorChatsPage.getYesterdayTxt();

			// Asserting status of day
			if (tutorChatsPage.getDayTxt().equals("YESTERDAY")) {
				String yesterdayTxt = tutorChatsPage.getDayTxt();
				Assert.assertEquals(yesterdayTxt, expectedAssertionsProp.getProperty(LABEL_YESTERDAY_TXT));
			} else {
				logger.debug("There are no Yesterday Conversations");
			}

			// Tutor Search and select the Student Recepient
			super.testSearchBar(tutorChatsPage);
			super.testSearchRecepientForStudent(tutorChatsPage);
			super.testSelectStudentRecepient(tutorChatsPage, tutorConversationPage);

		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing that user is able to see YESTERDAY if conversation happened on the previous day in the chat list on LHS : "
							+ e.getMessage());
			logger.error(
					"Error occured while testing that user is able to see YESTERDAY if conversation happened on the previous day in the chat list on LHS",
					e);
		}

		logger.info("Ending of testStatusOfChatWithYesterdayAtTutorEnd method");
	}

	@Test(priority = 14, description = "Verify that how many number of words or characters can be send at a time.")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify that how many number of words or characters can be send at a time.")
	@Story("Verify that how many number of words or characters can be send at a time.")
	public void testNumberOfCharactersWhileSendingMessageByStudent() {
		logger.info("Starting of testNumberOfCharactersWhileSendingMessageByTutor method");

		try {
			// Student sent message to Tutor
			super.testSendMessage(studChatsPage, testDataProp.getProperty(SEND_MESSAGE));

			int expectedNoOfCharaters = studChatsPage.getNoOfCharacters(testDataProp.getProperty(SEND_MESSAGE));
			int actualNoOfCharaters = studChatsPage.getSendMessageTxt().length();

			// Assert for text
			Assert.assertEquals(studChatsPage.getSendMessageTxt(), testDataProp.getProperty(SEND_MESSAGE));

			// Assert for no of characters
			Assert.assertEquals(actualNoOfCharaters, expectedNoOfCharaters);

		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing that how many number of words or characters can be send at a time.: "
							+ e.getMessage());
			logger.error(
					"Error occured while testingVerify that how many number of words or characters can be send at a time.",
					e);
		}

		logger.info("Ending of testNumberOfCharactersWhileSendingMessageByTutor method");

	}

	@Test(priority = 15, description = "Verify that user is able to see YESTERDAY if conversation happened on the previous day in the chat list on LHS")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify that user is able to see YESTERDAY if conversation happened on the previous day in the chat list on LHS")
	@Story("Verify that user is able to see YESTERDAY if conversation happened on the previous day in the chat list on LHS")
	public void testStatusOfChatWithYesterdayAtStudentEnd() {
		logger.info("Starting of testStatusOfChatWithYesterdayAtStudentEnd method");

		try {
			studChatsPage.getYesterdayTxt();

			// Asserting status of day
			if (studChatsPage.getDayTxt().equals("YESTERDAY")) {
				String yesterdayTxt = studChatsPage.getDayTxt();
				Assert.assertEquals(yesterdayTxt, expectedAssertionsProp.getProperty(LABEL_YESTERDAY_TXT));
			} else {
				logger.debug("There are no Yesterday Conversations");
			}

			super.testSearchRecepientForTutor(studChatsPage);
			super.testSelectTutorRecepient(studChatsPage);

		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing that user is able to see YESTERDAY if conversation happened on the previous day in the chat list on LHS : "
							+ e.getMessage());
			logger.error(
					"Error occured while testing that user is able to see YESTERDAY if conversation happened on the previous day in the chat list on LHS",
					e);
		}

		logger.info("Ending of testStatusOfChatWithYesterdayAtStudentEnd method");
	}

	@Test(priority = 16, description = "Verify that user is able to see the date if conversation happened long back in the chat list on LHS")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify that user is able to see the date if conversation happened long back in the chat list on LHS")
	@Story("Verify that user is able to see the date if conversation happened long back in the chat list on LHS")
	public void testStatusOfChatWithLHSDate() {
		logger.info("Starting of testStatusOfChatWithLHSDate method");

		try {
			studChatsPage.getLHSDateTxt();

			// Asserting status of day
			logger.debug("Long Back Date in the chat list" + studChatsPage.getDayTxt());

			if (studChatsPage.getDayTxt().matches("([0-9]{4})/([0-9]{2})/([0-9]{2})")) {
				logger.debug("Long Back Date in the chat list" + studChatsPage.getDayTxt());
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

		logger.info("Ending of testStatusOfChatWithLHSDate method");
	}

	@DataProvider(name = "testDataForChatBox")
	public Object[] getDataFromDataprovider() {

		return new Object[] { "Hai1234Everyone", "123456789",
				"https://webp-gcp.classplusapp.com/messages/details?convId=626f62e42cf76e001256a30f",
				"someone@gmail.com", "@$%$##&*", "   Good  to  see     you" };

	}

	@Test(priority = 17, description = "Verify Send Message With Different Data In Chat Box By Student", dataProvider = "testDataForChatBox")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Send Message With Different Data In Chat Box By Student")
	@Story("Verify Send Message With Different Data In Chat Box By Student")
	public void testSendMessageWithDifferentDataInChatBoxByStudent(String testDataForChatBox) {
		logger.info("Starting of testSendMessageWithDifferentDataInChatBoxByStudent method");

		try {
			super.testSendMessage(studChatsPage, testDataForChatBox);
			super.testValidateReceivedMessage(tutorChatsPage, testDataForChatBox);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing with different data sent  By Student : " + e.getMessage());
			logger.error("Error occured while testing with different data sent By Student", e);
		}

		logger.info("Ending of testSendMessageWithDifferentDataInChatBoxByStudent method");
	}

	@Test(priority = 18, description = "Verify that user is able to set its profile pic from account profile, which is visible to other users or not.")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify that user is able to set its profile pic from account profile, which is visible to other users or not.")
	@Story("Verify that user is able to set its profile pic from account profile, which is visible to other users or not.")
	public void testSetProfileByStudent() {
		logger.info("Starting of testSetProfileByStudent method");

		try {
			studChatsPage.clickOnProfile();
			studChatsPage.clickOnEditButton();
			studChatsPage.setProfilePhote(BASE_DIR + FILE_SEPARATOR + testDataProp.getProperty(SELECT_IMAGE_FILE_PATH));

			BufferedImage expectedImage = ImageIO
					.read(new File(BASE_DIR + FILE_SEPARATOR + testDataProp.getProperty(SELECT_IMAGE_FILE_PATH)));

			logger.debug("expected Image" + expectedImage);
			logger.debug("actual image" + tutorConversationPage.getProfileImage());

			ImageDiffer imgDiff = new ImageDiffer();

			ImageDiff diff = imgDiff.makeDiff(tutorConversationPage.getProfileImage(), expectedImage);
			System.out.println(diff.hasDiff());
			Assert.assertFalse(diff.hasDiff());

			super.testChatsTab(studChatsPage);

			this.quitDriver(WEB_DRIVER.TUTOR_DRIVER_TEST);

		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing that user is able to set its profile pic from account profile, which is visible to other users or not. : "
							+ e.getMessage());
			logger.error(
					"Error occured while testing that user is able to set its profile pic from account profile, which is visible to other users or not. ",
					e);
		}

		logger.info("Ending of testSetProfileByStudent method");
	}

	@Parameters({ "browser" })
	@Test(priority = 19, description = "Verify Student are waiting for you in Chat Page")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Student are waiting for you in Chat Page")
	@Story("Verify Student are waiting for you in Chat Page")
	public void testStudentsAreWaitingForYouAtTutorEnd(String browser) {
		logger.info("Starting of testStudentsAreWaitingForYouAtTutorEnd method");
		try {
			this.tutorDriver = super.loginClassPlusSite(browser, ORG_CODE, TUTOR_MOBILENUMBER, EMAIL_ADDRESS,
					WEB_DRIVER.TUTOR_DRIVER_TEST);
			this.tutorChatsPage = new ChatsPage(this.tutorDriver);
			this.tutorConversationPage = new TutorConversationPage(this.tutorDriver);

			super.testChatsTab(tutorChatsPage);

			// Assertion for Students are waiting for you header
			String lblUnseenHeader = tutorConversationPage.getUnseenHeaderTxt();
			Assert.assertEquals(lblUnseenHeader,
					expectedAssertionsProp.getProperty(LABEL_STUDENTS_ARE_WAITING_FOR_YOU));

			// Assertion for Students are waiting for you header
			String lblStartingLetterText = tutorConversationPage.getWaitingStudentStartingLetterTxt();
			Assert.assertEquals(lblStartingLetterText,
					expectedAssertionsProp.getProperty(LABEL_STARTING_LETTER_OF_A_NAME));

			tutorConversationPage.clickOnWaitingStudent();

			super.testSendMessage(tutorChatsPage, testDataProp.getProperty(SEND_MESSAGE));

			super.testValidateSendMessage(tutorChatsPage, expectedAssertionsProp.getProperty(SEND_MESSAGE));

		} catch (Exception e) {
			logger.error("Error occured while testing Student are waiting for you in Chat Page ", e);
		}

		logger.info("Ending of testStudentsAreWaitingForYouAtTutorEnd method");
	}

	@Test(priority = 20, description = "Verify Download And View Document")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Download And View Document")
	@Story("Verify Download And View Document")
	public void testDownloadAndViewDocumentByStudent() {
		logger.info("Starting of testDownloadAndViewDocumentByTutor method");

		try {
			super.testAddDocumentFile(tutorChatsPage);

			// faculty end testcase
			Assert.assertTrue(studChatsPage.getDownloadButtonImage());

			studChatsPage.clickOnDownloadButton();
			studChatsPage.closeTab();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Download And View Document File : " + e.getMessage());
			logger.error("Error occured while testing Download And View Document File", e);
		}

		logger.info("Ending of testDownloadAndViewDocumentByTutor method");
	}

	@Test(priority = 21, description = "Verify Select With Twenty Different Images")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Select With Twenty Different Images")
	@Story("Verify Select With Twenty Different Images")
	public void testSelectWithTwentyDifferentImagesByStudent() {
		logger.info("Starting of testSelectWithTwentyDifferentImagesByStudent method");

		try {
			// Test Select With Different Images
			super.testSelectImages(studChatsPage, 20);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Select With Twenty Different Images : " + e.getMessage());
			logger.error("Error occured while testing Select With Twenty Different Images", e);
		}

		logger.info("Ending of testSelectWithTwentyDifferentImagesByStudent method");
	}

	@Test(priority = 22, description = "Verify Selecting with Single Image")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Selecting with Single Image")
	@Story("Verify Selecting with Single Image")
	public void testSelectSingleImageByStudent() {
		logger.info("Starting of testSelectSingleImageByParent method");

		try {
			// Test with Single Select
			super.testSelectImages(studChatsPage, 1);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Select Single Image: " + e.getMessage());
			logger.error("Error occured while testing Select Single Image", e);
		}

		logger.info("Ending of testSelectSingleImageByParent method");
	}

	@Test(priority = 23, description = "Verify Selecting with Same Image Multiple Times")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Selecting with Same Image Multiple Times")
	@Story("Verify Selecting with Same Image Multiple Times")
	public void testSelectWithSameImageMultipleTimesByStudent() {
		logger.info("Starting of testSelectWithSameImageMultipleTimesByStudent method");

		try { // Test Select with Same Image multile times
			for (int i = 0; i < 5; i++) {
				super.testSelectImages(studChatsPage, 1);

			}

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Select With Same Image Multiple Times : " + e.getMessage());
			logger.error("Error occured while testing Select With Same Image Multiple Times", e);
		}

		logger.info("Ending of testSelectWithSameImageMultipleTimesByStudent method");
	}

	@Test(priority = 24, description = "Verify Add Document and File extension")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Add Document  and File extension")
	@Story("Verify Add Document  and File extension")
	public void testAddDocumentAndFileExtensionSentByStudent() {
		logger.info("Starting of testAddDocumentAndFileExtensionSentByStudent method");

		try {
			super.testAddDocumentFile(studChatsPage);

			String expectedFileName = expectedAssertionsProp.getProperty(DOCUMENT_FILE_TXT);
			String expectedResult = expectedFileName.substring(expectedFileName.length() - 3,
					expectedFileName.length());

			String actualFileName = studChatsPage.getAddDocumentTxt();
			String actualResult = actualFileName.substring(actualFileName.length() - 3, actualFileName.length());

			Assert.assertEquals(actualResult, expectedResult);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Add Document File : " + e.getMessage());
			logger.error("Error occured while testing Add Document File", e);
		}

		logger.info("Ending of testAddDocumentAndFileExtensionSentByStudent method");
	}

	@Test(priority = 25, description = "Verify that user is able to send any emoticons or not.")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify that user is able to send any emoticons or not.")
	@Story("Verify that user is able to send any emoticons or not.")
	public void testSendEmoticonsByStudent() {
		logger.info("Starting of testSendEmoticonsByStudent method");

		try {
			studChatsPage.setEmoticons("😄");
			super.testValidateSendMessage(studChatsPage, "😄");

		} catch (Exception e) {
			Assert.fail("Exception occured while testing that user is able to send any emoticons or not. \" : "
					+ e.getMessage());
			logger.error("Error occured while testing that user is able to send any emoticons or not. ", e);
		}

		logger.info("Ending of testSendEmoticonsByStudent method");
	}

	@Parameters({ "browser" })
	@Test(priority = 26, description = "Verify for Tutor Is With Active GreenColor Displayed in Chat Page")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify for Tutor Is With Active Green Color Displayed in Chat Page")
	@Story("Verify for Tutor Is With Active Green Color Displayed in Chat page")
	public void testTutorWithActiveItemGreedDotByStudent(String browser) {
		logger.info("Starting of testTutorWithActiveItemGreedDotByStudent method");

		try {

			Assert.assertTrue(
					studChatsPage.getGreenColorDisplayed(testDataProp.getProperty(SEARCH_FOR_TUTOR_RECEPIENT)));

			this.quitDriver(WEB_DRIVER.TUTOR_DRIVER_TEST);

			// every time tutor need to log out then only these case will be passed

			Assert.assertFalse(
					studChatsPage.getGreenColorDisplayed(testDataProp.getProperty(SEARCH_FOR_TUTOR_RECEPIENT)));

			this.tutorDriver = super.loginClassPlusSite(browser, ORG_CODE, TUTOR_MOBILENUMBER, EMAIL_ADDRESS,
					WEB_DRIVER.TUTOR_DRIVER_TEST);
			this.tutorChatsPage = new ChatsPage(this.tutorDriver);

		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing Tutor With Active Item Greed Dot By Student: " + e.getMessage());
			logger.error("Error occured while testing Tutor With Active Item Greed Dot By Student", e);
		}

		logger.info("Ending of testTutorWithActiveItemGreedDotByStudent method");
	}

	@Test(priority = 27, description = "Verify that how much time is it taking to send a message from Student to Tutor ")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify that how much time is it taking to send a message from Student to Tutor")
	@Story("Verify that how much time is it taking to send a message from Student to Tutor")
	public void testConversationTimePeriodForStudentToTutor() {
		logger.info("Starting of testConversationTimePeriodForStudentToTutor method");

		try {
			super.testSelectTutorRecepient(studChatsPage);
			super.testSendMessage(studChatsPage, testDataProp.getProperty(SEND_MESSAGE));

			SystemTimeAtTutorEnd = super.getConversationTimePeriod();

			super.testValidateReceivedMessage(studChatsPage, expectedAssertionsProp.getProperty(SEND_MESSAGE));

			String systemTime = this.currentSystemTime();

			String msgTimeStamp = studChatsPage.getMessageTimeStampTxt();
			logger.debug(msgTimeStamp);
			Assert.assertEquals(msgTimeStamp, systemTime);

			SystemTimeAtStudentEnd = super.getConversationTimePeriod();

			Long TimeDifference = SystemTimeAtTutorEnd - SystemTimeAtStudentEnd;
			logger.debug(TimeDifference);

		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing how much time is it taking to send a message from Student to Tutor\" : "
							+ e.getMessage());
			logger.error(
					"Error occured while testing Verify that how much time is it taking to send a message from Student to Tutor",
					e);
		}

		logger.info("Ending of testConversationTimePeriodForStudentToTutor method");
	}

	@Test(priority = 28, description = "Verify how long a chat can be saved at student end")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify how long a chat can be saved at student end")
	@Story("Verify how long a chat can be saved at student end")
	public void testHowLongChatSavedAtStudentEnd() {
		logger.info("Starting of testHowLongChatSavedAtStudentEnd method");

		try {
			super.testHowlongChatSaved(studChatsPage);
			logger.debug("Last chat was on :" + testHowlongChatSaved(studChatsPage) + "Done");

		} catch (Exception e) {
			Assert.fail("Exception occured while testing how long a chat saved\" : " + e.getMessage());
			logger.error("Error occured while testing how long a chat saved", e);
		}

		logger.info("Ending of testHowLongChatSavedAtStudentEnd method");
	}

	@Test(priority = 29, description = "Verify that time/date for chats is in decending order on LHS")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify that time/date for chats is in decending order on LHS")
	@Story("Verify that time/date for chats is in decending order on LHS")
	public void testDayStatusInDescendingOrderOnLHS() {
		logger.info("Starting of testDayStatusInDescendingOrderOnLHS method");

		try {
			logger.debug("UI" + studentConversationPage.getDescendingOrderDayStatusOfLHS());

			logger.debug("Expected" + studentConversationPage.getDescendingOrderOfLHSDayStatus());
			Assert.assertTrue(studentConversationPage.getDescendingOrderDayStatusOfLHS()
					.equals(studentConversationPage.getDescendingOrderOfLHSDayStatus()));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing that time/date for chats is in decending order on LHS\" : "
					+ e.getMessage());
			logger.error("Error occured while testing that time/date for chats is in decending order on LHS", e);
		}

		logger.info("Ending of testDayStatusInDescendingOrderOnLHS method");
	}
*/
	@Test(priority = 30, description = "Verify clicking on profile name should not navigate to profile screen ")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify clicking on  profile name should not navigate to profile screen ")
	@Story("Verify clicking on  profile name should not navigate to profile screen ")
	public void testProfileNameAtStudentEnd() {
		logger.info("Starting of testProfileNameAtStudentEnd method");

		try {
			Assert.assertFalse(studChatsPage.getProfileHeaderNameTxt());

		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing clicking on  profile name should not navigate to profile screen  : "
							+ e.getMessage());
			logger.error(
					"Error occured while testing clicking on  profile name should not navigate to profile screen  ", e);
		}

		logger.info("Ending of testProfileNameAtStudentEnd method");
	}

	@Test(priority = 31, description = "Verify Send Message with Timestamp")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Send Message with Timestamp")
	@Story("Verify Send Message with Timestamp")
	public void testSentTimeStampWithLHSTimestampByStudent() {
		logger.info("Starting of testSentTimeStampWithLHSTimestampByStudent method");

		try {
			super.testSendMessage(studChatsPage, testDataProp.getProperty(SEND_MESSAGE));

			// Asserting status of day
			Assert.assertTrue(studChatsPage.getChatHistoryTxt());

			super.testValidateSendMessage(studChatsPage, expectedAssertionsProp.getProperty(SEND_MESSAGE));

			// asserting rhs time with system time
			String systemTime = this.currentSystemTime();
			String msgTimeStamp = studChatsPage.getMessageTimeStampTxt();
			logger.debug(systemTime);
			logger.debug(msgTimeStamp);
			Assert.assertEquals(msgTimeStamp, systemTime);

			// asserting the lhs time w.r.to rhs
			String lhsTimeStamp = studChatsPage.getLHSTimestamp("Gunjan Preprod");
			logger.debug(lhsTimeStamp);
			Assert.assertEquals(msgTimeStamp, lhsTimeStamp);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Validate Send Message With Time Stamp\" : " + e.getMessage());
			logger.error("Error occured while testing Validate Send Message With Time Stamp", e);
		}

		logger.info("Ending of testSentTimeStampWithLHSTimestampByStudent method");
	}
	
	@Parameters({ "browser" })
	@Test(priority = 32, description = "Verify Chat History When Application Is Closed By Student")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Chat History When Application Is Closed By Student")
	@Story("Verify Chat History When Application Is Closed By Parent")
	public void testChatHistoryWhenApplicationIsClosedByStudent(String browser) {
		logger.info("Starting of testChatHistoryWhenApplicationIsClosedByStudent method");

		try {
			Assert.assertTrue(studChatsPage.getChatHistoryTxt());

			this.quitDriver(WEB_DRIVER.STUDENT_ONE_DRIVER_TEST);

			this.studentDriver = super.loginClassPlusSite(browser, ORG_CODE, STUDENTONE_MOBILE_NUMBER, EMAIL_ADDRESS,
					WEB_DRIVER.STUDENT_ONE_DRIVER_TEST);
			this.studChatsPage = new ChatsPage(this.studentDriver);
			this.studentConversationPage = new StudentConversationPage(this.studentDriver);

			super.testChatsTab(studChatsPage);

			super.testSearchRecepientForTutor(studChatsPage);
			super.testSelectTutorRecepient(studChatsPage);

			// Asserting status of day
			logger.debug(studChatsPage.getDayTxt());
			
		} catch (Exception e) {
			Assert.fail("Exception occured while testing Validate Send Message With Time Stamp\" : " + e.getMessage());
			logger.error("Error occured while testing Validate Send Message With Time Stamp", e);
		}

		logger.info("Ending of testChatHistoryWhenApplicationIsClosedByStudent method");
	}

	@Test(priority = 33, description = "Verify Student Talk to Tutor from Store Tab")
	@Description("Test Description:Verify Student Talk to Tutor from Store Tab")
	@Severity(SeverityLevel.NORMAL)
	@Story("Verify Student Talk to Tutor from Store Tab")
	public void testTalkToTutorFromStoreAndBackNavigationByStudent() {
		logger.info("Starting of testTalkToTutorFromStoreAndBackNavigationByStudent method");

		try {
			studentConversationPage.clickOnStoreButton();
			studentConversationPage.setSearchInStore(testDataProp.getProperty(STUDENT_SEARCH_COURSE));
			studentConversationPage.clickOnCourse();
			
			Assert.assertEquals(studentConversationPage.getOverviewTxt(), expectedAssertionsProp.getProperty(LABEL_OVERVIEW));
			Assert.assertEquals(studentConversationPage.getContentTxt(), expectedAssertionsProp.getProperty(LABEL_CONTENT));
			Assert.assertEquals(studentConversationPage.getTalkToTutorTxt(), expectedAssertionsProp.getProperty(LABEL_TALK_TO_TUTOR));
			
			studentConversationPage.clickOnTalkToTutorButton();

			// Assertion for Chats Txt  and chat recepient
			Assert.assertEquals(studChatsPage.getChatsTxt(), expectedAssertionsProp.getProperty(LABEL_CHATS));
			Assert.assertEquals(studChatsPage.getHeaderName(), expectedAssertionsProp.getProperty(CHAT_RECEPIENT));

			studentConversationPage.clickOnBackNavigationToStore();
			
			Assert.assertEquals(studentConversationPage.getCoureTxt(), expectedAssertionsProp.getProperty(LABEL_COURSE_NAME));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing  Student Talk to Tutor from store module: " + e.getMessage());
			logger.error("Error occured while testing Student Talk to Tutor from store module", e);
		}

		logger.info("Ending of testTalkToTutorFromStoreAndBackNavigationByStudent method");
	}
	// @Test(pri

	/*
	 * @Test(priority = 8, description = "Verify Add Document")
	 * 
	 * @Severity(SeverityLevel.CRITICAL)
	 * 
	 * @Description("Test Description:Verify Add Document")
	 * 
	 * @Story("Verify Add Document") public void
	 * testAddDocumentFileByTutorAndStudent() {
	 * logger.info("Starting of testAddDocumentFileByTutor method"); try {
	 * super.testAddDocumentFile(tutorChatsPage);
	 * super.testAddDocumentFile(studChatsPage);
	 * 
	 * } catch (Exception e) {
	 * Assert.fail("Exception occured while testing Add Document File : " +
	 * e.getMessage());
	 * logger.error("Error occured while testing Add Document File", e); }
	 * 
	 * logger.info("Ending of testAddDocumentFileByTutor method"); }
	 * 
	 * @Test(priority = 9, description = "Verify Add Image")
	 * 
	 * @Severity(SeverityLevel.CRITICAL)
	 * 
	 * @Description("Test Description:Verify Add Image")
	 * 
	 * @Story("Verify Add Image") public void testAddImageFileByTutorAndStudent() {
	 * logger.info("Starting of testAddImageFileByTutor method");
	 * 
	 * try { super.testAddImageFile(tutorChatsPage);
	 * super.testAddImageFile(studChatsPage);
	 * 
	 * } catch (Exception e) {
	 * Assert.fail("Exception occured while testing Add Image File  : " +
	 * e.getMessage()); logger.error("Error occured while testing Add Image File ",
	 * e); }
	 * 
	 * logger.info("Ending of testAddImageFileByTutor method"); }
	 * 
	 * @Test(priority = 10, description =
	 * "Verify Tutor can able to Mute and UnMute Conversation for a Student Conversation"
	 * , invocationCount = 2)
	 * 
	 * @Severity(SeverityLevel.MINOR)
	 * 
	 * @Description("Test Description: Verify Tutor can able to Mute and UnMute Conversation for a Student Conversation"
	 * )
	 * 
	 * @Story("Verify Mute and Unmute Conversation At Tutor End") public void
	 * testMuteOrUnmuteConversationByTutor() {
	 * logger.info("Starting of testMuteOrUnmuteConversationByTutor method");
	 * 
	 * try { tutorChatsPage.clickOnMenuVerticalIcon();
	 * 
	 * try { if (tutorChatsPage.isDisplayedImageMute()) {
	 * 
	 * tutorChatsPage.clickOnMuteConversation();
	 * 
	 * String muteConversationStudentEnd = tutorChatsPage.getMuteConversationTxt();
	 * Assert.assertEquals(muteConversationStudentEnd,
	 * expectedAssertionsProp.getProperty("toast.message.mute.conversation"));
	 * 
	 * // Validating the mute conversation
	 * assertTrue(tutorChatsPage.getImgMuteIcon(testDataProp.getProperty(
	 * STUDENT_RECEPIENT))); } } catch (Exception e) {
	 * 
	 * tutorChatsPage.clickOnUnmuteConversation();
	 * 
	 * String unmuteConversationStudentEnd =
	 * tutorChatsPage.getUnmuteConversationTxt();
	 * Assert.assertEquals(unmuteConversationStudentEnd,
	 * expectedAssertionsProp.getProperty("toast.message.unmute.conversation")); }
	 * 
	 * } catch (Exception e) { Assert.
	 * fail("Exception occured while testing Mute and Unmute Conversation By Tutor : "
	 * + e.getMessage()); logger.
	 * error("Error occured while testing Mute and Unmute Conversation By Tutor",
	 * e); }
	 * 
	 * logger.info("Ending of testMuteOrUnmuteConversationByTutor method"); }
	 * 
	 * @Test(priority = 11, description =
	 * "Verify Student can able to Mute Conversation for a Tutor Conversation",
	 * invocationCount = 2)
	 * 
	 * @Severity(SeverityLevel.MINOR)
	 * 
	 * @Description("Test Description: Verify Student can able to Mute Conversation for a Tutor Conversation"
	 * )
	 * 
	 * @Story("Verify Mute and Unmute Conversation At Student End") public void
	 * testMuteOrUnmuteConversationByStudent() {
	 * logger.info("Starting of testMuteOrUnmuteConversationByStudent method");
	 * 
	 * try { studChatsPage.clickOnMenuVerticalIcon(); try { if
	 * (studChatsPage.isDisplayedImageMute()) {
	 * studChatsPage.clickOnMuteConversation();
	 * 
	 * String muteConversationStudentEnd = studChatsPage.getMuteConversationTxt();
	 * Assert.assertEquals(muteConversationStudentEnd,
	 * expectedAssertionsProp.getProperty("toast.message.mute.conversation"));
	 * 
	 * // Validating the mute conversation
	 * assertTrue(studChatsPage.getImgMuteIcon(testDataProp.getProperty(
	 * STUDENT_RECEPIENT))); } } catch (Exception e) {
	 * 
	 * studChatsPage.clickOnUnmuteConversation();
	 * 
	 * String unmuteConversationStudentEnd =
	 * studChatsPage.getUnmuteConversationTxt();
	 * Assert.assertEquals(unmuteConversationStudentEnd,
	 * expectedAssertionsProp.getProperty("toast.message.unmute.conversation"));
	 * 
	 * }
	 * 
	 * } catch (Exception e) { Assert.
	 * fail("Exception occured while testing Mute and Unmute Conversation By Student : "
	 * + e.getMessage()); logger.
	 * error("Error occured while testing Mute and Unmute Conversation By Student",
	 * e); }
	 * 
	 * logger.info("Ending of testMuteOrUnmuteConversationByStudent method"); }
	 * 
	 * @Test(priority = 12, description =
	 * "Verify Tutor can able to TurnOffOnReplies for a Student Conversation",
	 * invocationCount = 2)
	 * 
	 * @Severity(SeverityLevel.CRITICAL)
	 * 
	 * @Description("Test Description: Verify Tutor can able to TurnOffOnReplies for a Student Conversation"
	 * )
	 * 
	 * @Story("Verify TurnOffOnReplies") public void testTurnOffOnRepliesByTutor() {
	 * logger.info("Starting of testTurnOffOnRepliesByTutor method");
	 * 
	 * try { tutorChatsPage.clickOnMenuVerticalIcon(); try { if
	 * (tutorChatsPage.isDisplayedImgTurnOffReplies()) {
	 * tutorChatsPage.clickOnTurnOffReplies();
	 * 
	 * String turnOffReplies = tutorChatsPage.getTurnedOffRepliesTxt();
	 * Assert.assertEquals(turnOffReplies,
	 * expectedAssertionsProp.getProperty("toast.message.replies.turnedOff"));
	 * 
	 * String lblInfoTutorEnd = tutorChatsPage.getTurnedOffRepliesInfoTxt();
	 * Assert.assertEquals(lblInfoTutorEnd,
	 * expectedAssertionsProp.getProperty(TURN_OFF_REPLIES_INFO_TXT));
	 * 
	 * String lblInfoStudentEnd = tutorChatsPage.getTurnedOffRepliesInfoTxt();
	 * Assert.assertEquals(lblInfoStudentEnd,
	 * expectedAssertionsProp.getProperty(VALIDATE_TURN_OFF_REPLIES)); } } catch
	 * (Exception e) { tutorChatsPage.clickOnTurnOnReplies();
	 * 
	 * String turnOnReplies = tutorChatsPage.getTurnedOnRepliesTxt();
	 * Assert.assertEquals(turnOnReplies,
	 * expectedAssertionsProp.getProperty("toast.message.replies.turnedOn"));
	 * 
	 * super.testSendMessage(tutorChatsPage); }
	 * 
	 * } catch (Exception e) { Assert.
	 * fail("Exception occured while testing Mute and Unmute Conversation By Tutor : "
	 * + e.getMessage()); logger.
	 * error("Error occured while testing Mute and Unmute Conversation By Tutor",
	 * e); }
	 * 
	 * logger.info("Ending of testTurnOffOnRepliesByTutor method"); }
	 * 
	 * @Test(priority = 13, description = "Verify Report Conversation in Chat Page")
	 * 
	 * @Severity(SeverityLevel.MINOR)
	 * 
	 * @Description("Test Description:Verify Report Conversation in  Chat Page")
	 * 
	 * @Story("Verify Report Conversation") public void
	 * testReportConversationByTutorAndStudent() {
	 * logger.info("Starting of testReportConversationByTutorAndStudent method");
	 * 
	 * try { super.testReportConversation(tutorChatsPage);
	 * super.testReportConversation(studChatsPage);
	 * 
	 * } catch (Exception e) { Assert.
	 * fail("Exception occured while testing Report Conversation By Tutor and Student : "
	 * + e.getMessage()); logger.
	 * error("Error occured while testing Repor Conversation By Tutor and Student",
	 * e); }
	 * 
	 * logger.info("Ending of testReportConversationByTutorAndStudent method"); }
	 * 
	 * @Test(priority = 14, description = "Verify Clear Conversation in Chat Page")
	 * 
	 * @Severity(SeverityLevel.MINOR)
	 * 
	 * @Description("Test Description: Verify Clear Conversation in Chat Page.")
	 * 
	 * @Story(" Verify Clear Conversation") public void
	 * testClearConversationByTutorAndStudent() {
	 * logger.info("Starting of testClearConversationByTutorAndStudent method");
	 * 
	 * try { super.testClearConversation(tutorChatsPage);
	 * super.testClearConversation(studChatsPage);
	 * 
	 * } catch (Exception e) { Assert.
	 * fail("Exception occured while testing Clear Conversation By Tutor and Student : "
	 * + e.getMessage()); logger.
	 * error("Error occured while testing Clear Conversation  By Tutor and Studen",
	 * e); }
	 * 
	 * logger.info("Ending of testClearConversationByTutorAndStudent method"); }
	 * 
	 * @Test(priority = 15, description =
	 * "Verify Tutor can able to copy a message in a chat body")
	 * 
	 * @Severity(SeverityLevel.MINOR)
	 * 
	 * @Description("Test Description: Verify Tutor can able to copy a message in a chat body"
	 * )
	 * 
	 * @Story("Verify Copy Message") public void testCopyMessageByTutorAndStudent()
	 * { logger.info("Starting of testCopyMessageByTutorAndStudent method");
	 * 
	 * try { super.testCopyMessage(tutorChatsPage);
	 * super.testCopyMessage(studChatsPage);
	 * 
	 * } catch (Exception e) { Assert.
	 * fail("Exception occured while testing Copy Single Message By Tutor and Student : "
	 * + e.getMessage());
	 * logger.error("Error occured while testing Copy Message By Tutor and Student",
	 * e); }
	 * 
	 * logger.info("Ending of testCopyMessageByTutorAndStudent method"); }
	 * 
	 * @Test(priority = 16, description =
	 * "Verify Tutor can able to delete single message in a chat body")
	 * 
	 * @Severity(SeverityLevel.MINOR)
	 * 
	 * @Description("Test Description: Verify Tutor can able to delete single message in a chat body"
	 * )
	 * 
	 * @Story("Verify Delete Single Message") public void
	 * testDeleteSingleMessageByTutorAndStudent() {
	 * logger.info("Starting of testDeleteSingleMessageByTutor method");
	 * 
	 * try { super.testDeleteSingleMessage(tutorChatsPage);
	 * super.testDeleteSingleMessage(studChatsPage);
	 * 
	 * } catch (Exception e) { Assert.fail(
	 * "Exception occured while testing Delete Single Message By Tutor and Student : "
	 * + e.getMessage()); logger.
	 * error("Error occured while testing Delete Single Message  By Tutor and Student"
	 * , e); }
	 * 
	 * logger.info("Ending of testDeleteSingleMessageByTutorAndStudent method"); }
	 * 
	 * @Test(priority = 18, description =
	 * "Verify Tutor can able to navigate from Batch Chat Profile")
	 * 
	 * @Severity(SeverityLevel.CRITICAL)
	 * 
	 * @Description("Test Description:Verify Tutor can able to navigate from Batch Chat Profile "
	 * )
	 * 
	 * @Story("Verify Tutor can able to navigate from Batch Chat Profile") public
	 * void testNavigateBatchProfileChatByTutor() {
	 * logger.info("Starting of testNavigateBatchProfileChat method");
	 * 
	 * try { tutorChatsPage.clickOnBatchsTab();
	 * 
	 * assertTrue(tutorConversationPage.getIconSearch());
	 * 
	 * tutorChatsPage.setSearchBar(testDataProp.getProperty(SEARCH_FOR_BATCH));
	 * 
	 * String lblSearchBatchName = tutorConversationPage.getSearchBatchNameLabel();
	 * Assert.assertEquals(lblSearchBatchName,
	 * expectedAssertionsProp.getProperty(SEARCH_BATCH_NAME));
	 * 
	 * tutorChatsPage.clickOnBatch();
	 * 
	 * String lblStudentslabel = tutorConversationPage.getStudentslabel();
	 * Assert.assertEquals(lblStudentslabel,
	 * expectedAssertionsProp.getProperty(STUDENTS_LABEL));
	 * 
	 * tutorConversationPage.clickOnStudentsTab();
	 * 
	 * String lblAddStudentsLabel =
	 * tutorConversationPage.getStudentsLabelInStudentsTab();
	 * Assert.assertEquals(lblAddStudentsLabel,
	 * expectedAssertionsProp.getProperty(STUDENTS_LABEL_IN_STUDENT_TAB));
	 * 
	 * tutorConversationPage.setSearchBarInStudentsTab(testDataProp.getProperty(
	 * STUDENT_RECEPIENT));
	 * 
	 * String lblSearchAddStudentsLabel =
	 * tutorConversationPage.getSearchAddStudentsLabel();
	 * Assert.assertEquals(lblSearchAddStudentsLabel,
	 * expectedAssertionsProp.getProperty(STUDENT_RECEPIENT));
	 * 
	 * tutorConversationPage.clickOnStudent();
	 * 
	 * String lblChatLabel = tutorConversationPage.getChatLabel();
	 * Assert.assertEquals(lblChatLabel,
	 * expectedAssertionsProp.getProperty(CHAT_LABEL));
	 * 
	 * tutorConversationPage.clickOnProfileChatOption();
	 * 
	 * super.testSendMessage(tutorChatsPage);
	 * 
	 * String lblChatsLabel = tutorConversationPage.getChatsLabel();
	 * Assert.assertEquals(lblChatsLabel,
	 * expectedAssertionsProp.getProperty(CHATS_LABEL));
	 * 
	 * } catch (Exception e) { Assert.fail("Exception occured while testing  : " +
	 * e.getMessage());
	 * logger.error("Error occured while testNavigateBatchProfileChat", e); }
	 * 
	 * logger.info("Ending of testNavigateBatchProfileChat method"); }
	 * 
	 * @Test(priority = 19, description =
	 * "Verify Tutor can able to navigate from Batch Chat Profile")
	 * 
	 * @Severity(SeverityLevel.CRITICAL)
	 * 
	 * @Description("Test Description:Verify Tutor can able to navigate from Batch Chat Profile "
	 * )
	 * 
	 * @Story("Verify Tutor can able to navigate from Batch Chat Profile") public
	 * void testNavigateAssignmentsTalkToTutorByStudent() {
	 * logger.info("Starting of testNavigateAssignmentsTalkToTutorByStudent method"
	 * );
	 * 
	 * try { studChatsPage.clickOnBatchsTab();
	 * 
	 * assertTrue(studentConversationPage.getIconSearch());
	 * 
	 * studChatsPage.setSearchBar(testDataProp.getProperty(SEARCH_FOR_BATCH));
	 * 
	 * String lblSearchBatchName =
	 * studentConversationPage.getSearchBatchNameLabel();
	 * Assert.assertEquals(lblSearchBatchName,
	 * expectedAssertionsProp.getProperty(SEARCH_BATCH_NAME));
	 * 
	 * studChatsPage.clickOnBatch();
	 * 
	 * String lblAssignmentslabel = studentConversationPage.getAssignmentslabel();
	 * Assert.assertEquals(lblAssignmentslabel,
	 * expectedAssertionsProp.getProperty(ASSIGNMENTS_LABEL));
	 * 
	 * studentConversationPage.clickOnAssignmentsTab();
	 * 
	 * String lblAssignmentsHeadinglabel =
	 * studentConversationPage.getAssignmentsHeadinglabel();
	 * Assert.assertEquals(lblAssignmentsHeadinglabel,
	 * expectedAssertionsProp.getProperty(ASSIGNMENTS_LABEL));
	 * 
	 * assertTrue(studentConversationPage.getIconSearch());
	 * 
	 * String lblAssignmentHeading = studentConversationPage.getAssignmentHeading();
	 * Assert.assertEquals(lblAssignmentHeading,
	 * expectedAssertionsProp.getProperty(ASSIGNMENTS_HEADING_LABEL));
	 * 
	 * studentConversationPage.clickOnAssignmentsHeading();
	 * 
	 * String lblTalkToTutor = studentConversationPage.getTalkToTutorlabel();
	 * Assert.assertEquals(lblTalkToTutor,
	 * expectedAssertionsProp.getProperty(TALK_TO_TUTOR));
	 * 
	 * studentConversationPage.clickOnTalkToTutor();
	 * 
	 * super.testSendMessage(studChatsPage);
	 * 
	 * } catch (Exception e) { Assert.fail("Exception occured while testing  : " +
	 * e.getMessage()); logger.
	 * error("Error occured while testNavigateAssignmentsTalkToTutorByStudent", e);
	 * }
	 * 
	 * logger.info("Ending of testNavigateBatchProfileChat method"); }
	 * 
	 * @Test(priority = 20, description =
	 * "Verify Tutor can able to Delete Conversation")
	 * 
	 * @Severity(SeverityLevel.CRITICAL)
	 * 
	 * @Description("Test Description: Verify Tutor can able to Delete Conversation"
	 * )
	 * 
	 * @Story("Verify Delete Conversation.") public void
	 * testDeleteConversationByTutor() {
	 * logger.info("Starting of testDeleteConversationByTutor method");
	 * 
	 * try { super.testDeleteConversation(tutorChatsPage);
	 * 
	 * } catch (Exception e) {
	 * Assert.fail("Exception occured while testing Delete Conversation By Tutor : "
	 * + e.getMessage());
	 * logger.error("Error occured while Delete Conversation By Tutor", e); }
	 * 
	 * logger.info("Ending of testDeleteConversationByTutor method"); }
	 */
//	@AfterClass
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
