package com.classplusapp.web.tests.tutor;

import static com.classplusapp.chat.util.Constants.*;
import static org.testng.Assert.assertTrue;
import static org.testng.Assert.assertFalse;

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
import com.classplusapp.web.pages.tutor.ChatTutorTestPage;
import com.classplusapp.web.tests.CommonChatConversationTest;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;

import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.time.Instant;
import java.time.Duration;

@Epic("Multiple-Batch-Announcement")
@Feature("Make Announcement")
public class CreateNewGroupChat extends CommonChatConversationTest {

	private WebDriver driver = null;
//	private MultipleBatchAnnouncementPage multiBatchAnnouncementPage = null;
	private ChatsPage chatsPage = null;
	private ChatTutorTestPage chatTutorTestPage = null;
	
	private static final Logger logger = Logger.getLogger(MultipleBatchAnnouncementTest.class.getName());

	@BeforeClass
	@Parameters({ "browser" })
	public void initClassplusSiteLogin(String browser) throws Exception {
		logger.info("Starting of initClassplusSiteLogin method in MultipleBatchAnnouncementTest");

		this.driver = super.loginClassPlusSite(browser, ORG_CODE, TUTOR_MOBILENUMBER, EMAIL_ADDRESS,
				WEB_DRIVER.TUTOR_DRIVER_TEST);

		this.chatsPage = new ChatsPage(this.driver);
//		this.multiBatchAnnouncementPage = new MultipleBatchAnnouncementPage(this.driver);
		this.chatTutorTestPage = new ChatTutorTestPage(this.driver);

		logger.info("Ending of initClassplusSiteLogin method in MultipleBatchAnnouncementTest");
	}

	@Test(priority = 1, description = "Test New Group Chat Creation Premium Tutor End")
	@Description("Test Description:Test New Group Chat Creation Premium Tutor End")
	@Severity(SeverityLevel.MINOR)
	@Story("Verify Tutor able to cerate new group")
	public void createNewGroupChat() {
		logger.info("Starting of createNewGroupChat method");

		try {
			String GroupName = "AyushGroupChat-2";
			this.chatsPage.clickOnChatsTab();
			chatTutorTestPage.clickOnPlusIcon();
			chatTutorTestPage.clickNewGroupChat();
			chatTutorTestPage.clickEnterNewGroupName();
			chatTutorTestPage.enterField(chatTutorTestPage.enterGroupNameSelector,GroupName);
			chatTutorTestPage.selectGroupUsers();
			chatTutorTestPage.createGroupChat();
			Assert.assertEquals(chatTutorTestPage.getConversationName(),true);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Chats Tab: createNewGroupChat " + e.getMessage());
			logger.error("Error occured while testing Chats Tab: createNewGroupChat ", e);
		}

		logger.info("Ending of createNewGroupChat method");
	}
	
	@Test(priority = 2, description = "Multiple user are able to chat")
	@Description("Test Description: Multiple users are able to chat")
	@Severity(SeverityLevel.MINOR)
	@Story("Multiple users are able to chat")
	public void multipleUsersChat() {
		logger.info("Starting of multipleUsersChat method");

		try {

			String batchName = "TutorGroup";
			String message = "multiple users chat";
			this.chatsPage.clickOnChatsTab();
			Thread.sleep(1000);
			chatTutorTestPage.enterField(chatTutorTestPage.searchBarSelector,batchName);
			Thread.sleep(1500);
			chatTutorTestPage.selectBatch(chatTutorTestPage.selectBatchSelectorChatPage);
			Thread.sleep(1000);
			chatTutorTestPage.sendMessage(chatTutorTestPage.typeMessageSelector,message);
			Thread.sleep(1000);
			
			Assert.assertEquals(chatTutorTestPage.verifyLatestMessage(chatTutorTestPage.lastMessageSelectorForMultiUsersChat), message);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Chats Tab: " + e.getMessage());
			logger.error("Error occured while testing Chats Tab", e);
		}

		logger.info("Ending of multipleUsersChat method");
	}
	
