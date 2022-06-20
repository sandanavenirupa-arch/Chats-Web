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
import com.classplusapp.web.pages.student.StudentConversationPage;
import com.classplusapp.web.pages.tutor.TutorConversationPage;
import com.classplusapp.web.tests.CommonChatConversationTest;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;

@Epic("Chats-Student Groups")
@Feature("Student Groups")
public class StudentGroupsTest extends CommonChatConversationTest {

	private WebDriver tutorDriver = null;
	private WebDriver studentDriver = null;
	private WebDriver facultyDriver = null;
	private ChatsPage tutorChatsPage = null;
	private ChatsPage studChatsPage = null;
	private ChatsPage facChatsPage = null;
	private TutorConversationPage tutorConversationPage = null;
	private StudentConversationPage studentConversationPage = null;

	private static final Logger logger = Logger.getLogger(StudentGroupsTest.class.getName());

	@BeforeClass
	@Parameters({ "browser" })
	public void initClassplusSiteLogin(String browser) throws Exception {
		logger.info("Starting of initClassplusSiteLogin method in TutorConversationTest");

		this.tutorDriver = super.loginClassPlusSite(browser, ORG_CODE, TUTOR_MOBILENUMBER, EMAIL_ADDRESS,
				WEB_DRIVER.TUTOR_DRIVER_TEST);
		this.tutorChatsPage = new ChatsPage(this.tutorDriver);
		this.studentDriver = super.loginClassPlusSite(browser, ORG_CODE, STUDENTONE_MOBILE_NUMBER, EMAIL_ADDRESS,
				WEB_DRIVER.STUDENT_ONE_DRIVER_TEST);
		this.facultyDriver = super.loginClassPlusSite(browser, ORG_CODE, FACULTY_ONE_MOBILE_NUMBER, EMAIL_ADDRESS,
				WEB_DRIVER.FACULTY_ONE_DRIVER_TEST);
		this.facChatsPage = new ChatsPage(this.facultyDriver);

		this.studChatsPage = new ChatsPage(this.studentDriver);
		this.tutorConversationPage = new TutorConversationPage(this.tutorDriver);
		this.studentConversationPage = new StudentConversationPage(this.studentDriver);

		logger.info("Ending of initClassplusSiteLogin method in TutorConversationTest");
	}

//	@Test(priority = 1, description = "Verify Tutor and Student can able to click Chats Tab ")
	@Description("Test Description:Verify Tutor and Student can able to click Chats Tab")
	@Severity(SeverityLevel.MINOR)
	@Story("Verify Chats Tab")
	public void testChatsTabAtTutorAndStudentAndFacultyEnd() {
		logger.info("Starting of testChatsTabAtTutorAndStudentAndFacultyEnd method");

		try {
			// Tutor End
			super.testChatsTab(tutorChatsPage);
			// Student End
			super.testChatsTab(studChatsPage);
			// Faculty End
			super.testChatsTab(facChatsPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Chats Tab: " + e.getMessage());
			logger.error("Error occured while testing Chats Tab", e);
		}

		logger.info("Ending of testChatsTabAtTutorAndStudentAndFacultyEnd method");
	}

	@DataProvider(name = "StudentCreatedGroup")
	public Object[] getDataFromDataprovider() {

		return new Object[] { "StudentCreatedGroup", "leaveGrp" };

	}

	//@Test(priority = 2, description = "Verify Student Created Group ", dataProvider = "StudentCreatedGroup")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Student Created Group ")
	@Story("Verify Student Created Group ")
	public void testCreateGrsoupByStudent(String groupName) {
		logger.info("Starting of testCreateGroup method");
		try {
			super.testCreateNewGroupChatByStudent(studChatsPage, studentConversationPage, groupName);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Delete Group : " + e.getMessage());
			logger.error("Error occured while testing Delete Group", e);
		}

		logger.info("Ending of testCreateGroup method");
	}
	
	//@Test(priority = 3, description = "Verify Student Groups as a link in Chats Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Student Groups as a link in Chats Page")
	@Story("Verify Student Groups")
	public void testStudentGroups() {
		logger.info("Starting of testStudentGroups method");

		try {
			// Assertion for Student Groups tool tip
			assertTrue(tutorChatsPage.getStudentGroupsToolTip());

			// Assertion for Active
			String activeColorTxt = this.tutorConversationPage.isActiveColorDisplayed();
			Assert.assertEquals(activeColorTxt, expectedAssertionsProp.getProperty(COLOR_FOR_ACTIVE));

			tutorConversationPage.clickOnStudentGroups();

			assertTrue(tutorConversationPage.getStudentGroupsTxt());

			// Assertion for ImgMoreOption
			assertTrue(tutorChatsPage.getImgMoreOptions());

			// Assertion for SenderName
			assertTrue(tutorChatsPage.getTxtSearchBar());

			// Assertion for Label Messages
			String lblMessages = tutorChatsPage.getMessageTxt();
			Assert.assertEquals(lblMessages, expectedAssertionsProp.getProperty(LABEL_MESSAGES));

			// Assertion for label StudentGroups
			String studentGroupsInfo = tutorConversationPage.getStudentGroupsInfoTxt();
			Assert.assertEquals(studentGroupsInfo, expectedAssertionsProp.getProperty(STUDENT_GROUPS_HEADER_INFO_TXT));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Student Groups: " + e.getMessage());
			logger.error("Error occured while testing Student Groups", e);
		}

		logger.info("Ending of testStudentGroups method");
	}
	
	@Test(priority = 4, description = "Verify Search Ounctionality On Student Groups Screen")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Search Ounctionality On Student Groups Screen")
	@Story("Verify Search Ounctionality On Student Groups Screen")
	public void testSearchWithInvalidQueryInStudentvGroupsByFaculty() {
		logger.info("Starting of testSearchWithInvalidQueryInStudentvGroupsByFaculty method");

		try {
			facChatsPage.clickOnSearchRecipients(testDataProp.getProperty(SEND_MESSAGE_WITH_BLANK_SPACE));

			String lblNoConveration = facChatsPage.getNoConversationTxt();
			Assert.assertEquals(lblNoConveration, expectedAssertionsProp.getProperty(NO_CONVERSATION_TXT));

		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing Search With Invalid Query In StudentGroups  : " + e.getMessage());
			logger.error("Error occured while testing Search With Invalid Query In Student Groups ", e);
		}

		logger.info("Ending of testSearchWithInvalidQueryInStudentvGroupsByFaculty method");
	}

	@Test(priority = 5, description = "Verify Three dots Vertical Menu Options")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Three dots Vertical Menu Options")
	@Story("Verify Three dots Vertical Menu Options")
	public void testSearchWithInvalidQueryInStudentvGroups() {
		logger.info("Starting of testSearchWithInvalidQueryInStudentGroups method");

		try {
			tutorChatsPage.clickOnSearchRecipients(testDataProp.getProperty(SEND_MESSAGE_WITH_BLANK_SPACE));

			String lblNoConveration = tutorChatsPage.getNoConversationTxt();
			Assert.assertEquals(lblNoConveration, expectedAssertionsProp.getProperty(NO_CONVERSATION_TXT));

		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing Search With Invalid Query In StudentGroups  : " + e.getMessage());
			logger.error("Error occured while testing Search With Invalid Query In Student Groups ", e);
		}

		logger.info("Ending of testSearchWithInvalidQueryInStudentGroups method");
	}

	@Test(priority = 6, description = "Verify Search for Student Created Group Student Groups Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Search for Student Created Group in Student Groups Page")
	@Story("Verify Search for Student Created Group")
	public void testSearchStudentGroupByTutor() {
		logger.info("Starting of testSearchStudentGroupByTutor method");

		try {
			tutorChatsPage.clickOnSearchRecipients(testDataProp.getProperty(STUDENT_CREATED_GROUP_NAME));

			// Assertion for Students label
			String lblStudentGroupName = tutorConversationPage.getStudentGroupNameTxt();
			Assert.assertEquals(lblStudentGroupName, expectedAssertionsProp.getProperty(STUDENT_CREATED_GROUP_NAME));

			tutorConversationPage.clickOnStudentGroup(testDataProp.getProperty(STUDENT_CREATED_GROUP_NAME));

			// Assertion for StudentsGroupName label
			String LblStudentHeaderName = tutorConversationPage.getStudentGroupHeaderNameTxt();
			Assert.assertEquals(LblStudentHeaderName, expectedAssertionsProp.getProperty(STUDENT_CREATED_GROUP_NAME));

			// Assertion for label InfoLabel
			String lblInfo = tutorConversationPage.getStudentGroupsHeaderInfoTxt();
			Assert.assertEquals(lblInfo, expectedAssertionsProp.getProperty(STUDENT_GROUPS_INFO_TXT));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Search Student Group : " + e.getMessage());
			logger.error("Error occured while testing Search Student Group", e);
		}

		logger.info("Ending of testSearchStudentGroupByTutor method");
	}

	@Test(priority = 7, description = "Verify Three dots Vertical Menu Options")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Three dots Vertical Menu Options")
	@Story("Verify Three dots Vertical Menu Options")
	public void testVerticalThreedotedMenuByTutor() {
		logger.info("Starting of testVerticalThreedotedMenuByTutor method");

		try {
			studChatsPage.clickOnSearchRecipients(testDataProp.getProperty(STUDENT_CREATED_GROUP_NAME));
			studentConversationPage.clickOnStudentGroup(testDataProp.getProperty(STUDENT_CREATED_GROUP_NAME));
			super.testSendMessage(studChatsPage, testDataProp.getProperty(SEND_MESSAGE));

			tutorChatsPage.clickOnMenuVerticalIcon();

			super.testLabelClearConversation(tutorChatsPage);
			super.testLabelReportConversation(tutorChatsPage);
			super.testLabelGroupInformation(tutorChatsPage);
			super.testLabelMuteAndUnmuteConversation(tutorChatsPage);
			super.testLabelDeleteGroup(tutorChatsPage);
			super.testLabelLeftGroup(tutorChatsPage, tutorConversationPage);

			this.loginPage.clickOutside();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing vertical three doted menu  : " + e.getMessage());
			logger.error("Error occured while testing vertical three doted menu ", e);
		}

		logger.info("Ending of testVerticalThreedotedMenuByTutor method");
	}

	@Test(priority = 8, description = "Verify Tutor can able to Mute a Student Created Group Conversation in Student Groups Page", invocationCount = 2)
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to Mute a Student Created Group Conversation in Student Groups Page")
	@Story("Verify Mute Conversation")
	public void testMuteConversationByTutor() {
		logger.info("Starting of testMuteConversationByTutor method");

		// chat need to present in the body in order to pass report on conversation
		studChatsPage.clickOnSearchRecipients(testDataProp.getProperty(STUDENT_CREATED_GROUP_NAME));
		studentConversationPage.clickOnStudentGroup(testDataProp.getProperty(STUDENT_CREATED_GROUP_NAME));

		super.testSendMessage(studChatsPage, testDataProp.getProperty(SEND_MESSAGE));

		try {
			tutorChatsPage.clickOnMenuVerticalIcon();
			try {
				if (tutorChatsPage.isDisplayedImageMute()) {

					tutorChatsPage.clickOnMuteConversation();

					String muteConversationStudentEnd = tutorChatsPage.getMuteConversationTxt();
					Assert.assertEquals(muteConversationStudentEnd,
							expectedAssertionsProp.getProperty(TOAST_FOR_MUTE_CONVERSATION_TXT));

					// Validating the mute conversation
					assertTrue(tutorChatsPage.getImgMuteIcon(testDataProp.getProperty(STUDENT_CREATED_GROUP_NAME)));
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

		logger.info("Ending of testMuteConversationByTutor method");
	}

	@Test(priority = 9, description = "Verify Tutor can able to View Group Information in Student Created Group")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to View Group Information in Student Created Group")
	@Story("Verify Group Information")
	public void testTutorViewGroupInformation() {
		logger.info("Starting of testTutorViewGroupInformation method");

		try {
			tutorChatsPage.clickOnMenuVerticalIcon();
			tutorChatsPage.clickOnGroupInformation();

			Assert.assertEquals(this.tutorConversationPage.getParticipantsInfoTxt(),
					this.tutorConversationPage.getListParticipantCountTxt());

			tutorConversationPage.clickOnHeaderBackButton();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Group Information : " + e.getMessage());
			logger.error("Error occured while testing roup Information", e);
		}

		logger.info("Ending of testTutorViewGroupInformation method");
	}

	@Test(priority = 10, description = "Verify Report Conversation in Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Report Conversation in  Chat Page")
	@Story("Verify Report Conversation")
	public void testReportConversationByTutorAndStudent() {
		logger.info("Starting of testReportConversationByTutorAndStudent method");

		try {
			super.testReportConversation(tutorChatsPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Report Conversation By Tutor and Student : " + e.getMessage());
			logger.error("Error occured while testing Repor Conversation By Tutor and Student", e);
		}

		logger.info("Ending of testReportConversationByTutorAndStudent method");
	}

	@Test(priority = 11, description = "Verify Clear Conversation in Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Clear Conversation in Chat Page.")
	@Story(" Verify Clear Conversation")
	public void testClearConversationByTutorAndStudent() {
		logger.info("Starting of testClearConversationByTutorAndStudent method");

		try {
			super.testClearConversation(tutorChatsPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Clear Conversation By Tutor and Student : " + e.getMessage());
			logger.error("Error occured while testing Clear Conversation  By Tutor and Studen", e);
		}

		logger.info("Ending of testClearConversationByTutorAndStudent method");
	}

	@Test(priority = 12, description = "Verify Tutor can able to Leave Group from Student Created Group")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to Leave Group from Student Created Group")
	@Story("Verify Leave Group")
	public void testLeaveGroupByTutor() {
		logger.info("Starting of testLeaveGroupByTutor method");

		try {
			tutorChatsPage.clickOnSearchRecipients(testDataProp.getProperty(STUDENT_CREATED_LEAVE_GROUP_NAME));
			tutorConversationPage.clickOnLeaveStudentGroup(testDataProp.getProperty(STUDENT_CREATED_LEAVE_GROUP_NAME));
			tutorChatsPage.clickOnMenuVerticalIcon();
			tutorChatsPage.clickOnLeaveGroup();

			String deleteConfirmationTxt = tutorChatsPage.getHeaderConfirmationTxt();
			Assert.assertEquals(deleteConfirmationTxt, expectedAssertionsProp.getProperty(LEAVE_CONFIRMATION_TXT));

			tutorChatsPage.clickOnLeaveButton();

			String leaveGroup = tutorChatsPage.getLeftGroupTxt();
			Assert.assertEquals(leaveGroup, expectedAssertionsProp.getProperty("toast.message.leave.group"));

			// validation is in progress due to search results are not working

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Leave Group : " + e.getMessage());
			logger.error("Error occured while testing Leave Group", e);
		}

		logger.info("Ending of testLeaveGroupByTutor method");
	}

	@Test(priority = 13, description = "Verify Tutor can able to Delete Student Created Group ")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to Delete Student Created Group")
	@Story("Verify Delete Group")
	public void testDeleteGroupByTutor() {
		logger.info("Starting of testDeleteGroupByTutor method");
		try {
			tutorChatsPage.clickOnSearchRecipients(testDataProp.getProperty(STUDENT_CREATED_GROUP_NAME));
			tutorConversationPage.clickOnStudentGroup(testDataProp.getProperty(STUDENT_CREATED_GROUP_NAME));
			tutorChatsPage.clickOnMenuVerticalIcon();
			tutorChatsPage.clickOnDeleteGroup();

			String deleteConfirmationTxt = tutorChatsPage.getHeaderDeleteConfirmationTxt();
			Assert.assertEquals(deleteConfirmationTxt, expectedAssertionsProp.getProperty(DELETE_CONFIRMATION_TXT));

			tutorChatsPage.clickOnDeleteButton();

			String deleteGroup = tutorChatsPage.getDeleteGroupTxt();
			Assert.assertEquals(deleteGroup,
					expectedAssertionsProp.getProperty("toast.message.delete.group.conversation"));

			tutorChatsPage.clickOnSearchRecipients(testDataProp.getProperty(STUDENT_CREATED_GROUP_NAME));

			// Not working in the site in progress of assertion

			// Validating the Deleted Conversation
			Assert.assertEquals(tutorChatsPage.getNoConversationTxt(),
					expectedAssertionsProp.getProperty(NO_CONVERSATION_TXT));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Delete Group : " + e.getMessage());
			logger.error("Error occured while testing Delete Group", e);
		}

		logger.info("Ending of testDeleteGroupByTutor method");
	}

	@AfterClass
	public void quitDriver() {
		logger.info("Starting of quitDriver method");

		try {
			if (tutorDriver != null) {
				Thread.sleep(5000);
				this.loginPage.clickOnLogOut();
				this.quitDriver(WEB_DRIVER.TUTOR_DRIVER_TEST);
				logger.info("Driver quit successfully");
			}
		} catch (Exception ex) {
			logger.error(ex.getMessage());
		}

		logger.info("Ending of quitDriver method");
	}

}
