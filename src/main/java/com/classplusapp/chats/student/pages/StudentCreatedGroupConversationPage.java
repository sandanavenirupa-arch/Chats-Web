package com.classplusapp.chats.student.pages;

import java.util.concurrent.TimeUnit;

import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.touch.TouchActions;

import com.classplusapp.chats.tutor.pages.StartConversationPage;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileElement;

public class StudentCreatedGroupConversationPage {
	
	private By chatsIcon =  By.xpath("//android.widget.FrameLayout[2]/android.widget.ImageView");
	
	private By searchStudent = By.xpath("//android.widget.EditText[@text = 'Search by name or number']");

	private By specificUserProfile = By.xpath("//android.widget.TextView[@text = 'datascience']");
	
	private By enablePermissionsAcceptButton = By.id("co.classplus.app.test:id/btn_accept");
	
	private By staggingClassplusAllowButton1 = By.id("com.android.packageinstaller:id/permission_allow_button");
	
	private By textMsg = By.xpath("//android.widget.EditText[@text = 'Write something here…']");
	
	private By sendButton = By.id("co.classplus.app.test:id/layoutSendChatMessage");
	
	private By fabDoneButton = By.xpath("//android.widget.FrameLayout[1]/android.widget.LinearLayout[1]/android.widget.FrameLayout[1]/android.widget.LinearLayout[1]/android.widget.FrameLayout[1]/android.widget.RelativeLayout[1]/android.widget.ImageButton[1]");
	
	private By attachFile = By.id("co.classplus.app.test:id/layoutAttachment");
	
	private By selectDocument = By.id("co.classplus.app.test:id/tv_option_1");
	
	private By textFile = By.xpath("//android.widget.TextView[@text = 'TXT']");
	
	private By selectTextFile = By.xpath("//android.widget.TextView[@text = '21_20210914_114814']");
	
	private By doneButton = By.id("co.classplus.app.test:id/action_done");
	
	private By selectImage = By.id("co.classplus.app.test:id/tv_option_2");
	
	private By selectMedia = By.xpath("	//android.widget.RelativeLayout[2]/android.widget.ImageView");

	private By selectimageFromMedia = By.xpath("//android.widget.FrameLayout[1]/android.widget.LinearLayout[1]/android.widget.FrameLayout[1]/android.widget.LinearLayout[1]/android.widget.FrameLayout[1]/android.widget.RelativeLayout[1]/androidx.recyclerview.widget.RecyclerView[1]/android.widget.RelativeLayout[3]/android.widget.ImageView[1]");
	
	private By cancelButton = By.xpath("//android.widget.TextView[@text = 'CANCEL']");
	 
	private By audioRecordButton = By.xpath("//android.widget.LinearLayout[2]/android.widget.ImageView");
	
	private By recordButton = By.id("co.classplus.app.test:id/btnStartStopRecording");
	
	private By threeDotsIcon = By.id("co.classplus.app.test:id/imageViewInfo");
	
	private By turnOffOrOnReplies =  By.id("co.classplus.app.test:id/tv_option_1");
	
	private By muteOrUnmuteConversation =  By.id("co.classplus.app.test:id/tv_option_2");
	
	private By clearConversation =  By.id("co.classplus.app.test:id/tv_option_3");
	
	private By groupInformation =  By.id("co.classplus.app.test:id/tv_option_5");
	
	private By deleteGroup =  By.id("co.classplus.app.test:id/tv_option_6");
	
	private By confirmationDeleteGroup =  By.id("co.classplus.app.test:id/tv_done");
	
	private By reportConversation =  By.id("co.classplus.app.test:id/tv_option_7");
	
	private By reportCheckBox = By.xpath("//android.view.ViewGroup[1]/android.widget.CheckBox");
	
	private By reportSubmitButton = By.id("co.classplus.app.test:id/btn_submit");
	
	private By backIcon =  By.xpath("//android.widget.ImageButton[@content-desc = 'Navigate up']");
	
	private By popUp = By.xpath("android:id/content");
	
	private AppiumDriver<MobileElement> driver = null;

	private static final Logger logger = Logger.getLogger(StartConversationPage.class.getName());
	
	public StudentCreatedGroupConversationPage(AppiumDriver<MobileElement> driver) {
		
		this.driver = driver;
		
	}
	
