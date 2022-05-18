package com.classplusapp.web.tests.faculty;

import org.apache.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.classplusapp.web.pages.ChatsPage;
import com.classplusapp.web.tests.faculty.AyushPage;
import com.classplusapp.web.tests.CommonChatConversationTest;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;

@Epic("Start a conversation")
@Feature("Faculty to Faculty Conversation")
public class Ayush extends CommonChatConversationTest {

	private WebDriver facultyOneDriver = null;
	private WebDriver facultyTwoDriver = null;
	private ChatsPage facultyOneChatsPage = null;
	private ChatsPage facultyTwoChatsPage = null;
	
	private AyushPage ayush_page = null;

	private static final Logger logger = Logger.getLogger(FacultyToFacultyConversationTest.class.getName());

	@BeforeClass
	@Parameters({ "browser" })
	public void initClassplusSiteLogin(String browser) throws Exception {
		logger.info("Starting of initClassplusSiteLogin method in TutorConversationTest");

		this.facultyOneDriver = super.loginClassPlusSite(browser, ORG_CODE, FACULTYONE_MOBILE_NUMBER, EMAIL_ADDRESS,
				WEB_DRIVER.FACULTY_ONE_DRIVER_TEST);
		this.facultyOneChatsPage = new ChatsPage(this.facultyOneDriver);
			
		this.ayush_page = new AyushPage(this.facultyOneDriver);
		
//		this.facultyTwoDriver = super.loginClassPlusSite(browser, ORG_CODE, FACULTYTWO_MOBILE_NUMBER, EMAIL_ADDRESS,
//				WEB_DRIVER.FACULTY_TWO_DRIVER_TEST);
//		this.facultyTwoChatsPage = new ChatsPage(this.facultyTwoDriver);

		logger.info("Ending of initClassplusSiteLogin method in TutorConversationTest");
	}

	@Test(priority = 1, description = "Verify that user is able to send any emoticons or not.")
	@Description("Test Description: Verify that user is able to send any emoticons or not.")
	@Severity(SeverityLevel.MINOR)
	@Story("Verify that user is able to send any emoticons or not.")
	public void sendEmoticons() {
		logger.info("Starting of sendEmoticons method");

		try {
			String tutorMobileNumber="9711153079";
			String message = "testing empji - " + '\u2764';;
			ayush_page.openChatTab();
			ayush_page.enterField(ayush_page.searchBarSelector,tutorMobileNumber);
			ayush_page.openConversationForSelector(ayush_page.firstElementFromSearchResultSelector);
			ayush_page.sendMessage(ayush_page.typeMessageSelector,message);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Chats Tab: " + e.getMessage());
			logger.error("Error occured while testing Chats Tab", e);
		}

		logger.info("Ending of sendEmoticons method");
	}
	
	@Test(priority = 2, description = "Verify that user is able to share hyperlinked documents or not.")
	@Description("Test Description: Verify that user is able to send any emoticons or not.")
	@Severity(SeverityLevel.MINOR)
	@Story("Verify that user is able to send any emoticons or not.")
	public void shareHyperLink() {
		logger.info("Starting of sendEmoticons method");

		try {
			String tutorMobileNumber="9711153079";
			String message = "testing empji - " + '\u2764';;
			ayush_page.openChatTab();
			ayush_page.enterField(ayush_page.searchBarSelector,tutorMobileNumber);
			ayush_page.openConversationForSelector(ayush_page.firstElementFromSearchResultSelector);
			ayush_page.sendMessage(ayush_page.typeMessageSelector,message);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Chats Tab: " + e.getMessage());
			logger.error("Error occured while testing Chats Tab", e);
		}

		logger.info("Ending of sendEmoticons method");
	}
	
	@Test(priority = 3, description = "Verify that faculty is not able to see filter option on broadcast")
	@Description("Test Description: Verify that faculty is not able to see filter option on broadcast")
	@Severity(SeverityLevel.MINOR)
	@Story("Verify that faculty is not able to see filter option on broadcast")
	public void verifyFilterOptionOnBroadcast() {
		logger.info("Starting of sendEmoticons method");

		try {
			ayush_page.openChatTab();
			ayush_page.clickPlusIcon();
			ayush_page.clickBroadcastDropdown();
			Assert.assertEquals(ayush_page.verifyFilterDropDownSelector(),false);

		} catch (Exception e) {
			logger.error("Error occured while testing Chats Tab", e);
		}

		logger.info("Ending of sendEmoticons method");
	}
	
