package com.classplusapp.web.tests.tutor;

import static com.classplusapp.chat.util.Constants.STUDENT_RECEPIENT;
import static org.testng.Assert.assertTrue;

import org.apache.log4j.Logger;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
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
@Feature("Tutor to Faculty Conversation")
public class TutorToFacultyConversationTest extends CommonChatConversationTest {

	private WebDriver tutorDriver = null;
	private WebDriver facultyDriver = null;
	private ChatsPage tutorChatsPage = null;
	private ChatsPage facultyChatsPage = null;
	private TutorConversationPage tutorConversationPage = null;

	private static final Logger logger = Logger.getLogger(TutorToStudentConversationTest.class.getName());

	@BeforeClass
	@Parameters({ "browser" })
	public void initClassplusSiteLogin(String browser) throws Exception {
		logger.info("Starting of initClassplusSiteLogin method in TutorConversationTest");

		this.tutorDriver = super.loginClassPlusSite(browser, ORG_CODE, TUTOR_MOBILENUMBER, EMAIL_ADDRESS,
				WEB_DRIVER.TUTOR_DRIVER_TEST);
		this.tutorChatsPage = new ChatsPage(this.tutorDriver);

		this.facultyDriver = super.loginClassPlusSite(browser, ORG_CODE, FACULTYONE_MOBILE_NUMBER, EMAIL_ADDRESS,
				WEB_DRIVER.FACULTY_ONE_DRIVER_TEST);
		this.facultyChatsPage = new ChatsPage(this.facultyDriver);

		this.tutorConversationPage = new TutorConversationPage(this.tutorDriver);

		logger.info("Ending of initClassplusSiteLogin method in TutorConversationTest");
	}

