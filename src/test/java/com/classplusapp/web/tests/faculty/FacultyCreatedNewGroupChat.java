package com.classplusapp.web.tests.faculty;

import static com.classplusapp.chat.util.Constants.*;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

import org.apache.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.classplusapp.chat.util.Constants;
import com.classplusapp.web.pages.ChatsPage;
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

	private WebDriver tutorDriver = null;
	private WebDriver studentDriver = null;
	private WebDriver parentDriver = null;
	private ChatsPage facultyOneChatsPage = null;
	private ChatsPage facultyTwoChatsPage = null;
	private ChatsPage parentChatsPage = null;
	private ParentConversationPage parentConversationPage = null;
	Long SystemTimeAtTutorEnd, SystemTimeAtFacultyEnd, SystemTimeAtParentEnd, SystemTimeAtStudentEnd;

	private static final Logger logger = Logger.getLogger(FacultyCreatedNewGroupChat.class.getName());

	@BeforeClass
	@Parameters({ "browser" })
	public void initClassplusSiteLogin(String browser) throws Exception {
		logger.info("Starting of initClassplusSiteLogin method in TutorConversationTest");

		this.tutorDriver = super.loginClassPlusSite(browser, ORG_CODE, FACULTY_ONE_MOBILE_NUMBER, EMAIL_ADDRESS,
				WEB_DRIVER.FACULTY_ONE_DRIVER_TEST);
		this.facultyOneChatsPage = new ChatsPage(this.tutorDriver);

		this.studentDriver = super.loginClassPlusSite(browser, ORG_CODE, FACULTY_TWO_RECEPIENT, EMAIL_ADDRESS,
				WEB_DRIVER.FACULTY_TWO_DRIVER_TEST);
		this.facultyTwoChatsPage = new ChatsPage(this.studentDriver);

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
			assertTrue(facultyOneChatsPage.getStudentGroupsToolTip());
			super.testMoreOptionsImage(facultyTwoChatsPage);
			super.testSearchBarLabel(facultyTwoChatsPage);
			super.testMessageLabel(facultyTwoChatsPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Chats Tab: " + e.getMessage());
			logger.error("Error occured while testing Chats Tab", e);
		}

		logger.info("Ending of testChatsTab method");
	}

	@Test(priority = 3, description = "Verify Whether New Group Can Be Create Without Any Participants Or Not")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Whether New Group Can Be Created Without Any Participants Or Not")
	@Story("Verify Whether New Group Can Be Created Without Any Participants Or Not")
	public void testCreateGroupWithoutParticipantsByTutor() {
		logger.info("Starting of testCreateGroupWithoutParticipantsByTutor method");

		try {
			facultyOneChatsPage.clickOnImgMoreOptions();

			assertTrue(this.facultyOneChatsPage.getNewGroupChatTxt());

			facultyOneChatsPage.clickOnNewGroupChat();
			
			assertTrue(this.facultyOneChatsPage.getGroupNameTxt());
			facultyOneChatsPage.setGroupName(testDataProp.getProperty(Constants.FACULTY_CREATED_GROUP_NAME));

			assertTrue(this.facultyOneChatsPage.getCreateGroupButton());

			facultyOneChatsPage.clickOnCreateGroupButton();

			String lblWeNeedParticipantsTxt = facultyOneChatsPage.getWeNeedParticipantsTxt();
			Assert.assertEquals(lblWeNeedParticipantsTxt,
					expectedAssertionsProp.getProperty(LABEL_WE_NEED_PARTICIPANTS_TEXT));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing create group without participants : " + e.getMessage());
			logger.error("Error occured while testing create group without participants", e);
		}

		logger.info("Ending of testCreateGroupWithoutParticipantsByTutor method");
	}

	@Test(priority = 4, description = "Verify Create NewGroupChat By Tutor")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Create NewGroupChat By Tutors")
	@Story("Verify Create NewGroupChat By Tutor")
	public void testCreateNewGroupChatByTutor() {
		logger.info("Starting of testCreateNewGroupChatByTutor method");

		try {

			// Assertion for AddRecipients
			String lblAddRecipients = facultyOneChatsPage.getAddRecipientsTxt();
			Assert.assertEquals(lblAddRecipients, expectedAssertionsProp.getProperty(LABEL_ADD_RECIPIENT));

			// Add Participants and Asserted whether added the participants or not
			facultyOneChatsPage.clickOnSearchRecipients(testDataProp.getProperty(Constants.SEARCH_FOR_FACULTY_TWO_RECEPIENT));
			parentConversationPage.clickOnFacultyTwoRecipient(testDataProp.getProperty(Constants.FACULTY_TWO_RECEPIENT));

			assertTrue(this.parentConversationPage.getFacultyTwoSenderNameTxt());

			// Asserting Change in Participant count
			Assert.assertEquals(facultyOneChatsPage.getParticipantCountTxt(),
					facultyOneChatsPage.getListOfParticipantsCountTxt());

			facultyOneChatsPage.clickOnClearQuery();

			facultyOneChatsPage.clickOnSearchRecipients(testDataProp.getProperty(Constants.SEARCH_FOR_FACULTY_THREE_RECEPIENT));
			facultyOneChatsPage.clickOnFacultyRecipient(testDataProp.getProperty(Constants.FACULTY_THREE_RECEPIENT));

			assertTrue(this.parentConversationPage.getFacultyThreeSenderNameTxt());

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

		logger.info("Ending of testNewGroupChatByTutor method");
	}
}