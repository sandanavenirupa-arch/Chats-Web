package com.classplusapp.chats.student.pages;

import java.util.concurrent.TimeUnit;

import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.classplusapp.chats.tutor.pages.TutorToStudentConversationPage;

import io.appium.java_client.AppiumDriver;
import java.time.Duration;
import java.util.concurrent.TimeUnit;
import io.appium.java_client.touch.offset.ElementOption;
import io.appium.java_client.MobileElement;
import io.appium.java_client.android.AndroidTouchAction;
import io.appium.java_client.touch.LongPressOptions;

public class StudentInBatchChatGroupPage{

	private By chatsIcon = By.xpath("//android.widget.FrameLayout[2]/android.widget.ImageView");

	private By searchByName = By.id("co.classplus.app.test:id/tv_search");

	private By specificGroup = By.id("co.classplus.app.test:id/search_src_text");

	private By specificBatchChatGroup = By.xpath("//android.widget.TextView[@text = 'Organic']");

	private By textMsg = By.xpath("//android.widget.EditText[@text = 'Write something here…']");

	private By sendButton = By.id("co.classplus.app.test:id/layoutSendChatMessage");

	private By attachFile = By.id("co.classplus.app.test:id/layoutAttachment");

	private By selectDocument = By.id("co.classplus.app.test:id/tv_option_1");

	private By selectTextFile = By.xpath("//android.widget.TextView[@text = 'ceda7ece-20bd-4944-bccc-24626c5536bf']");

	private By doneButton = By.id("co.classplus.app.test:id/action_done");
	
	private By selectImage = By.id("co.classplus.app.test:id/tv_option_2");

	private By selectMedia = By.xpath("//android.widget.RelativeLayout[2]/android.view.View");

	private By selectimageFromMedia = By.xpath(	"//android.widget.FrameLayout[1]/android.widget.LinearLayout[1]/android.widget.FrameLayout[1]/android.widget.LinearLayout[1]/android.widget.FrameLayout[1]/android.widget.RelativeLayout[1]/androidx.recyclerview.widget.RecyclerView[1]/android.widget.RelativeLayout[1]/android.widget.ImageView[1]");

	private By audioRecordButton = By.xpath("//android.widget.LinearLayout[2]/android.widget.ImageView");

	private By recordButton = By.xpath("//android.widget.Button[@text = 'TAP AND HOLD TO RECORD']");
	
	private By fabSendButton = By.id("co.classplus.app.test:id/fabDoneDoodle");
	
	private By enablePermissionsAcceptButton = By.id("co.classplus.app.test:id/btn_accept");
	
	private By staggingClassplusAllowButton1 = By.id("com.android.permissioncontroller:id/permission_allow_button");

    private By threeDotsIcon =  By.id("co.classplus.app.test:id/imageViewInfo");

	private By reportConversation = By.xpath("//android.widget.TextView[@text = 'Report conversation']");

	private By reportCheckBox = By.xpath("//android.view.ViewGroup[1]/android.widget.CheckBox");

	private By reportSubmitButton = By.xpath("//android.widget.Button[@text = 'Submit']");

	private By threedotsicon1 = By
			.xpath("//android.view.ViewGroup/android.widget.RelativeLayout/android.widget.ImageView");

	private By clearConversation = By.xpath("//android.widget.TextView[@text = 'Clear conversation']");

	private By threedotsicon2 = By
			.xpath("//android.view.ViewGroup/android.widget.RelativeLayout/android.widget.ImageView");

	private By batchInformation = By.xpath("//android.widget.TextView[@text = 'Batch Information']");

	private By specificUserProfile = By.xpath("//android.widget.TextView[@text = 'Roopa']");

	private By cancelButton = By.id("co.classplus.app.test:id/tv_cancel");

	private By backIcon =  By.id("co.classplus.app.test:id/iv_back");

	private By threedotsicon3 = By
			.xpath("//android.view.ViewGroup/android.widget.RelativeLayout/android.widget.ImageView");

	private By turnOffOrOnReplies = By.id("co.classplus.app.test:id/tv_option_1");

	private By cancel1 = By.id("co.classplus.app.test:id/tv_cancel");

	private By threedotsicon4 = By
			.xpath("//android.view.ViewGroup/android.widget.RelativeLayout/android.widget.ImageView");

	private By muteOrUnmuteConversation = By.xpath("//android.widget.TextView[@text = 'Unmute conversation']");

	private By cancel2 = By.id("co.classplus.app.test:id/tv_cancel");

	private AppiumDriver<MobileElement> driver = null;

	private static final Logger logger = Logger.getLogger(StudentInBatchChatGroupPage.class.getName());

	public StudentInBatchChatGroupPage(AppiumDriver<MobileElement> driver) {

		this.driver = driver;

	}

