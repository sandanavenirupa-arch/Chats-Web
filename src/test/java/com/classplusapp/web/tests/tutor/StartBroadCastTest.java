package com.classplusapp.web.tests.tutor;

import static com.classplusapp.chat.util.Constants.*;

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
import com.classplusapp.web.tests.BaseClassplusAutomationTest;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;

@Epic("Start a broadcast - Tutor End")
@Feature("Start a broadcast")
public class StartBroadCastTest extends BaseClassplusAutomationTest {
	private WebDriver driver = null;
	private StartBroadCastPage startBroadCastPage = null;
	private ChatsPage chatsPage = null;
	private static final Logger logger = Logger.getLogger(StartBroadCastTest.class.getName());

	@BeforeClass
	@Parameters({ "browser", "orgCode", "mobileNumber", "emailAddress" })
	public void initClassplusSiteLogin(String browser, String orgCode, String mobileNumber, String emailAddress)
			throws Exception {
		logger.info("Starting of initClassplusSiteLogin methond");

		this.driver = super.loginClassPlusSite(browser, orgCode, mobileNumber, emailAddress,
				WEB_DRIVER.TUTOR_DRIVER_TEST);

		this.chatsPage = new ChatsPage(this.driver);
		this.startBroadCastPage = new StartBroadCastPage(this.driver);

		logger.info("Ending of initClassplusSiteLogin method");
	}

	//@Test(priority = 1, description = "Verify Tutor can able to click Close Add Popup ")
	@Description("Test Description:Verify Tutor can able to click Close Add Popup ")
	@Severity(SeverityLevel.MINOR)
	@Story("Verify Tutor can able to click Close Add Popup")
	public void testCloseAddPopup() {
		logger.info("Starting of testCloseAddPopup method");

		try {
			this.chatsPage.clickOnCloseAddPopup();

			// Assertion for Chats Tab
			String lblDshBoardText = chatsPage.getDashBoardText();
			Assert.assertEquals(lblDshBoardText, expectedAssertionsProp.getProperty(LABEL_BATCHES));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Close Add Popup : " + e.getMessage());
			logger.error("Error occured while testing Close Add Popup", e);
		}

		logger.info("Ending of testCloseAddPopup method");
	}