	@Test(priority = 1, description = "Verify Tutor and Faculty can able to click Chats Tab ")
	@Description("Test Description:Verify Tutor and Faculty can able to click Chats Tab")
	@Severity(SeverityLevel.MINOR)
	@Story("Verify Tutor and Faculty can able to click Chats Tab")
	public void testChatsTabAtTutorAndFacultyEnd() {
		logger.info("Starting of testChatsTab method");

		try {
			// Tutor End
			super.testChatsTab(tutorChatsPage);

			// Faculty End
			super.testChatsTab(facultyChatsPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Chats Tab: " + e.getMessage());
			logger.error("Error occured while testing Chats Tab", e);
		}

		logger.info("Ending of testChatsTab method");
	}

	@Test(priority = 2, description = "Verify Start a conversation in moreOptions")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Start a conversation in moreOptions")
	@Story("Verify Start a conversation in moreOptions")
	public void testStartConversationByTutorToFaculty() {
		logger.info("Starting of testStartConversationByTutorToFaculty method");

		try {
			// Tutor Initiated Chat With Faculty
			super.testStartConversation(tutorChatsPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Start a conversation : " + e.getMessage());
			logger.error("Error occured while testing Start a conversation", e);
		}

		logger.info("Ending of testStartConversationByTutorToFaculty method");
	}

	@Test(priority = 3, description = "Verify Filters for Faculty")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Filters for Faculty")
	@Story("Verify Filters for Faculty")
	public void testFiltersForFaculty() {
		logger.info("Starting of testFiltersForFaculty method");

		try {
			// Filter and Select the Faculty list
			super.testFilters(tutorChatsPage);
			super.testSelectFacultyInFilters(tutorChatsPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Filters: " + e.getMessage());
			logger.error("Error occured while testing Filters", e);
		}

		logger.info("Ending of testFiltersForFaculty method");
	}

	@Test(priority = 4, description = "Verify Search and Select Faculty Recipient")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Search and Select Faculty Recipient")
	@Story("Verify Search and Select Faculty Recipient")
	public void testSearchAndSelectRecipientByTutor() {
		logger.info("Starting of testSearchAndSelectRecipientByTutor method");

		try {
			// Search and select the faculty recepient
			super.testSearchRecepientForFaculty(tutorChatsPage);
			super.testSelectFacultyRecepient(tutorChatsPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Search and Select Recipient : " + e.getMessage());
			logger.error("Error occured while testing Search and Select Recipient", e);
		}

		logger.info("Ending of testSearchAndSelectRecipientByTutor method");
	}

	@Test(priority = 5, description = "Verify Tutor can able to send message to Faculty in Chat Page")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Tutor can able to send message to Faculty in Chat Page")
	@Story("Verify Send Message By Tutor to Faculty")
	public void testSendMessageByTutorToFaculty() {
		logger.info("Starting of testSendMessageByTutorToFaculty method");

		try {
			// Tutor sent message to Faculty
			super.testSendMessage(tutorChatsPage);

			// Validation for sent message
			// super.testSearchRecepientForTutor(facultyChatsPage);
			// super.testSelectTutorRecepient(facultyChatsPage);
			// super.testValidateSendMessage(facultyChatsPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing  Send Message By Tutor to Faculty: " + e.getMessage());
			logger.error("Error occured while testing Send Message By Tutor to Faculty", e);
		}

		logger.info("Ending of testSendMessageByTutorToFaculty method");
	}

	@Test(priority = 6, description = "Verify Select Recipient")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Select Recipient")
	@Story("Verify Select Recipient")
	public void testSearchAndSelectRecipientByFaculty() {
		logger.info("Starting of testSearchAndSelectRecipientByFaculty method");

		try {
			super.testSearchRecepientForTutor(facultyChatsPage);
			super.testSelectTutorRecepient(facultyChatsPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Search Recipient : " + e.getMessage());
			logger.error("Error occured while testing Search Recipient", e);
		}

		logger.info("Ending of testSearchAndSelectRecipientByFaculty method");
	}

	@Test(priority = 7, description = "Verify Tutor can able to send message to Faculty in Chat Page")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Tutor can able to send message to Faculty in Chat Page")
	@Story("Verify Send Message By Tutor to Faculty")
	public void testSendMessageByFacultyToTutor() {
		logger.info("Starting of testSendMessageByTutorToFaculty method");

		try {
			// Tutor sent message to Faculty
			super.testSendMessage(facultyChatsPage);

			// Validation for sent message
			// super.testSearchRecepientForFaculty(tutorChatsPage);
			// super.testSelectFacultyRecepient(tutorChatsPage,tutorConversationPage);
			// super.testValidateSendMessage(tutorChatsPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing  Send Message By Tutor to Faculty: " + e.getMessage());
			logger.error("Error occured while testing Send Message By Tutor to Faculty", e);
		}

		logger.info("Ending of testSendMessageByTutorToFaculty method");
	}

	@Test(priority = 8, description = "Verify Add Document")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Add Document")
	@Story("Verify Add Document")
	public void testAddDocumentFileByTutorAndFaculty() {
		logger.info("Starting of testAddDocumentFileByTutor method");

		try {
			super.testAddDocumentFile(tutorChatsPage);
			super.testAddDocumentFile(facultyChatsPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Add Document File : " + e.getMessage());
			logger.error("Error occured while testing Add Document File", e);
		}

		logger.info("Ending of testAddDocumentFileByTutor method");
	}

	@Test(priority = 9, description = "Verify Add Image")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Add Image")
	@Story("Verify Add Image")
	public void testAddImageFileByTutorAndFaculty() {
		logger.info("Starting of testAddImageFileByTutor method");

		try {
			super.testAddImageFile(tutorChatsPage);
			super.testAddImageFile(facultyChatsPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Add Image File  : " + e.getMessage());
			logger.error("Error occured while testing Add Image File ", e);
		}

		logger.info("Ending of testAddImageFileByTutor method");
	}

	@Test(priority = 10, description = "Verify Tutor can able to Mute and UnMute Conversation for a Faculty Conversation", invocationCount = 2)
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to Mute and UnMute Conversation for a Faculty Conversation")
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
			Assert.fail("Exception occured while testing Mute Or UnMute Conversation at Tutor End : " + e.getMessage());
			logger.error("Error occured while testing Mute Or UnMute Conversation at Tutor End", e);
		}

		logger.info("Ending of testMuteOrUnmuteConversationByTutor method");
	}

	@Test(priority = 11, description = "Verify Faculty can able to Mute Conversation for a Tutor Conversation", invocationCount = 2)
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Faculty can able to Mute Conversation for a Tutor Conversation")
	@Story("Verify Mute and Unmute Conversation At Student End")
	public void testMuteOrUnmuteConversationByStudent() {
		logger.info("Starting of testMuteOrUnmuteConversationByStudent method");

		try {
			facultyChatsPage.clickOnMenuVerticalIcon();
			try {
				if (facultyChatsPage.isDisplayedImageMute()) {
					facultyChatsPage.clickOnMuteConversation();

					String muteConversationStudentEnd = facultyChatsPage.getMuteConversationTxt();
					Assert.assertEquals(muteConversationStudentEnd,
							expectedAssertionsProp.getProperty("toast.message.mute.conversation"));

					// Validating the mute conversation
					// assertTrue(facultyChatsPage.getImgMuteIcon(testDataProp.getProperty(STUDENT_RECEPIENT)));
				}
			} catch (Exception e) {

				facultyChatsPage.clickOnUnmuteConversation();

				String unmuteConversationStudentEnd = facultyChatsPage.getUnmuteConversationTxt();
				Assert.assertEquals(unmuteConversationStudentEnd,
						expectedAssertionsProp.getProperty("toast.message.unmute.conversation"));
			}

		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing Mute Or UnMute Conversation at Student End : " + e.getMessage());
			logger.error("Error occured while testing Mute Or UnMute Conversation at Student End", e);
		}

		logger.info("Ending of testMuteOrUnmuteConversationByStudent method");
	}

	@Test(priority = 12, description = "Verify Report Conversation in  Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Report Conversation in  Chat Page")
	@Story("Verify Report Conversation")
	public void testReportConversationByTutorAndFaculty() {
		logger.info("Starting of testReportConversationByTutorAndFaculty method");

		try {
			super.testReportConversation(tutorChatsPage);
			super.testReportConversation(facultyChatsPage);

		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing Report Conversation at Tutor and Faculty End : " + e.getMessage());
			logger.error("Error occured while testing Report Conversation at Tutor and Faculty End ", e);
		}

		logger.info("Ending of testReportConversationByTutorAndFaculty method");
	}

	@Test(priority = 13, description = "Verify Clear Conversation in  Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Clear Conversation in Chat Page.")
	@Story(" Verify Clear Conversation")
	public void testClearConversationByTutorAndFaculty() {
		logger.info("Starting of testClearConversationByTutorAndFaculty method");

		try {
			super.testClearConversation(tutorChatsPage);
			super.testClearConversation(facultyChatsPage);

		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing Clear Conversation at Tutor and Faculty End : " + e.getMessage());
			logger.error("Error occured while testing Clear Conversation at Tutor and Faculty End ", e);
		}

		logger.info("Ending of testClearConversationByTutorAndFaculty method");
	}

	@Test(priority = 14, description = "Verify Tutor can able to copy a message in a chat body")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to copy a message in a chat body")
	@Story("Verify Copy Message")
	public void testCopyMessageByTutorAndFaculty() {
		logger.info("Starting of testCopyMessageByTutor method");

		try {
			super.testCopyMessage(tutorChatsPage);
			super.testCopyMessage(facultyChatsPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Copy Message By Tutor and Faculty End : " + e.getMessage());
			logger.error("Error occured while testing Copy Message By Tutor and Faculty End", e);
		}

		logger.info("Ending of testCopyMessageByTutor method");
	}

	@Test(priority = 15, description = "Verify Tutor can able to delete single message in a chat body")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to delete single message in a chat body")
	@Story("Verify Delete Single Message")
	public void testDeleteSingleMessageByTutor() {
		logger.info("Starting of testDeleteSingleMessageByTutor method");

		try {
			super.testDeleteSingleMessage(tutorChatsPage);
			super.testDeleteSingleMessage(facultyChatsPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Delete Single Message By Tutor : " + e.getMessage());
			logger.error("Error occured while testing Delete Single Message By Tutor", e);
		}

		logger.info("Ending of testDeleteSingleMessageByTutor method");
	}

	@Test(priority = 16, description = "Verify Tutor can able to Delete Conversation")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Tutor can able to Delete Conversation")
	@Story("Verify Delete Conversation.")
	public void testDeleteConversationByTutor() {
		logger.info("Starting of testDeleteConversationByTutor method");

		try {

			super.testDeleteConversation(tutorChatsPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Delete Conversation By Tutor : " + e.getMessage());
			logger.error("Error occured while Delete Conversation By Tutor", e);
		}

		logger.info("Ending of testDeleteConversationByTutor method");
	}

	@AfterClass
	public void quitDriver() {
		logger.info("Starting of quitDriver method");

		try {
			if (tutorDriver != null && facultyDriver != null) {
				Thread.sleep(5000);
				this.loginPage.clickOnLogOut();
				this.quitDriver(WEB_DRIVER.TUTOR_DRIVER_TEST);
				this.quitDriver(WEB_DRIVER.FACULTY_ONE_DRIVER_TEST);
				logger.info("Driver quit successfully");
			}
		} catch (Exception ex) {
			logger.error(ex.getMessage());
		}

		logger.info("Ending of quitDriver method");
	}

}
