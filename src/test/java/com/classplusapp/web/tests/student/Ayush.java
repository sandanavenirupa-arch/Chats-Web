package com.classplusapp.web.tests.student;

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

import com.classplusapp.chat.util.Constants;
import com.classplusapp.web.pages.ChatsPage;
import com.classplusapp.web.pages.student.StudentConversationPage;
import com.classplusapp.web.tests.BaseClassplusAutomationTest;
import com.classplusapp.web.tests.CommonChatConversationTest;
import com.classplusapp.web.tests.tutor.TutorCreatedNewGroupChatTest;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import com.classplusapp.web.pages.student.AyushPage;

@Epic("New group chat")
@Feature("Student Created New group chat")
public class Ayush extends CommonChatConversationTest {

	private WebDriver studentDriver1 = null;
	private WebDriver studentDriver2 = null;
	private ChatsPage student1ChatsPage = null;
	private ChatsPage student2ChatsPage = null;
	private StudentConversationPage studentConversationPage = null;
	private StudentConversationPage studentTwoConversationPage = null;

	private AyushPage ayush_page = null;
	private static final Logger logger = Logger.getLogger(StudentCreatedNewGroupChatTest.class.getName());

	@BeforeClass
	@Parameters({ "browser" })
	public void initClassplusSiteLogin(String browser) throws Exception {
		logger.info("Starting of initClassplusSiteLogin method in StudentCreatedNewGroupChatTest");

		this.studentDriver1 = super.loginClassPlusSite(browser, ORG_CODE, STUDENTONE_MOBILE_NUMBER, EMAIL_ADDRESS,
				WEB_DRIVER.STUDENT_ONE_DRIVER_TEST);
		this.student1ChatsPage = new ChatsPage(this.studentDriver1);

//		this.studentDriver2 = super.loginClassPlusSite(browser, ORG_CODE, STUDENTTWO_MOBILE_NUMBER, EMAIL_ADDRESS,
//				WEB_DRIVER.STUDENT_TWO_DRIVER_TEST);
//		this.student2ChatsPage = new ChatsPage(this.studentDriver2);

		this.studentConversationPage = new StudentConversationPage(this.studentDriver1);
//		this.studentTwoConversationPage = new StudentConversationPage(this.studentDriver2);
		
		this.ayush_page = new AyushPage(this.studentDriver1);
		
		logger.info("Ending of initClassplusSiteLogin method in StudentCreatedNewGroupChatTest");
	}

	@Test(priority = 1, description = "Verify new group creation")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Verify new group creation")
	@Story("Verify new group creation")
	public void createNewGroupNegativeTest() {
		logger.info("Starting of createNewGroup method");
		try {
			String groupName="AyushGroupChat";
			ayush_page.openChatTab();
			ayush_page.clickPlusIcon();
			ayush_page.selectCreateGroup();
			ayush_page.enterField(ayush_page.groupNameSelector, groupName);
			ayush_page.clickCreateGroup();
			
			Assert.assertEquals(ayush_page.verifyGroupCreationNegativeCase(),true);
			
		} catch (Exception e) {
			Assert.fail("Exception occured while testing : " + e.getMessage());
			logger.error("Error occured while testNavigateBatchProfileChat", e);
		}
		logger.info("Ending of createNewGroup method");
	}
	
	@Test(priority = 2, description = "Verify new group creation")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Verify new group creation")
	@Story("Verify new group creation")
	public void createNewGroupPositiveTest() {
		logger.info("Starting of createNewGroup method");
		try {
			String groupName="AyushGroupChat";
			ayush_page.openChatTab();
			ayush_page.clickPlusIcon();
			ayush_page.selectCreateGroup();
			ayush_page.enterField(ayush_page.groupNameSelector, groupName);
			ayush_page.selectGroupUsers();
			ayush_page.clickCreateGroup();
			
			Assert.assertEquals(ayush_page.verifyGroupCreationPositiveCase(),true);
			//div[contains(@class,'rrt-title')]
			
		} catch (Exception e) {
			Assert.fail("Exception occured while testing : " + e.getMessage());
			logger.error("Error occured while testNavigateBatchProfileChat", e);
		}
		logger.info("Ending of createNewGroup method");
	}
	
	@Test(priority = 3, description = "Verify that user is able to send messages to other offline User.")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Verify that user is able to send messages to other offline User.")
	@Story("Verify that user is able to send messages to other offline User.")
	public void sendMessagetoOtherOfflineUser() {
		logger.info("Starting of sendMessagetoOtherOfflineUser method");
		try {
			String studentMobileNumber="9711153079";
			String message = "Sending message to tutor when tutor is offline";
			ayush_page.openChatTab();
			ayush_page.enterField(ayush_page.searchBarSelector,studentMobileNumber);
			ayush_page.openConversationForSelector(ayush_page.firstElementFromSearchResultSelector);
			ayush_page.sendMessage(ayush_page.typeMessageSelector ,message);
			
			
		} catch (Exception e) {
			Assert.fail("Exception occured while testing : " + e.getMessage());
			logger.error("Error occured while testNavigateBatchProfileChat", e);
		}
		logger.info("Ending of sendMessagetoOtherOfflineUser method");
	}
	
