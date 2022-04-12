package com.classplusapp.web.tests;

import static com.classplusapp.chat.util.Constants.*;
import static org.testng.Assert.assertTrue;

import org.apache.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.classplusapp.chat.util.Constants;
import com.classplusapp.web.pages.ChatsPage;
import com.classplusapp.web.pages.tutor.TutorConversationPage;

import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;


public class CommonChatConversationTest extends BaseClassplusAutomationTest {

	private static final Logger logger = Logger.getLogger(CommonChatConversationTest.class.getName());

	public void testChatsTab(ChatsPage chatsPage) {
		logger.info("Starting of testChatsTab method");

		// Assertion for Chats Tab
		String lblChatsTab= chatsPage.getChatsTabTxt();
		Assert.assertEquals(lblChatsTab, expectedAssertionsProp.getProperty(LABEL_CHATS));

		chatsPage.clickOnChatsTab();

		// Assertion for Chats Txt
		String lblChats = chatsPage.getLblChatsTxt();
		Assert.assertEquals(lblChats, expectedAssertionsProp.getProperty(LABEL_CHATS));
		
		// Assertion for ImgMoreOption
		assertTrue(chatsPage.getImgMoreOptions());		
		
		// Assertion for SenderName
		assertTrue(chatsPage.getTxtSearchBar());

		// Assertion for Label Messages
		String lblMessages = chatsPage.getMessageTxt();
		Assert.assertEquals(lblMessages, expectedAssertionsProp.getProperty(LABEL_MESSAGES));
				
		logger.info("Ending of testChatsTab method");
	}
	
	public void testStartConversation(ChatsPage tutorChatsPage) {
		logger.info("Starting of testStartConversation method");

		// Assertion for ImgMoreOption
		assertTrue(tutorChatsPage.getImgMoreOptions());
		tutorChatsPage.clickOnImgMoreOptions();

		// Assertion for Start a convdersation label
		assertTrue(tutorChatsPage.getStartConversationTxt());
		tutorChatsPage.clickOnStartConversation();

		// Assertion for SelectRecipients
		String lblSelectRecipients = tutorChatsPage.getLblSelectRecipientsTxt();
		Assert.assertEquals(lblSelectRecipients, expectedAssertionsProp.getProperty(LABEL_SELECT_RECIPIENT));

		logger.info("Ending of testStartConversation method");
	}
	
	public void testFilters(ChatsPage tutorChatsPage) {
		logger.info("Starting of testFilters method");

		// Assertion for ImgFilter
		assertTrue(tutorChatsPage.getImgFilters());

		tutorChatsPage.clickOnFilters();

		// Assertion for Filters label
		String LblFilters = tutorChatsPage.getLblFiltersTxt();
		Assert.assertEquals(LblFilters, expectedAssertionsProp.getProperty(LABEL_FILTERS));

		logger.info("Ending of testFilters method");
	}
	
	public void testSelectStudentInFilters(ChatsPage studentChatsPage) {
		logger.info("Starting of testSelectStudentInFilters method");

		// Assertion for Students label
		String LblStudents = studentChatsPage.getLblStudentsTxt();
		Assert.assertEquals(LblStudents, expectedAssertionsProp.getProperty(LABEL_STUDENTS_TXT));

		studentChatsPage.clickOnStudentRecipient();
		
		// Assertion for Button presence
		assertTrue(studentChatsPage.getBtnApply());
		studentChatsPage.clickOnApplyButton();

		// Assertion for SelectRecipients
		String lblSelectRecipients = studentChatsPage.getLblSelectRecipientsTxt();
		Assert.assertEquals(lblSelectRecipients, expectedAssertionsProp.getProperty(LABEL_SELECT_RECIPIENT));

		logger.info("Ending of testSelectStudentInFilters method");
	}
	
