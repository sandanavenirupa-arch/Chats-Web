package com.classplusapp.web.tests.faculty;

import static com.classplusapp.chat.util.Constants.*;
import static org.testng.Assert.assertTrue;

import org.apache.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.classplusapp.chat.util.Constants;
import com.classplusapp.web.pages.ChatsPage;
import com.classplusapp.web.pages.faculty.FacultyConversationPage;
import com.classplusapp.web.tests.CommonChatConversationTest;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;

@Epic("New group chat")
@Feature("Faculty Created New group chat")
public class FacultyCreatedNewGroupChatTest extends CommonChatConversationTest {
	private WebDriver facultyTwoDriver = null;
	private WebDriver facultyOneDriver = null;
	private ChatsPage facultyOneChatsPage = null;
	private ChatsPage facultyTwoChatsPage = null;
	private FacultyConversationPage facultyConversationPage = null;
	Long SystemTimeAtTutorEnd, SystemTimeAtFacultyEnd, SystemTimeAtParentEnd, SystemTimeAtStudentEnd;

	private static final Logger logger = Logger.getLogger(FacultyCreatedNewGroupChatTest.class.getName());

	@BeforeClass
	@Parameters({ "browser" })
	public void initClassplusSiteLogin(String browser) throws Exception {
		logger.info("Starting of initClassplusSiteLogin method in FacultyCreatedNewGroupChat");

		this.facultyOneDriver = super.loginClassPlusSite(browser, ORG_CODE, FACULTY_ONE_MOBILE_NUMBER, EMAIL_ADDRESS,
				WEB_DRIVER.FACULTY_ONE_DRIVER_TEST);
		this.facultyTwoDriver = super.loginClassPlusSite(browser, ORG_CODE, FACULTY_TWO_MOBILE_NUMBER, EMAIL_ADDRESS,
				WEB_DRIVER.FACULTY_TWO_DRIVER_TEST);

		this.facultyOneChatsPage = new ChatsPage(this.facultyOneDriver);
		this.facultyConversationPage = new FacultyConversationPage(this.facultyOneDriver);
		this.facultyTwoChatsPage = new ChatsPage(this.facultyTwoDriver);

		logger.info("Ending of initClassplusSiteLogin method in FacultyCreatedNewGroupChat");
	}

