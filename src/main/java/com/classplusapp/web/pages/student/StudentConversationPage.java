package com.classplusapp.web.pages.student;

import java.util.List;

import org.apache.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.classplusapp.web.pages.BaseClassplusAutomationPage;
import com.classplusapp.web.pages.tutor.TutorConversationPage;

public class StudentConversationPage  extends BaseClassplusAutomationPage {
	
	@FindBy(xpath = "//span[text()='Gunjan Gupta']")//div[@class='List_senderName__UvVhm']/div
	private WebElement lblSenderName;
	
	@FindBy(xpath = "//div[@class='Header_nameContainer__3MWIq']")
	private WebElement lblHeaderName;
	
	@FindBy(xpath = "//div[@class='List_unseenHeader__RnECG']//following-sibling::div")  
	private List<WebElement> lblListOfSenderNames;
	
	@FindBy(xpath = "//div[text()='Rajitha'] ")  
	private WebElement lblStudentSenderName;
	
	@FindBy(xpath = "//div[text()='Mallesh'] ")  
	private WebElement lblStudent2SenderName;
	
	/*@FindBy(xpath = "//div[@class='Item_item__1PDSu  item undefined ']/div/div/span[text()='Rupa']")  
	private WebElement txtStudentSenderName;*/
	
	@FindBy(xpath = "//div[@class='Item_item__1PDSu  item undefined ']/div/div/span[text()='Rajitha']")  
	private WebElement txtStudent1SenderName;

	@FindBy(xpath = "//div[@class='Item_item__1PDSu  item undefined ']/div/div/span[text()='Mallesh']")  
	private WebElement txtStudent2SenderName;
	
	@FindBy(xpath = "//div[@class='List_listContainer__1Rz3n']") 
	private List<WebElement> lblListStudentGroupContainer;
	
	@FindBy(xpath = "//span[text()='StudentCreatedGroup']")
	private WebElement lblStudentGroupName;

	public StudentConversationPage(WebDriver driver) {
		super(driver);
		logger.info("Starting of StudentConversationPage method");

		PageFactory.initElements(driver, this);

		logger.info("Starting of StudentConversationPage method");
		
	}
	
	private static final Logger logger = Logger.getLogger(StudentConversationPage.class.getName());
	
	public void clickOnStudentRecipient(String userName) {
		logger.info("Starting of clickOnStudentRecipient method");
		
		this.explicitWait(lblListOfSenderNames);
		this.pickFromWebElemetList(lblListOfSenderNames,userName);
		this.explicitWait(lblStudentSenderName);
		this.lblStudentSenderName.click();
		
		logger.info("Ending of clickOnStudentRecipient method");
	}
	
	public void clickOnStudent2Recipient(String userName) {
		logger.info("Starting of clickOnStudentRecipient method");
		
		this.explicitWait(lblListOfSenderNames);
		this.pickFromWebElemetList(lblListOfSenderNames,userName);
		this.explicitWait(lblStudent2SenderName);
		this.lblStudent2SenderName.click();
		
		logger.info("Ending of clickOnStudentRecipient method");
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
	
	public boolean getSenderNameTxt() {
		logger.info("Starting of getLblSenderNameTxt method");
		logger.info("Starting of getLblSenderNameTxt method");
		
		return lblSenderName.isDisplayed();
	}

	
}