	public void testSelectFacultyInFilters(ChatsPage facultyChatsPage) {
		logger.info("Starting of testSelectFacultyInFilters method");

		// Assertion for Students label
		String LblFacultyTxt = facultyChatsPage.getLblFacultyTxt();
		Assert.assertEquals(LblFacultyTxt, expectedAssertionsProp.getProperty(LABEL_FACULTY_TXT));

		facultyChatsPage.clickOnFacultyRecipient();
		
		// Assertion for Button presence
		assertTrue(facultyChatsPage.getBtnApply());
		facultyChatsPage.clickOnApplyButton();

		// Assertion for SelectRecipients
		String lblSelectRecipients = facultyChatsPage.getLblSelectRecipientsTxt();
		Assert.assertEquals(lblSelectRecipients, expectedAssertionsProp.getProperty(LABEL_SELECT_RECIPIENT));

		logger.info("Ending of testSelectFacultyInFilters method");
	}
	
	public void testSelectParentInFilters(ChatsPage parChatsPage) {
		logger.info("Starting of testSelectFacultyInFilters method");

		// Assertion for Students label
		String LblParentTxt = parChatsPage.getLblParentTxt();
		Assert.assertEquals(LblParentTxt, expectedAssertionsProp.getProperty(LABEL_PARENTS_TXT));
		
		parChatsPage.clickOnParentRecipient();
		
		// Assertion for Button presence
		assertTrue(parChatsPage.getBtnApply());
		parChatsPage.clickOnApplyButton();

		// Assertion for SelectRecipients
		String lblSelectRecipients = parChatsPage.getLblSelectRecipientsTxt();
		Assert.assertEquals(lblSelectRecipients, expectedAssertionsProp.getProperty(LABEL_SELECT_RECIPIENT));
		
		logger.info("Ending of testSelectFacultyInFilters method");
	}
	
	public void testSearchRecepientForStudent(ChatsPage tutorChatsPage) {
		logger.info("Starting of testSearchRecepientForStudent method");

		// Assertion for SenderName
		assertTrue(tutorChatsPage.getTxtSearchBar());
		
		tutorChatsPage.clickOnSearchRecipients(testDataProp.getProperty(SEARCH_FOR_STUDENT_RECEPIENT));
		
		// Assertion for Students label
		String LblStudentTxt = tutorChatsPage.getStudentName(expectedAssertionsProp.getProperty(LABEL_STUDENT1_NAME_TXT));
		Assert.assertEquals(LblStudentTxt, expectedAssertionsProp.getProperty(LABEL_STUDENT1_NAME_TXT));
		
		logger.info("Ending of testSearchRecepientForStudent method");
	}
	
	public void testSearchRecepientForFaculty(ChatsPage tutorChatsPage) {
		logger.info("Starting of testSearchRecepientForFaculty method");

		// Assertion for SenderName
		assertTrue(tutorChatsPage.getTxtSearchBar());
				
		tutorChatsPage.clickOnSearchRecipients(testDataProp.getProperty(SEARCH_FOR_FACULTY_RECEPIENT));
		
		// Assertion for Students label
		String LblFacultyTxt = tutorChatsPage.getFacultyName();
		Assert.assertEquals(LblFacultyTxt, expectedAssertionsProp.getProperty(LABEL_FACULTY_NAME_TXT));
	
		logger.info("Ending of testSearchRecepientForFaculty method");
	}
	
	public void testSearchRecepientForFacultyTwo(ChatsPage tutorChatsPage) {
		logger.info("Starting of testSearchRecepientForFaculty method");

		// Assertion for SenderName
		assertTrue(tutorChatsPage.getTxtSearchBar());
				
		tutorChatsPage.clickOnSearchRecipients(testDataProp.getProperty(SEARCH_FOR_FACULTY_TWO_RECEPIENT));
		
		// Assertion for Students label
	/*	String LblFacultyTxt = tutorChatsPage.getFacultyTwoName();
		Assert.assertEquals(LblFacultyTxt, expectedAssertionsProp.getProperty(LABEL_FACULTY_TWO_TXT));*/
	
		logger.info("Ending of testSearchRecepientForFaculty method");
	}
	
	
	public void testSearchRecepientForTutor(ChatsPage chatsPage) {
		logger.info("Starting of testSearchRecepientForTutor method");

		// Assertion for SenderName
		assertTrue(chatsPage.getTxtSearchBar());
				
		chatsPage.clickOnSearchRecipients(testDataProp.getProperty(SEARCH_FOR_TUTOR_RECEPIENT));
		
		// Assertion for Students label
		String LblTutorName = chatsPage.getTutorName();
		Assert.assertEquals(LblTutorName, expectedAssertionsProp.getProperty(SEARCH_FOR_TUTOR_RECEPIENT));
	
		logger.info("Ending of testSearchRecepientForTutor method");
	}
	
