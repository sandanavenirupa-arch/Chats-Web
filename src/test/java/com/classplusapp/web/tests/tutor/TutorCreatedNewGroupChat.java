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
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;

@Epic("New group chat")
@Feature("Tutor Created New group chat")

public class TutorCreatedNewGroupChat extends BaseClassplusAutomationTest {

		private WebDriver tutorDriver = null;
		private WebDriver studentDriver = null;
		private ChatsPage tutorChatsPage = null;
		private ChatsPage studChatsPage = null;
		private TutorConversationPage tutorConversationPage = null;

		private static final Logger logger = Logger.getLogger(TutorCreatedNewGroupChat.class.getName());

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

		@Test(priority = 2, description = "Verify Create NewGroupChat By Tutor")
		@Severity(SeverityLevel.CRITICAL)
		@Description("Test Description:Verify Create NewGroupChat By Tutors")
		@Story("Verify Create NewGroupChat By Tutor")
		public void testCreateNewGroupChatByTutor() {
			logger.info("Starting of testCreateNewGroupChatByTutor method");

			try {
				// Assertion for ImgMoreOption
				assertTrue(this.tutorChatsPage.getImgMoreOptions());

				tutorChatsPage.clickOnImgMoreOptions();

				// Assertion for New Group Chat label
				assertTrue(this.tutorConversationPage.getNewGroupChatTxt());

				tutorConversationPage.clickOnNewGroupChat();

				// Assertion for AddRecipients
				String lblAddRecipients = tutorChatsPage.getAddRecipientsTxt();
				Assert.assertEquals(lblAddRecipients, expectedAssertionsProp.getProperty(LABEL_ADD_RECIPIENT));
				
				//Using Filters To Add Participants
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
				
				// Assertion for Students label
				String LblFacultyTxt = tutorChatsPage.getLblFacultyTxt();
				Assert.assertEquals(LblFacultyTxt, expectedAssertionsProp.getProperty(LABEL_FACULTY_TXT));

				tutorChatsPage.clickOnFacultyRecipient();
				
				// Assertion for Students label
				String LblParentTxt = tutorChatsPage.getLblParentTxt();
				Assert.assertEquals(LblParentTxt, expectedAssertionsProp.getProperty(LABEL_PARENTS_TXT));

				tutorChatsPage.clickOnParentRecipient();

				// Assertion for Button presence
				assertTrue(this.tutorChatsPage.getBtnApply());

				tutorChatsPage.clickOnApplyButton();

				// Assertion for AddRecipients
				String lblSelectRecipients = tutorChatsPage.getAddRecipientsTxt();
				Assert.assertEquals(lblSelectRecipients, expectedAssertionsProp.getProperty(LABEL_ADD_RECIPIENT));
				
				//Add Participants and Asserted whether added the participants or not
				tutorChatsPage.clickOnSearchRecipients(testDataProp.getProperty(Constants.SEARCH_FOR_STUDENT_RECEPIENT));
				tutorConversationPage.clickOnStudentRecipient(testDataProp.getProperty(Constants.STUDENT_RECEPIENT));
				
				assertTrue(this.tutorConversationPage.getStudentSenderNameTxt());
				
				tutorChatsPage.clickOnClearQuery();
				
				tutorChatsPage.clickOnSearchRecipients(testDataProp.getProperty(Constants.SEARCH_FOR_FACULTY_RECEPIENT));
				tutorConversationPage.clickOnFacultyRecipient(testDataProp.getProperty(Constants.FACULTY_RECEPIENT));
				
				assertTrue(this.tutorConversationPage.getFacultySenderNameTxt());
				
				tutorChatsPage.clickOnClearQuery();
				
				tutorChatsPage.clickOnSearchRecipients(testDataProp.getProperty(Constants.SEARCH_FOR_PARENT_RECEPIENT));
				tutorConversationPage.clickOnParentRecipient(testDataProp.getProperty(Constants.PARENT_RECEPIENT));
				
				assertTrue(this.tutorConversationPage.getParentSenderNameTxt());
				
				//set the group name and able to create group and asserted it
				assertTrue(this.tutorConversationPage.getGroupNameTxt());
				
				tutorConversationPage.setGroupName(testDataProp.getProperty(Constants.TUTOR_CREATED_GROUP_NAME));
				
				assertTrue(this.tutorConversationPage.getCreateGroupButton());
				
				tutorConversationPage.clickOnCreateGroupButton();
				
			} catch (Exception e) {
				Assert.fail("Exception occured while testing New group chat: " + e.getMessage());
				logger.error("Error occured while testing New group chat", e);
			}

			logger.info("Ending of testNewGroupChatByTutor method");
		}
		
		
		@Test(priority = 3, description = "Verify Group Information and Edit Group Name")
		@Description("Test Description: Verify Group Information and Edit Group Name")
		@Severity(SeverityLevel.MINOR)
		@Story("Verify Group Information and Edit Group Name")
		public void testViewAndEditGroupInformation() {
			logger.info("Starting of testViewAndEditGroupInformation method");

			try {
					
				tutorChatsPage.clickOnMenuVerticalIcon();
				tutorConversationPage.clickOnGroupInformation();
				
				assertTrue(this.tutorConversationPage.getGroupNameTxt());
				
				tutorConversationPage.clickOnClearQueryInGroupInformation();
				
				tutorConversationPage.setGroupName(testDataProp.getProperty(Constants.TUTOR_CREATED_UPDATED_GROUP_NAME));
				
				assertTrue(this.tutorConversationPage.getCreateGroupButton());
				
				tutorConversationPage.clickOnCreateGroupButton();
				
				String updatedGroupName = tutorConversationPage.getUpdatedGroupNameTxt();
				Assert.assertEquals(updatedGroupName,
						expectedAssertionsProp.getProperty("toast.message.updated.group.name"));
				
				// Assertion for Updated group name
				assertTrue(this.tutorConversationPage.getHeaderNameTxt());
				
			} catch (Exception e) {
				Assert.fail("Exception occured while testing View and Edit Group Information: " + e.getMessage());
				logger.error("Error occured while testing View and Edit Group Information:", e);
			}

			logger.info("Ending of testViewAndEditGroupInformation method");
		}
		
		
		
		@Test(priority = 3, description = "Verify Tutor can able to Delete conversation in New group chat")
		@Severity(SeverityLevel.CRITICAL)
		@Description("Test Description: Verify Tutor can able to Delete conversation in New group chat")
		@Story(" Verify Delete Group.")
		public void testDeleteGroup() {
			logger.info("Starting of testDeleteGroup method");

			try {
				tutorChatsPage.clickOnMenuVerticalIcon();
				tutorConversationPage.clickOnDeleteGroup();
				
				String deleteGroup = tutorConversationPage.getDeleteGroupTxt();
				Assert.assertEquals(deleteGroup,
						expectedAssertionsProp.getProperty("toast.message.delete.group.conversation"));
				
				//tutorChatsPage.clickOnSearchRecipients(testDataProp.getProperty(Constants.TUTOR_CREATED_UPDATED_GROUP_NAME));
				
				//Not working in the site in progress of assertion
				
				// Validating the Deleted Conversation
				//assertTrue(this.tutorChatsPage.getNoConversationTxt());

			} catch (Exception e) {
				Assert.fail("Exception occured while testing Delete Group: " + e.getMessage());
				logger.error("Error occured while testing Delete Group", e);
			}

			logger.info("Ending of testDeleteGroup method");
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
