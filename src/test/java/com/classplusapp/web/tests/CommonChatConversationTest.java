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
		String lblChatsTab= chatsPage.getLblChatsTabTxt();
		Assert.assertEquals(lblChatsTab, expectedAssertionsProp.getProperty(LABEL_CHATS));

		chatsPage.clickOnChatsTab();

		// Assertion for Chats Txt
		String lblChats = chatsPage.getLblChatsTxt();
		Assert.assertEquals(lblChats, expectedAssertionsProp.getProperty(LABEL_CHATS));

		logger.info("Ending of testChatsTab method");
	}

	public void testStartConversation(ChatsPage tutorChatsPage,TutorConversationPage tutorConversationPage) {
		logger.info("Starting of testStartConversation method");

		// Assertion for ImgMoreOption
		assertTrue(tutorChatsPage.getImgMoreOptions());
		tutorChatsPage.clickOnImgMoreOptions();

		// Assertion for Start a convdersation label
		assertTrue(tutorConversationPage.getStartConversationTxt());
		tutorConversationPage.clickOnStartConversation();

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
	
	public void testSelectStudentInFilters(ChatsPage tutorChatsPage) {
		logger.info("Starting of testSelectStudentInFilters method");

		// Assertion for Students label
		String LblStudents = tutorChatsPage.getLblStudentsTxt();
		Assert.assertEquals(LblStudents, expectedAssertionsProp.getProperty(LABEL_STUDENTS_TXT));

		tutorChatsPage.clickOnStudentRecipient();
		
		// Assertion for Button presence
		assertTrue(tutorChatsPage.getBtnApply());
		tutorChatsPage.clickOnApplyButton();

		// Assertion for SelectRecipients
		String lblSelectRecipients = tutorChatsPage.getLblSelectRecipientsTxt();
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
	
	public void testSearchRecepientForStudent(ChatsPage tutorChatsPage) {
		logger.info("Starting of testSearchRecepientForStudent method");

		// Assertion for SenderName
		assertTrue(tutorChatsPage.getTxtSearchBar());
		
		tutorChatsPage.clickOnSearchRecipients(testDataProp.getProperty(Constants.SEARCH_FOR_STUDENT_RECEPIENT));
		
		// Assertion for Students label
		String LblFacultyTxt = tutorChatsPage.getStudentName();
		Assert.assertEquals(LblFacultyTxt, expectedAssertionsProp.getProperty(LABEL_STUDENT1_NAME_TXT));
		
		logger.info("Ending of testSearchRecepientForStudent method");
	}
	
	public void testSearchRecepientForFaculty(ChatsPage tutorChatsPage) {
		logger.info("Starting of testSearchRecepientForFaculty method");

		// Assertion for SenderName
		assertTrue(tutorChatsPage.getTxtSearchBar());
				
		tutorChatsPage.clickOnSearchRecipients(testDataProp.getProperty(Constants.SEARCH_FOR_FACULTY_RECEPIENT));
		
		// Assertion for Students label
		String LblFacultyTxt = tutorChatsPage.getFacultyName();
		Assert.assertEquals(LblFacultyTxt, expectedAssertionsProp.getProperty(LABEL_FACULTY_NAME_TXT));
	
		logger.info("Ending of testSearchRecepientForFaculty method");
	}
	
	public void testSearchRecepientForTutor(ChatsPage tutorChatsPage) {
		logger.info("Starting of testSearchRecepientForTutor method");

		// Assertion for SenderName
		assertTrue(tutorChatsPage.getTxtSearchBar());
				
		tutorChatsPage.clickOnSearchRecipients(testDataProp.getProperty(Constants.SEARCH_FOR_TUTOR_RECEPIENT));
		
		// Assertion for Students label
		String LblTutorName = tutorChatsPage.getTutorName();
		Assert.assertEquals(LblTutorName, expectedAssertionsProp.getProperty(Constants.SEARCH_FOR_TUTOR_RECEPIENT));
	
		logger.info("Ending of testSearchRecepientForTutor method");
	}
	
	
	public void testSelectStudentRecepient(ChatsPage tutorChatsPage,TutorConversationPage tutorConversationPage) {
		logger.info("Starting of testSelectStudentRecepient method");

		tutorConversationPage.clickOnStudentRecipient(testDataProp.getProperty(Constants.STUDENT_RECEPIENT));

		// Assertion for Students label
		String LblStudentHeaderName = tutorChatsPage.getStudentHeaderNameTxt();
		Assert.assertEquals(LblStudentHeaderName, expectedAssertionsProp.getProperty(LABEL_STUDENT1_NAME_TXT));
	
		logger.info("Ending of testSelectStudentRecepient method");
	}
	
	public void testSelectFacultyRecepient(ChatsPage tutorChatsPage,TutorConversationPage tutorConversationPage) {
		logger.info("Starting of testSelectFacultyRecepient method");

		tutorConversationPage.clickOnFacultyRecipient(testDataProp.getProperty(Constants.FACULTY_RECEPIENT));
		
		// Assertion for Students label
		String LblFacultyHeaderName = tutorChatsPage.getFacultyHeaderNameTxt();
		Assert.assertEquals(LblFacultyHeaderName, expectedAssertionsProp.getProperty(LABEL_FACULTY_NAME_TXT));
	
		logger.info("Ending of testSelectFacultyRecepient method");
	}
	
	public void testSelectTutorRecepient(ChatsPage tutorChatsPage) {
		logger.info("Starting of testSelectTutorRecepient method");

		tutorChatsPage.clickOnRecipients(testDataProp.getProperty(Constants.SEARCH_FOR_TUTOR_RECEPIENT));
		
		// Assertion for Students label
		String LblFacultyHeaderName = tutorChatsPage.getTutorName();
		Assert.assertEquals(LblFacultyHeaderName, expectedAssertionsProp.getProperty(SEARCH_FOR_TUTOR_RECEPIENT));
	
		logger.info("Ending of testSelectTutorRecepient method");
	}

	public void testSendMessage(ChatsPage tutorChatsPage) {
		logger.info("Starting of testSendMessage method");

			//Assertipon for chat box
			assertTrue(tutorChatsPage.getWriteSomethingHereTxt());

			tutorChatsPage.clickOnWriteSomeThingHereLabel(testDataProp.getProperty(Constants.SEND_MESSAGE));
			tutorChatsPage.clickOnSendButton();

		logger.info("Ending of testSendMessage method");
	}
	
	public void testValidateSendMessage(ChatsPage stuChatsPage) {
		logger.info("Starting of testValidateSendMessage method");
			
			String sentMessageTxt = stuChatsPage.getSendMessageTxt();
			Assert.assertEquals(sentMessageTxt, expectedAssertionsProp.getProperty(Constants.SEND_MESSAGE));

		logger.info("Ending of testValidateSendMessage method");
	}
	
}
