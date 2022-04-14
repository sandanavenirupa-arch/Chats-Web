package com.classplusapp.web.pages.tutor;

import java.awt.Robot;
import java.time.Duration;
import java.util.List;

import org.apache.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;
import org.openqa.selenium.support.PageFactory;

import com.classplusapp.web.pages.BaseClassplusAutomationPage;

public class TutorConversationPage extends BaseClassplusAutomationPage {

	@FindBy(xpath = "//div[@class='ui transparent left icon input']")  
	private WebElement icnSearch;
	
	@FindBy(xpath = "(//p[text()='Rupa Batch'])[1]")  
	private WebElement lblSearchBatchName;
	
	@FindBy(xpath = "//span[text()='Students']")  
	private WebElement lblStudentslabel;
	
	@FindBy(xpath = "//div[text()='Rupa'] ")  
	private WebElement lblStudentSenderName;
	
	@FindBy(xpath = "//div[@class='Item_item__1PDSu  item undefined ']/div/div/span[text()='Rupa']")  
	private WebElement txtStudentSenderName;

	@FindBy(xpath = "//button[text()='Add Students']")  
	private WebElement lblAddStudentsLabel;
	
	@FindBy(xpath = "(//span[@class='SingleStudent_StudentLabel__33sIf'])[1]")  
	private WebElement lblSearchAddStudentsLabel;
	
	@FindBy(xpath = "//p[text()='Chat']")  
	private WebElement lblChatLabel;
	
	@FindBy(xpath = "//span[text()='Chats']")  
	private WebElement lblChatsLabel;
	
	@FindBy(xpath = "//div[@class='Item_item__1PDSu  item undefined ']/div/div/span[text()='Vijaya']")  
	private WebElement txtFacultySenderName;

	@FindBy(xpath = "//div[@class='Item_item__1PDSu  item undefined ']/div/div/span[text()='Rajeshwari']")  
	private WebElement txtParentSenderName;
	
	@FindBy(xpath = "//div[text()='Parent of: Rupa']")  
	private WebElement lblParentSenderName;
	
	@FindBy(xpath = "//div[@class='List_unseenHeader__RnECG']//following-sibling::div") 
	private List<WebElement> lblListOfSenderNames;
	
	@FindBy(xpath = "//div[@class='List_listContainer__1Rz3n']") 
	private List<WebElement> lblListStudentGroupContainer;
	
	@FindBy(xpath = "//div[text()='Successfully left the group']")
	private WebElement msgLeftGroup;
	
	@FindBy(xpath = "//div[text()='Successfully deleted the group']")
	private WebElement msgDeleteGroup;
	
	@FindBy(xpath = "//li[text()='Delete']")
	private WebElement lblDeleteGroup;
	
	@FindBy(xpath = "//li[text()='Leave Group']")
	private WebElement lblLeaveGroup;
	
	@FindBy(xpath = "//div[@class='Header_deleteConfirmation__2zeIV']")
	private WebElement lblHeaderDeleteConfirmation;

	@FindBy(xpath = "//div[@class='Header_deleteConfirmation__2zeIV']")
	private WebElement lblHeaderConfirmationTxt;
	
	@FindBy(xpath = "//button[text()='Delete']")
	private WebElement btnDelete;

	@FindBy(xpath = "//div[@class='CreateGroup_participants__23gXR']")
	private WebElement lblParticipantsInfo;
	
	@FindBy(xpath = "//span[@class='Header_backButton__2L_EF']")
	private WebElement btnHeaderBack;
	
	@FindBy(xpath = "//span[contains(text(),'Vijaya')]/parent::div/parent::div/parent::div/descendant::div[@class=\"Dropdown_Btn__3FGw8 \"]/descendant::img")
	private WebElement mnuVerticalIconInGroupInformation;
	
	@FindBy(xpath = "//div[@class='Header_alertMsg__1XXpq']")
	private WebElement studentGroupsHeaderInfo;
	
	@FindBy(xpath = "//span[text()='StudentCreatedGroup']")
	private WebElement lblStudentGroupName;
	
	@FindBy(xpath = "//span[text()='leaveGrp']")
	private WebElement lblLeaveStudentGroupName;
	
	@FindBy(xpath = "//span[text()='StudentCreatedGroup']")
	private WebElement lblGroupHeaderName;
	
	@FindBy(xpath = "//div[@class='tooltip']")
	private WebElement imgStudentGroups;
	
	@FindBy(xpath = "//span[@class='Header_studentGroups__1KRsz']")
	private WebElement lblStudentGroups;
	
	@FindBy(xpath = "//div[@class='List_studentviewingWarning__ulCGX']")
	private WebElement lblStudentGroupsInfo;
	
	@FindBy(xpath = "//button[text()='Leave']")
	private WebElement btnLeave;
	
	@FindBy(xpath = "//input[@placeholder='Search for Batches']")
	private WebElement txtSearchBar;
	
	@FindBy(xpath = "//input[@placeholder='Search students']")
	private WebElement txtSearchBarInStudentTab;
	