	@Test(priority = 3, description = "Open user-profile when clicked on user name")
	@Description("Test Description:Open user-profile when clicked on user name")
	@Severity(SeverityLevel.MINOR)
	@Story("Open user-profile when clicked on user name")
	public void openUsersProfile() {
		logger.info("Starting of openUsersProfile method");

		try {
			String studentMobileNumber="7042884608";
			String userName = "DVRSCUPB";
			this.chatsPage.clickOnChatsTab();
//			Thread.sleep(1000);
//			chatTutorTestPage.clickOnPlusIcon();
//			chatTutorTestPage.clickNewGroupChat();
			chatTutorTestPage.enterField(chatTutorTestPage.searchBarSelector,studentMobileNumber);
//			Thread.sleep(1000);
			chatTutorTestPage.openConversationForSelector(chatTutorTestPage.firstElementFromSearchResultSelector);
			Thread.sleep(2000);
			chatTutorTestPage.openUserProfile();
			Thread.sleep(2000);
			Assert.assertEquals(chatTutorTestPage.verifyUserProfile() ,userName);
			
		} catch (Exception e) {
			Assert.fail("Exception occured while testing Chats Tab: " + e.getMessage());
			logger.error("Error occured while testing Chats Tab", e);
		}

		logger.info("Ending of openUsersProfile method");
	}

	
	@Test(priority = 4, description = "Verify announcements")
	@Description("Test Description: Verify announcements")
	@Severity(SeverityLevel.MINOR)
	@Story("Verify announcements")
	public void verifyAnnouncement() {
		logger.info("Starting of Verify announcements method");

		try {
			String batchName = "Gunjan batch 40k";
			String message = "Batch announcement";
			this.chatsPage.clickOnChatsTab();
//			Thread.sleep(500);
			chatTutorTestPage.clickOnPlusIcon();
//			Thread.sleep(500);
			chatTutorTestPage.clickMultiBatchAnnouncement();
//			Thread.sleep(500);
			chatTutorTestPage.enterField(chatTutorTestPage.searchBarSelector,batchName);
//			Thread.sleep(1000);
			chatTutorTestPage.selectBatch(chatTutorTestPage.selectBatchSelectorChatPage);
//			Thread.sleep(500);
			chatTutorTestPage.sendMessage(chatTutorTestPage.typeMessageSelector,message);
			Thread.sleep(1000);
			this.chatsPage.clickOnBatchsTab();
//			Thread.sleep(1000);
			chatTutorTestPage.enterField(chatTutorTestPage.searchBatchSelector,batchName);
//			Thread.sleep(1000);
			chatTutorTestPage.selectBatch(chatTutorTestPage.selectBatchSelectorBatchPage);
//			Thread.sleep(500);
			chatTutorTestPage.clickOnAnnouncements();
//			Thread.sleep(500);
			
			Assert.assertEquals(chatTutorTestPage.verifyAnnouncement() ,message);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Chats Tab: " + e.getMessage());
			logger.error("Error occured while testing Chats Tab", e);
		}

		logger.info("Ending of Verify announcements method");
	}
	
	@Test(priority = 5, description = "verifySendMessage")
	@Description("Test Description: verifySendMessage")
	@Severity(SeverityLevel.MINOR)
	@Story("Verify announcements")
	public void verifySendMessage() {
		logger.info("Starting of verifySendMessage method");

		try {
			String studentMobileNumber="7042884608";
			String message = "Verifying Send Message";
			this.chatsPage.clickOnChatsTab();
//			Thread.sleep(500);
			chatTutorTestPage.enterField(chatTutorTestPage.searchBarSelector,studentMobileNumber);
			chatTutorTestPage.openConversationForSelector(chatTutorTestPage.firstElementFromSearchResultSelector);
			chatTutorTestPage.sendMessage(chatTutorTestPage.typeMessageSelector,message);
			
			Assert.assertEquals(chatTutorTestPage.verifyLatestMessage(chatTutorTestPage.lastMessageSelectorForVerifySendMessage), message);
//			Assert.assertEquals(chatTutorTestPage.verifySendMessage(message) ,true);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Chats Tab: " + e.getMessage());
			logger.error("Error occured while testing Chats Tab", e);
		}

		logger.info("Ending of verifySendMessage method");
	}
	