	@Test(priority = 4, description = "Verify that user is able to see the time of chat if conversation happened on the same day in the chat list on LHS")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Verify that user is able to see the time of chat if conversation happened on the same day in the chat list on LHS")
	@Story("Verify that user is able to see the time of chat if conversation happened on the same day in the chat list on LHS")
	public void conversationDisplay() {
		logger.info("Starting of conversationDisplay method");
		try {
			String tutorMobileNumber="9711153079";
			String tutorName="Gunjan Gupta";
			String message = "send Message to Tutor";
			ayush_page.openChatTab();
			ayush_page.enterField(ayush_page.searchBarSelector,tutorMobileNumber);
			ayush_page.openConversationForSelector(ayush_page.firstElementFromSearchResultSelector);
			ayush_page.sendMessage(ayush_page.typeMessageSelector ,message);
			Assert.assertEquals(ayush_page.verifyLatestConversationDisplay(),tutorName);
			
		} catch (Exception e) {
			Assert.fail("Exception occured while testing : " + e.getMessage());
			logger.error("Error occured while testNavigateBatchProfileChat", e);
		}
		logger.info("Ending of conversationDisplay method");
	}
	
	@Test(priority = 5, description = "Verify that user is able to send special characters in Chat or not.")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Verify that user is able to see the time of chat if conversation happened on the same day in the chat list on LHS")
	@Story("Verify that user is able to see the time of chat if conversation happened on the same day in the chat list on LHS")
	public void sendSpecialCharacters() {
		logger.info("Starting of conversationDisplay method");
		try {
			String tutorMobileNumber="9711153079";
			String message = "!!@#$%%^%^&^&*()";
			ayush_page.openChatTab();
			ayush_page.enterField(ayush_page.searchBarSelector,tutorMobileNumber);
			ayush_page.openConversationForSelector(ayush_page.firstElementFromSearchResultSelector);
			ayush_page.sendMessage(ayush_page.typeMessageSelector,message);
			
			Assert.assertEquals(ayush_page.verifyLatestMessage(ayush_page.lastMessageSelectorForSpecialCharaters), message);
			
		} catch (Exception e) {
			Assert.fail("Exception occured while testing : " + e.getMessage());
			logger.error("Error occured while testNavigateBatchProfileChat", e);
		}
		logger.info("Ending of conversationDisplay method");
	}
	
	@Test(priority = 6, description = "Verify that user is able to send alpha Numeric characters in Chat or not.")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Verify that user is able to send alpha Numeric characters in Chat or not.")
	@Story("Verify that user is able to send alpha Numeric characters in Chat or not.")
	public void sendAlphaNumericCharacters() {
		logger.info("Starting of conversationDisplay method");
		try {
			String tutorMobileNumber="9711153079";
			String message = "1232asdasd12323khnsd";
			ayush_page.openChatTab();
			ayush_page.enterField(ayush_page.searchBarSelector,tutorMobileNumber);
			ayush_page.openConversationForSelector(ayush_page.firstElementFromSearchResultSelector);
			ayush_page.sendMessage(ayush_page.typeMessageSelector,message);
			
			Assert.assertEquals(ayush_page.verifyLatestMessage(ayush_page.lastMessageSelectorForAlphaNumbericText), message);
			
		} catch (Exception e) {
			Assert.fail("Exception occured while testing : " + e.getMessage());
			logger.error("Error occured while testNavigateBatchProfileChat", e);
		}
		logger.info("Ending of conversationDisplay method");
	}
	
	@Test(priority = 7, description = "Verify that user is able to send only digits in Chat or not.")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Verify that user is able to send only digits in Chat or not.")
	@Story("Verify that user is able to send only digits in Chat or not.")
	public void sendOnlyDigits() {
		logger.info("Starting of sendOnlyDigits method");
		try {
			String tutorMobileNumber="9711153079";
			String message = "1232334";
			ayush_page.openChatTab();
			ayush_page.enterField(ayush_page.searchBarSelector,tutorMobileNumber);
			ayush_page.openConversationForSelector(ayush_page.firstElementFromSearchResultSelector);
			ayush_page.sendMessage(ayush_page.typeMessageSelector,message);
			
			Assert.assertEquals(ayush_page.verifyLatestMessage(ayush_page.lastMessageSelectorForDigitsText), message);
			
		} catch (Exception e) {
			Assert.fail("Exception occured while testing : " + e.getMessage());
			logger.error("Error occured while testNavigateBatchProfileChat", e);
		}
		logger.info("Ending of sendOnlyDigits method");
	}
	