	@Test(priority = 1, description = "Verify Tutor can able to click Chats Tab ")
	@Description("Test Description:Verify Tutor can able to click Chats Tab")
	@Severity(SeverityLevel.MINOR)
	@Story("Verify Tutor can able to click Chats Tab")
	public void testChatsTab() {
		logger.info("Starting of testChatsTab method");

		try {
			this.chatsPage.clickOnChatsTab();

			// Assertion for Chats Tab
			String lblChats = chatsPage.getLblChatsTxt();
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
	public void testStartBroadCast() {
		logger.info("Starting of testStartBroadCast method");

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

		logger.info("Ending of testStartBroadCast method");
	}

	@Test(priority = 3, description = "Verify Filters in Start a broadcast Select Recipients")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Filters in Start a broadcast Select Recipients")
	@Story("Verify Filters in Start a broadcast Select Recipients")
	public void testFilters() {
		logger.info("Starting of testFilters method");

		try {
			chatsPage.clickOnFilters();
	
			// Assertion for SelectRecipients
			String lblFilters = startBroadCastPage.getLblFiltersText();
			Assert.assertEquals(lblFilters, expectedAssertionsProp.getProperty(LABEL_FILTERS));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Filters: " + e.getMessage());
			logger.error("Error occured while testing Filters", e);
		}

		logger.info("Ending of testFilters method");
	}

	@Test(priority = 4, description = "Verify Select Recipients in Start a broadcast")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Select Recipients in Start a broadcast")
	@Story("Verify Select Recipients in Start a broadcast")
	public void testSelectRecipientsInFilters() {
		logger.info("Starting of testSelectRecipients method");

		try {
		
			chatsPage.clickOnStudentRecipient();
			startBroadCastPage.clickOnFacultyRecipient();
			startBroadCastPage.clickOnParentRecipient();
			
			// Assertion for SelectRecipients
			String lblSelectRecipients = chatsPage.getLblSelectRecipientsTxt();
			Assert.assertEquals(lblSelectRecipients, expectedAssertionsProp.getProperty(LABEL_SELECT_RECIPIENT));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Filters: " + e.getMessage());
			logger.error("Error occured while testing Filters", e);
		}

		logger.info("Ending of testSelectRecipients method");
	}

	@Test(priority = 5, description = "Verify Select Batches in Filter recipients")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Select Batches in Filter recipients")
	@Story("Verify Select Batches in Filter recipients")
	public void testSelectBatches() {
		logger.info("Starting of testSelectBatches method");

		try {
			
			startBroadCastPage.clickOnViewMore();
			startBroadCastPage.clickOnSearchRecipientsInFilters(testDataProp.getProperty(Constants.SEARCH_FOR_BATCH));
			startBroadCastPage.clickOnApplyFiltersButton();
			
	
			// Assertion for SelectRecipients
			String lblSelectRecipients = chatsPage.getLblSelectRecipientsTxt();
			Assert.assertEquals(lblSelectRecipients, expectedAssertionsProp.getProperty(LABEL_SELECT_RECIPIENT));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Select Batches in filter recipients: " + e.getMessage());
			logger.error("Error occured while testing Select Batches in filter recipients", e);
		}

		logger.info("Ending of testSelectBatches method");
	}
	
	@Test(priority = 6, description = "Verify Select Recipient in Start a broadcast")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Select Recipient in Start a broadcast")
	@Story("Verify Select Recipient in Start a broadcast")
	public void testSelectRecipient() {
		logger.info("Starting of testSearchRecipient method");

		try {
			chatsPage.clickOnSearchRecipients(testDataProp.getProperty(Constants.SEARCH_FOR_FACULTY_RECEPIENT_IN_START_BROAD_CAST));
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

	@Test(priority = 7, description = "Verify Select Recipients in Start a broadcast")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Select Recipients in Start a broadcast")
	@Story("Verify Select Recipients in Start a broadcast")
	public void testSelectRecipientsStartBroadCast() {
		logger.info("Starting of testSelectRecipientsStartBroadCast method");

		try {
			startBroadCastPage.clickOnSelectLabel();
			Thread.sleep(2000);
	
			// Assertion for SelectRecipients
			String lblSelectRecipients = chatsPage.getLblSelectRecipientsTxt();
			Assert.assertEquals(lblSelectRecipients, expectedAssertionsProp.getProperty(LABEL_SELECT_RECIPIENT));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Select Batches in filter recipients: " + e.getMessage());
			logger.error("Error occured while testing Select Batches in filter recipients", e);
		}

		logger.info("Ending of testSelectRecipientsStartBroadCast method");
	}

	@Test(priority = 8, description = "Verify Add Document in Multiple batch announcement")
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

	@Test(priority = 9, description = "Verify Add Image in Multiple batch announcement")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Add Image in Multiple batch announcement")
	@Story("Verify Add Image in Multiple batch announcement")
	public void testAddImageFile() {
		logger.info("Starting of testAddImageFile method");

		try {
			chatsPage.clickOnImgAttachment();
			chatsPage.cllickOnImageLabel(BASE_DIR + FILE_SEPARATOR + testDataProp.getProperty(SELECT_IMAGE_FILE));

			// Assertion for BroadCast Message Title
			String lblBroadCastMessage = startBroadCastPage.getLblBroadCastMessageText();
			Assert.assertEquals(lblBroadCastMessage, expectedAssertionsProp.getProperty(TITLE_BROADCAST_MESSAGE));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Add Image File  : " + e.getMessage());
			logger.error("Error occured while testing Add Image File ", e);
		}

		logger.info("Ending of testAddImageFile method");
	}

	@Test(priority = 10, description = "Make Announcement with attachments like Document,Image and Text")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Make Announcement with attachments like Document,Image and Text")
	@Story("Make Announcement with Attachments.")
	public void testSendBroadCastMessage() {
		logger.info("Starting of testSendBroadCastMessage method");

		try {
			chatsPage.clickOnWriteSomeThingHereLabel(testDataProp.getProperty(Constants.SEND_MESSAGE));
			chatsPage.clickOnSendButton();
			Thread.sleep(3000);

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
				logger.info("Driver quit successfully");
			}
		} catch (Exception ex) {
			logger.error(ex.getMessage());
		}
		
		logger.info("Ending of quitDriver method");
	}
}
