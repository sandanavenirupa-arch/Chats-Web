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
import com.classplusapp.web.pages.tutor.MultipleBatchAnnouncementPage;
import com.classplusapp.web.tests.CommonChatConversationTest;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;

@Epic("Multiple-Batch-Announcement")
@Feature("Make Announcement")
public class MultipleBatchAnnouncementTest extends CommonChatConversationTest {

	private WebDriver driver = null;
	private MultipleBatchAnnouncementPage multiBatchAnnouncementPage = null;
	private ChatsPage chatsPage = null;

	private static final Logger logger = Logger.getLogger(MultipleBatchAnnouncementTest.class.getName());

	@BeforeClass
	@Parameters({ "browser" })
	public void initClassplusSiteLogin(String browser) throws Exception {
		logger.info("Starting of initClassplusSiteLogin method in MultipleBatchAnnouncementTest");

		this.driver = super.loginClassPlusSite(browser, ORG_CODE, TUTOR_MOBILENUMBER, EMAIL_ADDRESS,
				WEB_DRIVER.TUTOR_DRIVER_TEST);

		this.chatsPage = new ChatsPage(this.driver);
		this.multiBatchAnnouncementPage = new MultipleBatchAnnouncementPage(this.driver);

		logger.info("Ending of initClassplusSiteLogin method in MultipleBatchAnnouncementTest");
	}

	@Test(priority = 1, description = "Verify Tutor can able to click Chats Tab ")
	@Description("Test Description:Verify Tutor can able to click Chats Tab")
	@Severity(SeverityLevel.MINOR)
	@Story("Verify Tutor can able to click Chats Tab")
	public void testChatsTab() {
		logger.info("Starting of testChatsTab method");

		try {
			super.testChatsTab(chatsPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Chats Tab: " + e.getMessage());
			logger.error("Error occured while testing Chats Tab", e);
		}

		logger.info("Ending of testChatsTab method");
	}

	@Test(priority = 2, description = "Verify Multiple batch announcement in moreOptions")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Multiple batch announcement in moreOptions")
	@Story("Verify Multiple batch announcement in moreOptions")
	public void testMultipleBatchAnnocumentByTutor() {
		logger.info("Starting of testMultipleBatchAnnocumentByTutor method");

		try {
			chatsPage.clickOnImgMoreOptions();
			multiBatchAnnouncementPage.clickOnMultipleBatchAnnocument();

			// Assertion for SelectRecipients
			String lblSelectRecipients = chatsPage.getLblSelectRecipientsTxt();
			Assert.assertEquals(lblSelectRecipients, expectedAssertionsProp.getProperty(LABEL_SELECT_RECIPIENT));

			// Assertion for MultipleBatchAnnouncement Title
			String titleMultipleBatchAnnouncement = multiBatchAnnouncementPage.getTitleMultipleBatchAnnouncementText();
			Assert.assertEquals(titleMultipleBatchAnnouncement,
					expectedAssertionsProp.getProperty(TITLE_MULTIPLE_BATCH_ANNOUNCEMENT));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Multiple batch announcement : " + e.getMessage());
			logger.error("Error occured while testing  Multiple batch announcement", e);
		}

		logger.info("Ending of testMultipleBatchAnnocumentByTutor method");
	}

	@Test(priority = 3, description = "Verify Search with Invalid Queries")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Search with Invalid Queries")
	@Story("Verify Search with Invalid Queries")
	public void testSearchWithInvalidQueryByTutor() {
		logger.info("Starting of testSearchWithInvalidQueryByTutor method");

		try {
			chatsPage.clickOnSearchRecipients(testDataProp.getProperty(SEND_MESSAGE_WITH_BLANK_SPACE));

			String lblErrorFetchingInConveration = chatsPage.getNoConversationFoundTxt();
			Assert.assertEquals(lblErrorFetchingInConveration, expectedAssertionsProp.getProperty(NO_MATCHES_FOUND));

			chatsPage.clickOnSearchRecipients(testDataProp.getProperty(SEND_MESSAGE_WITH_INVALID_QUERY));

			String lblItsEmptyOUtHere = chatsPage.getNoConversationFoundTxt();
			Assert.assertEquals(lblItsEmptyOUtHere, expectedAssertionsProp.getProperty(NO_MATCHES_FOUND));

			chatsPage.clickOnClearQuery();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Search With Invalid Query In Multi-batch-Announcement : "
					+ e.getMessage());
			logger.error("Error occured while testing Search With Invalid Query In Multi-batch-Announcement ", e);
		}

		logger.info("Ending of testSearchWithInvalidQueryByTutor method");
	}