	@Test(priority = 1, description = "Verify Faculty can able to click Chats Tab ")
	@Description("Test Description:Verify Faculty can able to click Chats Tab")
	@Severity(SeverityLevel.MINOR)
	@Story("Verify Tutor can able to click Chats Tab")
	public void testChatsTab() {
		logger.info("Starting of testChatsTab method");

		try {
			// Tutor End
			super.testChatsTab(facultyOneChatsPage);

			// Assertion for Student Groups tool tip,more options
			assertTrue(facultyOneChatsPage.getStudentGroupsToolTip());
			super.testMoreOptionsImage(facultyOneChatsPage);
			super.testSearchBarLabel(facultyOneChatsPage);
			super.testMessageLabel(facultyOneChatsPage);

			// student End
			super.testChatsTab(facultyTwoChatsPage);

			assertTrue(facultyTwoChatsPage.getStudentGroupsToolTip());
			super.testMoreOptionsImage(facultyTwoChatsPage);
			super.testSearchBarLabel(facultyTwoChatsPage);
			super.testMessageLabel(facultyTwoChatsPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Chats Tab: " + e.getMessage());
			logger.error("Error occured while testing Chats Tab", e);
		}

		logger.info("Ending of testChatsTab method");
	}

	@Test(priority = 2, description = "Verify UI of the screen should be perfect. Left side all persons lists should appear, search field should be available.")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify UI of the screen should be perfect. Left side all persons lists should appear, search field should be available.")
	@Story("Verify UI of the screen should be perfect. Left side all persons lists should appear, search field should be available.")
	public void testUINewGroupChatByFaculty() {
		logger.info("Starting of testUINewGroupChatByFaculty method");

		try {
			facultyOneChatsPage.clickOnImgMoreOptions();

			assertTrue(this.facultyOneChatsPage.getNewGroupChatTxt());

			facultyOneChatsPage.clickOnNewGroupChat();

			// Assertion for AddRecipients
			Assert.assertEquals(facultyOneChatsPage.getAddRecipientsTxt(),
					expectedAssertionsProp.getProperty(LABEL_ADD_RECIPIENT));
			// Search Bar
			super.testSearchBarLabel(facultyTwoChatsPage);
			// Assertion for Label Users
			Assert.assertEquals(facultyOneChatsPage.getMessageTxt(), expectedAssertionsProp.getProperty(LABEL_USERS));
			// Assertion for list of users
			assertTrue(this.facultyOneChatsPage.getListOfUsers());
			// Assertion for enter group name
			assertTrue(this.facultyOneChatsPage.getGroupNameTxt());
			// Assertion for Create button
			assertTrue(this.facultyOneChatsPage.getCreateGroupButton());
			// Assertion for participant count
			Assert.assertEquals(facultyOneChatsPage.getParticipantCountTxt(),
					facultyOneChatsPage.getListOfParticipantsCountTxt());
			// Assertion for admin tag
			Assert.assertEquals(facultyConversationPage.getAdminTag(), expectedAssertionsProp.getProperty(ADMIN_TAG));
			Assert.assertEquals(facultyConversationPage.isGreenColorDisplayed(),
					expectedAssertionsProp.getProperty(COLOR_FOR_ADMIN_TAG));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing create group without participants : " + e.getMessage());
			logger.error("Error occured while testing create group without participants", e);
		}

		logger.info("Ending of testUINewGroupChatByFaculty method");
	}

	@Test(priority = 3, description = "Verify Search with Invalid Queries")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Search with Invalid Queries")
	@Story("Verify Search with Invalid Queries")
	public void testSearchWithInvalidQuery() {
		logger.info("Starting of testSearchWithInvalidQuery method");

		try {
			facultyOneChatsPage.clickOnSearchRecipients(testDataProp.getProperty(SEND_MESSAGE_WITH_BLANK_SPACE));

			Assert.assertEquals(facultyOneChatsPage.getErrorFetchingConversationTxt(),
					expectedAssertionsProp.getProperty(ERROR_IN_FETCHING_ONVERSATION_TXT));

			facultyOneChatsPage.clickOnSearchRecipients(testDataProp.getProperty(SEND_MESSAGE_WITH_INVALID_QUERY));

			Assert.assertEquals(facultyOneChatsPage.getItsEmptyOutHereTxt(),
					expectedAssertionsProp.getProperty(ITS_EMPTY_OUT_HERE_TXT));

			facultyOneChatsPage.clickOnClearQuery();

		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing Search With Invalid Query In New group chat : " + e.getMessage());
			logger.error("Error occured while testing Search With Invalid Query In New group chat ", e);
		}

		logger.info("Ending of testSearchWithInvalidQuery method");
	}

	@Test(priority = 4, description = "Verify Whether New Group Can Be Create Without Any Participants Or Not")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Whether New Group Can Be Created Without Any Participants Or Not")
	@Story("Verify Whether New Group Can Be Created Without Any Participants Or Not")
	public void testCreateGroupWithoutParticipantsByFaculty() {
		logger.info("Starting of testCreateGroupWithoutParticipantsByFaculty method");

		try {
			facultyOneChatsPage.setGroupName(testDataProp.getProperty(FACULTY_CREATED_GROUP_NAME));

			assertTrue(this.facultyOneChatsPage.getCreateGroupButton());

			facultyOneChatsPage.clickOnCreateGroupButton();

			Assert.assertEquals(facultyOneChatsPage.getWeNeedParticipantsTxt(),
					expectedAssertionsProp.getProperty(LABEL_WE_NEED_PARTICIPANTS_TEXT));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing create group without participants : " + e.getMessage());
			logger.error("Error occured while testing create group without participants", e);
		}

		logger.info("Ending of testCreateGroupWithoutParticipantsByFaculty method");
	}

	@Test(priority = 5, description = "Verify With No Filters")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Verify With No Filters")
	@Story("Verify With No Filters")
	public void testWithNoFilterOption() {
		logger.info("Starting of testWithNoFilterOption method");

		try {
			Assert.assertFalse(facultyOneChatsPage.getImgFilter());

		} catch (Exception e) {
			Assert.fail("Exception occured while testing With No Filters : " + e.getMessage());
			logger.error("Error occured while testing With No Filters ", e);
		}

		logger.info("Ending of testWithNoFilterOption method");
	}

	@Parameters({ "browser" })
	@Test(priority = 6, description = "Verify selected list  green dot or not if online in New group chat Page")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify selected list  green dot or not if online in  New group chat Pagee")
	@Story("Verify selected list  green dot or not if online in New group chat Page")
	public void testGreenDotInGroupChatByFacultyOne(String browser) {
		logger.info("Starting of testGreenDotInGroupChatByFacultyOne method");

		try {
			Assert.assertFalse(facultyOneChatsPage.getNoGreenColorDisplayed());

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Tutor With Active Item Greed Dot By FacultyOne: "
					+ e.getMessage());
			logger.error("Error occured while testing Tutor With Active Item Greed Dot By FacultyOne", e);
		}

		logger.info("Ending of testGreenDotInGroupChatByFacultyOne method");
	}

