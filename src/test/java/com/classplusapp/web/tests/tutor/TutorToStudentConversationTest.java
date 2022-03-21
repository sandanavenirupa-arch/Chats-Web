package com.classplusapp.web.tests.tutor;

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
import com.classplusapp.web.pages.student.StudentConversationPage;
import com.classplusapp.web.pages.tutor.TutorConversationPage;
import com.classplusapp.web.tests.BaseClassplusAutomationTest;

import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;

public class TutorToStudentConversationTest extends BaseClassplusAutomationTest {

	private WebDriver tutorDriver = null;
	private WebDriver studentDriver = null;
	private ChatsPage tutorChatsPage = null;
	private ChatsPage studChatsPage = null;
	private TutorConversationPage tutorConversationPage = null;
	private StudentConversationPage studentConversationPage = null;

	private static final Logger logger = Logger.getLogger(TutorToStudentConversationTest.class.getName());

	@BeforeClass
	@Parameters({ "browser", "orgCode", "tutorMobileNumber", "studentMobileNumber", "emailAddress" })
	public void initClassplusSiteLogin(String browser, String orgCode, String tutorMobileNumber,
			String studentMobileNumber, String emailAddress) throws Exception {
		logger.info("Starting of initClassplusSiteLogin method in TutorConversationTest");

		this.tutorDriver = super.loginClassPlusSite(browser, orgCode, tutorMobileNumber, emailAddress,
				WEB_DRIVER.TUTOR_DRIVER_TEST);
		this.tutorChatsPage = new ChatsPage(this.tutorDriver);

		this.studentDriver = super.loginClassPlusSite(browser, orgCode, studentMobileNumber, emailAddress,
				WEB_DRIVER.STUDENT_DRIVER_TEST);
		this.studChatsPage = new ChatsPage(this.studentDriver);

		this.tutorConversationPage = new TutorConversationPage(this.tutorDriver);
		this.studentConversationPage = new StudentConversationPage(this.studentDriver);

		logger.info("Ending of initClassplusSiteLogin method in TutorConversationTest");
	}