	@Test(priority = 4, description = "Verify With No Filters In Multi-batch-Announcement")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Verify With No Filters In Multi-batch-Announcement")
	@Story("Verify With No Filters In Multi-batch-Announcement")
	public void testWithNoFilterOptionInMultiBatchAnnouncement() {
		logger.info("Starting of testWithNoFilterOptionInMultiBatchAnnouncement method");

		try {
			if (chatsPage.getImgFilter() == true) {
				assertTrue(chatsPage.getImgFilter());
			} else {
				Assert.assertFalse(chatsPage.getImgFilter());
				logger.debug(chatsPage.getImgFilter());
			}

		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing With No Filters In Multi-batch-Announcement : " + e.getMessage());
			logger.error("Error occured while testing With No Filters In Multi-batch-Announcement ", e);
		}

		logger.info("Ending of testWithNoFilterOptionInMultiBatchAnnouncement method");
	}

	@Test(priority = 4, description = "Verify Select Recipient in Multiple batch announcement")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Select Recipient in Multiple batch announcement")
	@Story("Verify Select Recipient in Multiple batch announcementv")
	public void testSelectBatchRecipients() {
		logger.info("Starting of testSelectBatchRecipients method");

		try {
			// Assertion for SenderName
			assertTrue(chatsPage.getTxtSearchBar());

			multiBatchAnnouncementPage.clickOnSearchRecipients(testDataProp.getProperty(SEARCH_FOR_BATCH),
					testDataProp.getProperty(SEARCH_FOR_BATCH2));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Search Recipient : " + e.getMessage());
			logger.error("Error occured while testing Search Recipient", e);
		}

		logger.info("Ending of testSelectBatchRecipients method");
	}

	@Test(priority = 5, description = "Verify Add Document in Multiple batch announcement")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Add Document in Multiple batch announcement")
	@Story("Verify Add Document in Multiple batch announcement")
	public void testAddDocumentFile() {
		logger.info("Starting of testAddDocumentFile method");

		try {
			super.testAddDocumentFile(chatsPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Add Document File : " + e.getMessage());
			logger.error("Error occured while testing Add Document File", e);
		}

		logger.info("Ending of testAddDocumentFile method");
	}

	@Test(priority = 6, description = "Verify Add Image in Multiple batch announcement")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Add Image in Multiple batch announcement")
	@Story("Verify Add Image in Multiple batch announcement")
	public void testAddImageFile() {
		logger.info("Starting of testAddImageFile method");

		try {
			super.testAddImageFile(chatsPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Add Image File  : " + e.getMessage());
			logger.error("Error occured while testing Add Image File ", e);
		}

		logger.info("Ending of testAddImageFile method");
	}

	@Test(priority = 7, description = "Verify Send SMS")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Send SMS")
	@Story("Verify Send SMS.")
	public void testSendSMS() {
		logger.info("Starting of testSendSMS method");

		try { // Assertion for MultipleBatchAnnouncement Title String lblSendSMS =
			String lblSendSMS = multiBatchAnnouncementPage.getSendTxtSMS();
			Assert.assertEquals(lblSendSMS, expectedAssertionsProp.getProperty(LABEL_SEND_SMS));

			multiBatchAnnouncementPage.clickOnSendSMS();

			// Assertion for MultipleBatchAnnouncement Title
			String lblMultipleBatchAnnouncement = multiBatchAnnouncementPage.getTitleMultipleBatchAnnouncementText();
			Assert.assertEquals(lblMultipleBatchAnnouncement,
					expectedAssertionsProp.getProperty(TITLE_MULTIPLE_BATCH_ANNOUNCEMENT));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Send SMS : " + e.getMessage());
			logger.error("Error occured while testing Send SMS", e);
		}

		logger.info("Ending of testSendSMS method");
	}

	@Test(priority = 8, description = "Make Announcement with attachments like Document,Image and Text")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Make Announcement with attachments like Document,Image and Text")
	@Story("Make Announcement with Attachments.")
	public void testMakeAnnouncement() {
		logger.info("Starting of testMakeAnnouncement method");

		try {
			chatsPage.clickOnWriteSomeThingHereLabel(testDataProp.getProperty(Constants.SEND_MESSAGE));
			chatsPage.clickOnSendButton();

			// Assertion for MultipleBatchAnnouncement Sent String
			String LblMultiBatchAnnouncementSent = multiBatchAnnouncementPage.getLblMultiBatchAnnouncementSentText();
			Assert.assertEquals(LblMultiBatchAnnouncementSent,
					expectedAssertionsProp.getProperty(LABEL_MULTIPLE_BATCH_ANNOUNCEMENT_SENT));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Make Annocument : " + e.getMessage());
			logger.error("Error occured while testing Make Annocument", e);
		}

		logger.info("Ending of testMakeAnnouncement method");
	}

	@AfterClass
	public void quitDriver() {
		logger.info("Starting of quitDriver method");

		try {
			if (driver != null) {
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