	public void testSearchRecepientForParent(ChatsPage tutorChatsPage) {
		logger.info("Starting of testSearchRecepientForTutor method");

		// Assertion for SenderName
		assertTrue(tutorChatsPage.getTxtSearchBar());
				
		tutorChatsPage.clickOnSearchRecipients(testDataProp.getProperty(SEARCH_FOR_PARENT_RECEPIENT));
		
		// Assertion for Students label
		String LblParentName = tutorChatsPage.getParentName();
		Assert.assertEquals(LblParentName, expectedAssertionsProp.getProperty(LABEL_PARENT_NAME_TXT));
	
		logger.info("Ending of testSearchRecepientForTutor method");
	}
	
	public void testSelectStudentRecepient(ChatsPage tutorChatsPage,TutorConversationPage tutorConversationPage) {
		logger.info("Starting of testSelectStudentRecepient method");

		tutorConversationPage.clickOnStudentRecipient(testDataProp.getProperty(STUDENT_RECEPIENT));

		// Assertion for Students label
		String LblStudentHeaderName = tutorChatsPage.getStudentHeaderNameTxt();
		Assert.assertEquals(LblStudentHeaderName, expectedAssertionsProp.getProperty(LABEL_STUDENT1_NAME_TXT));
	
		logger.info("Ending of testSelectStudentRecepient method");
	}
	
	public void testSelectFacultyRecepient(ChatsPage tutorChatsPage) {
		logger.info("Starting of testSelectFacultyRecepient method");

		tutorChatsPage.clickOnFacultyRecipient(testDataProp.getProperty(FACULTY_RECEPIENT));
		
		// Assertion for Students label
		String LblFacultyHeaderName = tutorChatsPage.getHeaderName();
		Assert.assertEquals(LblFacultyHeaderName, expectedAssertionsProp.getProperty(LABEL_FACULTY_NAME_TXT));
	
		logger.info("Ending of testSelectFacultyRecepient method");
	}
	
	public void testSelectFacultyTwoRecepient(ChatsPage tutorChatsPage) {
		logger.info("Starting of testSelectFacultyTwoRecepient method");

		tutorChatsPage.clickOnFacultyTwoRecipient(testDataProp.getProperty(FACULTY_TWO_RECEPIENT));
		
		// Assertion for Faculty label
		String LblFacultyHeaderName = tutorChatsPage.getHeaderName();
		Assert.assertEquals(LblFacultyHeaderName, expectedAssertionsProp.getProperty(LABEL_FACULTY_TWO_TXT));
	
		logger.info("Ending of testSelectFacultyTwoRecepient method");
	}
	
	public void testSelectTutorRecepient(ChatsPage tutorChatsPage) {
		logger.info("Starting of testSelectTutorRecepient method");

		tutorChatsPage.clickOnRecipients(testDataProp.getProperty(SEARCH_FOR_TUTOR_RECEPIENT));
		
		// Assertion for Students label
		String LblTutorHeaderName = tutorChatsPage.getHeaderName();
		Assert.assertEquals(LblTutorHeaderName, expectedAssertionsProp.getProperty(SEARCH_FOR_TUTOR_RECEPIENT));
	
		logger.info("Ending of testSelectTutorRecepient method");
	}
	