	@Test(priority = 4, description = "Verify \"Multiple Batch Announcement\" feature when search")
	@Description("Test Description: Verify \"Multiple Batch Announcement\" feature when search")
	@Severity(SeverityLevel.MINOR)
	@Story("Verify that user is able to send any emoticons or not.")
	public void verifySearchOnMultiBatchAnnouncement() {
		logger.info("Starting of verifySearchOnMultiBatchAnnouncement method");

		try {
			String BatchName = "Chat-Automation-Batch";
			
			ayush_page.openChatTab();
			ayush_page.clickPlusIcon();
			ayush_page.clickMultiBatchAnnouncementDropdown();
			ayush_page.enterField(ayush_page.searchBarSelector,BatchName);
			
			Assert.assertEquals(ayush_page.getSelectedBatchName(),BatchName);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Chats Tab: " + e.getMessage());
			logger.error("Error occured while testing Chats Tab", e);
		}

		logger.info("Ending of verifySearchOnMultiBatchAnnouncement method");
	}
	
	@Test(priority = 5, description = "Verify \"Multiple Batch Announcement\" feature doesn't have filter option")
	@Description("Test Description: Verify \"Multiple Batch Announcement\" feature doesn't have filter option")
	@Severity(SeverityLevel.MINOR)
	@Story("Verify \"Multiple Batch Announcement\" feature doesn't have filter option")
	public void verifyFilterOptionOnMultiBatchAnnouncement() {
		logger.info("Starting of sendEmoticons method");

		try {
			
			ayush_page.openChatTab();
			ayush_page.clickPlusIcon();
			ayush_page.clickMultiBatchAnnouncementDropdown();
			
			Assert.assertEquals(ayush_page.verifyFilterDropDownSelector(),false);

		} catch (Exception e) {
			logger.error("Error occured while testing Chats Tab", e);
		}

		logger.info("Ending of sendEmoticons method");
	}
	
	@Test(priority = 6, description = "Verify \"Multiple Batch Announcement\" feature doesn't have filter option")
	@Description("Test Description: Verify \"Multiple Batch Announcement\" feature doesn't have filter option")
	@Severity(SeverityLevel.MINOR)
	@Story("Verify \"Multiple Batch Announcement\" feature doesn't have filter option")
	public void verifyAnnouncement() {
		logger.info("Starting of verifyAnnouncement method");

		try {
			
			String batchName = "Chat-Automation-Batch";
			String message = "Batch announcement Saturday - 1";
			ayush_page.openChatTab();
			ayush_page.clickPlusIcon();
			ayush_page.clickMultiBatchAnnouncementDropdown();
			ayush_page.enterField(ayush_page.searchBarSelector,batchName);
			ayush_page.selectBatch(ayush_page.searchBatchSelectorForAnnouncement);
			ayush_page.sendMessage(ayush_page.typeMessageSelector,message);
			Thread.sleep(1000);
			ayush_page.openBatchTab();
			Thread.sleep(1000);
			ayush_page.enterField(ayush_page.searchBatchSelector,batchName);
			ayush_page.selectBatch(ayush_page.selectBatchSelectorBatchPage);
			ayush_page.clickOnAnnouncements();
			Thread.sleep(5000);
			Assert.assertEquals(ayush_page.getLastAnnouncementText(), message);
			

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Chats Tab: " + e.getMessage());
			logger.error("Error occured while testing Chats Tab", e);
		}

		logger.info("Ending of verifyAnnouncement method");
	}
	
	@Test(priority = 7, description = "Verify that user is able to send Alphanumeric characters in Chat or not.")
	@Description("Test Description: Verify that user is able to send Alphanumeric characters in Chat or not.")
	@Severity(SeverityLevel.MINOR)
	@Story("Verify that user is able to send Alphanumeric characters in Chat or not.")
	public void sendAlphanumericCharacters() {
		logger.info("Starting of sendEmoticons method");

		try {
			
			String tutorMobileNumber="9711153079";
			String message = "123nkjhn34223";
			ayush_page.openChatTab();
			ayush_page.enterField(ayush_page.searchBarSelector,tutorMobileNumber);
			ayush_page.openConversationForSelector(ayush_page.firstElementFromSearchResultSelector);
//			ayush_page.sendMessage(ayush_page.typeMessageSelector,message);
			
//			Assert.assertEquals(ayush_page.getLastMessageText(ayush_page.lastMessageSelectorForAlphaNumbericText), message);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Chats Tab: " + e.getMessage());
			logger.error("Error occured while testing Chats Tab", e);
		}

		logger.info("Ending of sendEmoticons method");
	}
	