	public void clickOnChatsIcon() {
		logger.info("Starting of clickOnChatsIcon method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(chatsIcon).click();

		logger.info("Ending of clickOnChatsIcon method");
	}

	public void clickOnSpecificBatchChatGroup() {
		logger.info("Starting of clickOnSpecificBatchChatGroup method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(specificBatchChatGroup).click();

		logger.info("Ending of clickOnSpecificBatchChatGroup method");
	}
	
	public void clickOnSendTextMessage(String message){
		logger.info("Starting of clickOnSendTextMessage method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(textMsg).sendKeys(message);

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(sendButton).click();

		logger.info("Ending of clickOnSendTextMessage method");
	}
	
	public void clickOnAttachDocumentFile(){
		logger.info("Starting of clickOnAttachDocumentFile method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(attachFile).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		driver.findElement(selectDocument).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(enablePermissionsAcceptButton).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(staggingClassplusAllowButton1).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(staggingClassplusAllowButton1).click();
	
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(selectTextFile).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(doneButton).click();

		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		logger.info("Ending of clickOnAttachDocumentFile method");
	}

	public void clickOnAttachImageFile(){
		logger.info("Starting of clickOnAttachImageFile method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		driver.findElement(attachFile).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(selectImage).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(selectMedia).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(selectimageFromMedia).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS); 

		driver.findElement(doneButton).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(fabSendButton).click();	

		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		logger.info("Ending of clickOnAttachImageFile method");
	}

	public void clickOnAudioRecordButton(){
		logger.info("Starting of clickOnAudioRecordButton method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(audioRecordButton).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(enablePermissionsAcceptButton).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(staggingClassplusAllowButton1).click();

		WebElement holdElement= driver.findElement(recordButton);
		AndroidTouchAction t = new AndroidTouchAction(driver);   

		  t.longPress(LongPressOptions.longPressOptions()
		  .withElement(ElementOption.element(holdElement))
		  .withDuration(Duration.ofMillis(5000)))
		  .release()
		  .perform();
		  
		logger.info("Ending of clickOnAudioRecordButton method");
	}
	
	public void clickOnClearConversation(){
		 logger.info("Starting of clickOnClearConversation method");
		 
		  driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		  driver.findElement(threeDotsIcon).click();
		  
		  driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		  
		  driver.findElement(clearConversation).click();
		  
		  logger.info("Ending of clickOnClearConversation method"); 
	}
		 
	public void clickOnReportConversation(){
		 logger.info("Starting of clickOnMoreOptionsIcon method");
		 
		 driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		 driver.findElement(threeDotsIcon).click();
		 
		 driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		 
		 driver.findElement(reportConversation).click();
		 
		 driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		 
		 driver.findElement(reportCheckBox).click();
		 
		 driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		 
		 driver.findElement(reportSubmitButton).click();
		  
		 logger.info("Ending of clickOnMoreOptionsIcon method"); 
	}

	public void clickOnBackIcon(){
		logger.info("Starting of clickOnBackIcon method");
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(backIcon).click();

		logger.info("Ending of clickAudioFile method");
	}
	
	public void clickOnCancelButton(){
		logger.info("Starting of clickOnCancelButton method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(attachFile).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(cancelButton).click();

		logger.info("Ending of clickOnCancelButton method");
	}
	
	public void clickOnMuteOrUnmuteConversation(){
		  logger.info("Starting of clickOnMuteOrUnmuteConversation method");
		  
		  driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		 
		  driver.findElement(threeDotsIcon).click();
		 
		  driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		  
		  driver.findElement(muteOrUnmuteConversation).click();
		  
		  logger.info("Ending of clickOnMuteOrUnmuteConversation method");
	}
	
	public void clickOnTurnOffOnReplies(){ 
		 logger.info("Starting of clickOnTurnOffOnReplies method");
			
		 driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		 driver.findElement(threeDotsIcon).click();
		 
		 driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		 driver.findElement(turnOffOrOnReplies).click();
			
		 logger.info("Starting of clickOnTurnOffOnReplies method");	
	}
	
	public void clickOnBatchInformation() {

		logger.info("Staring of clickOnBatchInformation method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(batchInformation).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
			
		//driver.findElement(specificUserProfile).click();

		logger.info("Ending of clickOnBatchInformation method");
	}
	
	public void clickOnIndividualTurnOffOnReplies()
	{
		 logger.info("Starting of clickOnIndividualTurnOffOnReplies method");
			
		 driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		 
		 driver.findElement(specificUserProfile).click();
		
		 driver.findElement(turnOffOrOnReplies).click();
			
		 logger.info("Starting of clickOnIndividualTurnOffOnReplies method");	
	}}
