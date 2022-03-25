package com.classplusapp.web.pages.tutor;

import java.awt.Robot;
import java.util.List;

import org.apache.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.classplusapp.web.pages.BaseClassplusAutomationPage;

public class TutorConversationPage extends BaseClassplusAutomationPage {

	@FindBy(xpath = "//li[text()='Start a conversation']")
	private WebElement lblStartConversation;
	
	@FindBy(xpath = "//li[text()='New group chat']")
	private WebElement lblNewGroupChat;

	@FindBy(xpath = "//div[text()='Rupa'] ")  
	private WebElement lblStudentSenderName;
	
	@FindBy(xpath = "//div[text()='Vijaya'] ") 
	private WebElement lblFacultySenderName;
	
	@FindBy(xpath = "//div[text()='Rajeshwari'] ")  
	private WebElement lblParentSenderName;
	
	@FindBy(xpath = "//div[@class='List_unseenHeader__RnECG']//following-sibling::div")  
	private List<WebElement> lblListOfSenderNames;
	
	@FindBy(xpath = "//div[@class='Header_nameContainer__3MWIq']")
	private WebElement lblHeaderName;
	
	@FindBy(xpath = "//input[@placeholder='Enter group name (required)']")
	private WebElement txtGroupName;
	
	@FindBy(xpath = "//button[@class='CreateGroup_done__2AIZr']")
	private WebElement btnCreateGroup;
	
	@FindBy(xpath = "//img[@src='/newApp/static/media/delete.1cde80b3.svg']")
	private WebElement imgDeleteGroup;
	
	@FindBy(xpath = "//img[@src='/newApp/static/media/info.550547b5.svg']")
	private WebElement imgGroupInformation;
	
	public TutorConversationPage(WebDriver driver) {
		super(driver);
		logger.info("Starting of StartBroadCastPage method");

		PageFactory.initElements(driver, this);

		logger.info("Starting of StartBroadCastPage method");
	}
	
	private static final Logger logger = Logger.getLogger(TutorConversationPage.class.getName());

	public void clickOnStartConversation() {
		logger.info("Starting of clickOnStartConversation method");

		this.clickOnWebElement(lblStartConversation);

		logger.info("Starting of clickOnStartConversation method");
	}
	
	public void clickOnStudentRecipient(String userName) {
		logger.info("Starting of clickOnStudentRecipient method");
		
		this.pickFromWebElemetList(lblListOfSenderNames,userName);
		this.lblStudentSenderName.click();
		
		logger.info("Starting of clickOnStudentRecipient method");
	}
	
	public void clickOnFacultyRecipient(String userName) {
		logger.info("Starting of clickOnFacultyRecipient method");
		
		this.pickFromWebElemetList(lblListOfSenderNames,userName);
		this.lblFacultySenderName.click();
		
		logger.info("Starting of clickOnFacultyRecipient method");
	}
	
	public void clickOnParentRecipient(String userName) {
		logger.info("Starting of clickOnParentRecipient method");
		
		this.pickFromWebElemetList(lblListOfSenderNames,userName);
		this.lblParentSenderName.click();
		
		logger.info("Starting of clickOnParentRecipient method");
	}

	public void clickOnNewGroupChat() {
		logger.info("Starting of clickOnNewGroupChat method");

		this.clickOnWebElement(lblNewGroupChat);

		logger.info("Starting of clickOnNewGroupChat method");
	}
	
	public void setGroupName(String groupName) {
		logger.info("Starting of setGroupName method");

		this.txtGroupName.click();
		this.txtGroupName.sendKeys(groupName);
	
		logger.info("Starting of setGroupName method");
	}
	
	public void clickOnCreateGroupButton() {
		logger.info("Starting of clickOnCreateGroupButton method");

		this.btnCreateGroup.click();
		
		logger.info("Starting of clickOnCreateGroupButton method");
	}
	
	public void clickOnDeleteGroup() {
		logger.info("Starting of clickOnDeleteGroup method");

		this.imgDeleteGroup.click();
		
		logger.info("Starting of clickOnDeleteGroup method");
	}
	
	public void clickOnGroupInformation() {
		logger.info("Starting of clickOnGroupInformation method");

		this.imgGroupInformation.click();
		
		logger.info("Starting of clickOnGroupInformation method");
	}
	
	public boolean getStartConversationTxt() {
		logger.info("Starting of getLblStartConversationTxt method");
		logger.info("Starting of getLblStartConversationTxt method");
		
		return lblStartConversation.isDisplayed();
	}
	
	public boolean getSenderNameTxt() {
		logger.info("Starting of getLblSenderNameTxt method");
		logger.info("Starting of getLblSenderNameTxt method");
		
		this.explicitWait(lblHeaderName);
		
		return lblHeaderName.isDisplayed();
	}
	
	public boolean getNewGroupChatTxt() {
		logger.info("Starting of getNewGroupChatTxt method");
		logger.info("Starting of getNewGroupChatTxt method");
		
		return lblNewGroupChat.isDisplayed();
	}

}
