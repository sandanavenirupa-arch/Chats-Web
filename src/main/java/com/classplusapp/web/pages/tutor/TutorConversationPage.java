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
	
	@FindBy(xpath = "//div[@class='Item_item__1PDSu  item undefined ']/div/div/span[text()='Rupa']")  
	private WebElement txtStudentSenderName;

	@FindBy(xpath = "//div[@class='Item_item__1PDSu  item undefined ']/div/div/span[text()='Vijaya']")  
	private WebElement txtFacultySenderName;

	@FindBy(xpath = "//div[@class='Item_item__1PDSu  item undefined ']/div/div/span[text()='Rajeshwari']")  
	private WebElement txtParentSenderName;

	@FindBy(xpath = "//div[text()='Vijaya']") 
	private WebElement lblFacultySenderName;
	
	@FindBy(xpath = "//div[text()='Rajeshwari']")  
	private WebElement lblParentSenderName;
	
	@FindBy(xpath = "//div[@class='List_unseenHeader__RnECG']//following-sibling::div")  
	private List<WebElement> lblListOfSenderNames;
	
	@FindBy(xpath = "//div[@class='Header_nameContainer__3MWIq']")
	private WebElement lblHeaderName;
	
	@FindBy(xpath = "//input[@placeholder='Enter group name (required)']")
	private WebElement txtGroupName;

	@FindBy(xpath = "//button[@class='CreateGroup_done__2AIZr']")
	private WebElement btnCreateGroup;
	
	@FindBy(xpath = "//div[text()='Successfully updated conversation']")
	private WebElement msgUpdatedGroupName;
	
	@FindBy(xpath = "//div[text()='Successfully deleted the group']")
	private WebElement msgDeleteGroup;
	
	@FindBy(xpath = "//img[@src='/newApp/static/media/delete.1cde80b3.svg']")
	private WebElement imgDeleteGroup;
	
	@FindBy(xpath = "//img[@src='/newApp/static/media/info.550547b5.svg']")
	private WebElement imgGroupInformation;
	
	//(//li[text()='Remove participant'])[1]
	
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

		logger.info("Ending of clickOnStartConversation method");
	}
	
	public void clickOnStudentRecipient(String userName) {
		logger.info("Starting of clickOnStudentRecipient method");
		
		this.explicitWait(lblListOfSenderNames);
		this.pickFromWebElemetList(lblListOfSenderNames,userName);
		this.explicitWait(lblStudentSenderName);
		this.lblStudentSenderName.click();
		
		logger.info("Ending of clickOnStudentRecipient method");
	}
	
	public void clickOnFacultyRecipient(String userName) {
		logger.info("Starting of clickOnFacultyRecipient method");
		
		this.explicitWait(lblListOfSenderNames);
		this.pickFromWebElemetList(lblListOfSenderNames,userName);
		this.explicitWait(lblFacultySenderName);
		this.lblFacultySenderName.click();
		
		logger.info("Ending of clickOnFacultyRecipient method");
	}
	
	public void clickOnParentRecipient(String userName) {
		logger.info("Starting of clickOnParentRecipient method");
		
		this.explicitWait(lblListOfSenderNames);
		this.pickFromWebElemetList(lblListOfSenderNames,userName);
		this.explicitWait(lblParentSenderName);
		this.lblParentSenderName.click();
		
		logger.info("Ending of clickOnParentRecipient method");
	}

	public void clickOnNewGroupChat() {
		logger.info("Starting of clickOnNewGroupChat method");

		this.clickOnWebElement(lblNewGroupChat);

		logger.info("Ending of clickOnNewGroupChat method");
	}
	
	public void setGroupName(String groupName) {
		logger.info("Starting of setGroupName method");

		this.txtGroupName.click();
		this.txtGroupName.sendKeys(groupName);
	
		logger.info("Ending of setGroupName method");
	}
	
	public void clickOnCreateGroupButton() {
		logger.info("Starting of clickOnCreateGroupButton method");

		this.btnCreateGroup.click();
		
		logger.info("Ending of clickOnCreateGroupButton method");
	}
	
	public void clickOnDeleteGroup() {
		logger.info("Starting of clickOnDeleteGroup method");

		this.imgDeleteGroup.click();
		
		logger.info("Ending of clickOnDeleteGroup method");
	}
	
	public void clickOnGroupInformation() {
		logger.info("Starting of clickOnGroupInformation method");

		this.imgGroupInformation.click();
		
		logger.info("Ending of clickOnGroupInformation method");
	}
	
	public void clickOnClearQueryInGroupInformation() {
		logger.info("Starting of clickOnGroupInformation method");

		this.txtGroupName.clear();
		
		logger.info("Ending of clickOnGroupInformation method");
	}
	
	
	public boolean getStartConversationTxt() {
		logger.info("Starting of getLblStartConversationTxt method");
		logger.info("Ending of getLblStartConversationTxt method");
		
		return lblStartConversation.isDisplayed();
	}
	
	public boolean getHeaderNameTxt() {
		logger.info("Starting of getLblSenderNameTxt method");
		logger.info("Ending of getLblSenderNameTxt method");
		
		this.explicitWait(lblHeaderName);
		
		return lblHeaderName.isDisplayed();
	}
	
	public boolean getNewGroupChatTxt() {
		logger.info("Starting of getNewGroupChatTxt method");
		logger.info("Ending of getNewGroupChatTxt method");
		
		return lblNewGroupChat.isDisplayed();
	}
	
	public boolean getStudentSenderNameTxt() {
		logger.info("Starting of getStudentSenderNameTxt method");
		logger.info("Ending of getStudentSenderNameTxt method");
		
		return txtStudentSenderName.isDisplayed();
	}
	
	public boolean getFacultySenderNameTxt() {
		logger.info("Starting of getFacultySenderNameTxt method");
		logger.info("Ending of getFacultySenderNameTxt method");
		
		return txtFacultySenderName.isDisplayed();
	}
	
	public boolean getParentSenderNameTxt() {
		logger.info("Starting of getParentSenderNameTxt method");
		logger.info("Ending of getParentSenderNameTxt method");
		
		return txtParentSenderName.isDisplayed();
	}
	
	public boolean getGroupNameTxt() {
		logger.info("Starting of getGroupNameTxt method");
		logger.info("Ending of getGroupNameTxt method");
		
		return txtGroupName.isDisplayed();
	}
	
	public boolean getCreateGroupButton() {
		logger.info("Starting of getCreateGroupButton method");
		logger.info("Ending of getCreateGroupButton method");
		
		return btnCreateGroup.isDisplayed();
	}
	
	public String getUpdatedGroupNameTxt() {
		logger.info("Starting of getUpdatedGroupNameTxt method");
		logger.info("Ending of getUpdatedGroupNameTxt method");
		
		return msgUpdatedGroupName.getText();
	}
	
	public String getDeleteGroupTxt() {
		logger.info("Starting of getDeleteGroupTxt method");
		logger.info("Ending of getDeleteGroupTxt method");
		
		return msgDeleteGroup.getText();
	}
}