	@Test(priority = 7, description = "Verify Create NewGroupChat By Tutor")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Create NewGroupChat By Faculty")
	@Story("Verify Create NewGroupChat By Faculty")
	public void testCreateNewGroupChatByFaculty() {
		logger.info("Starting of testCreateNewGroupChatByFaculty method");

		try {
			// Add Participants and Asserted whether added the participants or not
			facultyOneChatsPage
					.clickOnSearchRecipients(testDataProp.getProperty(Constants.SEARCH_FOR_FACULTY_TWO_RECEPIENT));
			facultyOneChatsPage.clickOnFacultyTwoRecipient(testDataProp.getProperty(Constants.FACULTY_TWO_RECEPIENT));

			assertTrue(this.facultyConversationPage.getFacultyTwoSenderNameTxt());

			// Asserting Change in Participant count
			Assert.assertEquals(facultyOneChatsPage.getParticipantCountTxt(),
					facultyOneChatsPage.getListOfParticipantsCountTxt());

			facultyOneChatsPage.clickOnClearQuery();
			facultyOneChatsPage.clickOnSearchRecipients(testDataProp.getProperty(SEARCH_FOR_FACULTY_THREE_RECEPIENT));
			facultyOneChatsPage
					.clickOnFacultyThreeRecipient(testDataProp.getProperty(Constants.FACULTY_THREE_RECEPIENT));

			assertTrue(this.facultyConversationPage.getFacultyThreeSenderNameTxt());

			// Asserting Change in Participant count
			Assert.assertEquals(facultyOneChatsPage.getParticipantCountTxt(),
					facultyOneChatsPage.getListOfParticipantsCountTxt());

			facultyOneChatsPage.clickOnClearQuery();
			facultyOneChatsPage.clickOnCreateGroupButton();

			// Assertion for Group creation toast
			Assert.assertEquals(facultyOneChatsPage.getGroupCreatedTxt(),
					expectedAssertionsProp.getProperty(GROUP_CREATED_TXT));

			// Assertion for Updated group name
			Assert.assertEquals(facultyOneChatsPage.getGroupName(),
					expectedAssertionsProp.getProperty(Constants.FACULTY_CREATED_GROUP_NAME));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing New group chat: " + e.getMessage());
			logger.error("Error occured while testing New group chat", e);
		}

		logger.info("Ending of testCreateNewGroupChatByFaculty method");
	}

	@Test(priority = 8, description = "Verify that multiple users can do chat or discussion in their group and every chat should be visible to every member of the group.")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify that multiple users can do chat or discussion in their group and every chat should be visible to every member of the group.")
	@Story("Verify that multiple users can do chat or discussion in their group and every chat should be visible to every member of the group.")
	public void testMultipleUsersConversation() {
		logger.info("Starting of testMultipleUsersConversation method");

		try {
			super.testSendMessage(facultyOneChatsPage, testDataProp.getProperty(SEND_MESSAGE));
			super.testSearchBar(facultyTwoChatsPage);
			super.testSearchFacultyCreatedGroup(facultyTwoChatsPage);
			super.testSelectFacultyCreatedGroup(facultyTwoChatsPage);

			super.testValidateReceivedMessage(facultyTwoChatsPage, expectedAssertionsProp.getProperty(SEND_MESSAGE));

			super.testSendMessage(facultyTwoChatsPage, testDataProp.getProperty(SEND_MESSAGE));

			super.testValidateReceivedMessage(facultyOneChatsPage, expectedAssertionsProp.getProperty(SEND_MESSAGE));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Multiple Users Conversation\" : " + e.getMessage());
			logger.error("Error occured while testing Multiple Users Conversation", e);
		}

