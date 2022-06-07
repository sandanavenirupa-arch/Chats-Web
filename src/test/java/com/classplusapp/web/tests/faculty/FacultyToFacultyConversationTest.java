package com.classplusapp.web.tests.faculty;

import static com.classplusapp.chat.util.Constants.SEND_MESSAGE;

import org.apache.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.classplusapp.web.pages.ChatsPage;
import com.classplusapp.web.tests.CommonChatConversationTest;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;

@Epic("Start a conversation")
@Feature("Faculty to Faculty Conversation")
public class FacultyToFacultyConversationTest extends CommonChatConversationTest {

	private WebDriver facultyOneDriver = null;
	private WebDriver facultyTwoDriver = null;
	private ChatsPage facultyOneChatsPage = null;
	private ChatsPage facultyTwoChatsPage = null;

	private static final Logger logger = Logger.getLogger(FacultyToFacultyConversationTest.class.getName());

	@BeforeClass
	@Parameters({ "browser" })
	public void initClassplusSiteLogin(String browser) throws Exception {
		logger.info("Starting of initClassplusSiteLogin method in FacultyToFacultyConversationTest");

		this.facultyOneDriver = super.loginClassPlusSite(browser, ORG_CODE, FACULTY_ONE_MOBILE_NUMBER, EMAIL_ADDRESS,
				WEB_DRIVER.FACULTY_ONE_DRIVER_TEST);
		this.facultyTwoDriver = super.loginClassPlusSite(browser, ORG_CODE, FACULTY_TWO_MOBILE_NUMBER, EMAIL_ADDRESS,
				WEB_DRIVER.FACULTY_TWO_DRIVER_TEST);

		this.facultyTwoChatsPage = new ChatsPage(this.facultyTwoDriver);
		this.facultyOneChatsPage = new ChatsPage(this.facultyOneDriver);

		logger.info("Ending of initClassplusSiteLogin method in FacultyToFacultyConversationTest");
	}

