package com.classplusapp.web.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ChatsPage extends BaseClassplusAutomationPage {

	@FindBy(xpath = "//img[@alt='close']")
	private WebElement imgClose;
	
	@FindBy(xpath = "//li[text()='Start a conversation']")
	private WebElement lblStartConversation;

	@FindBy(xpath = "//p[contains(text(),'Batches')]")
	private WebElement dashBoard;

	@FindBy(xpath = "//p[contains(text(),'Chats')]")
	private WebElement lblChatsTab;

	@FindBy(xpath = "//span[text()='Chats']")
	private WebElement lblChats;
	
	@FindBy(xpath = "//div[@class='tooltip']")
	private WebElement imgStudentGroupsToolTip;
	
	@FindBy(xpath = "//div[@class='List_unseenHeader__RnECG']")
	private WebElement lblMessages;
	
	@FindBy(xpath = "//div[@class='Dropdown_ChatDropdown__34tKP ChatDropdown undefined']")
	private WebElement imgMoreOptions;
	
	@FindBy(xpath = "//li[text()='New group chat']")
	private WebElement lblNewGroupChat;

	@FindBy(xpath = "//span[text()='Filters']")
	private WebElement lblFiltersTxt;

	@FindBy(xpath = "//lable[text()='Students']")
	private WebElement lblStudentsTxt;
	
	@FindBy(xpath = "//lable[text()='Faculty']")
	private WebElement lblFacultyTxt;
	
	@FindBy(xpath = "//lable[text()='Parents']")
	private WebElement lblParentTxt;

	@FindBy(xpath = "//div[@class='Dropdown_Btn__3FGw8 ']")
	private WebElement imgFilters;
	
	@FindBy(xpath="//span[contains(text(),'Apply')]")
	private WebElement btnApply;

	@FindBy(xpath = "//input[@placeholder='Search by name or number']")
	private WebElement txtSearchBar;
	
	@FindBy(xpath = "//span[text()='Gunjan Gupta']")//div[@class='List_senderName__UvVhm']/div
	private WebElement lblSenderName;
	
	@FindBy(xpath = "//div[@class='List_unseenHeader__RnECG']//following-sibling::div")  
	private List<WebElement> lblListOfSenderNames;
	
	@FindBy(xpath = "//div[text()='Vijaya']") 
	private WebElement lblFacultySenderName;
	
	@FindBy(xpath = "//div[contains(text(),'Raghuna ')]") 
	private WebElement txtFacultyTwoSenderName;
	
	@FindBy(xpath = "//div[contains(text(),'Raghuna')]") 
	private WebElement lblFacultyTwoSenderName;
	
	@FindBy(xpath = "//div[text()='Vijaya']")
	private WebElement lblFacultyName;
	
	@FindBy(xpath = "//span[text()='Gunjan Gupta']")
	private WebElement 	lblTutorName;
	
	@FindBy(xpath = "//div[text()='Kumar']")
	private WebElement lblParentName;
	
	@FindBy(xpath = "//div[text()='Rupa']")
	private WebElement lblStudentName;
	
	@FindBy(xpath = "(//span[text()='Vijaya'])[2]")
	private WebElement lblFacultyHeaderName;

	@FindBy(xpath = "//span[text()='Rupa']")
	private WebElement lblStudentHeaderName;

	@FindBy(xpath = "//input[@placeholder='Enter group name (required)']")
	private WebElement txtGroupName;
	
	@FindBy(xpath = "(//div[@class='Header_nameContainer__3MWIq']//span)[2]")
	private WebElement lblHeaderName;

	@FindBy(xpath = "//button[@class='CreateGroup_done__2AIZr']")
	private WebElement btnCreateGroup;
	
	@FindBy(xpath = "//lable[text()='Students']/parent::div/child::input")
	private WebElement chkStudentRecipient;
	
	@FindBy(xpath = "//lable[text()='Faculty']/parent::div/child::input")
	private WebElement chkFacultyRecipient;
	
	@FindBy(xpath = "//lable[text()='Parents']/parent::div/child::input")
	private WebElement chkParentRecipient;
	
	@FindBy(xpath = "//span[text()='Select recipient(s)']")
	private WebElement lblSelectRecipients;
	
	@FindBy(xpath = "//span[text()='Add recipient(s)']")
	private WebElement lblAddRecipients;
	
	@FindBy(xpath = "//img[@class='input_left__2FOuN input_attachmentImg__3M88i']")
	private WebElement imgAttachment;

	@FindBy(xpath = "//input[@type='file']")
	private WebElement etInputFile;

	@FindBy(xpath = "//li[text()='Documents']")
	private WebElement lblDocument;

	@FindBy(xpath = "//li[text()='Images']")
	private WebElement lblImage;
	
	@FindBy(xpath = "//span[@class='Attachment_attachmentNumb__32aOs']/following-sibling::img")
	private WebElement imgSendButton;
	
	@FindBy(xpath = "//textarea[@type='text']")
	private WebElement txtWriteSomethingHere;

	@FindBy(xpath = "//img[@class='input_right__2Z46_']")
	private WebElement btnSend;
	
	@FindBy(xpath = "//span[@class='Header_verticalText__2JxzK']")
	private WebElement mnuThreeDotVerticalIcon;
	
	@FindBy(xpath = "(//li[@class='Header_listItems__8Wkki'])[1]") 
	private WebElement lblTurnOnReplies;
	
	@FindBy(xpath = "(//li[@class='Header_listItems__8Wkki'])[1]") 
	private WebElement lblTurnOfReplies;
	
	@FindBy(xpath = "//img[@src='/static/media/turnOffReplies.954f5a78.svg']") 
	private WebElement imgTurnOfReplies;
	


	@FindBy(xpath = "(//li[text()='Remove participant'])[1]") 
	private WebElement lblRemoveParticipants;

	@FindBy(xpath = "(//li[@class='Header_listItems__8Wkki'])[2]")
	private WebElement lblMuteConversation;
	
	@FindBy(xpath = "(//li[@class='Header_listItems__8Wkki'])[2]")
	private WebElement imgUnmuteConversation;
	
	@FindBy(xpath = "//img[@src='/static/media/mute.ceb7bca9.svg']")
	private WebElement imgMuteConversation;
	
	@FindBy(xpath = "//img[@src='/static/media/unmute.1911ac56.svg']")
	private WebElement imgUnMuteConversation;

	@FindBy(xpath = "//li[text()='Clear conversation']")
	private WebElement lblClearConversation;
		
	@FindBy(xpath = "//li[text()='Report Conversation']")
	private WebElement lblReportConversation;
	
	@FindBy(xpath = "//li[text()='Delete']")
	private WebElement lblDeleteConversation;
	
	@FindBy(xpath = "//div[text()='Conversation cleared successfully']")//div[@class='rrt-title']
	private WebElement msgClearConversation;

	@FindBy(xpath = "//span[text()='addDocument.pdf']")
	private WebElement lblAddDocument;
	
	//@FindBy(xpath = "//div[@class='MsgItem_msg__3H9D2 MsgItem_sent__2L--y']/span[text()='addDocument.pdf']")

	
	@FindBy(xpath = "//span[text()='addImage.png']")
	private WebElement lblAddImage;

	@FindBy(xpath = "//span[text()='Testdata for sending message']")
	private WebElement lblSendMessage;
	
	@FindBy(xpath = "//div[@class='Header_header__1V2oq']/following-sibling::img")
	private WebElement imgHello;
	
	@FindBy(xpath = "//div[@class='Report-Modal-Header']")
	private WebElement lblRepportHeaderName;
	
	@FindBy(xpath = "(//div[contains(@class,'ui fitted')]/following-sibling::div)[1]")
	private WebElement chkAbusiveContent;
	
	@FindBy(xpath = "(//div[contains(@class,'ui fitted')]/following-sibling::div)[2]")
	private WebElement chkIncludeHarassment;
	
	@FindBy(xpath = "(//div[contains(@class,'ui fitted')]/following-sibling::div)[3]")
	private WebElement chkIrrelevantConversation;
	
	@FindBy(xpath = "(//div[contains(@class,'ui fitted')]/following-sibling::div)[4]")
	private WebElement chkIrrelevantInfo;
	
	@FindBy(xpath = "(//div[contains(@class,'ui fitted')]/following-sibling::div)[5]")
	private WebElement chkInappropraiteBehaviour;
	
	@FindBy(xpath = "//button[contains(@class,'ui large')]")
	private WebElement btnSubmit;
	
	@FindBy(xpath = "//div[text()='Report submitted successfully. Relevant action will be taken soon!']")
	private WebElement msgReportConversation;
	
	@FindBy(xpath = "//div[@class='Header_alertMsg__1XXpq']")
	private WebElement txtTurnedOffReplies;

	@FindBy(xpath = "//div[text()='Replies turned  + Off']")
	private WebElement msgTurnedOffReplies;

	@FindBy(xpath ="//div[text()='Replies turned  + On']")
	private WebElement msgTurnedOnReplies;
	
	@FindBy(xpath = "//div[text()='Conversation unmuted']")
	private WebElement msgUnmuteConversation;

	@FindBy(xpath = "//div[text()='Conversation muted']")
	private WebElement msgMuteConversation;

	@FindBy(xpath = "//div[text()='Successfully deleted the conversation']")
	private WebElement msgDeleteConversation;
	
	@FindBy(xpath = "//img[@alt='mute']")
	private WebElement imgMuteIcon;
	//div[@class='List_senderName__UvVhm']/span[text()='Rupa']/parent::div/following-sibling::div/img

	@FindBy(xpath = "//img[@class='List_muteIcon__1y1rn']")
	private List<WebElement> imgMuteIconInList;
	
	@FindBy(xpath = "//div[text()='No conversations found']")
	private WebElement msgNoConversation;
	
	@FindBy(xpath = "(//div[@class='Dropdown_ChatDropdown__34tKP ChatDropdown undefined'])[3]  ")
	private WebElement btnDropDown;
	
	@FindBy(xpath = "(//li[@class='MsgItem_listItems__176hU'])[1]")
	private WebElement lblDeleteMessage;
	
	@FindBy(xpath = "(//li[@class='MsgItem_listItems__176hU'])[2]")
	private WebElement lblCopyMessage;
	
	@FindBy(xpath = "//div[text()='Message copied successfully']")
	private WebElement txtCopyMessage;
	
	@FindBy(xpath = "//div[text()='Message deleted successfully']")
	private WebElement txtDeleteMessage;
	
	@FindBy(xpath = "//div[text()='A group is created !']")
	private WebElement msgGroupCreated;
	
	@FindBy(xpath = "//img[@src='/newApp/static/media/info.550547b5.svg']")
	private WebElement imgGroupInformation;
	
	@FindBy(xpath = "//div[text()='Successfully updated conversation']")
	private WebElement msgUpdatedGroupName;
	

	public ChatsPage(WebDriver driver) {
		super(driver);
		logger.info("Starting of ChatsPage method");

		PageFactory.initElements(driver, this);

		logger.info("Starting of ChatsPage method");
	}

	public void clickOnCloseAddPopup() {
		logger.info("Starting of clickOnCloseAddPopup method");

		this.clickOnWebElement(imgClose);

		logger.info("Ending of clickOnCloseAddPopup method");
	}

	public void clickOnChatsTab() {
		logger.info("Starting of clickOnChatsTab method");

		try {
			this.lblChatsTab.click();
			
		} catch (StaleElementReferenceException e) {
			this.lblChatsTab.click();
		}
		
		logger.info("Ending of clickOnChatsTab method");
	}
	
	public void clickOnImgMoreOptions() {
		logger.info("Starting of clickOnImgMoreOptions method");

		this.clickOnWebElement(imgMoreOptions);

		logger.info("Ending of clickOnImgMoreOptions method");
	}
	
	public void clickOnStartConversation() {
		logger.info("Starting of clickOnStartConversation method");

		this.clickOnWebElement(lblStartConversation);

		logger.info("Ending of clickOnStartConversation method");
	}
	
	public void clickOnNewGroupChat() {
		logger.info("Starting of clickOnNewGroupChat method");

		this.clickOnWebElement(lblNewGroupChat);

		logger.info("Ending of clickOnNewGroupChat method");
	}

	public void clickOnFilters() {
		logger.info("Starting of clickOnFilters method");

		try {
			this.explicitWait(imgFilters);
			this.imgFilters.click();

		} catch (Exception e) {
			this.explicitWait(imgFilters);
			this.clickOnWebElement(imgFilters);
		}

		logger.info("Ending of clickOnFilters method");
	}
	
	public void clickOnStudentRecipient() {
		logger.info("Starting of clickOnStudentRecipient method");

		this.explicitWait(chkStudentRecipient);
		this.clickOnWebElement(chkStudentRecipient);

		logger.info("Ending of clickOnStudentRecipient method");
	}
	
	public void clickOnFacultyRecipient() {
		logger.info("Starting of clickOnFacultyRecipient method");

		this.explicitWait(chkFacultyRecipient);
		this.clickOnWebElement(chkFacultyRecipient);

		logger.info("Ending of clickOnFacultyRecipient method");
	}
	
	public void clickOnParentRecipient() {
		logger.info("Starting of clickOnParentRecipient method");

		this.explicitWait(chkParentRecipient);
		this.clickOnWebElement(chkParentRecipient);

		logger.info("Ending of clickOnParentRecipient method");
	}
	
	public void clickOnApplyButton() {
		logger.info("Starting of clickOnApplyButton method");
		
		this.btnApply.click();
		
		logger.info("Ending of clickOnApplyButton method");
	}
	
	public void clickOnSearchRecipients(String userName) {
		logger.info("Starting of clickOnSearchRecipients method");
	
		//this.txtSearchBar.click();
		this.clickOnWebElement(txtSearchBar);
		this.txtSearchBar.sendKeys(userName);
		
		logger.info("Ending of clickOnSearchRecipients method");
	}
	
	public void clickOnRecipients(String userName) {
		logger.info("Starting of clickOnRecipients method");
		
		this.pickFromWebElemetList(lblListOfSenderNames,userName);
		this.explicitWait(lblSenderName);
		this.lblSenderName.click();
		
		logger.info("Starting of clickOnRecipients method");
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
	
	public boolean getHeaderNameTxt() {
		logger.info("Starting of getLblSenderNameTxt method");
		logger.info("Ending of getLblSenderNameTxt method");
		
		this.explicitWait(lblHeaderName);
		
		return lblHeaderName.isDisplayed();
	}
	
	public String getHeaderName() {
		logger.info("Starting of getLblSenderNameTxt method");
		logger.info("Ending of getLblSenderNameTxt method");
		
		this.explicitWait(lblHeaderName);
		
		return lblHeaderName.getText();
	}
	
	public String getGroupName() {
		logger.info("Starting of getGroupName method");
		logger.info("Ending of getGroupName method");
		
		this.implicitWait(Duration.ofMinutes(2L));
		
		return lblHeaderName.getText();
	}
	
	
	public boolean getGroupNameTxt() {
		logger.info("Starting of getGroupNameTxt method");
		logger.info("Ending of getGroupNameTxt method");
		
		return txtGroupName.isDisplayed();
	}
	
	
	public void clickOnClearQueryInGroupInformation() {
		logger.info("Starting of clickOnGroupInformation method");

		this.txtGroupName.clear();
		
		logger.info("Ending of clickOnGroupInformation method");
	}
	
	public void clickOnClearQuery() {
		logger.info("Starting of clickOnSearchRecipients method");
		
		this.txtSearchBar.clear();
		
		logger.info("Starting of clickOnSearchRecipients method");
	}

	public void clickOnImgAttachment() {
		logger.info("Starting of clickOnDocumentLabel method");

		this.clickOnWebElement(imgAttachment);

		logger.info("Ending of clickOnDocumentLabel method");
	}

	public void clickOnDocumentLabel(String filePath) {
		logger.info("Starting of clickOnDocumentLabel method");

		lblDocument.click();
		etInputFile.sendKeys(filePath);
		this.closeOSWindow();

		logger.info("Ending of clickOnDocumentLabel method");
	}

	public void cllickOnImageLabel(String filePath) {
		logger.info("Starting of cllickOnImageLabel method");

		lblImage.click();
		etInputFile.sendKeys(filePath);
		imgSendButton.click();
		this.closeOSWindow();

		logger.info("Ending of cllickOnImageLabel method");
	}

	public void clickOnWriteSomeThingHereLabel(String sendMessage) {
		logger.info("Starting of clickOnWriteSomeThingHereLabel method");

		//this.txtWriteSomethingHere.click();
		this.txtWriteSomethingHere.sendKeys(sendMessage);

		logger.info("Ending of clickOnWriteSomeThingHereLabel method");
	}

	public void clickOnSendButton() {
		logger.info("Starting of clickOnSendButton method");

		this.btnSend.click();

		logger.info("Ending of clickOnSendButton method");
	}
	
	public void clickOnMenuVerticalIcon() {
		logger.info("Starting of clickOnMenuVerticalIcon method");

		try {
			this.mnuThreeDotVerticalIcon.click();
			
		} catch (Exception e) {
			
			this.clickOnWebElement(mnuThreeDotVerticalIcon);
		}

		logger.info("Ending of clickOnMenuVerticalIcon method");
	}
	
	public void clickOnTurnOnReplies() {
		logger.info("Starting of clickOnTurnOnReplies method");

	//	this.lblTurnOnReplies.click();
		this.clickOnWebElement(lblTurnOnReplies);

		logger.info("Ending of clickOnTurnOnReplies method");
	}
	
	public void clickOnTurnOffReplies() {
		logger.info("Starting of clickOnTurnOfReplies method");

		//this.lblTurnOfReplies.click();
		this.clickOnWebElement(lblTurnOfReplies);

		logger.info("Ending of clickOnTurnOfReplies method");
	}

	public void clickOnMuteConversation() {
		logger.info("Starting of clickOnMuteConversation method");

		this.lblMuteConversation.click();

		logger.info("Ending of clickOnMuteConversation method");
	}

	public void clickOnUnmuteConversation() {
		logger.info("Starting of clickOnUnmuteConversation method");

		this.explicitWait(imgUnmuteConversation);
		this.imgUnmuteConversation.click();

		logger.info("Ending of clickOnUnmuteConversation method");
	}
	
	public void clickOnClearConversation() {
		logger.info("Starting of clickOnClearConversation method");

		this.lblClearConversation.click();

		logger.info("Ending of clickOnClearConversation method");
	}

	public void clickOnReportConversation() {
		logger.info("Starting of clickOnReportConversation method");

		this.lblReportConversation.click();

		logger.info("Ending of clickOnReportConversation method");
	}
	
	public void clickOnDeleteConversation() {
		logger.info("Starting of clickOnDeleteConversation method");

		this.lblDeleteConversation.click();

		logger.info("Ending of clickOnDeleteConversation method");
	}

	public void clickOnAbusiveContentCheckBox() {
		logger.info("Starting of clickOnAbusiveContentCheckBox method");
		
		this.chkAbusiveContent.click();
		
		logger.info("Starting of clickOnAbusiveContentCheckBox method");
	}
	
	public void clickOnSubmitButton() {
		logger.info("Starting of clickOnSubmitButton method");
		
		this.btnSubmit.click();
		
		logger.info("Starting of clickOnSubmitButton method");
	}
	
	public void clickOnDropDownButton() {
		logger.info("Starting of clickOnDropDownButton method");
		
		this.btnDropDown.click();;
		
		logger.info("Ending of clickOnDropDownButton method");
	}
	
	public void clickOnDeleteMessage() {
		logger.info("Starting of clickOnDeleteMessage method");
		
		this.lblDeleteMessage.click();
		
		logger.info("Ending of clickOnDeleteMessage method");
	}
	
	public void clickOnCopyMessage() {
		logger.info("Starting of clickOnCopyMessage method");
		
		try {
			this.lblCopyMessage.click();
		} catch (Exception e) {
			this.clickOnWebElement(lblCopyMessage);
		}
		
		logger.info("Ending of clickOnCopyMessage method");
	}
	
	public void clickOnRemoveParticipants() {
		logger.info("Starting of clickOnRemoveParticipants method");
		
		this.lblRemoveParticipants.click();
		
		logger.info("Ending of clickOnRemoveParticipants method");	
	}
	
	public void clickOnFacultyRecipient(String userName) {
		logger.info("Starting of clickOnFacultyRecipient method");
		
		this.explicitWait(lblListOfSenderNames);
		this.pickFromWebElemetList(lblListOfSenderNames,userName);
		this.explicitWait(lblFacultySenderName);
		this.lblFacultySenderName.click();
		
		logger.info("Ending of clickOnFacultyRecipient method");
	}
	
	public void clickOnFacultyTwoRecipient(String userName) {
		logger.info("Starting of clickOnFacultyRecipient method");
		
		this.explicitWait(lblListOfSenderNames);
		this.pickFromWebElemetList(lblListOfSenderNames,userName);
		this.explicitWait(lblFacultyTwoSenderName);
		this.lblFacultyTwoSenderName.click();
		
		logger.info("Ending of clickOnFacultyRecipient method");
	}
	
	public void clickOnGroupInformation() {
		logger.info("Starting of clickOnGroupInformation method");

		this.imgGroupInformation.click();
		
		logger.info("Ending of clickOnGroupInformation method");
	}
	
	public String getUpdatedGroupNameTxt() {
		logger.info("Starting of getUpdatedGroupNameTxt method");
		logger.info("Ending of getUpdatedGroupNameTxt method");
		
		return msgUpdatedGroupName.getText();
	}
	
	// Assertions for Home Page
	public String getDashBoardText() {
		logger.info("Starting of getDashBoardText method");
		logger.info("Ending of getDashBoardText method");
		
		return dashBoard.getText();
	}
	
	public String getChatsTabTxt() {
		logger.info("Starting of getLblChatsTabTxt method");
		logger.info("Ending of getLblChatsTabTxt method");
		
		return lblChatsTab.getText();
	}
	
	public boolean getStudentGroupsToolTip() {
		logger.info("Starting of clickOnStudentGroupsToolTip method");
		
		this.explicitWait(imgStudentGroupsToolTip);
		
		logger.info("Ending of clickOnStudentGroupsToolTip method");
		
		return imgStudentGroupsToolTip.isDisplayed();
	}
	
	public String getMessageTxt() {
		logger.info("Starting of getMessageTxt method");
		logger.info("Ending of getMessageTxt method");
		
		return lblMessages.getText();
	}
	
	public boolean getStartConversationTxt() {
		logger.info("Starting of getLblStartConversationTxt method");
		logger.info("Ending of getLblStartConversationTxt method");
		
		return lblStartConversation.isDisplayed();
	}

	public String getLblChatsTxt() {
		logger.info("Starting of getLblChatsTxt method");
		
		/*
		 * try { this.explicitWait(lblChats); } catch (StaleElementReferenceException e)
		 * { this.explicitWait(lblChats); }
		 */
		
		this.implicitWait(Duration.ofMinutes(2L));
		
		logger.info("Ending of getLblChatsTxt method");

		return lblChats.getText();
	}
	
	public boolean getTxtSearchBar() {
		logger.info("Starting of getTxtSearchBar method");
		logger.info("Ending of getTxtSearchBar method");
		
		return txtSearchBar.isDisplayed();
	}
	
	public String getFacultyName() {
		logger.info("Starting of getFacultyName method");
		logger.info("Ending of getFacultyName method");
		
		return lblFacultyName.getText();
	}
	
	public String getFacultyTwoName() {
		logger.info("Starting of getFacultyTwoName method");
		logger.info("Ending of getFacultyTwoName method");
		
		return txtFacultyTwoSenderName.getText();
	}
	
	public String getTutorName() {
		logger.info("Starting of getTutorName method");
		logger.info("Ending of getTutorName method");
		
		return lblTutorName.getText();
	}
	
	public String getParentName() {
		logger.info("Starting of getParentName method");
		logger.info("Ending of getParentName method");
		
		System.out.println(lblParentName.getText());
		
		return lblParentName.getText();
	}
	
	public String getStudentName(String userName) {
		logger.info("Starting of getStudentName method");
		
		this.pickFromWebElemetList(lblListOfSenderNames,userName);
		
		logger.info("Ending of getStudentName method");
		
		return lblStudentName.getText();
	}

	public String getFacultyHeaderNameTxt() {
		logger.info("Starting of getFacultyHeaderNameTxt method");
		logger.info("Ending of getFacultyHeaderNameTxt method");
		
		return lblFacultyHeaderName.getText();
	}
	
	public String getStudentHeaderNameTxt() {
		logger.info("Starting of getStudentHeaderNameTxt method");
		logger.info("Ending of getStudentHeaderNameTxt method");
		
		return lblStudentHeaderName.getText();
	}

	public boolean getImgMoreOptions() {
		logger.info("Starting of getImgMoreOptions method");
		logger.info("Ending of getImgMoreOptions method");

		return imgMoreOptions.isDisplayed();
	}
	
	public boolean getNewGroupChatTxt() {
		logger.info("Starting of getNewGroupChatTxt method");
		logger.info("Ending of getNewGroupChatTxt method");
		
		return lblNewGroupChat.isDisplayed();
	}
	
	public String getLblFiltersTxt() {
		logger.info("Starting of getLblFiltersTxt method");
		logger.info("Ending of getLblFiltersTxt method");
	
		return lblFiltersTxt.getText();
	}
	
	public String getLblStudentsTxt() {
		logger.info("Starting of getLblStudentsTxt method");
		logger.info("Ending of getLblStudentsTxt method");
		
		this.explicitWait(lblStudentsTxt);
		
		return lblStudentsTxt.getText();
	}
	
	public String getLblFacultyTxt() {
		logger.info("Starting of getLblFacultyTxt method");
		logger.info("Ending of getLblFacultyTxt method");
		
		this.explicitWait(lblFacultyTxt);
		
		return lblFacultyTxt.getText();
	}
	
	public String getLblParentTxt() {
		logger.info("Starting of getLblParentTxt method");
		logger.info("Ending of getLblParentTxt method");
		
		this.explicitWait(lblParentTxt);
		
		return lblParentTxt.getText();
	}
	
	public String getLblSelectRecipientsTxt() {
		logger.info("Starting of getLblSelectRecipientsText method");
		logger.info("Ending of getLblSelectRecipientsText method");

		return lblSelectRecipients.getText();
	}
	
	public  boolean getImgFilters() {
		logger.info("Starting of getImgFilters method");
		logger.info("Ending of getImgFilters method");
		
		this.explicitWait(imgFilters);
		
		return imgFilters.isDisplayed();
	}

	public boolean getBtnApply() {
		logger.info("Starting of getBtnApply method");
		logger.info("Ending of getBtnApply method");
		
		return btnApply.isDisplayed();
	}
	
	public boolean getWriteSomethingHereTxt() {
		logger.info("Starting of getWriteSomethingHereTxt method");
		logger.info("Ending of getWriteSomethingHereTxt method");
		
		return txtWriteSomethingHere.isDisplayed();
	}
	
	public boolean getLblAddDocument() {
		logger.info("Starting of getLblAddDocument method");
		logger.info("Ending of getLblAddDocument method");
		
		return lblAddDocument.isDisplayed();
	}	
	
	public boolean getLblAddImage() {
		logger.info("Starting of getLblAddImage method");
		logger.info("Ending of getLblAddImage method");
		
		return lblAddImage.isDisplayed();
	}
	
	public String getSendMessageTxt() {
		logger.info("Starting of getLblSendMessage method");
		
		this.explicitWait(lblSendMessage);
		
		logger.info("Ending of getLblSendMessage method");
		
		return lblSendMessage.getText();
	}
	
	public String getClearConversationTxt() {
		logger.info("Starting of getClearConversationTxt method");
		logger.info("Ending of getClearConversationTxt method");
		
		this.explicitWait(msgClearConversation);
		
		return msgClearConversation.getText();	
	}
	
	public boolean getImgHello() {
		logger.info("Starting of getImgHello method");
		logger.info("Ending of getImgHello method");
		
		return imgHello.isDisplayed();
	}
	
	public boolean getLblRepportHeaderName() {
		logger.info("Starting of getLblRepportHeaderName method");
		logger.info("Ending of getLblRepportHeaderName method");
		
		return lblRepportHeaderName.isDisplayed();
	}
	
	public String getReportConversationTxt() {
		logger.info("Starting of getReportConversationTxt method");
		logger.info("Ending of getReportConversationTxt method");
		
		this.waitForElementVisibilty(msgReportConversation);
		
		return msgReportConversation.getText();
	}
	
	public String getTurnedOffRepliesInfoTxt() {
		logger.info("Starting of getTurnedOffRepliesInfoTxt method");
		logger.info("Ending of getTurnedOffRepliesInfoTxt method");
		
		return txtTurnedOffReplies.getText();
	}
	
	public String getTurnedOffRepliesTxt() {
		logger.info("Starting of getTurnedOffRepliesTxt method");
		logger.info("Ending of getTurnedOffRepliesTxt method");
		
		return msgTurnedOffReplies.getText();
	}
	
	public String getTurnedOnRepliesTxt() {
		logger.info("Starting of getTurnedOnRepliesTxt method");
		logger.info("Ending of getTurnedOnRepliesTxt method");
		
		this.explicitWait(msgTurnedOnReplies);
		
		return msgTurnedOnReplies.getText();
	}
	
	public String getUnmuteConversationTxt() {
		logger.info("Starting of getUnmuteConversationTxt method");
		logger.info("Ending of getUnmuteConversationTxt method");
		
		this.explicitWait(msgUnmuteConversation);
		
		return msgUnmuteConversation.getText();
	}
	
	public String getMuteConversationTxt() {
		logger.info("Starting of getMuteConversationTxt method");
		
		this.explicitWait(msgMuteConversation);
		
		logger.info("Ending of getMuteConversationTxt method");
			
		return msgMuteConversation.getText();
	}
	
	public String getDeleteConversationTxt() {
		logger.info("Starting of getDeleteConversationTxt method");
		logger.info("Ending of getDeleteConversationTxt method");
		
		return msgDeleteConversation.getText();
	}
	
	public boolean getNoConversationTxt() {
		logger.info("Starting of getNoConversationTxt method");
		logger.info("Ending of getNoConversationTxt method");
		
		return msgNoConversation.isDisplayed();
	}
	
	public boolean getImgMuteIcon(String containsText ) {
		logger.info("Starting of getImgMuteIcon method");
		
		for (WebElement webElement : imgMuteIconInList) {
			if (webElement.getText().contains(containsText)) {
				
			}
		}
		this.explicitWait(imgMuteIcon);
		
		logger.info("Ending of getImgMuteIcon method");
		
		return imgMuteIcon.isDisplayed();
	}
	
	public boolean isDisplayedImageMute() {
		return imgMuteConversation.isDisplayed();
	}

	
	public boolean isDisplayedImageUnMute() {
		return imgUnMuteConversation.isDisplayed();
	}


	public boolean getLblUnmuteConversation() {
		logger.info("Starting of getLblUnmuteConversation method");
		logger.info("Ending of getLblUnmuteConversation method");
		
		this.explicitWait(imgUnmuteConversation);
		return imgUnmuteConversation.isDisplayed();
	}
	
	public boolean isDisplayedImgTurnOnReplies() {
		logger.info("Starting of getImgTurnOnReplies method");
		logger.info("Ending of getImgTurnOnReplies method");
		
		return imgTurnOfReplies.isDisplayed();
	}
	
	public String getImgTurnOfReplies() {
		logger.info("Starting of getImgTurnOfReplies method");
		logger.info("Ending of getImgTurnOfReplies method");
		
		System.out.println(imgTurnOfReplies.getText());
		
		return imgTurnOfReplies.getText();
	}
	
	public String getCopyMessageTxt() {
		logger.info("Starting of getCopyMessageTxt method");
		logger.info("Ending of getCopyMessageTxt method");
		
		return txtCopyMessage.getText();
	}
	
	public String getAddRecipientsTxt() {
		logger.info("Starting of getAddRecipientsTxt method");
		logger.info("Ending of getAddRecipientsTxt method");

		this.explicitWait(lblAddRecipients);
		
		return lblAddRecipients.getText();
	}
	
	public String getDeleteMessageTxt() {
		logger.info("Starting of getDeleteMessageTxt method");
		
		this.explicitWait(txtDeleteMessage);
		logger.info("Ending of getDeleteMessageTxt method");
		
		return txtDeleteMessage.getText();
	}
	
	public boolean getCreateGroupButton() {
		logger.info("Starting of getCreateGroupButton method");
		logger.info("Ending of getCreateGroupButton method");
		
		return btnCreateGroup.isDisplayed();
	}
	
	public String getGroupCreatedTxt() {
		logger.info("Starting of getGroupCreatedTxt method");
		
		this.explicitWait(msgGroupCreated);
		
		logger.info("Ending of getGroupCreatedTxt method");
		
		return msgGroupCreated.getText();
	}
	

}
