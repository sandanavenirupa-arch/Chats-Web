package com.classplusapp.web.pages.student;

import java.awt.image.BufferedImage;
import java.net.URL;
import java.util.List;

import javax.imageio.ImageIO;

import org.apache.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.classplusapp.web.pages.BaseClassplusAutomationPage;

public class StudentConversationPage extends BaseClassplusAutomationPage {

	@FindBy(xpath = "//span[text()='Assignments']")
	private WebElement lblAssignmentslabel;

	@FindBy(xpath = "//span[@class='headerValue']")
	private WebElement lblAssignmentsHeadinglabel;

	@FindBy(xpath = "//span[text()='Gunjan Gupta']")
	private WebElement lblSenderName;

	@FindBy(xpath = "//div[@class='Header_nameContainer__3MWIq']")
	private WebElement lblHeaderName;

	@FindBy(xpath = "//div[@class='List_unseenHeader__RnECG']//following-sibling::div")
	private List<WebElement> lblListOfSenderNames;

	@FindBy(xpath = "//div[text()='Rajitha'] ")
	private WebElement lblStudentSenderName;

	@FindBy(xpath = "//div[text()='Mallesh'] ")
	private WebElement lblStudent2SenderName;
	
	@FindBy(xpath = "//div[text()='Raghava'] ")
	private WebElement lblStudent3SenderName;

	/*
	 * @FindBy(xpath =
	 * "//div[@class='Item_item__1PDSu  item undefined ']/div/div/span[text()='Rupa']"
	 * ) private WebElement txtStudentSenderName;
	 */

	@FindBy(xpath = "//div[@class='Item_item__1PDSu  item undefined ']/div/div/span[text()='Rajitha']")
	private WebElement txtStudent1SenderName;

	@FindBy(xpath = "//div[@class='Item_item__1PDSu  item undefined ']/div/div/span[text()='Mallesh']")
	private WebElement txtStudent2SenderName;
	
	@FindBy(xpath = "//div[@class='Item_item__1PDSu  item undefined ']/div/div/span[text()='Raghava']")
	private WebElement txtStudent3SenderName;

	@FindBy(xpath = "//div[@class='List_listContainer__1Rz3n']")
	private List<WebElement> lblListStudentGroupContainer;

	@FindBy(xpath = "//span[text()='StudentCreatedGroup']")
	private WebElement lblStudentGroupName;

	@FindBy(xpath = "//span[text()='Assignments']")
	private WebElement lblAssignmentsTab;

	@FindBy(xpath = "//div[@class='twelve wide computer column assignmentHeading ml-3 pl-0']")
	private WebElement lblAssignmentHeading;

	@FindBy(xpath = "//div[text()='Talk to tutor']")
	private WebElement lblTalkToTutor;

	@FindBy(xpath = "//div[@class='ui transparent left icon input']")
	private WebElement icnSearch;

	@FindBy(xpath = "//p[text()='Rupa Batch']")
	private WebElement lblSearchBatchName;

	@FindBy(xpath = "//input[@value='StudentCreatedGroup']")
	private WebElement lblGroupName;

	public StudentConversationPage(WebDriver driver) {
		super(driver);
		logger.info("Starting of StudentConversationPage method");

		PageFactory.initElements(driver, this);

		logger.info("Starting of StudentConversationPage method");

	}

	private static final Logger logger = Logger.getLogger(StudentConversationPage.class.getName());

	public String getAssignmentslabel() {
		logger.info("Starting of getAssignmentslabel method");
		logger.info("Ending of getAssignmentslabel method");

		return lblAssignmentslabel.getText();
	}

	public String getAssignmentsHeadinglabel() {
		logger.info("Starting of getAssignmentsHeadinglabel method");
		logger.info("Ending of getAssignmentsHeadinglabel method");

		return lblAssignmentsHeadinglabel.getText();
	}

	public String getTalkToTutorlabel() {
		logger.info("Starting of getTalkToTutorlabel method");
		logger.info("Ending of getTalkToTutorlabel method");

		return lblTalkToTutor.getText();
	}