	public void testSelectParentRecepient(ChatsPage tutorChatsPage,TutorConversationPage tutorConversationPage) {
		logger.info("Starting of testSelectTutorRecepient method");

		tutorConversationPage.clickOnParentRecipient(testDataProp.getProperty(SEARCH_FOR_PARENT_RECEPIENT));
		
		// Assertion for Students label
		String LblHeaderName = tutorChatsPage.getHeaderName();
		Assert.assertEquals(LblHeaderName, expectedAssertionsProp.getProperty(LABEL_PARENT_NAME_TXT));
	
		logger.info("Ending of testSelectTutorRecepient method");
	}

	public void testSendMessage(ChatsPage tutorChatsPage) {
		logger.info("Starting of testSendMessage method");

			//Assertipon for chat box
			assertTrue(tutorChatsPage.getWriteSomethingHereTxt());

			tutorChatsPage.clickOnWriteSomeThingHereLabel(testDataProp.getProperty(SEND_MESSAGE));
			tutorChatsPage.clickOnSendButton();

		logger.info("Ending of testSendMessage method");
	}
	
	public void testValidateSendMessage(ChatsPage stuChatsPage) {
		logger.info("Starting of testValidateSendMessage method");
			
			String sentMessageTxt = stuChatsPage.getSendMessageTxt();
			Assert.assertEquals(sentMessageTxt, expectedAssertionsProp.getProperty(SEND_MESSAGE));

		logger.info("Ending of testValidateSendMessage method");
	}
	
	public void testAddDocumentFile(ChatsPage tutorChatsPage) {
		logger.info("Starting of testAddDocumentFile method");

		try {
			tutorChatsPage.clickOnImgAttachment();
			tutorChatsPage.clickOnDocumentLabel(BASE_DIR + FILE_SEPARATOR + testDataProp.getProperty(SELECT_DOC_FILE));
			
			//Assertion for uploaded doc for tutor end
			assertTrue(tutorChatsPage.getLblAddDocument());

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Add Document File : " + e.getMessage());
			logger.error("Error occured while testing Add Document File", e);
		}
		
		logger.info("Ending of testAddDocumentFile method");
	}
	
	public void testAddImageFile(ChatsPage tutorChatsPage) {
		logger.info("Starting of testAddImageFile method");

		try {
			tutorChatsPage.clickOnImgAttachment();
			tutorChatsPage.cllickOnImageLabel(BASE_DIR + FILE_SEPARATOR + testDataProp.getProperty(SELECT_IMAGE_FILE));
			
			//Assertion for uploaded img for tutor end
			assertTrue(tutorChatsPage.getLblAddImage());
			
		} catch (Exception e) {
			Assert.fail("Exception occured while testing Add Image File  : " + e.getMessage());
			logger.error("Error occured while testing Add Image File ", e);
		}

		logger.info("Ending of testAddImageFile method");
	}
	
	
	public void testMuteOrUnmuteConversation(ChatsPage chatsPage) {
		logger.info("Starting of testMuteOrUnmuteConversation method");

		try {
			chatsPage.clickOnMenuVerticalIcon();
			
		try {
				boolean txtMuteConversation = chatsPage.getLblMuteConversation();
				if(txtMuteConversation)
				{
					chatsPage.clickOnMuteConversation();
				
					String muteConversationStudentEnd = chatsPage.getMuteConversationTxt();
					Assert.assertEquals(muteConversationStudentEnd,
							expectedAssertionsProp.getProperty("toast.message.mute.conversation"));
				
				//Validating the mute conversation
			//	assertTrue(chatsPage.getImgMuteIcon(testDataProp.getProperty(FACULTY_RECEPIENT)));
				}

			}catch(Exception e){
				
				boolean txtUnmuteConversation = chatsPage.getLblUnmuteConversation();
				if(txtUnmuteConversation) {
				
					chatsPage.clickOnUnmuteConversation();
				
				String unmuteConversationStudentEnd = chatsPage.getUnmuteConversationTxt();
				Assert.assertEquals(unmuteConversationStudentEnd,
						expectedAssertionsProp.getProperty("toast.message.unmute.conversation"));
			}
		}

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Mute and Unmute Conversation : " + e.getMessage());
			logger.error("Error occured while testing Mute and Unmute Conversation ", e);
		}

		logger.info("Ending of testMuteOrUnmuteConversation method");
	}
	
