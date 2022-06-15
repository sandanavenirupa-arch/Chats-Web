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
import com.classplusapp.web.pages.tutor.StartBroadCastPage;

import com.classplusapp.web.tests.CommonChatConversationTest;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;

@Epic("Start a broadcast - Faculty End")
@Feature("Start a broadcast")
public class StartBroadCastTest extends CommonChatConversationTest {

	private WebDriver driver = null;
	private StartBroadCastPage startBroadCastPage = null;
	private ChatsPage chatsPage = null;

	private static final Logger logger = Logger.getLogger(StartBroadCastTest.class.getName());

	@BeforeClass
	@Parameters({ "browser" })
	public void initClassplusSiteLogin(String browser) throws Exception {
		logger.info("Starting of initClassplusSiteLogin methond");

		this.driver = super.loginClassPlusSite(browser, ORG_CODE, FACULTY_ONE_MOBILE_NUMBER, EMAIL_ADDRESS,
				WEB_DRIVER.FACULTY_ONE_DRIVER_TEST);

		this.chatsPage = new ChatsPage(this.driver);
		this.startBroadCastPage = new StartBroadCastPage(this.driver);

		logger.info("Ending of initClassplusSiteLogin method");
	}

	@Test(priority = 1, description = "Verify Faculty can able to click Chats Tab ")
	@Description("Test Description:Verify Faculty can able to click Chats Tab")
	@Severity(SeverityLevel.MINOR)
	@Story("Verify Faculty can able to click Chats Tab")
	public void testChatsTab() {
		logger.info("Starting of testChatsTab method");

		try {
			this.chatsPage.clickOnChatsTab();

			// Assertion for Chats Tab
			String lblChats = chatsPage.getChatsTxt();
			Assert.assertEquals(lblChats, expectedAssertionsProp.getProperty(LABEL_CHATS));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Chats Tab: " + e.getMessage());
			logger.error("Error occured while testing Chats Tab", e);
		}

		logger.info("Ending of testChatsTab method");
	}

	@Test(priority = 2, description = "Verify Start a broadcast in moreOptions")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Start a broadcast in moreOptions")
	@Story("Verify Start a broadcast in moreOptions")
	public void testStartBroadCastByFaculty() {
		logger.info("Starting of testStartBroadCastByFaculty method");

		try {
			chatsPage.clickOnImgMoreOptions();
			startBroadCastPage.clickOnStartBroadCast();

			// Assertion for SelectRecipients
			String lblSelectRecipients = chatsPage.getLblSelectRecipientsTxt();
			Assert.assertEquals(lblSelectRecipients, expectedAssertionsProp.getProperty(LABEL_SELECT_RECIPIENT));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Start a broad cast: " + e.getMessage());
			logger.error("Error occured while testing Start a broad cast", e);
		}

		logger.info("Ending of testStartBroadCastByFaculty method");
	}
	
	@Test(priority = 3, description = "Verify Search with Invalid Queries")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Search with Invalid Queries")
	@Story("Verify Search with Invalid Queries")
	public void testSearchWithInvalidQueryByFaculty() {
		logger.info("Starting of testSearchWithInvalidQueryByFaculty method");

		try {
			chatsPage.clickOnSearchRecipients(testDataProp.getProperty(SEND_MESSAGE_WITH_BLANK_SPACE));

			String lblErrorFetchingInConveration = chatsPage.getErrorFetchingConversationTxt();
			Assert.assertEquals(lblErrorFetchingInConveration,
					expectedAssertionsProp.getProperty(ERROR_IN_FETCHING_ONVERSATION_TXT));

			chatsPage.clickOnSearchRecipients(testDataProp.getProperty(SEND_MESSAGE_WITH_INVALID_QUERY));

			String lblItsEmptyOUtHere = chatsPage.getItsEmptyOutHereTxt();
			Assert.assertEquals(lblItsEmptyOUtHere, expectedAssertionsProp.getProperty(ITS_EMPTY_OUT_HERE_TXT));

			chatsPage.clickOnClearQuery();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Search With Invalid Query In Start a broadcast  : "
					+ e.getMessage());
			logger.error("Error occured while testing Search With Invalid Query In Start a broadcast ", e);
		}