	@Test(priority = 8, description = "Verify that the user is able chat in any language to the users.")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Verify that the user is able chat in any language to the users.")
	@Story("Verify that the user is able chat in any language to the users.")
	public void sendMultiLanguageText() {
		logger.info("Starting of sendMultiLanguageText method");
		try {
			String tutorMobileNumber="9711153079";
			String message = "हिंदी भाषा में परीक्षण";
			ayush_page.openChatTab();
			ayush_page.enterField(ayush_page.searchBarSelector,tutorMobileNumber);
			ayush_page.openConversationForSelector(ayush_page.firstElementFromSearchResultSelector);
			ayush_page.sendMessage(ayush_page.typeMessageSelector,message);
			
			Assert.assertEquals(ayush_page.verifyLatestMessage(ayush_page.lastMessageSelectorForDifferentLanguageText), message);
			
		} catch (Exception e) {
			Assert.fail("Exception occured while testing : " + e.getMessage());
			logger.error("Error occured while testNavigateBatchProfileChat", e);
		}
		logger.info("Ending of sendMultiLanguageText method");
	}
	
	@Test(priority = 9, description = "Verify When tutor creates a group student are not able to see the group information")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Vrify When tutor creates a group student are not able to see the group informationt")
	@Story("Vrify When tutor creates a group student are not able to see the group information")
	public void verifyGroupInformationIsHiddenAtStudentEnd() {
		logger.info("Starting of verifyGroupInformationIsHiddenAtStudentEnd method");
		try {
			String groupName = "TutorGroup";
			ayush_page.openChatTab();
			ayush_page.enterField(ayush_page.searchBarSelector,groupName);
			ayush_page.openConversationForSelector(ayush_page.firstElementFromSearchResultSelector);
			ayush_page.clickOnSelector(ayush_page.threeDotsSelector);
			Thread.sleep(1000);
			
			Assert.assertEquals(ayush_page.verifyGroupInfoDisplay(), false);
			
		} catch (Exception e) {
			Assert.fail("Exception occured while testing : " + e.getMessage());
			logger.error("Error occured while testNavigateBatchProfileChat", e);
		}
		logger.info("Ending of verifyDownloadIcon method");
	}
	
	@Test(priority = 10, description = "Verify 'Talk to tutor' from Store module in a course")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Verify 'Talk to tutor' from Store module in a course")
	@Story("Verify 'Talk to tutor' from Store module in a course")
	public void verifyTalkToTutor() {
		logger.info("Starting of verifyTalkToTutor method");
		try {
			ayush_page.openStoreTab();
			ayush_page.clickOnSelector(ayush_page.openCourseSelector);
			Thread.sleep(1000);
			ayush_page.clickOnSelector(ayush_page.clickTalkToTutorSelector);
			Thread.sleep(1000);
			
			Assert.assertEquals(ayush_page.verifyChatPage(), true);
			
		} catch (Exception e) {
			Assert.fail("Exception occured while testing : " + e.getMessage());
			logger.error("Error occured while testNavigateBatchProfileChat", e);
		}
		logger.info("Ending of verifyTalkToTutor method");
	}

	@Test(priority = 11, description = "Verify back navigation when on chat screen when clicked on talk to tutor")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Verify back navigation when on chat screen when clicked on talk to tutor")
	@Story("Verify back navigation when on chat screen when clicked on talk to tutor")
	public void verifyBackToCourse() {
		logger.info("Starting of verifyBackToCourse method");
		try {
			ayush_page.openStoreTab();
			ayush_page.clickOnSelector(ayush_page.openCourseSelector);
			Thread.sleep(1000);
			ayush_page.clickOnSelector(ayush_page.clickTalkToTutorSelector);
			Thread.sleep(1000);
			this.studentDriver1.navigate().back();
			
			Assert.assertEquals(ayush_page.verifyStorePage(), true);
			
		} catch (Exception e) {
			Assert.fail("Exception occured while testing : " + e.getMessage());
			logger.error("Error occured while testNavigateBatchProfileChat", e);
		}
		logger.info("Ending of verifyTalkToTutor method");
	}

	@Test(priority = 16, description = "Verify in chat search field by name or number but by putting space at the start")
	@Description("Test Description: Verify in chat search field by name or number but by putting space at the start")
	@Severity(SeverityLevel.MINOR)
	@Story("Verify in chat search field by name or number but by putting space at the start")
	public void searchingWithSpaceAtBeginning() {
		logger.info("Starting of searchingWithSpaceAtBeginning method");

		try {
			
			String searchText = "      TutorGroup";
			ayush_page.openStoreTab();
			ayush_page.enterField(ayush_page.searchBarSelector,searchText);
			
			Assert.assertNotEquals(ayush_page.verifySearchedConversation(),searchText);
			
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
				Thread.sleep(5000);
				this.loginPage.clickOnLogOut();
				this.quitDriver(WEB_DRIVER.STUDENT_ONE_DRIVER_TEST);
				this.quitDriver(WEB_DRIVER.STUDENT_TWO_DRIVER_TEST);
				logger.info("Driver quit successfully");
		} catch (Exception ex) {
			logger.error(ex.getMessage());
		}

		logger.info("Ending of quitDriver method");
	}

}