	public void testTurnOffOnReplies(ChatsPage tutorChatsPage,ChatsPage studChatsPage) {
		logger.info("Starting of testTurnOffOnReplies method");

		try {
			tutorChatsPage.clickOnMenuVerticalIcon();
			
			try {
					boolean imgTurnOffReplies = tutorChatsPage.getImgTurnOfReplies();
					if(imgTurnOffReplies)
					{
						tutorChatsPage.clickOnTurnOffReplies();	
						
						String turnOffReplies = tutorChatsPage.getTurnedOffRepliesTxt();
						Assert.assertEquals(turnOffReplies,
							expectedAssertionsProp.getProperty("toast.message.replies.turnedOff"));
							
						// Assertion for label Chats in Home Page
						String lblInfoTutorEnd = tutorChatsPage.getTurnedOffRepliesInfoTxt();
						Assert.assertEquals(lblInfoTutorEnd, expectedAssertionsProp.getProperty(TURN_OFF_REPLIES_INFO_TXT));
						
						// Assertion for label Chats in Home Page
						String lblInfoStudentEnd =studChatsPage.getTurnedOffRepliesInfoTxt();
						Assert.assertEquals(lblInfoStudentEnd, expectedAssertionsProp.getProperty(VALIDATE_TURN_OFF_REPLIES));
					
					}

				}catch(Exception e){
					
					boolean imgTurnOnReplies = tutorChatsPage.getImgTurnOnReplies();
					if(imgTurnOnReplies) {
					
						tutorChatsPage.clickOnTurnOnReplies();
						
						String turnOnReplies = tutorChatsPage.getTurnedOnRepliesTxt();
						Assert.assertEquals(turnOnReplies,
								expectedAssertionsProp.getProperty("toast.message.replies.turnedOn"));
						
						studChatsPage.clickOnWriteSomeThingHereLabel(testDataProp.getProperty(SEND_MESSAGE));
				}
			}
		} catch (Exception e) {
			Assert.fail("Exception occured while testing TurnOffOnReplies : " + e.getMessage());
			logger.error("Error occured while testing TurnOffOnReplies ", e);
		}

		logger.info("Ending of testTurnOffOnReplies method");
	}
	