	@Test(priority = 6, description = "verifyMessageTime")
	@Description("Test Description: verifyMessageTime")
	@Severity(SeverityLevel.MINOR)
	@Story("Verify announcements")
	public void verifyMessageTime() {
		logger.info("Starting of verifySendMessage method");

		try {
			
			String studentMobileNumber="7042884608";
			String message = "Verifying Message Time";
			this.chatsPage.clickOnChatsTab();
			Thread.sleep(500);
			chatTutorTestPage.enterField(chatTutorTestPage.searchBarSelector,studentMobileNumber);
			Thread.sleep(1000);
			chatTutorTestPage.openConversationForSelector(chatTutorTestPage.firstElementFromSearchResultSelector);
			Thread.sleep(500);
			chatTutorTestPage.sendMessage(chatTutorTestPage.typeMessageSelector,message);
			Thread.sleep(500);
			chatTutorTestPage.enterField(chatTutorTestPage.searchBarSelector,studentMobileNumber);
			Thread.sleep(500);
			
			
			Assert.assertEquals(chatTutorTestPage.verifyMessagetime(chatTutorTestPage.getMessageTimeSelectorForOldConversation) ,true);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Chats Tab: " + e.getMessage());
			logger.error("Error occured while testing Chats Tab", e);
		}

		logger.info("Ending of verifySendMessage method");
	}
	
	@Test(priority = 7, description = "Verify old conversation time")
	@Description("Test Description: verifyMessageTime")
	@Severity(SeverityLevel.MINOR)
	@Story("Verify announcements")
	public void verifyOldConversationTime() {
		logger.info("Starting of verifyoldConversationTime method");

		try {
			String studentMobileNumber="7042884608";
			String message = "Testing message verification";
			this.chatsPage.clickOnChatsTab();
			chatTutorTestPage.enterField(chatTutorTestPage.searchBarSelector,studentMobileNumber);
			chatTutorTestPage.openConversationForSelector(chatTutorTestPage.firstElementFromSearchResultSelector);
			chatTutorTestPage.sendMessage(chatTutorTestPage.typeMessageSelector,message);
			chatTutorTestPage.enterField(chatTutorTestPage.searchBarSelector,studentMobileNumber);
			
			
			Assert.assertEquals(chatTutorTestPage.verifyMessagetime(chatTutorTestPage.getMessageTimeSelectorForOldConversation) ,true);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Chats Tab: " + e.getMessage());
			logger.error("Error occured while testing Chats Tab", e);
		}

		logger.info("Ending of verifyOldConversationTime method");
	}
	
	@Test(priority = 8, description = "Verify that how long a chat can be saved")
	@Description("Test Description: Verify that how long a chat can be saved")
	@Severity(SeverityLevel.MINOR)
	@Story("Verify that how long a chat can be saved")
	public void verifyOldMessages() {
		logger.info("Starting of verifyOldMessages method");

		try {
			this.chatsPage.clickOnChatsTab();
			String studentMobileNumber="7042884608";
			chatTutorTestPage.enterField(chatTutorTestPage.searchBarSelector,studentMobileNumber);
			chatTutorTestPage.openConversationForSelector(chatTutorTestPage.firstElementFromSearchResultSelector);
			Thread.sleep(500);
//			Assert.assertEquals(chatTutorTestPage.verifyOldMessages(), true);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Chats Tab: " + e.getMessage());
			logger.error("Error occured while testing Chats Tab", e);
		}

		logger.info("Ending of verifyOldMessages method");
	}
	