	@Test(priority = 1, description = "Verify Faculty_One and Faculty_Two can able to click Chats Tab ")
	@Description("Test Description:Verify Faculty_One and Faculty_Two can able to click Chats Tab")
	@Severity(SeverityLevel.MINOR)
	@Story("Verify Faculty_One and Faculty_Two can able to click Chats Tab")
	public void testChatsTabAtFacultyOneAndFacultyTwoEnd() {
		logger.info("Starting of testChatsTabAtFacultyOneAndFacultyTwoEnd method");

		try {
			// Tutor End
			super.testChatsTab(facultyOneChatsPage);

			// Faculty End
			super.testChatsTab(facultyTwoChatsPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Chats Tab: " + e.getMessage());
			logger.error("Error occured while testing Chats Tab", e);
		}

		logger.info("Ending of testChatsTabAtFacultyOneAndFacultyTwoEnd method");
	}

	@Test(priority = 2, description = "Verify Start a conversation in moreOptions")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Start a conversation in moreOptions")
	@Story("Verify Start a conversation in moreOptions")
	public void testStartConversationByFacultyOneToFacultyTwo() {
		logger.info("Starting of testStartConversationByFacultyOneToFacultyTwo method");

		try {
			// Faculty_One Initiated Chat With Faculty_Two
			super.testStartConversation(facultyOneChatsPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Start a conversation : " + e.getMessage());
			logger.error("Error occured while testing Start a conversation", e);
		}

		logger.info("Ending of testStartConversationByFacultyOneToFacultyTwo method");
	}

	@Test(priority = 4, description = "Verify Search and Select Faculty Recipient")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Search and Select Faculty Recipient")
	@Story("Verify Search and Select Faculty Recipient")
	public void testSearchAndSelectRecipientByFacultyOne() {
		logger.info("Starting of testSearchAndSelectRecipientByFacultyOne method");

		try {
			// Search and select the faculty recepient
			super.testSearchBar(facultyOneChatsPage);
			super.testSearchRecepientForFacultyTwo(facultyOneChatsPage);
			super.testSelectFacultyTwoRecepient(facultyOneChatsPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Search and Select Recipient : " + e.getMessage());
			logger.error("Error occured while testing Search and Select Recipient", e);
		}

		logger.info("Ending of testSearchAndSelectRecipientByFacultyOne method");
	}

	@Test(priority = 5, description = "Verify Faculty_One can able to send message to Faculty_Two in Chat Page")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Faculty_One can able to send message to Faculty_Two in Chat Page")
	@Story("Verify Send Message By Faculty_One to Faculty_Two")
	public void testSendMessageByFacultyOneToFacultyTwo() {
		logger.info("Starting of testSendMessageByFacultyOneToFacultyTwo method");

		try {
			// Tutor sent message to Faculty
			super.testSendMessage(facultyOneChatsPage, testDataProp.getProperty(SEND_MESSAGE));

		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing  Send Message By Faculty_One to Faculty_Two: " + e.getMessage());
			logger.error("Error occured while testing Send Message By Faculty_One to Faculty_Two", e);
		}

		logger.info("Ending of testSendMessageByFacultyOneToFacultyTwo method");
	}

	@Test(priority = 6, description = "Verify Select Recipient")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Select Recipient")
	@Story("Verify Select Recipient")
	public void testSearchAndSelectRecipientByFacultyTwo() {
		logger.info("Starting of testSearchAndSelectRecipientByFacultyTwo method");

		try {
			super.testSearchBar(facultyTwoChatsPage);
			super.testSearchRecepientForFaculty(facultyTwoChatsPage);
			super.testSelectFacultyRecepient(facultyTwoChatsPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Search Recipient : " + e.getMessage());
			logger.error("Error occured while testing Search Recipient", e);
		}

		logger.info("Ending of testSearchAndSelectRecipientByFacultyTwo method");
	}

	@Test(priority = 7, description = "Verify Faculty_Two can able to send message to Faculty_One in Chat Page")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Faculty_Two can able to send message to Faculty_One in Chat Page")
	@Story("Verify Send Message By Faculty_Two to Faculty_One")
	public void testSendMessageByFacultyTwoToFacultyOne() {
		logger.info("Starting of testSendMessageByFacultyTwoToFacultyOne method");

		try {
			// Tutor sent message to Faculty
			super.testSendMessage(facultyTwoChatsPage, testDataProp.getProperty(SEND_MESSAGE));

		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing  Send Message By Faculty_Two to Faculty_One: " + e.getMessage());
			logger.error("Error occured while testing Send Message By Faculty_Two to Faculty_One", e);
		}

		logger.info("Ending of testSendMessageByFacultyTwoToFacultyOne method");
	}

	@Test(priority = 8, description = "Verify Add Document")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Add Document")
	@Story("Verify Add Document")
	public void testAddDocumentFileByFaculty_OneAndFaculty_Two() {
		logger.info("Starting of testAddDocumentFileByFaculty_OneAndFaculty_Two method");

		try {
			super.testAddDocumentFile(facultyOneChatsPage);
			super.testAddDocumentFile(facultyTwoChatsPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Add Document File : " + e.getMessage());
			logger.error("Error occured while testing Add Document File", e);
		}

		logger.info("Ending of testAddDocumentFileByFaculty_OneAndFaculty_Two method");
	}

	@Test(priority = 9, description = "Verify Add Image")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Add Image")
	@Story("Verify Add Image")
	public void testAddImageFileByFaculty_OneAndFaculty_Two() {
		logger.info("Starting of testAddImageFileByFaculty_OneAndFaculty_Two method");

		try {
			super.testAddImageFile(facultyOneChatsPage);
			super.testAddImageFile(facultyTwoChatsPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Add Image File  : " + e.getMessage());
			logger.error("Error occured while testing Add Image File ", e);
		}

		logger.info("Ending of testAddImageFileByFaculty_OneAndFaculty_Two method");
	}

	@Test(priority = 10, description = "Verify Faculty_One can able to Mute and UnMute Conversation for a Faculty_Two Conversation", invocationCount = 2)
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Faculty_One can able to Mute and UnMute Conversation for a Faculty_Two Conversation")
	@Story("Verify Mute and Unmute Conversation At Faculty_One End")
	public void testMuteOrUnmuteConversationByFaculty_One() {
		logger.info("Starting of testMuteOrUnmuteConversationByFaculty_One method");

		try {

			facultyOneChatsPage.clickOnMenuVerticalIcon();
			try {
				if (facultyOneChatsPage.isDisplayedImageMute()) {
					facultyOneChatsPage.clickOnMuteConversation();

					String muteConversationStudentEnd = facultyOneChatsPage.getMuteConversationTxt();
					Assert.assertEquals(muteConversationStudentEnd,
							expectedAssertionsProp.getProperty("toast.message.mute.conversation"));

					// Validating the mute conversation
					// assertTrue(facultyOneChatsPage.getImgMuteIcon(testDataProp.getProperty(STUDENT_RECEPIENT)));
				}
			} catch (Exception e) {

				facultyOneChatsPage.clickOnUnmuteConversation();

				String unmuteConversationStudentEnd = facultyOneChatsPage.getUnmuteConversationTxt();
				Assert.assertEquals(unmuteConversationStudentEnd,
						expectedAssertionsProp.getProperty("toast.message.unmute.conversation"));
			}

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Mute Or UnMute Conversation at Faculty_One End : "
					+ e.getMessage());
			logger.error("Error occured while testing Mute Or UnMute Conversation at Faculty_One End", e);
		}

		logger.info("Ending of testMuteOrUnmuteConversationByFaculty_One method");
	}

	@Test(priority = 11, description = "Verify Faculty_Two can able to Mute Conversation for a Faculty_One Conversation", invocationCount = 2)
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Faculty_Two can able to Mute Conversation for a Faculty_One Conversation")
	@Story("Verify Mute and Unmute Conversation At Faculty_Two End")
	public void testMuteOrUnmuteConversationByFaculty_Two() {
		logger.info("Starting of testMuteOrUnmuteConversationByFaculty_Two method");

		try {

			facultyTwoChatsPage.clickOnMenuVerticalIcon();
			try {
				if (facultyTwoChatsPage.isDisplayedImageMute()) {
					facultyTwoChatsPage.clickOnMuteConversation();

					String muteConversationStudentEnd = facultyTwoChatsPage.getMuteConversationTxt();
					Assert.assertEquals(muteConversationStudentEnd,
							expectedAssertionsProp.getProperty("toast.message.mute.conversation"));

					// Validating the mute conversation
					// assertTrue(facultyOneChatsPage.getImgMuteIcon(testDataProp.getProperty(STUDENT_RECEPIENT)));
				}
			} catch (Exception e) {

				facultyTwoChatsPage.clickOnUnmuteConversation();

				String unmuteConversationStudentEnd = facultyOneChatsPage.getUnmuteConversationTxt();
				Assert.assertEquals(unmuteConversationStudentEnd,
						expectedAssertionsProp.getProperty("toast.message.unmute.conversation"));
			}

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Mute Or UnMute Conversation at Faculty_Two End : "
					+ e.getMessage());
			logger.error("Error occured while testing Mute Or UnMute Conversation at Faculty_Two End", e);
		}

		logger.info("Ending of testMuteOrUnmuteConversationByFaculty_Two method");
	}

	@Test(priority = 12, description = "Verify Report Conversation in  Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Report Conversation in  Chat Page")
	@Story("Verify Report Conversation")
	public void testReportConversationByFaculty_OneAndFaculty_Two() {
		logger.info("Starting of testReportConversationByFaculty_OneAndFaculty_Two method");

		try {
			super.testReportConversation(facultyOneChatsPage);
			super.testReportConversation(facultyTwoChatsPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Report Conversation at Faculty_One and Faculty_Two End : "
					+ e.getMessage());
			logger.error("Error occured while testing Report Conversation at Faculty_One and Faculty_Two End ", e);
		}

		logger.info("Ending of testReportConversationByFaculty_OneAndFaculty_Two method");
	}

	@Test(priority = 13, description = "Verify Clear Conversation in  Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Clear Conversation in Chat Page.")
	@Story(" Verify Clear Conversation")
	public void testClearConversationByFaculty_OneAndFaculty_Two() {
		logger.info("Starting of testClearConversationByTutorAndFaculty method");

		try {
			super.testClearConversation(facultyOneChatsPage);
			super.testClearConversation(facultyTwoChatsPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Clear Conversation at Faculty_One and Faculty_Two End : "
					+ e.getMessage());
			logger.error("Error occured while testing Clear Conversation at Faculty_One and Faculty_Two End ", e);
		}

		logger.info("Ending of testClearConversationByTutorAndFaculty method");
	}

	@Test(priority = 14, description = "Verify Faculty_One and Faculty_Two can able to copy a message in a chat body")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Faculty_One and Faculty_Two can able to copy a message in a chat body")
	@Story("Verify Copy Message")
	public void testCopyMessageByFaculty_OneAndFaculty_Two() {
		logger.info("Starting of testCopyMessageByTutor method");

		try {
			super.testCopyMessage(facultyOneChatsPage);
			super.testCopyMessage(facultyTwoChatsPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Copy Message By Faculty_One and Faculty_Two End : "
					+ e.getMessage());
			logger.error("Error occured while testing Copy Message By Faculty_One and Faculty_Two End", e);
		}

		logger.info("Ending of testCopyMessageByTutor method");
	}

	@Test(priority = 15, description = "Verify Faculty_One And Faculty_Two can able to delete single message in a chat body")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Faculty_One And Faculty_Two can able to delete single message in a chat body")
	@Story("Verify Delete Single Message")
	public void testDeleteSingleMessageByFaculty_OneAndFaculty_Two() {
		logger.info("Starting of testDeleteSingleMessageByFaculty_OneAndFaculty_Two method");

		try {
			super.testDeleteSingleMessage(facultyOneChatsPage);
			super.testDeleteSingleMessage(facultyTwoChatsPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Delete Single Message By Faculty_One And Faculty_Two : "
					+ e.getMessage());
			logger.error("Error occured while testing Delete Single Message By Faculty_One And Faculty_Two", e);
		}

		logger.info("Ending of testDeleteSingleMessageByFaculty_OneAndFaculty_Two method");
	}

	/*
	 * @Test(priority = 16, description =
	 * "Verify Faculty_One can able to Delete Conversation")
	 * 
	 * @Severity(SeverityLevel.CRITICAL)
	 * 
	 * @Description("Test Description: Verify Faculty_One can able to Delete Conversation"
	 * )
	 * 
	 * @Story("Verify Delete Conversation.") public void
	 * testDeleteConversationByFaculty_One() {
	 * logger.info("Starting of testDeleteConversationByFaculty_One method");
	 * 
	 * try {
	 * 
	 * super.testDeleteConversation(facultyOneChatsPage);
	 * 
	 * } catch (Exception e) { Assert.
	 * fail("Exception occured while testing Delete Conversation By Faculty_One : "
	 * + e.getMessage());
	 * logger.error("Error occured while Delete Conversation By Faculty_One", e); }
	 * 
	 * logger.info("Ending of testDeleteConversationByFaculty_One method"); }
	 */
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