	/*public void testMuteOrUnmuteConversation(ChatsPage chatsPage) {
		logger.info("Starting of testMuteOrUnmuteConversation method");

				chatsPage.clickOnMenuVerticalIcon();
				String txtMuteConversation = chatsPage.getLblMuteConversation();
				if(txtMuteConversation=="Mute")
				{
					
					chatsPage.clickOnMuteConversation();
				
					String muteConversationStudentEnd = chatsPage.getMuteConversationTxt();
					Assert.assertEquals(muteConversationStudentEnd,
							expectedAssertionsProp.getProperty("toast.message.mute.conversation"));
				
				//Validating the mute conversation
				assertTrue(chatsPage.getImgMuteIcon(testDataProp.getProperty(FACULTY_RECEPIENT)));
				}else {
					chatsPage.clickOnUnmuteConversation();
					
					String unmuteConversationStudentEnd = chatsPage.getUnmuteConversationTxt();
					Assert.assertEquals(unmuteConversationStudentEnd,
							expectedAssertionsProp.getProperty("toast.message.unmute.conversation"));
				}

		logger.info("Ending of testMuteOrUnmuteConversation method");
	}
	
	public void testTurnOffOnReplies(ChatsPage tutorChatsPage,ChatsPage studChatsPage) {
		logger.info("Starting of testTurnOffOnReplies method");
		
		tutorChatsPage.clickOnMenuVerticalIcon();
		
		try {
		
			boolean imgTurnOffReplies = tutorChatsPage.getImgTurnOfReplies();
			if(imgTurnOffReplies){
				
				tutorChatsPage.clickOnTurnOffReplies();	
						
				String turnOffReplies = tutorChatsPage.getTurnedOffRepliesTxt();
				Assert.assertEquals(turnOffReplies,
							expectedAssertionsProp.getProperty("toast.message.replies.turnedOff"));
				
				// Assertion for label Chats in Home Page
				String lblInfoTutorEnd = tutorChatsPage.getTurnedOffRepliesInfoTxt();
				Assert.assertEquals(lblInfoTutorEnd, expectedAssertionsProp.getProperty(TURN_OFF_REPLIES_INFO_TXT));
					
				// Assertion for label Chats in Home Page
				String lblInfoStudentEnd =studChatsPage.getTurnedOffRepliesInfoTxt();
				Assert.assertEquals(lblInfoStudentEnd, expectedAssertionsProp.getProperty(VALIDATE_TURN_OFF_REPLIES));
	
			}
			
		}catch(Exception e){
		
			boolean imgTurnOnReplies = tutorChatsPage.getImgTurnOnReplies();
			if(imgTurnOnReplies) {
				tutorChatsPage.clickOnTurnOnReplies();
				
				String turnOnReplies = tutorChatsPage.getTurnedOnRepliesTxt();
				Assert.assertEquals(turnOnReplies,
						expectedAssertionsProp.getProperty("toast.message.replies.turnedOn"));
				
				studChatsPage.clickOnWriteSomeThingHereLabel(testDataProp.getProperty(SEND_MESSAGE));
			}	
					
		}	
			
		logger.info("Ending of testTurnOffOnReplies method");
	}
*/
	public void testReportConversation(ChatsPage tutorChatsPage) {
		logger.info("Starting of testReportConversation method");

		try {
			tutorChatsPage.clickOnMenuVerticalIcon();
			tutorChatsPage.clickOnReportConversation();
			
			assertTrue(tutorChatsPage.getLblRepportHeaderName());	//naming convention		
			
			tutorChatsPage.clickOnAbusiveContentCheckBox();
			tutorChatsPage.clickOnSubmitButton();
			
			String reportConversationTutorEnd = tutorChatsPage.getReportConversationTxt();
			Assert.assertEquals(reportConversationTutorEnd,
					expectedAssertionsProp.getProperty("toast.message.report.conversation"));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Report Conversation By Tutor and Student : " + e.getMessage());
			logger.error("Error occured while testing Repor Conversation By Tutor and Student", e);
		}

		logger.info("Ending of testReportConversation method");
	}
	
	public void testClearConversation(ChatsPage chatsPage) {
		logger.info("Starting of testClearConversation method");

		try {
			chatsPage.clickOnMenuVerticalIcon();
			chatsPage.clickOnClearConversation();
			
			String clearConversationTutorEnd = chatsPage.getClearConversationTxt();
			Assert.assertEquals(clearConversationTutorEnd,
					expectedAssertionsProp.getProperty("toast.message.clear.conversation"));
			
			assertTrue(chatsPage.getImgHello());				

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Clear Conversation By Tutor and Student : " + e.getMessage());
			logger.error("Error occured while testing Clear Conversation  By Tutor and Studen", e);
		}

		logger.info("Ending of testClearConversation method");
	}
	
	
	public void testCopyMessage(ChatsPage chatsPage) {
		logger.info("Starting of testCopyMessageByTutor method");

		try {
			chatsPage.clickOnWriteSomeThingHereLabel(testDataProp.getProperty(SEND_MESSAGE));
			chatsPage.clickOnSendButton();
			
			chatsPage.clickOnDropDownButton();
			chatsPage.clickOnCopyMessage();
		
			String copyMessageTutorEnd = chatsPage.getCopyMessageTxt();
			Assert.assertEquals(copyMessageTutorEnd,
					expectedAssertionsProp.getProperty("toast.message.copy.message"));//constants declaration
			
			chatsPage.clickOnWriteSomeThingHereLabel(testDataProp.getProperty(SEND_MESSAGE));
			
			String sentMessageTxt = chatsPage.getSendMessageTxt();
			Assert.assertEquals(sentMessageTxt, expectedAssertionsProp.getProperty(SEND_MESSAGE));// import constants class as static
		
		} catch (Exception e) {
			logger.error("Error occured while testing Copy Message By Tutor", e);
		}

		logger.info("Ending of testCopyMessageByTutor method");
	}