	@Test(priority = 9, description = "multiple users can do chat or discussion")
	@Description("Test Description: multiple users can do chat or discussion")
	@Severity(SeverityLevel.MINOR)
	@Story("multiple users can do chat or discussion")
	public void groupChat() {
		logger.info("Starting of groupChat method");

		try {
			String GroupName = "multiGroupChat";
			String message = "Verifying multiGroup Chat";
			this.chatsPage.clickOnChatsTab();
			chatTutorTestPage.clickOnPlusIcon();
			chatTutorTestPage.clickNewGroupChat();
			chatTutorTestPage.clickEnterNewGroupName();
			chatTutorTestPage.enterField(chatTutorTestPage.enterGroupNameSelector,GroupName);
			chatTutorTestPage.selectGroupUsers();
			chatTutorTestPage.createGroupChat();
			chatTutorTestPage.sendMessage(chatTutorTestPage.typeMessageSelector,message);
			
//			Assert.assertEquals(chatTutorTestPage.getConversationName(),true);
			Assert.assertEquals(chatTutorTestPage.verifyLatestMessage(chatTutorTestPage.lastMessageSelectorForMultiGroupChat), message);
			

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Chats Tab: " + e.getMessage());
			logger.error("Error occured while testing Chats Tab", e);
		}

		logger.info("Ending of verifyOldMessages method");
	}

	
	@Test(priority = 10, description = "Verify that chat module or functionality saves their chat history")
	@Description("Test Description: Verify that chat module or functionality saves their chat history")
	@Severity(SeverityLevel.MINOR)
	@Story("Verify that how long a chat can be saved")
	public void saveChatHistory() {
		logger.info("Starting of verifyOldMessages method");

		try {
			this.chatsPage.clickOnChatsTab();
			String studentMobileNumber="7042884608";
			chatTutorTestPage.enterField(chatTutorTestPage.searchBarSelector,studentMobileNumber);
			chatTutorTestPage.openConversationForSelector(chatTutorTestPage.firstElementFromSearchResultSelector);
			
			Assert.assertEquals(chatTutorTestPage.verifyOldMessages(), true);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Chats Tab: " + e.getMessage());
			logger.error("Error occured while testing Chats Tab", e);
		}

		logger.info("Ending of verifyOldMessages method");
	}
	
	@Test(priority = 11, description = "Verify that user is able to send any emoticons or not.")
	@Description("Test Description: Verify that user is able to send any emoticons or not.")
	@Severity(SeverityLevel.MINOR)
	@Story("Verify that user is able to send any emoticons or not.")
	public void sendEmoticons() {
		logger.info("Starting of sendEmoticons method");

		try {
			String studentMobileNumber="7042884608";
			String message = "testing empji - " + '\u2764';
			this.chatsPage.clickOnChatsTab();
			chatTutorTestPage.enterField(chatTutorTestPage.searchBarSelector,studentMobileNumber);
			chatTutorTestPage.openConversationForSelector(chatTutorTestPage.sendEmojiFirstElementSelector);
			chatTutorTestPage.sendMessage(chatTutorTestPage.typeMessageSelector,message);
					
			logger.info("DEBUG ------------------------- EMOTICON ");
			logger.info(chatTutorTestPage.verifyLatestMessage(chatTutorTestPage.lastMessageSelectorForEmoticons));
			
			Assert.assertEquals(chatTutorTestPage.verifyLatestMessage(chatTutorTestPage.lastMessageSelectorForEmoticons), message);
			
		} catch (Exception e) {
			Assert.fail("Exception occured while testing Chats Tab: " + e.getMessage());
			logger.error("Error occured while testing Chats Tab", e);
		}

		logger.info("Ending of sendEmoticons method");
	}
	
	
	@Test(priority = 12, description = "Verify that how much time is it taking to send a message from one user to another")
	@Description("Test Description: Verify that how much time is it taking to send a message from one user to another")
	@Severity(SeverityLevel.MINOR)
	@Story("Verify that how much time is it taking to send a message from one user to another")
	public void timeTakenToSendMessageOneToOne() {
		logger.info("Starting of sendEmoticons method");

		try {
		
			Instant start = Instant.now();
			
			String studentMobileNumber="7042884608";
			String message = "Test";
			this.chatsPage.clickOnChatsTab();
			Thread.sleep(500);
			chatTutorTestPage.enterField(chatTutorTestPage.searchBarSelector,studentMobileNumber);
			Thread.sleep(500);
			chatTutorTestPage.openConversationForSelector(chatTutorTestPage.firstElementFromSearchResultSelector);
			Thread.sleep(500);
			chatTutorTestPage.sendMessage(chatTutorTestPage.typeMessageSelector,message);
			Thread.sleep(500);
			
			Instant end = Instant.now();
			Duration timeElapsed = Duration.between(start, end);
			
			logger.info("DEBUG ------------------------- TIME ");
			logger.info(timeElapsed);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Chats Tab: " + e.getMessage());
			logger.error("Error occured while testing Chats Tab", e);
		}

		logger.info("Ending of sendEmoticons method");
	}
	
