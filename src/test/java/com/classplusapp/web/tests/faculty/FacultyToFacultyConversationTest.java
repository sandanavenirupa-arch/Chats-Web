package com.classplusapp.web.tests.faculty;

import org.apache.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.classplusapp.web.pages.ChatsPage;
import com.classplusapp.web.pages.tutor.TutorConversationPage;
import com.classplusapp.web.tests.CommonChatConversationTest;
import com.classplusapp.web.tests.tutor.TutorToStudentConversationTest;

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
	@Parameters({ "browser", "orgCode", "facultyOneMobileNumber", "facultyTwoMobileNumber", "emailAddress" })
	public void initClassplusSiteLogin(String browser, String orgCode, String facultyOneMobileNumber,
			String facultyTwoMobileNumber, String emailAddress) throws Exception {
		logger.info("Starting of initClassplusSiteLogin method in TutorConversationTest");

		this.facultyOneDriver = super.loginClassPlusSite(browser, orgCode, facultyOneMobileNumber, emailAddress,
				WEB_DRIVER.TUTOR_DRIVER_TEST);
		this.facultyOneChatsPage = new ChatsPage(this.facultyOneDriver);

		this.facultyTwoDriver = super.loginClassPlusSite(browser, orgCode, facultyTwoMobileNumber, emailAddress,
				WEB_DRIVER.FACULTY_DRIVER_TEST);
		this.facultyTwoChatsPage = new ChatsPage(this.facultyTwoDriver);

		logger.info("Ending of initClassplusSiteLogin method in TutorConversationTest");
	}
	
	@Test(priority = 1, description = "Verify Faculty_One and Faculty_Two can able to click Chats Tab ")
	@Description("Test Description:Verify Faculty_One and Faculty_Two can able to click Chats Tab")
	@Severity(SeverityLevel.MINOR)
	@Story("Verify Faculty_One and Faculty_Two can able to click Chats Tab")
	public void testChatsTabAtTutorAndFacultyEnd() {
		logger.info("Starting of testChatsTab method");

		try {
			// Tutor End
			super.testChatsTab(facultyOneChatsPage);

			// Faculty End
			super.testChatsTab(facultyTwoChatsPage);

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
	public void testStartConversationByTutorToFaculty() {
		logger.info("Starting of testStartConversationByTutorToFaculty method");

		try {
			// Tutor Initiated Chat With Faculty
			super.testStartConversation(facultyOneChatsPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Start a conversation : " + e.getMessage());
			logger.error("Error occured while testing Start a conversation", e);
		}

		logger.info("Ending of testStartConversationByTutorToFaculty method");
	}

	@Test(priority = 3, description = "Verify Filters for Faculty")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Filters for Faculty")
	@Story("Verify Filters for Faculty")
	public void testFiltersForFaculty() {
		logger.info("Starting of testFiltersForFaculty method");

		try {
			// Filter and Select the Faculty list
			super.testFilters(facultyOneChatsPage);
			super.testSelectFacultyInFilters(facultyOneChatsPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Filters: " + e.getMessage());
			logger.error("Error occured while testing Filters", e);
		}

		logger.info("Ending of testFiltersForFaculty method");
	}

	@Test(priority = 4, description = "Verify Search and Select Faculty Recipient")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Search and Select Faculty Recipient")
	@Story("Verify Search and Select Faculty Recipient")
	public void testSearchAndSelectRecipientByTutor() {
		logger.info("Starting of testSearchAndSelectRecipientByTutor method");

		try {
			//Search and select the faculty recepient
			super.testSearchRecepientForFaculty(facultyTwoChatsPage);
			super.testSelectFacultyRecepient(tutorChatsPage, tutorConversationPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Search and Select Recipient : " + e.getMessage());
			logger.error("Error occured while testing Search and Select Recipient", e);
		}

		logger.info("Ending of testSearchAndSelectRecipientByTutor method");
	}

	@Test(priority = 5, description = "Verify Tutor can able to send message to Faculty in Chat Page")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Tutor can able to send message to Faculty in Chat Page")
	@Story("Verify Send Message By Tutor to Faculty")
	public void testSendMessageByTutorToFaculty() {
		logger.info("Starting of testSendMessageByTutorToFaculty method");

		try {
			// Tutor sent message to Faculty
			super.testSendMessage(tutorChatsPage);

			// Validation for sent message
		//	super.testSearchRecepientForTutor(facultyChatsPage);
		//	super.testSelectTutorRecepient(facultyChatsPage);
		//	super.testValidateSendMessage(facultyChatsPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing  Send Message By Tutor to Faculty: " + e.getMessage());
			logger.error("Error occured while testing Send Message By Tutor to Faculty", e);
		}

		logger.info("Ending of testSendMessageByTutorToFaculty method");
	}
	
	@Test(priority = 6, description = "Verify Select Recipient")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Select Recipient")
	@Story("Verify Select Recipient")
	public void testSearchAndSelectRecipientByFaculty() {
		logger.info("Starting of testSearchAndSelectRecipientByFaculty method");

		try {		
			super.testSearchRecepientForTutor(facultyChatsPage);
			super.testSelectTutorRecepient(facultyChatsPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Search Recipient : " + e.getMessage());
			logger.error("Error occured while testing Search Recipient", e);
		}

		logger.info("Ending of testSearchAndSelectRecipientByFaculty method");
	}
	
	@Test(priority = 7, description = "Verify Tutor can able to send message to Faculty in Chat Page")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Tutor can able to send message to Faculty in Chat Page")
	@Story("Verify Send Message By Tutor to Faculty")
	public void testSendMessageByFacultyToTutor() {
		logger.info("Starting of testSendMessageByTutorToFaculty method");

		try {
			// Tutor sent message to Faculty
			super.testSendMessage(facultyChatsPage);

			// Validation for sent message
		//	super.testSearchRecepientForFaculty(tutorChatsPage);
		//	super.testSelectFacultyRecepient(tutorChatsPage,tutorConversationPage);
		//	super.testValidateSendMessage(tutorChatsPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing  Send Message By Tutor to Faculty: " + e.getMessage());
			logger.error("Error occured while testing Send Message By Tutor to Faculty", e);
		}

		logger.info("Ending of testSendMessageByTutorToFaculty method");
	}
	
	@Test(priority = 8, description = "Verify Add Document")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Add Document")
	@Story("Verify Add Document")
	public void testAddDocumentFileByTutorAndFaculty() {
		logger.info("Starting of testAddDocumentFileByTutor method");

		try {		
			super.testAddDocumentFile(facultyOneChatsPage);
			
			super.testAddDocumentFile(facultyTwoChatsPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Add Document File : " + e.getMessage());
			logger.error("Error occured while testing Add Document File", e);
		}
		
		logger.info("Ending of testAddDocumentFileByTutor method");
	}

	@Test(priority = 9, description = "Verify Add Image")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Add Image")
	@Story("Verify Add Image")
	public void testAddImageFileByTutorAndFaculty() {
		logger.info("Starting of testAddImageFileByTutor method");

		try {
			super.testAddImageFile(facultyOneChatsPage);
			super.testAddImageFile(facultyTwoChatsPage);
			
		} catch (Exception e) {
			Assert.fail("Exception occured while testing Add Image File  : " + e.getMessage());
			logger.error("Error occured while testing Add Image File ", e);
		}

		logger.info("Ending of testAddImageFileByTutor method");
	}
	
	@Test(priority = 10, description = "Verify Tutor can able to Mute and UnMute Conversation for a Faculty Conversation",invocationCount=2)
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to Mute and UnMute Conversation for a Faculty Conversation")
	@Story("Verify Mute and Unmute Conversation At Tutor End")
	public void testMuteOrUnmuteConversationByTutor() {
		logger.info("Starting of testMuteOrUnmuteConversationByTutor method");

		try {
			super.testMuteOrUnmuteConversation(facultyOneChatsPage);
			
		} catch (Exception e) {
			Assert.fail("Exception occured while testing Mute Or UnMute Conversation at Tutor End : " + e.getMessage());
			logger.error("Error occured while testing Mute Or UnMute Conversation at Tutor End", e);
		}

		logger.info("Ending of testMuteOrUnmuteConversationByTutor method");
	}

	@Test(priority = 11, description = "Verify Faculty can able to Mute Conversation for a Tutor Conversation",invocationCount=2)
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Faculty can able to Mute Conversation for a Tutor Conversation")
	@Story("Verify Mute and Unmute Conversation At Student End")
	public void testMuteOrUnmuteConversationByStudent() {
		logger.info("Starting of testMuteOrUnmuteConversationByStudent method");

		try {
			super.testMuteOrUnmuteConversation(facultyTwoChatsPage);
			
		} catch (Exception e) {
			Assert.fail("Exception occured while testing Mute Or UnMute Conversation at Student End : " + e.getMessage());
			logger.error("Error occured while testing Mute Or UnMute Conversation at Student End", e);
		}
		
		logger.info("Ending of testMuteOrUnmuteConversationByStudent method");
	}
	
	@Test(priority = 12, description = "Verify Report Conversation in  Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Report Conversation in  Chat Page")
	@Story("Verify Report Conversation")
	public void testReportConversationByTutorAndFaculty() {
		logger.info("Starting of testReportConversationByTutorAndFaculty method");
		
		try {
			super.testReportConversation(facultyOneChatsPage);
			super.testReportConversation(facultyTwoChatsPage);
			
		} catch (Exception e) {
			Assert.fail("Exception occured while testing Report Conversation at Tutor and Faculty End : " + e.getMessage());
			logger.error("Error occured while testing Report Conversation at Tutor and Faculty End ", e);
		}
		
		logger.info("Ending of testReportConversationByTutorAndFaculty method");
	}

	@Test(priority = 13, description = "Verify Clear Conversation in  Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Clear Conversation in Chat Page.")
	@Story(" Verify Clear Conversation")
	public void testClearConversationByTutorAndFaculty() {
		logger.info("Starting of testClearConversationByTutorAndFaculty method");
		
		try {
			super.testClearConversation(facultyOneChatsPage);
			super.testClearConversation(facultyTwoChatsPage);
			
		} catch (Exception e) {
			Assert.fail("Exception occured while testing Clear Conversation at Tutor and Faculty End : " + e.getMessage());
			logger.error("Error occured while testing Clear Conversation at Tutor and Faculty End ", e);
		}
		
		logger.info("Ending of testClearConversationByTutorAndFaculty method");
	}
	
	@Test(priority = 14, description = "Verify Tutor can able to copy a message in a chat body")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to copy a message in a chat body")
	@Story("Verify Copy Message")
	public void testCopyMessageByTutorAndFaculty() {
		logger.info("Starting of testCopyMessageByTutor method");

		try {
			super.testCopyMessage(facultyOneChatsPage);
			super.testCopyMessage(facultyTwoChatsPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Copy Message By Tutor and Faculty End : " + e.getMessage());
			logger.error("Error occured while testing Copy Message By Tutor and Faculty End", e);
		}

		logger.info("Ending of testCopyMessageByTutor method");
	}

	@Test(priority = 15, description = "Verify Tutor can able to delete single message in a chat body")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to delete single message in a chat body")
	@Story("Verify Delete Single Message")
	public void testDeleteSingleMessageByTutor() {
		logger.info("Starting of testDeleteSingleMessageByTutor method");
		
		try {
			super.testDeleteSingleMessage(facultyOneChatsPage);
			super.testDeleteSingleMessage(facultyTwoChatsPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Delete Single Message By Tutor : " + e.getMessage());
			logger.error("Error occured while testing Delete Single Message By Tutor", e);
		}

		logger.info("Ending of testDeleteSingleMessageByTutor method");
	}
	
	@Test(priority = 16, description = "Verify Tutor can able to Delete Conversation")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Tutor can able to Delete Conversation")
	@Story("Verify Delete Conversation.")
	public void testDeleteConversationByTutor() {
		logger.info("Starting of testDeleteConversationByTutor method");

		try {
			
			super.testDeleteConversation(facultyOneChatsPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Delete Conversation By Tutor : " + e.getMessage());
			logger.error("Error occured while Delete Conversation By Tutor", e);
		}

		logger.info("Ending of testDeleteConversationByTutor method");
	}

}