		logger.info("Ending of testMultipleUsersConversation method");
	}

	@Test(priority = 9, description = "Verify Send Short And Long Message")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Send Short And Long Message")
	@Story("Verify Send Short And Long Message")
	public void testSendShortAndLongMessageByFacultyOne() {
		logger.info("Starting of testSendShortAndLongMessageByFacultyOne method");

		try {
			assertTrue(facultyOneChatsPage.getWriteSomethingHereTxt());

			// sending short message
			super.testSendMessage(facultyOneChatsPage, testDataProp.getProperty(SEND_MESSAGE));

			super.testValidateSendMessage(facultyOneChatsPage, expectedAssertionsProp.getProperty(SEND_MESSAGE));

			// sending long message
			super.testSendMessage(facultyOneChatsPage, testDataProp.getProperty(SEND_LONG_MESSAGE));

			super.testValidateSendMessage(facultyOneChatsPage, expectedAssertionsProp.getProperty(SEND_LONG_MESSAGE));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Send Short And Long Message\" : " + e.getMessage());
			logger.error("Error occured while testing  Send Short And Long Message", e);
		}

		logger.info("Ending of testSendShortAndLongMessageByFacultyOne method");
	}

	@Test(priority = 10, description = "Verify Send Message with Tinestamp")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Send Message with Tinestamp")
	@Story("Verify Send Message with Tinestamp")
	public void testSentMessageWithTimeStampByFacultyOne() {
		logger.info("Starting of testSentMessageWithTimeStampByFacultyOne method");

		try {
			facultyOneChatsPage.clickOnWriteSomeThingHereLabel(testDataProp.getProperty(SEND_MESSAGE));
			facultyOneChatsPage.clickOnSendButton();

			super.testValidateSendMessage(facultyOneChatsPage, expectedAssertionsProp.getProperty(SEND_MESSAGE));
			// asserting with timestamp with current systemTime
			Assert.assertEquals(facultyOneChatsPage.getMessageTimeStampTxt(), this.currentSystemTime());

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Send Message With Time Stamp\" : " + e.getMessage());
			logger.error("Error occured while testing Send Message With Time Stamp", e);
		}

		logger.info("Ending of testSentMessageWithTimeStampByFacultyOne method");
	}

	@Test(priority = 11, description = "Verify that how much time is it taking to send a message from FacultyOne to FacultyTwo in group ")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify that how much time is it taking to send a message from FacultyOne to FacultyTwo in group")
	@Story("Verify that how much time is it taking to send a message from FacultyOne to FacultyTwo")
	public void testConversationTimePeriodForFacultyOnetoFacultyTwoInGroup() {
		logger.info("Starting of testConversationTimePeriodForFacultyOnetoFacultyTwoInGroup method");

		try {
			super.testSendMessage(facultyOneChatsPage, testDataProp.getProperty(SEND_MESSAGE));
			SystemTimeAtTutorEnd = super.getConversationTimePeriod();

			super.testValidateSendMessage(facultyOneChatsPage, expectedAssertionsProp.getProperty(SEND_MESSAGE));

			super.testValidateReceivedMessage(facultyTwoChatsPage, expectedAssertionsProp.getProperty(SEND_MESSAGE));

			SystemTimeAtParentEnd = super.getConversationTimePeriod();
			Long TimeDifference = SystemTimeAtTutorEnd - SystemTimeAtParentEnd;

			logger.debug("Time Taken To Send a Message" + TimeDifference);

		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing how much time is it taking to send a message from FacultyOne to FacultyTwo in group\" : "
							+ e.getMessage());
			logger.error(
					"Error occured while testing Verify that how much time is it taking to send a message from FacultyOne to FacultyTwo in group",
					e);
		}

		logger.info("Ending of testConversationTimePeriodForFacultyOnetoFacultyTwoInGroup method");
	}

	@AfterClass
	public void quitDriver() {
		logger.info("Starting of quitDriver method");

		try {
			if (facultyOneDriver != null && facultyTwoDriver != null) {
				Thread.sleep(5000);
				this.loginPage.clickOnLogOut();
				this.quitDriver(WEB_DRIVER.FACULTY_ONE_DRIVER_TEST);
				this.quitDriver(WEB_DRIVER.FACULTY_TWO_DRIVER_TEST);

				logger.info("Driver quit successfully");
			}
		} catch (Exception ex) {
			logger.error(ex.getMessage());
		}

		logger.info("Ending of quitDriver method");
	}
}