	public void clickOnStudentRecipient(String userName) {
		logger.info("Starting of clickOnStudentRecipient method");

		this.explicitWait(lblListOfSenderNames);
		this.pickFromWebElemetList(lblListOfSenderNames, userName);
		this.explicitWait(lblStudentSenderName);
		this.lblStudentSenderName.click();

		logger.info("Ending of clickOnStudentRecipient method");
	}

	public void clickOnStudent2Recipient(String userName) {
		logger.info("Starting of clickOnStudentRecipient method");

		this.explicitWait(lblListOfSenderNames);
		this.pickFromWebElemetList(lblListOfSenderNames, userName);
		this.explicitWait(lblStudent2SenderName);
		this.lblStudent2SenderName.click();

		logger.info("Ending of clickOnStudentRecipient method");
	}
	
	public void clickOnStudent3Recipient(String userName) {
		logger.info("Starting of clickOnStudentRecipient method");

		this.explicitWait(lblListOfSenderNames);
		this.pickFromWebElemetList(lblListOfSenderNames, userName);
		this.explicitWait(lblStudent3SenderName);
		this.lblStudent3SenderName.click();

		logger.info("Ending of clickOnStudentRecipient method");
	}

	public void clickOnStudentGroup(String groupName) {
		logger.info("Starting of clickOnStudentGroup method");

		this.explicitWait(lblListStudentGroupContainer);
		this.pickFromWebElemetList(lblListStudentGroupContainer, groupName);
		this.explicitWait(lblStudentGroupName);
		this.clickOnWebElement(lblStudentGroupName);
		// this.lblStudentGroupName.click();

		logger.info("Ending of clickOnStudentGroup method");
	}

	public void clickOnStudentCreatedGroupName(String userName) {
		logger.info("Starting of clickOnStudentCreatedGroupName method");

		this.explicitWait(lblListOfSenderNames);
		this.pickFromWebElemetList(lblListOfSenderNames, userName);
		this.explicitWait(lblStudentGroupName);
		this.lblStudentGroupName.click();

		logger.info("Ending of clickOnStudentCreatedGroupName method");
	}

	public void clickOnAssignmentsTab() {
		logger.info("Starting of clickOnAssignmentsTab method");

		this.lblAssignmentsTab.click();

		logger.info("Ending of clickOnAssignmentsTab method");
	}

	public void clickOnAssignmentsHeading() {
		logger.info("Starting of clickOnAssignmentsHeading method");

		this.lblAssignmentHeading.click();

		logger.info("Ending of clickOnAssignmentsHeading method");
	}

	public String getAssignmentHeading() {
		logger.info("Starting of getAssignmentHeading method");
		logger.info("Ending of getAssignmentHeading method");

		return lblAssignmentHeading.getText();
	}

	public void clickOnTalkToTutor() {
		logger.info("Starting of clickOnTalkToTutor method");

		this.lblTalkToTutor.click();

		logger.info("Ending of clickOnTalkToTutor method");
	}

	public String getStudent1SenderNameTxt() {
		logger.info("Starting of getStudentSenderNameTxt method");
		logger.info("Ending of getStudentSenderNameTxt method");

		return txtStudent1SenderName.getText();
	}

	public String getStudent2SenderNameTxt() {
		logger.info("Starting of getStudentSenderNameTxt method");
		logger.info("Ending of getStudentSenderNameTxt method");

		return txtStudent2SenderName.getText();
	}
	

	public String getStudent3SenderNameTxt() {
		logger.info("Starting of getStudentSenderNameTxt method");
		logger.info("Ending of getStudentSenderNameTxt method");

		return txtStudent3SenderName.getText();
	}

	public boolean getSenderNameTxt() {
		logger.info("Starting of getLblSenderNameTxt method");
		logger.info("Starting of getLblSenderNameTxt method");

		return lblSenderName.isDisplayed();
	}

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

	public String getGroupNameInGroupInformation() {
		logger.info("Starting of getGroupNameInGroupInformation method");

		this.explicitWait(lblGroupName);
		System.out.println(lblGroupName.getText());

		logger.info("Ending of getGroupNameInGroupInformation method");

		return lblGroupName.getAttribute("value");
	}


}