	@Test(priority = 13, description = "Verify that how much time is it taking to send a message in a group")
	@Description("Test Description: Verify that how much time is it taking to send a message in a group")
	@Severity(SeverityLevel.MINOR)
	@Story("Verify that how much time is it taking to send a message from one user to another")
	public void timeTakenToSendMessageInGroup() {
		logger.info("Starting of sendEmoticons method");

		try {
		
			Instant start = Instant.now();
			
			String batchName = "Gunjan batch 40k";
			String message = "Batch announcement";
			this.chatsPage.clickOnChatsTab();
			chatTutorTestPage.enterField(chatTutorTestPage.searchBarSelector,batchName);
			chatTutorTestPage.selectBatch(chatTutorTestPage.selectBatchSelectorChatPage);
			chatTutorTestPage.sendMessage(chatTutorTestPage.typeMessageSelector,message);
			
			Instant end = Instant.now();
			Duration timeElapsed = Duration.between(start, end);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Chats Tab: " + e.getMessage());
			logger.error("Error occured while testing Chats Tab", e);
		}

		logger.info("Ending of sendEmoticons method");
	}
	
	@Test(priority = 14, description = "Verify that how much time is it taking to send a message from one user to another")
	@Description("Test Description: Verify that how much time is it taking to send a message from one user to another")
	@Severity(SeverityLevel.MINOR)
	@Story("Verify that how much time is it taking to send a message from one user to another")
	public void timeTakenToSendMessageOneToOneWeakInternet() {
		logger.info("Starting of sendEmoticons method");

		try {
		
			Instant start = Instant.now();
			
			String studentMobileNumber="7042884608";
			String message = "Test";
			this.chatsPage.clickOnChatsTab();
			chatTutorTestPage.enterField(chatTutorTestPage.searchBarSelector,studentMobileNumber);
			chatTutorTestPage.openConversationForSelector(chatTutorTestPage.firstElementFromSearchResultSelector);
			chatTutorTestPage.sendMessage(chatTutorTestPage.typeMessageSelector,message);
			
			Instant end = Instant.now();
			Duration timeElapsed = Duration.between(start, end);
			

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Chats Tab: " + e.getMessage());
			logger.error("Error occured while testing Chats Tab", e);
		}

		logger.info("Ending of sendEmoticons method");
	}
	
	@Test(priority = 15, description = "Verify whether 'Admin' in green colour is mentioned or not for the one who created the group")
	@Description("Test Description: Verify whether 'Admin' in green colour is mentioned or not for the one who created the group")
	@Severity(SeverityLevel.MINOR)
	@Story("Verify that how much time is it taking to send a message from one user to another")
	public void adminStatusInGroupInfo() {
		logger.info("Starting of adminStatusInGroupInfo method");

		try {
			
			String batchName = "Ayush-13May";
			this.chatsPage.clickOnChatsTab();
			chatTutorTestPage.enterField(chatTutorTestPage.searchBarSelector,batchName);
			chatTutorTestPage.selectBatch(chatTutorTestPage.selectBatchSelectorChatPage);
			chatTutorTestPage.clickOnSelector(chatTutorTestPage.threeDotsSelector);
			chatTutorTestPage.clickOnSelector(chatTutorTestPage.groupInformationSelector);
			
			Assert.assertEquals(chatTutorTestPage.verifyAdmin(),true);
			
			
		} catch (Exception e) {
			Assert.fail("Exception occured while testing Chats Tab: " + e.getMessage());
			logger.error("Error occured while testing Chats Tab", e);
		}

		logger.info("Ending of adminStatusInGroupInfo method");
	}
	
	@Test(priority = 16, description = "Verify in chat search field by name or number but by putting space at the start")
	@Description("Test Description: Verify in chat search field by name or number but by putting space at the start")
	@Severity(SeverityLevel.MINOR)
	@Story("Verify in chat search field by name or number but by putting space at the start")
	public void searchingWithSpaceAtBeginning() {
		logger.info("Starting of searchingWithSpaceAtBeginning method");

		try {
			
			String searchText = "    Ayush-13May";
			this.chatsPage.clickOnChatsTab();
			chatTutorTestPage.enterField(chatTutorTestPage.searchBarSelector,searchText);
			
			Assert.assertNotEquals(chatTutorTestPage.verifySearchedConversation(),searchText);
			
			
		} catch (Exception e) {
			Assert.fail("Exception occured while testing Chats Tab: " + e.getMessage());
			logger.error("Error occured while testing Chats Tab", e);
		}

		logger.info("Ending of searchingWithSpaceAtBeginning method");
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