	@FindBy(xpath = "//p[text()='Batches']")
	private WebElement lblBatchesTab;
	
	@FindBy(xpath = "//p[@class='batch-heading']")
	private WebElement lblBatch;
	
	@FindBy(xpath = "//span[text()='Students']")
	private WebElement lblStudentsTab;
	
	//student need to select
	@FindBy(xpath = "//span[text()='Rupa']")
	private WebElement lblStudent;
	
	@FindBy(xpath = "//div[@class='profile-option']")
	private WebElement imgProfileChatOption;
	
	@FindBys({ @FindBy(xpath = "//div[contains(text(), 'Participants')]/following-sibling::div/div[@class='Item_item__1PDSu  item undefined ']") })
	private List<WebElement> participantCount;

	public TutorConversationPage(WebDriver driver) {
		super(driver);
		logger.info("Starting of StartBroadCastPage method");

		PageFactory.initElements(driver, this);

		logger.info("Starting of StartBroadCastPage method");
	}
	
	private static final Logger logger = Logger.getLogger(TutorConversationPage.class.getName());

	
	public boolean getIconSearch() {
		logger.info("Starting of getIconSearch method");
		logger.info("Ending of getIconSearch method");
		
		return icnSearch.isDisplayed();
	}
	
	public String getSearchBatchNameLabel() {
		logger.info("Starting of getSearchBatchNameLabel method");
		logger.info("Ending of getSearchBatchNameLabel method");
		
		return lblSearchBatchName.getText();
	}	
	
	public String getStudentslabel() {
		logger.info("Starting of getStudentslabel method");
		logger.info("Ending of getStudentslabel method");
		
		return lblStudentslabel.getText();
	}	
	
	public String getAddStudentsLabel() {
		logger.info("Starting of getAddStudentsLabel method");
		logger.info("Ending of getAddStudentsLabel method");
		
		return lblAddStudentsLabel.getText();
	}	
	
	public String getSearchAddStudentsLabel() {
		logger.info("Starting of getSearchAddStudentsLabel method");
		logger.info("Ending of getSearchAddStudentsLabel method");
		
		return lblSearchAddStudentsLabel.getText();
	}	
	
	public String getChatLabel() {
		logger.info("Starting of getChatLabel method");
		logger.info("Ending of getChatLabel method");
		
		return lblChatLabel.getText();
	}	
	
	public String getChatsLabel() {
		logger.info("Starting of getChatsLabel method");
		logger.info("Ending of getChatsLabel method");
		
		return lblChatsLabel.getText();
	}	
		
	public void clickOnStudentRecipient(String userName) {
		logger.info("Starting of clickOnStudentRecipient method");
		
		this.explicitWait(lblListOfSenderNames);
		this.pickFromWebElemetList(lblListOfSenderNames,userName);
		this.explicitWait(lblStudentSenderName);
		this.lblStudentSenderName.click();
		
		logger.info("Ending of clickOnStudentRecipient method");
	}
	
	public void clickOnParentRecipient(String userName) {
		logger.info("Starting of clickOnParentRecipient method");
		
		this.explicitWait(lblListOfSenderNames);
		this.pickFromWebElemetList(lblListOfSenderNames,userName);
		this.explicitWait(lblParentSenderName);
		this.lblParentSenderName.click();
		
		logger.info("Ending of clickOnParentRecipient method");
	}
	
	public void clickOnStudentGroups() {
		logger.info("Starting of clickOnStudentGroups method");

		this.imgStudentGroups.click();

		logger.info("Ending of clickOnStudentGroups method");
	}
	
	public void clickOnHeaderBackButton() {
		logger.info("Starting of clickOnHeaderBackButton method");

		this.btnHeaderBack.click();

		logger.info("Ending of clickOnHeaderBackButton method");
	}
	
	public String getParticipantsInfoTxt() {
		logger.info("Starting of getParticipantsInfoTxt method");
		
		String participantsCount = lblParticipantsInfo.getText().substring(12, 16);
		
		logger.info("Ending of getParticipantsInfoTxt method");
		
		return participantsCount;
	}
	
	public int getParticipantCountTxt() {
		logger.info("Starting of getParticipantCountTxt method");
		logger.info("Ending of getParticipantCountTxt method");
		
		return participantCount.size();
	}
	
	public boolean getStudentGroupsTxt() {
		logger.info("Starting of getStudentGroupsTxt method");
		logger.info("Ending of getStudentGroupsTxt method");
		
		return lblStudentGroups.isDisplayed();
	}
		
	public String getStudentGroupsInfoTxt() {
		logger.info("Starting of getStudentGroupsInfoTxt method");
		logger.info("Ending of getStudentGroupsInfoTxt method");
		
		return lblStudentGroupsInfo.getText();
	}	

	public void clickOnDeleteGroup() {
		logger.info("Starting of clickOnDeleteGroup method");

		this.lblDeleteGroup.click();
		
		logger.info("Ending of clickOnDeleteGroup method");
	}
	
