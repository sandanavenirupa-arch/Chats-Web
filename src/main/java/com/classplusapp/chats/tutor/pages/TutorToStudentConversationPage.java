package com.classplusapp.chats.tutor.pages;

import java.util.concurrent.TimeUnit;
import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.interactions.touch.TouchActions;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileElement;

public class TutorToStudentConversationPage {

	private By chatsIcon =  By.xpath("//android.widget.FrameLayout[2]/android.widget.ImageView");
	
	private By moreOptionsIcon =  By.id("co.classplus.app.test:id/fabChat");
	
	private By startConversation = By.xpath("//android.widget.TextView[@text = 'Start a Conversation']");
	
	private By searchStudent = By.xpath("//android.widget.EditText[@text = 'Search by name or number']");

	private By specificUserProfile = By.xpath("//android.widget.LinearLayout[7]//android.widget.TextView[@text = 'Harish']");
	
	private By enablePermissionsAcceptButton = By.id("co.classplus.app.test:id/btn_accept");
	
	private By staggingClassplusAllowButton1 = By.id("com.android.packageinstaller:id/permission_allow_button");
	
	private By textMsg = By.xpath("//android.widget.EditText[@text = 'Write something here…']");
	
	private By sendButton = By.id("co.classplus.app.test:id/layoutSendChatMessage");
	
	private By fabSendButton = By.id("co.classplus.app.test:id/fabDoneDoodle");
	
	private By attachFile = By.id("co.classplus.app.test:id/layoutAttachment");
	
	private By selectDocument = By.id("co.classplus.app.test:id/tv_option_1");
	
	private By textFile = By.xpath("//android.widget.TextView[@text = 'TXT']");
	
	private By selectTextFile = By.xpath("//androidx.viewpager.widget.ViewPager/android.widget.RelativeLayout");
	
	private By doneButton = By.xpath("//android.widget.TextView[@text = 'DONE']");
	
	private By selectImage = By.id("co.classplus.app.test:id/tv_option_2");
	
	private By selectMedia = By.xpath("//android.widget.RelativeLayout[2]/android.view.View");
	
	private By selectimageFromMedia = By.xpath("//android.widget.FrameLayout[1]/android.widget.LinearLayout[1]/android.widget.FrameLayout[1]/android.widget.LinearLayout[1]/android.widget.FrameLayout[1]/android.widget.RelativeLayout[1]/androidx.recyclerview.widget.RecyclerView[1]/android.widget.RelativeLayout[3]/android.widget.ImageView[1]");
	
	private By cancelButton = By.xpath("//android.widget.TextView[@text = 'CANCEL']");
	 
	private By audioRecordButton = By.xpath("//android.widget.LinearLayout[2]/android.widget.ImageView");
	
	private By recordButton = By.xpath("//android.widget.Button[@text = 'TAP AND HOLD TO RECORD']");
	
	private By threeDotsIcon = By.id("co.classplus.app.test:id/imageViewInfo");
	
	private By turnOffOrOnReplies =  By.id("co.classplus.app.test:id/tv_option_1");
	
	private By muteOrUnmuteConversation =  By.id("co.classplus.app.test:id/tv_option_2");
	
	private By clearConversation =  By.id("co.classplus.app.test:id/tv_option_3");
	
	private By groupInformation =  By.id("co.classplus.app.test:id/tv_option_5");
	
	private By deleteGroup =  By.id("co.classplus.app.test:id/tv_option_4");

	private By confirmationDeleteGroup =  By.id("co.classplus.app.test:id/tv_done");
	
	private By reportConversation =  By.id("co.classplus.app.test:id/tv_option_5");
	
	private By reportCheckBox = By.xpath("//android.view.ViewGroup[1]/android.widget.CheckBox");
	
	private By reportSubmitButton = By.id("co.classplus.app.test:id/btn_submit");
	
	private By backIcon =  By.xpath("//android.widget.ImageButton[@content-desc = 'Navigate up']");
	
	private By popUp = By.xpath("android:id/content");
	
	private AppiumDriver<MobileElement> driver = null;

	private static final Logger logger = Logger.getLogger(TutorToStudentConversationPage.class.getName());
	
	public TutorToStudentConversationPage(AppiumDriver<MobileElement> driver) {
		
		this.driver = driver;
		
	}
	
	public void clickOnChatsIcon()
	{
		logger.info("Starting of clickOnChatsIcon method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(chatsIcon).click();
		
		logger.info("Ending of clickOnChatsIcon method");
	}
	
	public void clickOnMoreOptionsIcon()
	{
		logger.info("Starting of clickOnMoreOptionsIcon method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(moreOptionsIcon).click();

		logger.info("Ending of clickOnMoreOptionsIcon method");
	}
	
	public void clickOnStartConversation()
	{
		logger.info("Starting of clickOnStartConversation method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(startConversation).click();
		
		logger.info("Ending of clickOnStartConversation method");
	}
	
	public void clickOnSearchForStudent()
	{
		logger.info("Starting of clickOnSearchForStudent method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(searchStudent).sendKeys("Harish");
		
	//	driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		driver.findElement(specificUserProfile).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(enablePermissionsAcceptButton).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(staggingClassplusAllowButton1).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(staggingClassplusAllowButton1).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(specificUserProfile).click();
		
		logger.info("Ending of clickOnSearchForStudent method");
	}
	
	public void clickOnSendTextMessage() {
		
		logger.info("Starting of clickOnSendTextMessage method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(textMsg).sendKeys("Hello Harish");
		driver.findElement(sendButton).click();
		
		logger.info("Ending of clickOnSendTextMessage method");
		
	}
	
	public void clickOnAttachDocumentFile()
	{
		logger.info("Starting of clickOnAttachDocumentFile method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(attachFile).click();
		driver.findElement(selectDocument).click();
		driver.findElement(textFile).click();
		driver.findElement(selectTextFile).click();
		driver.findElement(doneButton).click();
		
		logger.info("Ending of clickOnAttachDocumentFile method");
	}
	
	public void clickOnAttachImageFile()
	{
		logger.info("Starting of clickOnAttachImageFile method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(attachFile).click();
		driver.findElement(selectImage).click();
		driver.findElement(selectMedia).click();
		driver.findElement(selectimageFromMedia).click();
		driver.findElement(doneButton).click();
		driver.findElement(fabSendButton).click();
		
		logger.info("Ending of clickOnAttachImageFile method");
	}
	
	public void clickOnCancelButton()
	{
		logger.info("Starting of clickOnCancelButton method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(attachFile).click();
		driver.findElement(cancelButton).click();
		
		logger.info("Ending of clickOnCancelButton method");
	}
	
	public void clickOnAudioRecordButton()
	{
		logger.info("Starting of clickOnAudioRecordButton method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(audioRecordButton).click();
		driver.findElement(enablePermissionsAcceptButton).click();
		driver.findElement(staggingClassplusAllowButton1).click();
		
		TouchActions action =new TouchActions(driver);
		MobileElement ele = driver.findElement(recordButton);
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

