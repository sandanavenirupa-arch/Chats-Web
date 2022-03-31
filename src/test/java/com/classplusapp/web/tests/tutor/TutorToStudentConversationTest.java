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
import com.classplusapp.web.tests.CommonChatConversationTest;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;

@Epic("Start a conversation")
@Feature("Tutor to Student Conversation")
public class TutorToStudentConversationTest extends CommonChatConversationTest {

	private WebDriver tutorDriver = null;
	private WebDriver studentDriver = null;
	private ChatsPage tutorChatsPage = null;
	private ChatsPage studChatsPage = null;
	private TutorConversationPage tutorConversationPage = null;
	private StudentConversationPage studentConversationPage = null;

	private static final Logger logger = Logger.getLogger(TutorToStudentConversationTest.class.getName());

	@BeforeClass
	@Parameters({ "browser","orgCode", "tutorMobileNumber", "studentMobileNumber", "emailAddress" })
	public void initClassplusSiteLogin(String browser, String orgCode, String tutorMobileNumber,
			String studentMobileNumber, String emailAddress) throws Exception {
		logger.info("Starting of initClassplusSiteLogin method in TutorConversationTest");

		this.tutorDriver = super.loginClassPlusSite(browser, orgCode, tutorMobileNumber, emailAddress,
				WEB_DRIVER.TUTOR_DRIVER_TEST);
		this.tutorChatsPage = new ChatsPage(this.tutorDriver);

		this.studentDriver = super.loginClassPlusSite(browser, orgCode, studentMobileNumber, emailAddress,
				WEB_DRIVER.STUDENT_ONE_DRIVER_TEST);
		this.studChatsPage = new ChatsPage(this.studentDriver);

		this.tutorConversationPage = new TutorConversationPage(this.tutorDriver);
		this.studentConversationPage = new StudentConversationPage(this.studentDriver);

		logger.info("Ending of initClassplusSiteLogin method in TutorConversationTest");
	}