	@Test(priority = 8, description = "Verify that user is able to send only digits in Chat or not.")
	@Description("Test Description: Verify that user is able to send only digits in Chat or not.")
	@Severity(SeverityLevel.MINOR)
	@Story("Verify that user is able to send only digits in Chat or not.")
	public void sendOnlyDigits() {
		logger.info("Starting of sendOnlyDigits method");

		try {
			
			String tutorMobileNumber="9711153079";
			String message = "1232312432123";
			ayush_page.openChatTab();
			ayush_page.enterField(ayush_page.searchBarSelector,tutorMobileNumber);
			ayush_page.openConversationForSelector(ayush_page.firstElementFromSearchResultSelector);
			ayush_page.sendMessage(ayush_page.typeMessageSelector,message);
			Thread.sleep(5000);
			
			Assert.assertEquals(ayush_page.getLastMessageText(ayush_page.lastMessageSelectorForDigitsText), message);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Chats Tab: " + e.getMessage());
			logger.error("Error occured while testing Chats Tab", e);
		}

		logger.info("Ending of sendOnlyDigits method");
	}
	
	@Test(priority = 9, description = "Verify that user is able to send double/more spaces in between the characters/words in Chat or not.")
	@Description("Test Description: Verify that user is able to send double/more spaces in between the characters/words in Chat or not.")
	@Severity(SeverityLevel.MINOR)
	@Story("Verify that user is able to send double/more spaces in between the characters/words in Chat or not.")
	public void sendDoubleOrMoreSpaces() {
		logger.info("Starting of sendEmoticons method");

		try {
			
			String tutorMobileNumber="9711153079";
			String message = "Double      space";
			ayush_page.openChatTab();
			ayush_page.enterField(ayush_page.searchBarSelector,tutorMobileNumber);
			ayush_page.openConversationForSelector(ayush_page.firstElementFromSearchResultSelector);
			ayush_page.sendMessage(ayush_page.typeMessageSelector,message);
			
			Assert.assertNotEquals(ayush_page.getLastMessageText(ayush_page.lastMessageSelectorForDoubleSpacesText), message);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Chats Tab: " + e.getMessage());
			logger.error("Error occured while testing Chats Tab", e);
		}

		logger.info("Ending of sendEmoticons method");
	}
	
	@Test(priority = 10, description = "Verify that the user is able chat in any language to the users")
	@Description("Test Description: Verify that the user is able chat in any language to the users")
	@Severity(SeverityLevel.MINOR)
	@Story("Verify that the user is able chat in any language to the users")
	public void chatInDifferenLanguage() {
		logger.info("Starting of chatInDifferenLanguage method");

		try {
			
			String tutorMobileNumber="9711153079";
			String message = "हिंदी भाषा में परीक्षण";
			ayush_page.openChatTab();
			ayush_page.enterField(ayush_page.searchBarSelector,tutorMobileNumber);
			ayush_page.openConversationForSelector(ayush_page.firstElementFromSearchResultSelector);
			ayush_page.sendMessage(ayush_page.typeMessageSelector,message);
			
			Assert.assertEquals(ayush_page.getLastMessageText(ayush_page.lastMessageSelectorForDifferentLanguageText), message);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Chats Tab: " + e.getMessage());
			logger.error("Error occured while testing Chats Tab", e);
		}

		logger.info("Ending of chatInDifferenLanguage method");
	}
	
	@Test(priority = 11, description = "Verify that the user is able chat in any language to the users")
	@Description("Test Description: Verify that the user is able chat in any language to the users")
	@Severity(SeverityLevel.MINOR)
	@Story("Verify that the user is able chat in any language to the users")
	public void searchingWithSpaceAtBeginning() {
		logger.info("Starting of chatInDifferenLanguage method");

		try {
			
			String searchText = "    Gunjan Gupta";
			ayush_page.openChatTab();
			ayush_page.enterField(ayush_page.searchBarSelector,searchText);
			
			Assert.assertNotEquals(ayush_page.verifySearchedConversation(),searchText);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Chats Tab: " + e.getMessage());
			logger.error("Error occured while testing Chats Tab", e);
		}

		logger.info("Ending of chatInDifferenLanguage method");
	}

	@AfterClass
	public void quitDriver() {
		logger.info("Starting of quitDriver method");

		try {
				Thread.sleep(5000);
				this.loginPage.clickOnLogOut();
				this.quitDriver(WEB_DRIVER.FACULTY_ONE_DRIVER_TEST);
				this.quitDriver(WEB_DRIVER.FACULTY_TWO_DRIVER_TEST);
				logger.info("Driver quit successfully");
		} catch (Exception ex) {
			logger.error(ex.getMessage());
		}

		logger.info("Ending of quitDriver method");
	}

}









