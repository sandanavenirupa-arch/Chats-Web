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
	

	public StudentConversationPage(WebDriver driver) {
		super(driver);
		logger.info("Starting of StudentConversationPage method");

		PageFactory.initElements(driver, this);

		logger.info("Starting of StudentConversationPage method");
		
	}
	
	private static final Logger logger = Logger.getLogger(StudentConversationPage.class.getName());
	
	public void clickOnRecipients(String userName) {
		logger.info("Starting of clickOnRecipients method");
		
		this.pickFromWebElemetList(lblListOfSenderNames,userName);
		this.lblSenderName.click();
		
		logger.info("Starting of clickOnRecipients method");
	}
	
	public boolean getLblSenderNameTxt() {
		logger.info("Starting of getLblSenderNameTxt method");
		logger.info("Starting of getLblSenderNameTxt method");
		
		return lblSenderName.isDisplayed();
	}

	
}
