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

	@FindBy(xpath = "//div[text()='Rupa'] ")  
	private WebElement lblStudentSenderName;
	
	@FindBy(xpath = "//div[@class='Item_item__1PDSu  item undefined ']/div/div/span[text()='Rupa']")  
	private WebElement txtStudentSenderName;

	@FindBy(xpath = "//div[@class='Item_item__1PDSu  item undefined ']/div/div/span[text()='Vijaya']")  
	private WebElement txtFacultySenderName;

	@FindBy(xpath = "//div[@class='Item_item__1PDSu  item undefined ']/div/div/span[text()='Rajeshwari']")  
	private WebElement txtParentSenderName;
	
	@FindBy(xpath = "//div[text()='Rajeshwari']")  
	private WebElement lblParentSenderName;
	
	@FindBy(xpath = "//div[@class='List_unseenHeader__RnECG']//following-sibling::div") 
	private List<WebElement> lblListOfSenderNames;
	
	@FindBy(xpath = "//div[@class='List_listContainer__1Rz3n']") 
	private List<WebElement> lblListStudentGroupContainer;
	
	@FindBy(xpath = "//div[text()='Successfully updated conversation']")
	private WebElement msgUpdatedGroupName;
	
	@FindBy(xpath = "//div[text()='Successfully left the group']")
	private WebElement msgLeftGroup;
	
	@FindBy(xpath = "//div[text()='Successfully deleted the group']")
	private WebElement msgDeleteGroup;
	
	@FindBy(xpath = "//li[text()='Delete Group']")
	private WebElement lblDeleteGroup;
	
	@FindBy(xpath = "//li[text()='Leave Group']")
	private WebElement lblLeaveGroup;
	
	@FindBy(xpath = "//div[text()='Are you sure you want to delete this chat group? This will be removed from your friends’ end as well.']")
	private WebElement lblHeaderDeleteConfirmation;

	@FindBy(xpath = "//div[text()='Are you sure you want to leave this chat group? All related information will be lost forever.']")
	private WebElement lblHeaderConfirmationTxt;
	
	@FindBy(xpath = "//button[text()='Delete']")
	private WebElement btnDelete;

	@FindBy(xpath = "//img[@src='/newApp/static/media/info.550547b5.svg']")
	private WebElement imgGroupInformation;
	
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
	
	@FindBy(xpath = "//img[@src='/newApp/static/media/studyGroup.60098d9c.svg']")
	private WebElement imgStudentGroups;
	
	@FindBy(xpath = "//span[@class='Header_studentGroups__1KRsz']")
	private WebElement lblStudentGroups;
	
	@FindBy(xpath = "//div[@class='List_studentviewingWarning__ulCGX']")
	private WebElement lblStudentGroupsInfo;
	
	@FindBy(xpath = "//button[text()='Leave']")
	private WebElement btnLeave;
	
	public TutorConversationPage(WebDriver driver) {
		super(driver);
		logger.info("Starting of StartBroadCastPage method");

		PageFactory.initElements(driver, this);

		logger.info("Starting of StartBroadCastPage method");
	}
	
	private static final Logger logger = Logger.getLogger(TutorConversationPage.class.getName());

	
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
	
	public void clickOnGroupInformation() {
		logger.info("Starting of clickOnGroupInformation method");

		this.imgGroupInformation.click();
		
		logger.info("Ending of clickOnGroupInformation method");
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
	
	public String getStudentGroupNameTxt() {
		logger.info("Starting of getStudentGroupNameTxt method");
		logger.info("Ending of getStudentGroupNameTxt method");
		
		return lblStudentGroupName.getText();
	}
	
	public String getParticipantsInfoTxt() {
		logger.info("Starting of getParticipantsInfoTxt method");
		logger.info("Ending of getParticipantsInfoTxt method");
		
		return lblParticipantsInfo.getText();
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

	public String getUpdatedGroupNameTxt() {
		logger.info("Starting of getUpdatedGroupNameTxt method");
		logger.info("Ending of getUpdatedGroupNameTxt method");
		
		return msgUpdatedGroupName.getText();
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
		logger.info("Ending of getLeftGroupTxt method");
		
		return msgLeftGroup.getText();
	}
	
	
}