	public void clickOnLeaveGroup() {
		logger.info("Starting of clickOnLeaveGroup method");

		this.lblLeaveGroup.click();
		
		logger.info("Ending of clickOnLeaveGroup method");
	}
	
	public void clickOnDeleteButton() {
		logger.info("Starting of clickOnDeleteButton method");

		this.btnDelete.click();
		
		logger.info("Ending of clickOnDeleteButton method");	
	}
	
	public void clickOnVertionIconInGroupInformation() {
		logger.info("Starting of clickOnVertionIconInGroupInformation method");

		this.mnuVerticalIconInGroupInformation.click();
		
		logger.info("Ending of clickOnVertionIconInGroupInformation method");
	}
	
	public void clickOnLeaveButton() {
		logger.info("Starting of clickOnLeaveButton method");

		this.btnLeave.click();
		
		logger.info("Ending of clickOnLeaveButton method");
	}
	
	public void clickOnStudentGroup(String groupName) {
		logger.info("Starting of clickOnStudentGroup method");
		
		this.explicitWait(lblListStudentGroupContainer);
		this.pickFromWebElemetList(lblListStudentGroupContainer,groupName);
		this.explicitWait(lblStudentGroupName);
		this.clickOnWebElement(lblStudentGroupName);
	//	this.lblStudentGroupName.click();
		
		logger.info("Ending of clickOnStudentGroup method");
	}
	
	public void clickOnLeaveStudentGroup(String groupName) {
		logger.info("Starting of clickOnLeaveStudentGroup method");
		
		this.explicitWait(lblListStudentGroupContainer);
		this.pickFromWebElemetList(lblListStudentGroupContainer,groupName);
		this.explicitWait(lblLeaveStudentGroupName);
		this.lblLeaveStudentGroupName.click();
		
		logger.info("Ending of clickOnLeaveStudentGroup method");
	}
	
	public void setSearchBarInStudentsTab(String strStudentName) {
		logger.info("Starting setSearchBarInStudentsTab method");
		
        this.explicitWait(txtSearchBarInStudentTab);
		this.txtSearchBarInStudentTab.click();
		this.txtSearchBarInStudentTab.sendKeys(strStudentName);

		logger.info("Ending setSearchBarInStudentsTab method");
	}
	
	public void clickOnStudentsTab() {
		logger.info("Starting of clickOnStudentsTab method");

		this.lblStudentsTab.click();
	
		logger.info("Ending of clickOnStudentsTab method");
	}
	
	public void clickOnStudent() {
		logger.info("Starting of clickOnStudent method");

		this.lblStudent.click();
	
		logger.info("Ending of clickOnStudent method");
	}
	
	public void clickOnProfileChatOption() {
		logger.info("Starting of clickOnProfileChatOption method");

		this.imgProfileChatOption.click();;
	
		logger.info("Ending of clickOnProfileChatOption method");
	}
	
	
	public String getStudentGroupNameTxt() {
		logger.info("Starting of getStudentGroupNameTxt method");
		logger.info("Ending of getStudentGroupNameTxt method");
		
		return lblStudentGroupName.getText();
	}
	
	public String getHeaderDeleteConfirmationTxt() {
		logger.info("Starting of getHeaderDeleteConfirmationTxt method");
		logger.info("Ending of getHeaderDeleteConfirmationTxt method");
		
		this.explicitWait(lblHeaderDeleteConfirmation);
		
		return lblHeaderDeleteConfirmation.getText();
	}
	
	public String getStudentGroupsHeaderInfoTxt() {
		logger.info("Starting of getStudentGropsHeaderTxt method");
		logger.info("Ending of getStudentGropsHeaderTxt method");
		
		return studentGroupsHeaderInfo.getText();
	}
	
	public String getGroupHeaderNameTxt() {
		logger.info("Starting of getGroupHeaderNameTxt method");
		logger.info("Ending of getGroupHeaderNameTxt method");
		
		return lblGroupHeaderName.getText();
	}

	public String getStudentGroupHeaderNameTxt() {
		logger.info("Starting of getStudentGroupHeaderNameTxt method");
		logger.info("Ending of getStudentGroupHeaderNameTxt method");
		
		return lblStudentGroupName.getText();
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

	public String getHeaderConfirmationTxt() {
		logger.info("Starting of getHeaderConfirmationTxt method");
		logger.info("Ending of getHeaderConfirmationTxt method");
		
		System.out.println(lblHeaderConfirmationTxt.getText());
		
		return lblHeaderConfirmationTxt.getText();
	}
	
	public String getDeleteGroupTxt() {
		logger.info("Starting of getDeleteGroupTxt method");
		
		this.explicitWait(msgDeleteGroup);
		
		logger.info("Ending of getDeleteGroupTxt method");
		
		return msgDeleteGroup.getText();
	}
	
	public String getLeftGroupTxt() {
		logger.info("Starting of getLeftGroupTxt method");
		
		this.explicitWait(msgLeftGroup);
		
		logger.info("Ending of getLeftGroupTxt method");
		
		return msgLeftGroup.getText();
	}
	
	
}