	@Test(priority = 1, description = "Verify Tutor and Student can able to click Chats Tab ")
	@Description("Test Description:Verify Tutor and Student can able to click Chats Tab")
	@Severity(SeverityLevel.MINOR)
	@Story("Verify Tutor and Student can able to click Chats Tab")
	public void testChatsTabAtTutorAndStudentEnd() {
		logger.info("Starting of testChatsTabAtTutorAndStudentEnd method");

		try {
			//Tutor End
			super.testChatsTab(tutorChatsPage);
			
			//Student End
			super.testChatsTab(studChatsPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Chats Tab: " + e.getMessage());
			logger.error("Error occured while testing Chats Tab", e);
		}

		logger.info("Ending of testChatsTabAtTutorAndStudentEnd method");
	}

	@Test(priority = 2, description = "Verify Start a conversation in moreOptions")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Start a conversation in moreOptions")
	@Story("Verify Start a conversation in moreOptions")
	public void testStartConversationByTutor() {
		logger.info("Starting of testStartConversation method");

		//Tutor initiated Conversation
		super.testStartConversation(tutorChatsPage,tutorConversationPage);

		logger.info("Ending of testStartConversation method");
	}

	@Test(priority = 3, description = "Verify Filters for Students")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Filters for Students")
	@Story("Verify Filters for Students")
	public void testFiltersForStudents() {
		logger.info("Starting of testFiltersForStudents method");

		try {
			//Filter and select the students list
			super.testFilters(tutorChatsPage);
			super.testSelectStudentInFilters(tutorChatsPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Filters: " + e.getMessage());
			logger.error("Error occured while testing Filters", e);
		}

		logger.info("Ending of testFiltersForStudents method");
	}

	@Test(priority = 4, description = "Verify Search and Select Recipient")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Search and Select Recipient")
	@Story("Verify Search and Select Recipient")
	public void testSearchAndSelectRecipientByTutor() {
		logger.info("Starting of testSearchAndSelectRecipientByTutor method");

		try {
			//Tutor Search and select the Student Recepient
			super.testSearchRecepientForStudent(tutorChatsPage);
			super.testSelectStudentRecepient(tutorChatsPage, tutorConversationPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Search Recipient : " + e.getMessage());
			logger.error("Error occured while testing Search Recipient", e);
		}

		logger.info("Ending of testSearchAndSelectRecipientByTutor method");
	}

	@Test(priority = 5, description = "Verify Tutor can able to send message in Chat Page")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Tutor can able to send message in Chat Page")
	@Story("Verify Send Message By Tutor")
	public void testSendMessageByTutor() {
		logger.info("Starting of testSendMessageByTutor method");

		try {
			super.testSendMessage(tutorChatsPage);
			
			//Validation for sent message
			super.testSearchRecepientForTutor(studChatsPage);
			super.testSelectTutorRecepient(studChatsPage);
			super.testValidateSendMessage(studChatsPage);

		} catch (Exception e) {
			logger.error("Error occured while testing Send Message By Tutor", e);
		}

		logger.info("Ending of testSendMessageByTutor method");
	}
	
	@Test(priority = 6, description = "Verify Select Recipient")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Select Recipient")
	@Story("Verify Select Recipient")
	public void testSelectRecipientByStudent() {
		logger.info("Starting of testSearchRecipient method");

		try {
			
			super.testSearchRecepientForTutor(studChatsPage);
			super.testSelectTutorRecepient(tutorChatsPage);
			/*
			 * studChatsPage.clickOnSearchRecipients(testDataProp.getProperty(Constants.
			 * SEARCH_FOR_TUTOR_RECEPIENT));
			 * studChatsPage.clickOnRecipients(testDataProp.getProperty(Constants.
			 * SEARCH_FOR_TUTOR_RECEPIENT));
			 * 
			 * // Assertion for SenderName
			 * assertTrue(this.studentConversationPage.getLblSenderNameTxt());
			 */

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Search Recipient : " + e.getMessage());
			logger.error("Error occured while testing Search Recipient", e);
		}

		logger.info("Ending of testSearchRecipient method");
	}
	
	@Test(priority = 7, description = "Verify Student can able to send message in Chat Page")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Student can able to send message in Chat Page")
	@Story("Verify Send Message By Student")
	public void testSendMessageByStudent() {
		logger.info("Starting of testSendMessage method");

		try {
			
			super.testSendMessage(studChatsPage);
			
			//Validation for sent message
			super.testSearchRecepientForStudent(tutorChatsPage);
			super.testSelectStudentRecepient(tutorChatsPage, tutorConversationPage);
			super.testValidateSendMessage(tutorChatsPage);
			/*
			 * //Assertipon for chat box
			 * assertTrue(this.studChatsPage.getWriteSomethingHereTxt());
			 * 
			 * studChatsPage.clickOnWriteSomeThingHereLabel(testDataProp.getProperty(
			 * Constants.SEND_MESSAGE)); studChatsPage.clickOnSendButton();
			 * 
			 * // Assertion for Sent message
			 * assertTrue(this.studChatsPage.getSendMessageTxt());
			 * 
			 * // Assertion for SenderName
			 * assertTrue(this.studentConversationPage.getLblSenderNameTxt());
			 */
		
		} catch (Exception e) {
			logger.error("Error occured while testing Send Message By Tutor", e);
		}

		logger.info("Ending of testSendMessage method");
	}
	
	@Test(priority = 8, description = "Verify Add Document")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Add Document")
	@Story("Verify Add Document")
	public void testAddDocumentFileByTutorAndStudent() {
		logger.info("Starting of testAddDocumentFileByTutor method");

		try {
			
			super.testAddDocumentFile(tutorChatsPage);
			super.testAddDocumentFile(studChatsPage);
			/*
			 * tutorChatsPage.clickOnImgAttachment();
			 * tutorChatsPage.clickOnDocumentLabel(BASE_DIR + FILE_SEPARATOR +
			 * testDataProp.getProperty(SELECT_DOC_FILE));
			 * 
			 * //Assertion for uploaded doc for tutor end
			 * assertTrue(this.tutorChatsPage.getLblAddDocument());
			 * 
			 * studChatsPage.clickOnImgAttachment();
			 * studChatsPage.clickOnDocumentLabel(BASE_DIR + FILE_SEPARATOR +
			 * testDataProp.getProperty(SELECT_DOC_FILE));
			 * 
			 * //Assertion for uploaded doc for student end
			 * assertTrue(this.studChatsPage.getLblAddDocument());
			 */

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
	public void testAddImageFileByTutorAndStudent() {
		logger.info("Starting of testAddImageFileByTutor method");

		try {
			super.testAddImageFile(tutorChatsPage);
			super.testAddImageFile(studChatsPage);
			/*tutorChatsPage.clickOnImgAttachment();
			tutorChatsPage.cllickOnImageLabel(BASE_DIR + FILE_SEPARATOR + testDataProp.getProperty(SELECT_IMAGE_FILE));
			
			//Assertion for uploaded doc for tutor end
			assertTrue(this.tutorChatsPage.getLblAddImage());
			
			studChatsPage.clickOnImgAttachment();
			studChatsPage.cllickOnImageLabel(BASE_DIR + FILE_SEPARATOR + testDataProp.getProperty(SELECT_IMAGE_FILE));	
			
			//Assertion for uploaded img for student end
			assertTrue(this.studChatsPage.getLblAddImage());*/
			
		} catch (Exception e) {
			Assert.fail("Exception occured while testing Add Image File  : " + e.getMessage());
			logger.error("Error occured while testing Add Image File ", e);
		}

		logger.info("Ending of testAddImageFileByTutor method");
	}
		
	@Test(priority = 10, description = "Verify Tutor can able to Mute and UnMute Conversation for a Student Conversation",invocationCount=2)
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to Mute and UnMute Conversation for a Student Conversation")
	@Story("Verify Mute and Unmute Conversation At Tutor End")
	public void testMuteOrUnmuteConversationByTutor() {
		logger.info("Starting of testMuteOrUnmuteConversationByTutor method");

		super.testMuteOrUnmuteConversation(tutorChatsPage);
	/*	try {
			tutorChatsPage.clickOnMenuVerticalIcon();
			
		try {
				boolean txtMuteConversation = this.tutorChatsPage.getLblMuteConversation();
				if(txtMuteConversation)
				{
					tutorChatsPage.clickOnMuteConversation();
				
					String muteConversationTutorEnd = tutorChatsPage.getMuteConversationTxt();
					Assert.assertEquals(muteConversationTutorEnd,
							expectedAssertionsProp.getProperty("toast.message.mute.conversation"));
				
					//Validating the mute conversation
					assertTrue(this.tutorChatsPage.getImgMuteIcon());	
				
				}

			}catch(Exception e)
			{
				boolean txtUnmuteConversation = this.tutorChatsPage.getLblUnmuteConversation();
				if(txtUnmuteConversation) {
					
				tutorChatsPage.clickOnUnmuteConversation();
				
				String unmuteConversationTutorEnd = tutorChatsPage.getUnmuteConversationTxt();
				Assert.assertEquals(unmuteConversationTutorEnd,
						expectedAssertionsProp.getProperty("toast.message.unmute.conversation"));
				
			}
		}

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Mute and Unmute Conversation By Tutor : " + e.getMessage());
			logger.error("Error occured while testing Mute and Unmute Conversation By Tutor", e);
		}*/

		logger.info("Ending of testMuteOrUnmuteConversationByTutor method");
	}

	@Test(priority = 11, description = "Verify Student can able to Mute Conversation for a Tutor Conversation",invocationCount=2)
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Student can able to Mute Conversation for a Tutor Conversation")
	@Story("Verify Mute and Unmute Conversation At Student End")
	public void testMuteOrUnmuteConversationByStudent() {
		logger.info("Starting of testMuteOrUnmuteConversationByStudent method");

		super.testMuteOrUnmuteConversation(studChatsPage);
		/*try {
			studChatsPage.clickOnMenuVerticalIcon();
			
		try {
				boolean txtMuteConversation = this.studChatsPage.getLblMuteConversation();
				if(txtMuteConversation)
				{
					studChatsPage.clickOnMuteConversation();
				
					String muteConversationStudentEnd = studChatsPage.getMuteConversationTxt();
					Assert.assertEquals(muteConversationStudentEnd,
							expectedAssertionsProp.getProperty("toast.message.mute.conversation"));
				
				//Validating the mute conversation
				assertTrue(this.studChatsPage.getImgMuteIcon());
				}

			}catch(Exception e){
				
				boolean txtUnmuteConversation = this.tutorChatsPage.getLblUnmuteConversation();
				if(txtUnmuteConversation) {
				
				studChatsPage.clickOnUnmuteConversation();
				
				String unmuteConversationStudentEnd = studChatsPage.getUnmuteConversationTxt();
				Assert.assertEquals(unmuteConversationStudentEnd,
						expectedAssertionsProp.getProperty("toast.message.unmute.conversation"));
			}
		}

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Mute and Unmute Conversation By Student : " + e.getMessage());
			logger.error("Error occured while testing Mute and Unmute Conversation By Student", e);
		}
*/
		logger.info("Ending of testMuteOrUnmuteConversationByStudent method");
	}
	
	@Test(priority = 12, description = "Verify Tutor can able to TurnOffOnReplies for a Student Conversation",invocationCount=2)
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Tutor can able to TurnOffOnReplies for a Student Conversation")
	@Story("Verify TurnOffOnReplies")
	public void testTurnOffOnRepliesByTutor() {
		logger.info("Starting of testTurnOffOnRepliesByTutor method");
		
		super.testTurnOffOnReplies(tutorChatsPage,studChatsPage);

	/*	try {
			tutorChatsPage.clickOnMenuVerticalIcon();
			
			try {
					boolean imgTurnOffReplies = this.tutorChatsPage.getImgTurnOfReplies();
					if(imgTurnOffReplies)
					{
						tutorChatsPage.clickOnTurnOffReplies();	
						
						String turnOffReplies = tutorChatsPage.getTurnedOffRepliesTxt();
						Assert.assertEquals(turnOffReplies,
							expectedAssertionsProp.getProperty("toast.message.replies.turnedOff"));
							
						// Assertion for label Chats in Home Page
						String lblInfoTutorEnd = tutorChatsPage.getTurnedOffRepliesInfoTxt();
						Assert.assertEquals(lblInfoTutorEnd, expectedAssertionsProp.getProperty(Constants.TURN_OFF_REPLIES_INFO_TXT));
						
						// Assertion for label Chats in Home Page
						String lblInfoStudentEnd =studChatsPage.getTurnedOffRepliesInfoTxt();
						Assert.assertEquals(lblInfoStudentEnd, expectedAssertionsProp.getProperty(Constants.VALIDATE_TURN_OFF_REPLIES));
					
					}

				}catch(Exception e){
					
					boolean imgTurnOnReplies = this.tutorChatsPage.getImgTurnOnReplies();
					if(imgTurnOnReplies) {
					
						tutorChatsPage.clickOnTurnOnReplies();
						
						String turnOnReplies = tutorChatsPage.getTurnedOnRepliesTxt();
						Assert.assertEquals(turnOnReplies,
								expectedAssertionsProp.getProperty("toast.message.replies.turnedOn"));
						
						studChatsPage.clickOnWriteSomeThingHereLabel(testDataProp.getProperty(Constants.SEND_MESSAGE));
				}
			}
		} catch (Exception e) {
			Assert.fail("Exception occured while testing TurnOffOnReplies By Tutor: " + e.getMessage());
			logger.error("Error occured while testing TurnOffOnReplies By Tutor", e);
		}
*/
		logger.info("Ending of testTurnOffOnRepliesByTutor method");
	}

	@Test(priority = 13, description = "Verify Report Conversation in  Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Report Conversation in  Chat Page")
	@Story("Verify Report Conversation")
	public void testReportConversationByTutorAndStudent() {
		logger.info("Starting of testReportConversationByTutorAndStudent method");
		
		super.testReportConversation(tutorChatsPage);
		
		super.testReportConversation(studChatsPage);


	/*	try {
			tutorChatsPage.clickOnMenuVerticalIcon();
			tutorChatsPage.clickOnReportConversation();
			
			assertTrue(this.tutorChatsPage.getLblRepportHeaderName());			
			
			tutorChatsPage.clickOnAbusiveContentCheckBox();
			tutorChatsPage.clickOnSubmitButton();
			
			String reportConversationTutorEnd = tutorChatsPage.getReportConversationTxt();
			Assert.assertEquals(reportConversationTutorEnd,
					expectedAssertionsProp.getProperty("toast.message.report.conversation"));
			
			studChatsPage.clickOnMenuVerticalIcon();
			studChatsPage.clickOnReportConversation();
			
			assertTrue(this.studChatsPage.getLblRepportHeaderName());	
			
			studChatsPage.clickOnAbusiveContentCheckBox();
			studChatsPage.clickOnSubmitButton();
			
			String reportConversationStudentEnd= studChatsPage.getReportConversationTxt();
			Assert.assertEquals(reportConversationStudentEnd,
					expectedAssertionsProp.getProperty("toast.message.report.conversation"));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Report Conversation By Tutor and Student : " + e.getMessage());
			logger.error("Error occured while testing Repor Conversation By Tutor and Student", e);
		}
*/
		logger.info("Ending of testReportConversationByTutorAndStudent method");
	}

	@Test(priority = 14, description = "Verify Clear Conversation in  Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Clear Conversation in Chat Page.")
	@Story(" Verify Clear Conversation")
	public void testClearConversationByTutorAndStudent() {
		logger.info("Starting of testClearConversationByTutorAndStudent method");
		
		super.testClearConversation(tutorChatsPage);
		super.testClearConversation(studChatsPage);
		

	/*	try {
			tutorChatsPage.clickOnMenuVerticalIcon();
			tutorChatsPage.clickOnClearConversation();
			
			String clearConversationTutorEnd = tutorChatsPage.getClearConversationTxt();
			Assert.assertEquals(clearConversationTutorEnd,
					expectedAssertionsProp.getProperty("toast.message.clear.conversation"));
			
			assertTrue(this.tutorChatsPage.getImgHello());			

			studChatsPage.clickOnMenuVerticalIcon();
			studChatsPage.clickOnClearConversation();
			
			String clearConversationStudentyEnd = studChatsPage.getClearConversationTxt();
			Assert.assertEquals(clearConversationStudentyEnd,
					expectedAssertionsProp.getProperty("toast.message.clear.conversation"));
			
			assertTrue(this.tutorChatsPage.getImgHello());			

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Clear Conversation By Tutor and Student : " + e.getMessage());
			logger.error("Error occured while testing Clear Conversation  By Tutor and Studen", e);
		}*/

		logger.info("Ending of testClearConversationByTutorAndStudent method");
	}
	
	@Test(priority = 15, description = "Verify Tutor can able to copy a message in a chat body")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to copy a message in a chat body")
	@Story("Verify Copy Message")
	public void testCopyMessageByTutor() {
		logger.info("Starting of testCopyMessageByTutor method");

		try {
		
			super.testCopyMessage(tutorChatsPage);
			super.testCopyMessage(studChatsPage);
		
			/*tutorChatsPage.clickOnWriteSomeThingHereLabel(testDataProp.getProperty(Constants.SEND_MESSAGE));
			tutorChatsPage.clickOnDropDownButton();
			tutorChatsPage.clickOnCopyMessage();
		
			String copyMessageTutorEnd = tutorChatsPage.getCopyMessageTxt();
			Assert.assertEquals(copyMessageTutorEnd,
					expectedAssertionsProp.getProperty("toast.message.copy.message"));
			
			// Assertion for Sent message
		//	assertTrue(this.tutorChatsPage.getSendMessageTxt());
						
			tutorChatsPage.clickOnWriteSomeThingHereLabel(testDataProp.getProperty(Constants.SEND_MESSAGE));
			tutorChatsPage.clickOnDropDownButton();
			tutorChatsPage.clickOnCopyMessage();
					
			String copyMessageStudentEnd = tutorChatsPage.getCopyMessageTxt();
			Assert.assertEquals(copyMessageStudentEnd,
					expectedAssertionsProp.getProperty("toast.message.copy.message"));
						
			// Assertion for Sent message
		//	assertTrue(this.tutorChatsPage.getSendMessageTxt());*/

		} catch (Exception e) {
			logger.error("Error occured while testing Copy Message By Tutor", e);
		}

		logger.info("Ending of testCopyMessageByTutor method");
	}

	@Test(priority = 16, description = "Verify Tutor can able to delete single message in a chat body")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to delete single message in a chat body")
	@Story("Verify Delete Single Message")
	public void testDeleteSingleMessageByTutor() {
		logger.info("Starting of testDeleteSingleMessageByTutor method");
		
		super.testDeleteSingleMessage(tutorChatsPage);
		super.testDeleteSingleMessage(studChatsPage);
	

	/*	try {
			tutorChatsPage.clickOnDropDownButton();
			tutorChatsPage.clickOnDeleteMessage();

			String deleteSingleMessage = tutorChatsPage.getDeleteMessageTxt();
			Assert.assertEquals(deleteSingleMessage,
					expectedAssertionsProp.getProperty("toast.message.delete.message"));

		

		} catch (Exception e) {
			logger.error("Error occured while testing Delete Single Message", e);
		}
*/
		logger.info("Ending of testDeleteSingleMessageByTutor method");
	}
	

	@Test(priority = 17, description = "Verify Tutor can able to Delete Conversation")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Tutor can able to Delete Conversation")
	@Story("Verify Delete Conversation.")
	public void testDeleteConversationByTutor() {
		logger.info("Starting of testDeleteConversationByTutor method");

		try {
			
			super.testDeleteConversation(tutorChatsPage);
			//super.validateStudentDeleteConversation(studChatsPage);
			/*tutorChatsPage.clickOnMenuVerticalIcon();
			tutorChatsPage.clickOnDeleteConversation();
			
			String deleteConversation = tutorChatsPage.getDeleteConversationTxt();
			Assert.assertEquals(deleteConversation,
					expectedAssertionsProp.getProperty("toast.message.delete.conversation"));
			
			//tutorChatsPage.clickOnSearchRecipients(testDataProp.getProperty(Constants.SEARCH_FOR_STUDENT_RECEPIENT));
			
			//Not working in the site in progress of assertion
			
			// Validating the Deleted Conversation
			//assertTrue(this.tutorChatsPage.getNoConversationTxt());*/

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Delete Conversation By Tutor : " + e.getMessage());
			logger.error("Error occured while Delete Conversation By Tutor", e);
		}

		logger.info("Ending of testDeleteConversationByTutor method");
	}
	
	@AfterClass
	public void quitDriver() {
		logger.info("Starting of quitDriver method");

		try {
			if (tutorDriver != null && studentDriver != null) {
				Thread.sleep(5000);
				this.loginPage.clickOnLogOut();
				this.quitDriver(WEB_DRIVER.TUTOR_DRIVER_TEST);
				this.quitDriver(WEB_DRIVER.STUDENT_ONE_DRIVER_TEST);
				logger.info("Driver quit successfully");
			}
		} catch (Exception ex) {
			logger.error(ex.getMessage());
		}

		logger.info("Ending of quitDriver method");
	}
}
