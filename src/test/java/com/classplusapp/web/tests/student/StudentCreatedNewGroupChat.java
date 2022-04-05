package com.classplusapp.web.tests.student;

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
import com.classplusapp.web.tests.BaseClassplusAutomationTest;

import com.classplusapp.web.tests.tutor.TutorCreatedNewGroupChat;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;

@Epic("New group chat")
@Feature("Student Created New group chat")
public class StudentCreatedNewGroupChat extends BaseClassplusAutomationTest {

	private WebDriver studentDriver1 = null;
	private WebDriver studentDriver2 = null;
	private ChatsPage student1ChatsPage = null;
	private ChatsPage student2ChatsPage = null;
	private StudentConversationPage studentConversationPage = null;

	private static final Logger logger = Logger.getLogger(TutorCreatedNewGroupChat.class.getName());

	@BeforeClass
	@Parameters({ "browser", "orgCode", "studentMobileNumber", "student2MobileNumber","emailAddress" })
	public void initClassplusSiteLogin(String browser, String orgCode, String studentMobileNumber, String student2MobileNumber,
			 String emailAddress) throws Exception {
		logger.info("Starting of initClassplusSiteLogin method in TutorConversationTest");

		this.studentDriver1 = super.loginClassPlusSite(browser, orgCode, studentMobileNumber, emailAddress,
				WEB_DRIVER.STUDENT_ONE_DRIVER_TEST);
		this.student1ChatsPage = new ChatsPage(this.studentDriver1);

		this.studentDriver2 = super.loginClassPlusSite(browser, orgCode, student2MobileNumber, emailAddress,
				WEB_DRIVER.STUDENT_TWO_DRIVER_TEST);
		this.student2ChatsPage = new ChatsPage(this.studentDriver2);
		
		this.studentConversationPage = new StudentConversationPage(this.studentDriver1);

		logger.info("Ending of initClassplusSiteLogin method in TutorConversationTest");
	}
	
	@Test(priority = 1, description = "Verify Student can able to click Chats Tab ")
	@Description("Test Description:Verify Student can able to click Chats Tab")
	@Severity(SeverityLevel.MINOR)
	@Story("Verify Student can able to click Chats Tab")
	public void testChatsTab() {
		logger.info("Starting of testChatsTab method");

		try {
			// Assertion for Chats Tab
			String lblTutorChatsTabTxt = student1ChatsPage.getLblChatsTabTxt();
			Assert.assertEquals(lblTutorChatsTabTxt, expectedAssertionsProp.getProperty(LABEL_CHATS));

			this.student1ChatsPage.clickOnChatsTab();

			// Assertion for Chats Txt
			String lblTutorChats = student1ChatsPage.getLblChatsTxt();
			Assert.assertEquals(lblTutorChats, expectedAssertionsProp.getProperty(LABEL_CHATS));

			// Assertion for Chats Tab
			String lblStudentChatsTabTxt = student2ChatsPage.getLblChatsTabTxt();
			Assert.assertEquals(lblStudentChatsTabTxt, expectedAssertionsProp.getProperty(LABEL_CHATS));

			this.student2ChatsPage.clickOnChatsTab();

			// Assertion for Chats Txt
			String lblStudentChats = student2ChatsPage.getLblChatsTxt();
			Assert.assertEquals(lblStudentChats, expectedAssertionsProp.getProperty(LABEL_CHATS));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Chats Tab: " + e.getMessage());
			logger.error("Error occured while testing Chats Tab", e);
		}

		logger.info("Ending of testChatsTab method");
	}
	
	@Test(priority = 2, description = "Verify Create NewGroupChat By Student")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Create NewGroupChat By Student")
	@Story("Verify Create NewGroupChat By Student")
	public void testCreateNewGroupChatByStudent() {
		logger.info("Starting of testCreateNewGroupChatByStudent method");

		try {
			// Assertion for ImgMoreOption
			assertTrue(this.student1ChatsPage.getImgMoreOptions());

			student1ChatsPage.clickOnImgMoreOptions();

			// Assertion for New Group Chat label
			assertTrue(this.student1ChatsPage.getNewGroupChatTxt());

			student1ChatsPage.clickOnNewGroupChat();

			// Assertion for AddRecipients
			String lblAddRecipients = student1ChatsPage.getAddRecipientsTxt();
			Assert.assertEquals(lblAddRecipients, expectedAssertionsProp.getProperty(LABEL_ADD_RECIPIENT));
			
			
			//Add Participants and Asserted whether added the participants or not
			student1ChatsPage.clickOnSearchRecipients(testDataProp.getProperty(Constants.STUDENT_ONE__RECEPIENT));
			studentConversationPage.clickOnStudentRecipient(testDataProp.getProperty(Constants.SELECT_STUDENT_ONE__RECEPIENT));
			
			// Assertion for AddRecipientsS
			String studentSenderName = studentConversationPage.getStudent1SenderNameTxt();
			Assert.assertEquals(studentSenderName, expectedAssertionsProp.getProperty(LABEL_STUDENT2_NAME_TXT));
			
			student1ChatsPage.clickOnClearQuery();
			
			student1ChatsPage.clickOnSearchRecipients(testDataProp.getProperty(Constants.STUDENT_TWO__RECEPIENT));
			studentConversationPage.clickOnStudent2Recipient(testDataProp.getProperty(Constants.SELECT_STUDENT_TWO__RECEPIENT));
			
			// Assertion for AddRecipients
			String student2SenderName = studentConversationPage.getStudent2SenderNameTxt();
			Assert.assertEquals(student2SenderName, expectedAssertionsProp.getProperty(LABEL_STUDENT3_NAME_TXT));
			
			student1ChatsPage.clickOnClearQuery();
			
			//set the group name and able to create group and asserted it
			assertTrue(this.student1ChatsPage.getGroupNameTxt());
			
			student1ChatsPage.setGroupName(testDataProp.getProperty(Constants.STUDENT_CREATED_GROUP_NAME));
			
			assertTrue(this.student1ChatsPage.getCreateGroupButton());
			
			student1ChatsPage.clickOnCreateGroupButton();
			
			// Assertion for Group creation toast
			String msgGroupCreated = student1ChatsPage.getGroupCreatedTxt();
			Assert.assertEquals(msgGroupCreated, expectedAssertionsProp.getProperty(GROUP_CREATED_TXT));
			
			// Assertion for Updated group name
		/*	String lblgroupName = student1ChatsPage.getGroupName();
			Assert.assertEquals(lblgroupName,
					expectedAssertionsProp.getProperty(Constants.STUDENT_CREATED_GROUP_NAME));*/
			
		} catch (Exception e) {
			Assert.fail("Exception occured while testing New group chat: " + e.getMessage());
			logger.error("Error occured while testing New group chat", e);
		}

		logger.info("Ending of testCreateNewGroupChatByStudent method");
	}
	
	@AfterClass
	public void quitDriver() {
		logger.info("Starting of quitDriver method");

		try {
			if (studentDriver1 != null && student2ChatsPage != null) {
				Thread.sleep(5000);
				this.loginPage.clickOnLogOut();
				this.quitDriver(WEB_DRIVER.STUDENT_ONE_DRIVER_TEST);
				this.quitDriver(WEB_DRIVER.STUDENT_TWO_DRIVER_TEST);
				logger.info("Driver quit successfully");
			}
		} catch (Exception ex) {
			logger.error(ex.getMessage());
		}

		logger.info("Ending of quitDriver method");
	}
	
}
	