	public void testDeleteSingleMessage(ChatsPage chatsPage) {
		logger.info("Starting of testDeleteSingleMessageByTutor method");

		try {
			chatsPage.clickOnDropDownButton();
			chatsPage.clickOnDeleteMessage();

			String deleteSingleMessage = chatsPage.getDeleteMessageTxt();
			Assert.assertEquals(deleteSingleMessage,
					expectedAssertionsProp.getProperty("toast.message.delete.message"));

		} catch (Exception e) {
			logger.error("Error occured while testing Delete Single Message", e);
		}

		logger.info("Ending of testDeleteSingleMessageByTutor method");
	}
	
	public void testDeleteConversation(ChatsPage chatsPage) {
		logger.info("Starting of testDeleteConversationByTutor method");

		try {
			chatsPage.clickOnMenuVerticalIcon();
			chatsPage.clickOnDeleteConversation();
			
			String deleteConversation = chatsPage.getDeleteConversationTxt();
			Assert.assertEquals(deleteConversation,
					expectedAssertionsProp.getProperty("toast.message.delete.conversation"));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Delete Conversation By Tutor : " + e.getMessage());
			logger.error("Error occured while Delete Conversation By Tutor", e);
		}

		logger.info("Ending of testDeleteConversationByTutor method");
	}
	
	public void testSearchRecepient(ChatsPage chatsPage) {
		logger.info("Starting of testDeleteConversationByTutor method");

		try {
			chatsPage.clickOnSearchRecipients(testDataProp.getProperty(Constants.SEARCH_FOR_FACULTY_RECEPIENT));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Delete Conversation By Tutor : " + e.getMessage());
			logger.error("Error occured while Delete Conversation By Tutor", e);
		}

		logger.info("Ending of testDeleteConversationByTutor method");
	}
	
	public void testCreateNewGroupChat(ChatsPage chatsPage,TutorConversationPage tutorConversationPage) {
		logger.info("Starting of testCreateNewGroupChat method");

		try {
			// Assertion for New Group Chat label
			assertTrue(chatsPage.getNewGroupChatTxt());

			chatsPage.clickOnNewGroupChat();

			// Assertion for AddRecipients
			String lblAddRecipients = chatsPage.getAddRecipientsTxt();
			Assert.assertEquals(lblAddRecipients, expectedAssertionsProp.getProperty(LABEL_ADD_RECIPIENT));
			
	
			//Add Participants and Asserted whether added the participants or not
			chatsPage.clickOnSearchRecipients(testDataProp.getProperty(Constants.SEARCH_FOR_STUDENT_RECEPIENT));
			tutorConversationPage.clickOnStudentRecipient(testDataProp.getProperty(Constants.STUDENT_RECEPIENT));
			
			assertTrue(tutorConversationPage.getStudentSenderNameTxt());
			
			chatsPage.clickOnClearQuery();
			
			chatsPage.clickOnSearchRecipients(testDataProp.getProperty(Constants.SEARCH_FOR_FACULTY_RECEPIENT));
			chatsPage.clickOnFacultyRecipient(testDataProp.getProperty(Constants.FACULTY_RECEPIENT));
			
			assertTrue(tutorConversationPage.getFacultySenderNameTxt());
			
			chatsPage.clickOnClearQuery();
			
			chatsPage.clickOnSearchRecipients(testDataProp.getProperty(Constants.SEARCH_FOR_PARENT_RECEPIENT));
			tutorConversationPage.clickOnParentRecipient(testDataProp.getProperty(Constants.PARENT_RECEPIENT));
			
			assertTrue(tutorConversationPage.getParentSenderNameTxt());
			
			//set the group name and able to create group and asserted it
			assertTrue(chatsPage.getGroupNameTxt());
			
			chatsPage.setGroupName(testDataProp.getProperty(Constants.TUTOR_CREATED_GROUP_NAME));
			
			assertTrue(chatsPage.getCreateGroupButton());
			
			chatsPage.clickOnCreateGroupButton();
			
			// Assertion for Group creation toast
			String msgGroupCreated = chatsPage.getGroupCreatedTxt();
			Assert.assertEquals(msgGroupCreated, expectedAssertionsProp.getProperty(GROUP_CREATED_TXT));
			
			// Assertion for Updated group name
		/*	String lblgroupName = tutorChatsPage.getGroupName();
			Assert.assertEquals(lblgroupName,
					expectedAssertionsProp.getProperty(Constants.TUTOR_CREATED_GROUP_NAME));*/
			
		} catch (Exception e) {
			Assert.fail("Exception occured while testing New group chat: " + e.getMessage());
			logger.error("Error occured while testing New group chat", e);
		}

		logger.info("Ending of testCreateNewGroupChat method");
	}
	