	@Test(priority = 1, description = "Verify Tutor can able to click Chats Tab ")
	@Description("Test Description:Verify Tutor can able to click Chats Tab")
	@Severity(SeverityLevel.MINOR)
	@Story("Verify Tutor can able to click Chats Tab")
	public void testChatsTab() {
		logger.info("Starting of testChatsTab method");

		try {
			// Assertion for Chats Tab
			String lblTutorChatsTabTxt = tutorChatsPage.getLblChatsTabTxt();
			Assert.assertEquals(lblTutorChatsTabTxt, expectedAssertionsProp.getProperty(LABEL_CHATS));

			this.tutorChatsPage.clickOnChatsTab();

			// Assertion for Chats Txt
			String lblTutorChats = tutorChatsPage.getLblChatsTxt();
			Assert.assertEquals(lblTutorChats, expectedAssertionsProp.getProperty(LABEL_CHATS));

			// Assertion for Chats Tab
			String lblStudentChatsTabTxt = tutorChatsPage.getLblChatsTabTxt();
			Assert.assertEquals(lblStudentChatsTabTxt, expectedAssertionsProp.getProperty(LABEL_CHATS));

			this.studChatsPage.clickOnChatsTab();

			// Assertion for Chats Txt
			String lblStudentChats = studChatsPage.getLblChatsTxt();
			Assert.assertEquals(lblStudentChats, expectedAssertionsProp.getProperty(LABEL_CHATS));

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
	public void testStartConversation() {
		logger.info("Starting of testStartConversation method");

		try {
			// Assertion for ImgMoreOption
			assertTrue(this.tutorChatsPage.getImgMoreOptions());

			tutorChatsPage.clickOnImgMoreOptions();

			// Assertion for Start a convdersation label
			assertTrue(this.tutorConversationPage.getLblStartConversationTxt());

			tutorConversationPage.clickOnStartConversation();

			// Assertion for SelectRecipients
			String lblSelectRecipients = tutorChatsPage.getLblSelectRecipientsTxt();
			Assert.assertEquals(lblSelectRecipients, expectedAssertionsProp.getProperty(LABEL_SELECT_RECIPIENT));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Start a conversation : " + e.getMessage());
			logger.error("Error occured while testing Start a conversation", e);
		}

		logger.info("Ending of testStartConversation method");
	}

	@Test(priority = 3, description = "Verify Filters")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Filters")
	@Story("Verify Filters")
	public void testFilters() {
		logger.info("Starting of testFilters method");

		try {
			// Assertion for ImgFilter
			assertTrue(this.tutorChatsPage.getImgFilters());

			tutorChatsPage.clickOnFilters();

			// Assertion for Filters label
			String LblFiltersTxt = tutorChatsPage.getLblFiltersTxt();
			Assert.assertEquals(LblFiltersTxt, expectedAssertionsProp.getProperty(LABEL_FILTERS));

			// Assertion for Students label
			String LblStudentsTxt = tutorChatsPage.getLblStudentsTxt();
			Assert.assertEquals(LblStudentsTxt, expectedAssertionsProp.getProperty(LABEL_STUDENTS_TXT));

			tutorChatsPage.clickOnStudentRecipient();

			// Assertion for Button presence
			assertTrue(this.tutorChatsPage.getBtnApply());

			tutorChatsPage.clickOnApplyButton();

			// Assertion for SelectRecipients
			String lblSelectRecipients = tutorChatsPage.getLblSelectRecipientsTxt();
			Assert.assertEquals(lblSelectRecipients, expectedAssertionsProp.getProperty(LABEL_SELECT_RECIPIENT));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Filters: " + e.getMessage());
			logger.error("Error occured while testing Filters", e);
		}

		logger.info("Ending of testFilters method");
	}

	@Test(priority = 4, description = "Verify Select Recipient")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Select Recipient")
	@Story("Verify Select Recipient")
	public void testSelectRecipientByTutor() {
		logger.info("Starting of testSearchRecipient method");

		try {
			tutorChatsPage.clickOnSearchRecipients(testDataProp.getProperty(Constants.SEARCH_FOR_STUDENT_RECEPIENT));
			tutorConversationPage.clickOnRecipients(testDataProp.getProperty(Constants.STUDENT_RECEPIENT));

			// Assertion for SenderName
			assertTrue(this.tutorConversationPage.getLblSenderNameTxt());

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Search Recipient : " + e.getMessage());
			logger.error("Error occured while testing Search Recipient", e);
		}

		logger.info("Ending of testSearchRecipient method");
	}

	@Test(priority = 5, description = "Verify Tutor can able to send message in Chat Page")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Tutor can able to send message in Chat Page")
	@Story("Verify Send Message By Tutor")
	public void testSendMessageByTutor() {
		logger.info("Starting of testSendMessageByTutor method");

		try {
			assertTrue(this.tutorChatsPage.getWriteSomethingHereTxt());

			tutorChatsPage.clickOnWriteSomeThingHereLabel();
			tutorChatsPage.clickOnSendButton();

			// Assertion for SenderName
			assertTrue(this.tutorConversationPage.getLblSenderNameTxt());

		} catch (Exception e) {
			logger.error("Error occured while testing Send Message By Tutor", e);
		}

		logger.info("Ending of testSendMessageByTutor method");
	}

	@AfterClass
	public void quitDriver() {
		logger.info("Starting of quitDriver method");

		try {
			if (tutorDriver != null && studentDriver != null) {
				Thread.sleep(5000);
				this.loginPage.clickOnLogOut();
				this.quitDriver(WEB_DRIVER.TUTOR_DRIVER_TEST);
				this.quitDriver(WEB_DRIVER.STUDENT_DRIVER_TEST);
				logger.info("Driver quit successfully");
			}
		} catch (Exception ex) {
			logger.error(ex.getMessage());
		}

		logger.info("Ending of quitDriver method");
	}
}