		logger.info("Ending of testSearchWithInvalidQueryByFaculty method");
	}

	@Test(priority = 3, description = "Verify With No Filters In Start a broadcasst")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Verify With No Filters In Start a broadcasst")
	@Story("Verify With No Filters In Start a broadcasst")
	public void testWithNoFilterOptionInStartBroadCast() {
		logger.info("Starting of testWithNoFilterOptionInStartBroadCast method");

		try {
			super.testWithNoFilters(chatsPage);
			
		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing With No Filters In Start a broadcasst : " + e.getMessage());
			logger.error("Error occured while testing With No Filters In Start a broadcasst ", e);
		}

		logger.info("Ending of testWithNoFilterOptionInStartBroadCast method");
	}



	@Test(priority = 4, description = "Verify Select Recipient in Start a broadcast")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Select Recipient in Start a broadcast")
	@Story("Verify Select Recipient in Start a broadcast")
	public void testSelectRecipient() {
		logger.info("Starting of testSearchRecipient method");

		try {
			chatsPage.clickOnSearchRecipients(
					testDataProp.getProperty(Constants.SEARCH_FOR_FACULTY_RECEPIENT_IN_START_BROAD_CAST));
			startBroadCastPage.clickOnRecipients();

			// Assertion for SelectRecipients
			String lblSelectRecipients = chatsPage.getLblSelectRecipientsTxt();
			Assert.assertEquals(lblSelectRecipients, expectedAssertionsProp.getProperty(LABEL_SELECT_RECIPIENT));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Search Recipient : " + e.getMessage());
			logger.error("Error occured while testing Search Recipient", e);
		}

		logger.info("Ending of testSearchRecipient method");
	}

	@Test(priority = 5, description = "Verify Select Recipients in Start a broadcast")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Select Recipients in Start a broadcast")
	@Story("Verify Select Recipients in Start a broadcast")
	public void testSelectRecipientsStartBroadCast() {
		logger.info("Starting of testSelectRecipientsStartBroadCast method");

		try {
			startBroadCastPage.clickOnSelectLabel();

			// Assertion for SelectRecipients
			String lblSelectRecipients = chatsPage.getLblSelectRecipientsTxt();
			Assert.assertEquals(lblSelectRecipients, expectedAssertionsProp.getProperty(LABEL_SELECT_RECIPIENT));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Select Batches in filter recipients: " + e.getMessage());
			logger.error("Error occured while testing Select Batches in filter recipients", e);
		}

		logger.info("Ending of testSelectRecipientsStartBroadCast method");
	}

	@Parameters({ "browser" })
	@Test(priority = 6, description = "Verify selected list  green dot or not if online in Start a broadcast Page")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify selected list  green dot or not if online in Start a broadcast Pagee")
	@Story("Verify selected list  green dot or not if online in Start a broadcast Page")
	public void testGreenDotInStartBroadCastByFaculty(String browser) {
		logger.info("Starting of testGreenDotInStartBroadCastByFaculty method");

		try {
			Assert.assertFalse(chatsPage.getNoGreenColorDisplayed());

		} catch (Exception e) {
			Assert.fail("Exception occured while testing selected list With Active Item Greed Dot By Faculty: "
					+ e.getMessage());
			logger.error("Error occured while testing selected list With Active Item Greed Dot By Faculty", e);
		}

		logger.info("Ending of testGreenDotInStartBroadCastByFaculty method");
	}

	@Test(priority = 7, description = "Verify Add Document in Multiple batch announcement")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Add Document in Multiple batch announcement")
	@Story("Verify Add Document in Multiple batch announcement")
	public void testAddDocumentFile() {
		logger.info("Starting of testAddDocumentFile method");

		try {
			chatsPage.clickOnImgAttachment();
			chatsPage.clickOnDocumentLabel(BASE_DIR + FILE_SEPARATOR + testDataProp.getProperty(SELECT_DOC_FILE));

			// Assertion for BroadCast Message Title
			String lblBroadCastMessage = startBroadCastPage.getLblBroadCastMessageText();
			Assert.assertEquals(lblBroadCastMessage, expectedAssertionsProp.getProperty(TITLE_BROADCAST_MESSAGE));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Add Document File : " + e.getMessage());
			logger.error("Error occured while testing Add Document File", e);
		}

		logger.info("Ending of testAddDocumentFile method");
	}

	@Test(priority = 8, description = "Verify Add Image in Multiple batch announcement")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Add Image in Multiple batch announcement")
	@Story("Verify Add Image in Multiple batch announcement")
	public void testAddImageFile() {
		logger.info("Starting of testAddImageFile method");

		try {
			// Test with Single Select
			super.testSelectImages(chatsPage, 1);

			// Test with Same Image multile times
			for (int i = 0; i < 5; i++) {
				super.testSelectImages(chatsPage, 1);
			}

			// Test With Different Images
			super.testSelectImages(chatsPage, 20);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Add Image File  : " + e.getMessage());
			logger.error("Error occured while testing Add Image File ", e);
		}

		logger.info("Ending of testAddImageFile method");
	}

	@Test(priority = 9, description = "Make Announcement with attachments like Document,Image and Text")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Make Announcement with attachments like Document,Image and Text")
	@Story("Make Announcement with Attachments.")
	public void testSendBroadCastMessage() {
		logger.info("Starting of testSendBroadCastMessage method");

		try {
			chatsPage.clickOnWriteSomeThingHereLabel(testDataProp.getProperty(Constants.SEND_MESSAGE));
			chatsPage.clickOnSendButton();

			// Assertion for Send BroadCast Message Sent
			String lblBroadCastMessageSent = startBroadCastPage.getLblSendBroadCastMessageSentText();
			Assert.assertEquals(lblBroadCastMessageSent,
					expectedAssertionsProp.getProperty(LABEL_BROADCAST_MESSAGE_SENT));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Send BroadCast Message: " + e.getMessage());
			logger.error("Error occured while testing Send BroadCast Message", e);
		}

		logger.info("Ending of testSendBroadCastMessage method");
	}

	@AfterClass
	public void quitDriver() {
		logger.info("Starting of quitDriver method");

		try {
			if (driver != null) {
				Thread.sleep(5000);
				this.loginPage.clickOnLogOut();
				this.quitDriver(WEB_DRIVER.TUTOR_DRIVER_TEST);
				logger.debug("Driver quit successfully");
			}
		} catch (Exception ex) {
			logger.error(ex.getMessage());
		}

		logger.info("Ending of quitDriver method");
	}
}