	public void testViewAndEditGroupInformation(ChatsPage chatsPage) {
		logger.info("Starting of testViewAndEditGroupInformation method");

		try {
				
			chatsPage.clickOnMenuVerticalIcon();
			chatsPage.clickOnGroupInformation();
			
			assertTrue(chatsPage.getGroupNameTxt());
			
			chatsPage.clickOnClearQueryInGroupInformation();
			
			chatsPage.setGroupName(testDataProp.getProperty(Constants.TUTOR_CREATED_UPDATED_GROUP_NAME));
			
			assertTrue(chatsPage.getCreateGroupButton());
			
			chatsPage.clickOnCreateGroupButton();
			
			String updateGroupName = chatsPage.getUpdatedGroupNameTxt();
			Assert.assertEquals(updateGroupName,
					expectedAssertionsProp.getProperty("toast.message.updated.group.name"));
			
			// Assertion for Updated group name
			String updatedGroupName = chatsPage.getGroupName();
			Assert.assertEquals(updatedGroupName,
					expectedAssertionsProp.getProperty("updated.group.name"));
			
		} catch (Exception e) {
			Assert.fail("Exception occured while testing View and Edit Group Information: " + e.getMessage());
			logger.error("Error occured while testing View and Edit Group Information:", e);
		}

		logger.info("Ending of testViewAndEditGroupInformation method");
	}
	
	public void validateStudentDeleteConversation(ChatsPage chatsPage) {
		chatsPage.clickOnSearchRecipients(testDataProp.getProperty(SEARCH_FOR_STUDENT_RECEPIENT));
		
		//Not working in the site in progress of assertion
		
		// Validating the Deleted Conversation
		assertTrue(chatsPage.getNoConversationTxt());
	}
	
	public void validateFacultyDeleteConversation(ChatsPage chatsPage) 	{
		chatsPage.clickOnSearchRecipients(testDataProp.getProperty(SEARCH_FOR_FACULTY_RECEPIENT));
		
		//Not working in the site in progress of assertion
		
		// Validating the Deleted Conversation
		assertTrue(chatsPage.getNoConversationTxt());
	}
	
	public void validateParentyDeleteConversation(ChatsPage chatsPage) {
		chatsPage.clickOnSearchRecipients(testDataProp.getProperty(SEARCH_FOR_PARENT_RECEPIENT));
		
		//Not working in the site in progress of assertion
		
		// Validating the Deleted Conversation
		assertTrue(chatsPage.getNoConversationTxt());
	}
}
