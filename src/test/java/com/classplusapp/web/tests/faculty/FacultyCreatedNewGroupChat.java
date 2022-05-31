package com.classplusapp.web.tests.faculty;

import static com.classplusapp.chat.util.Constants.*;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

import org.apache.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.classplusapp.chat.util.Constants;
import com.classplusapp.web.pages.ChatsPage;
import com.classplusapp.web.pages.faculty.FacultyConversationPage;
import com.classplusapp.web.pages.parent.ParentConversationPage;
import com.classplusapp.web.pages.tutor.TutorConversationPage;
import com.classplusapp.web.tests.CommonChatConversationTest;
import com.classplusapp.web.tests.BaseClassplusAutomationTest.WEB_DRIVER;
import com.classplusapp.web.tests.tutor.TutorCreatedNewGroupChatTest;

import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;

public class FacultyCreatedNewGroupChat extends CommonChatConversationTest {

	private WebDriver facultyTwoDriver = null;
	private WebDriver facultyOneDriver = null;
	private ChatsPage facultyOneChatsPage = null;
	private ChatsPage facultyTwoChatsPage = null;
	private ChatsPage parentChatsPage = null;
	private FacultyConversationPage facultyConversationPage = null;
	Long SystemTimeAtTutorEnd, SystemTimeAtFacultyEnd, SystemTimeAtParentEnd, SystemTimeAtStudentEnd;

	private static final Logger logger = Logger.getLogger(FacultyCreatedNewGroupChat.class.getName());

	@BeforeClass
	@Parameters({ "browser" })
	public void initClassplusSiteLogin(String browser) throws Exception {
		logger.info("Starting of initClassplusSiteLogin method in TutorConversationTest");

		this.facultyOneDriver = super.loginClassPlusSite(browser, ORG_CODE, FACULTY_ONE_MOBILE_NUMBER, EMAIL_ADDRESS,
				WEB_DRIVER.FACULTY_ONE_DRIVER_TEST);
		this.facultyOneChatsPage = new ChatsPage(this.facultyOneDriver);

		this.facultyConversationPage = new FacultyConversationPage(this.facultyOneDriver);

		this.facultyTwoDriver = super.loginClassPlusSite(browser, ORG_CODE, FACULTY_TWO_MOBILE_NUMBER, EMAIL_ADDRESS,
				WEB_DRIVER.FACULTY_TWO_DRIVER_TEST);
		this.facultyTwoChatsPage = new ChatsPage(this.facultyTwoDriver);

		logger.info("Ending of initClassplusSiteLogin method in TutorConversationTest");
	}

	@Test(priority = 1, description = "Verify Tutor can able to click Chats Tab ")
	@Description("Test Description:Verify Tutor can able to click Chats Tab")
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

	@Test(priority = 2, description = "Verify Whether New Group Can Be Create Without Any Participants Or Not")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Whether New Group Can Be Created Without Any Participants Or Not")
	@Story("Verify Whether New Group Can Be Created Without Any Participants Or Not")
	public void testCreateGroupWithoutParticipantsByFaculty() {
		logger.info("Starting of testCreateGroupWithoutParticipantsByFaculty method");

		try {
			facultyOneChatsPage.clickOnImgMoreOptions();

			assertTrue(this.facultyOneChatsPage.getNewGroupChatTxt());

			facultyOneChatsPage.clickOnNewGroupChat();

			assertTrue(this.facultyOneChatsPage.getGroupNameTxt());
			facultyOneChatsPage.setGroupName(testDataProp.getProperty(FACULTY_CREATED_GROUP_NAME));

			assertTrue(this.facultyOneChatsPage.getCreateGroupButton());

			facultyOneChatsPage.clickOnCreateGroupButton();

			String lblWeNeedParticipantsTxt = facultyOneChatsPage.getWeNeedParticipantsTxt();
			Assert.assertEquals(lblWeNeedParticipantsTxt,
					expectedAssertionsProp.getProperty(LABEL_WE_NEED_PARTICIPANTS_TEXT));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing create group without participants : " + e.getMessage());
			logger.error("Error occured while testing create group without participants", e);
		}

		logger.info("Ending of testCreateGroupWithoutParticipantsByFaculty method");
	}

	@Test(priority = 3, description = "Verify With No Filters")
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

	@Test(priority = 4, description = "Verify Create NewGroupChat By Tutor")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Create NewGroupChat By Faculty")
	@Story("Verify Create NewGroupChat By Faculty")
	public void testCreateNewGroupChatByFaculty() {
		logger.info("Starting of testCreateNewGroupChatByFaculty method");

		try {

			// Assertion for AddRecipients
			String lblAddRecipients = facultyOneChatsPage.getAddRecipientsTxt();
			Assert.assertEquals(lblAddRecipients, expectedAssertionsProp.getProperty(LABEL_ADD_RECIPIENT));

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

			assertTrue(this.facultyOneChatsPage.getCreateGroupButton());

			facultyOneChatsPage.clickOnCreateGroupButton();

			// Assertion for Group creation toast
			String msgGroupCreated = facultyOneChatsPage.getGroupCreatedTxt();
			Assert.assertEquals(msgGroupCreated, expectedAssertionsProp.getProperty(GROUP_CREATED_TXT));

			// Assertion for Updated group name

			String lblgroupName = facultyOneChatsPage.getGroupName();
			Assert.assertEquals(lblgroupName, expectedAssertionsProp.getProperty(Constants.FACULTY_CREATED_GROUP_NAME));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing New group chat: " + e.getMessage());
			logger.error("Error occured while testing New group chat", e);
		}

		logger.info("Ending of testCreateNewGroupChatByFaculty method");
	}

	@Test(priority = 5, description = "Verify that multiple users can do chat or discussion in their group and every chat should be visible to every member of the group.")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify that multiple users can do chat or discussion in their group and every chat should be visible to every member of the group.")
	@Story("Verify that multiple users can do chat or discussion in their group and every chat should be visible to every member of the group.")
	public void testMultipleUsersConversation() {
		logger.info("Starting of testMultipleUsersConversation method");

		try {
			super.testSendMessage(facultyOneChatsPage, testDataProp.getProperty(SEND_MESSAGE));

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

	@Test(priority = 6, description = "Verify that how much time is it taking to send a message from FacultyOne to FacultyTwo in group ")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify that how much time is it taking to send a message from FacultyOne to FacultyTwo in group")
	@Story("Verify that how much time is it taking to send a message from FacultyOne to FacultyTwo")
	public void testConversationTimePeriodForFacultyOnetoFacultyTwoInGroup() {
		logger.info("Starting of testConversationTimePeriodForFacultyOnetoFacultyTwoInGroup method");

		try {
			super.testSendMessage(facultyOneChatsPage, testDataProp.getProperty(SEND_MESSAGE));

			SystemTimeAtTutorEnd = super.getConversationTimePeriod();

			super.testValidateSendMessage(facultyOneChatsPage, expectedAssertionsProp.getProperty(SEND_MESSAGE));

			String systemTime = this.currentSystemTime();

			String msgTimeStamp = facultyTwoChatsPage.getMessageTimeStampTxt();
			logger.debug(msgTimeStamp);
			Assert.assertEquals(msgTimeStamp, systemTime);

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