	public void clickOnChatsIcon()
	{
		logger.info("Starting of clickOnChatsIcon method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(chatsIcon).click();
		
		logger.info("Ending of clickOnChatsIcon method");
	}
	
	public void clickOnSearchForStudent()
	{
		logger.info("Starting of tutorStudentChat method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
	/*	driver.findElement(searchStudent).sendKeys("datascience");
		driver.findElement(specificUserProfile).click();
		driver.findElement(enablePermissionsAcceptButton).click();
		driver.findElement(staggingClassplusAllowButton1).click();
		driver.findElement(staggingClassplusAllowButton1).click();*/
		driver.findElement(specificUserProfile).click();
		
		logger.info("Ending of tutorStudentChat method");
	}
	
	public void clickOnSendTextMessage() {
		
		logger.info("Starting of tutorStudentChat method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(textMsg).sendKeys("Hello Harish");
		driver.findElement(sendButton).click();
		
		logger.info("Ending of tutorStudentChat method");
		
	}
	
	public void clickOnAttachDocumentFile()
	{
		logger.info("Starting of tutorStudentChat method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(attachFile).click();
		driver.findElement(selectDocument).click();
		driver.findElement(enablePermissionsAcceptButton).click();
		driver.findElement(staggingClassplusAllowButton1).click();
		driver.findElement(staggingClassplusAllowButton1).click();
		driver.findElement(textFile).click();
		driver.findElement(selectTextFile).click();
		driver.findElement(doneButton).click();
		
		logger.info("Ending of tutorStudentChat method");
	}
	
	public void clickOnAttachImageFile()
	{
		logger.info("Starting of tutorStudentChat method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		driver.findElement(attachFile).click();
		driver.findElement(selectImage).click();
		driver.findElement(selectMedia).click();
		driver.findElement(selectimageFromMedia).click();
		driver.findElement(doneButton).click();
		driver.findElement(fabDoneButton).click();
		
		logger.info("Ending of tutorStudentChat method");
	}
	
	public void clickOnCancelButton()
	{
		logger.info("Starting of tutorStudentChat method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(attachFile).click();
		driver.findElement(cancelButton).click();
		
		logger.info("Ending of tutorStudentChat method");
	}
	
	public void clickOnAudioRecordButton()
	{
		logger.info("Starting of clickOnAudioRecordButton method");

	/*
		if()
		{
		
		}else
		{
			driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
			driver.findElement(audioRecordButton).click();
			driver.findElement(enablePermissionsAcceptButton).click();
			driver.findElement(staggingClassplusAllowButton1).click();
			
			TouchActions action =new TouchActions(driver);
			action.longPress(driver.findElement(recordButton));
			action.perform();
			action.release();
		}
		*/
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(audioRecordButton).click();
		driver.findElement(enablePermissionsAcceptButton).click();
		driver.findElement(staggingClassplusAllowButton1).click();
		driver.findElement(staggingClassplusAllowButton1).click();
			MobileElement ele =driver.findElement(recordButton) ;
		TouchActions action =new TouchActions(driver);
		action.longPress(ele);
		action.perform();
		action.release();
		
		logger.info("Ending of clickOnAudioRecordButton method");
	}
	
	public void clickOnMuteOrUnmuteConversation()
	{
		logger.info("Starting of clickOnMuteOrUnmuteConversation method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(threeDotsIcon).click();
		driver.findElement(muteOrUnmuteConversation).click();
		driver.findElement(threeDotsIcon).click();
		driver.findElement(muteOrUnmuteConversation).click();
		
		logger.info("Ending of clickOnMuteOrUnmuteConversation method");
	}
	
	public void clickOnClearConversation()
	{
		logger.info("Starting of clickOnClearConversation method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(threeDotsIcon).click();
		driver.findElement(clearConversation).click();

		logger.info("Ending of clickOnClearConversation method");
	}

	public void clickOnDeleteGroup()
	{
		logger.info("Starting of clickOnDeleteGroup method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(threeDotsIcon).click();
		driver.findElement(deleteGroup).click();
		driver.findElement(confirmationDeleteGroup).click();

		logger.info("Ending of clickOnDeleteGroup method");
	}
	
	public void clickOnReportConversation()
	{
		logger.info("Starting of clickOnMoreOptionsIcon method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(threeDotsIcon).click();
		driver.findElement(reportConversation).click();
		driver.findElement(reportCheckBox).click();
		driver.findElement(reportSubmitButton).click();

		logger.info("Ending of clickOnMoreOptionsIcon method");
	}
	

}
