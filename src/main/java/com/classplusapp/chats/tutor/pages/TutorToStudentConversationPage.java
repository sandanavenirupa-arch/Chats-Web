package com.classplusapp.chats.tutor.pages;

import java.util.concurrent.TimeUnit;
import io.appium.java_client.touch.offset.ElementOption;
import java.time.*;  
import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.touch.TouchActions;

import com.classplusapp.chats.login.pages.BaseAutomationPage;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileDriver;
import io.appium.java_client.MobileElement;
import io.appium.java_client.TouchAction;
import io.appium.java_client.android.AndroidTouchAction;
import io.appium.java_client.touch.LongPressOptions;

public class TutorToStudentConversationPage {
	
	private By chatsIcon = By.xpath("//android.widget.FrameLayout[2]/android.widget.ImageView");

	private By moreOptionsIcon = By.id("co.classplus.app.test:id/fabChat");

	private By startConversation = By.xpath("//android.widget.TextView[@text = 'Start a Conversation']");

	private By filtersIcon = By.xpath("//android.widget.TextView[@text = 'FILTERS']");

	private By selectRecipient = By.xpath("//android.widget.LinearLayout[1]/androidx.recyclerview.widget.RecyclerView[1]/android.widget.LinearLayout[1]/android.widget.CheckBox");;

	private By applyButton = By.xpath("//android.widget.Button[@text = 'APPLY']");

	private By searchStudent = By.id("co.classplus.app.test:id/et_search");

	private By specificUserProfile = By	.xpath("//android.widget.TextView[@text = 'Roopa']");

	private By enablePermissionsAcceptButton = By.id("co.classplus.app.test:id/btn_accept");

	private By staggingClassplusAllowButton1 = By.id("com.android.permissioncontroller:id/permission_allow_button");

	private By textMsg = By.xpath("//android.widget.EditText[@text = 'Write something here…']");

	private By sendButton = By.id("co.classplus.app.test:id/layoutSendChatMessage");

	private By fabSendButton = By.id("co.classplus.app.test:id/fabDoneDoodle");

	private By attachFile = By.id("co.classplus.app.test:id/layoutAttachment");

	private By selectDocument = By.id("co.classplus.app.test:id/tv_option_1");

	private By selectTextFile = By.xpath("//android.widget.TextView[@text = 'a7ed97cc-e8cf-4ea5-af5d-743c3919be39']");

	private By doneButton = By.xpath("//android.widget.TextView[@text = 'DONE']");

	private By selectImage = By.id("co.classplus.app.test:id/tv_option_2");

	private By selectMedia = By.xpath("//android.widget.RelativeLayout[2]/android.view.View");

	private By selectimageFromMedia = By.xpath(	"//android.widget.FrameLayout[1]/android.widget.LinearLayout[1]/android.widget.FrameLayout[1]/android.widget.LinearLayout[1]/android.widget.FrameLayout[1]/android.widget.RelativeLayout[1]/androidx.recyclerview.widget.RecyclerView[1]/android.widget.RelativeLayout[1]/android.widget.ImageView[1]");

	private By cancelButton = By.xpath("//android.widget.TextView[@text = 'CANCEL']");

	private By audioRecordButton = By.xpath("//android.widget.LinearLayout[2]/android.widget.ImageView");

	private By recordButton = By.xpath("//android.widget.Button[@text = 'TAP AND HOLD TO RECORD']");
	
	private By downloadDocFile = By.id("co.classplus.app.test:id/imageView_download_left");
	
	private By downloadImgFile = By.id("co.classplus.app.test:id/imageView_download_left");
	
	private By downloadAudioFile = By.id("co.classplus.app.test:id/imageView_download_left");

	private By viewDocFile = By.xpath("//android.widget.RelativeLayout[2]//android.widget.ImageView");
	
	private By viewImgFile = By.xpath("//android.widget.RelativeLayout[3]//android.widget.ImageView");
	
	private By viewAudioFile = By.xpath("//android.widget.RelativeLayout[4]//android.widget.ImageView");
	
	private By openDocFile = By.id("co.classplus.app.test:id/imageView_message_left");
	
	private By openImgFile = By.xpath("//android.widget.LinearLayout[1]/android.widget.FrameLayout/android.widget.ImageView");
	
	private By openAudioFile = By.xpath("//android.widget.LinearLayout[1]/android.widget.FrameLayout/android.widget.ImageView");
	
	private By navigateFromDoc = By.xpath("//android.widget.ImageButton");
	
	private By navigateFromImgGallery = By.xpath("com.miui.gallery:id/iv_back");
	
	private By threeDotsIcon = By.id("co.classplus.app.test:id/imageViewInfo");
	 
	private By turnOffOrOnReplies =  By.id("co.classplus.app.test:id/tv_option_1");
	 
	private By muteOrUnmuteConversation = By.id("co.classplus.app.test:id/tv_option_2");
	  
	private By clearConversation = By.id("co.classplus.app.test:id/tv_option_3");
	  
	private By deleteConversation = By.id("co.classplus.app.test:id/tv_option_4");
	  
	private By deleteButton = By.id("co.classplus.app.test:id/tv_done");
	  
	private By reportConversation = By.id("co.classplus.app.test:id/tv_option_5");
	  
	private By reportCheckBox = By.xpath("//android.view.ViewGroup[1]/android.widget.CheckBox");
	  
	private By reportSubmitButton = By.id("co.classplus.app.test:id/btn_submit");
	  
	private By backIcon =  By.id("co.classplus.app.test:id/iv_back");
	
	private By selectMessage = By.xpath("//android.widget.TextView[@text = 'hey']");
	
	private By deleteMessage = By.id("co.classplus.app.test:id/tv_option_1");
	
	private By copyMessage = By.id("co.classplus.app.test:id/tv_option_2");
	
	private By pasteOption = By.xpath("//androidx.recyclerview.widget.RecyclerView/android.widget.RelativeLayout/android.widget.RelativeLayout");
	
	private By editTextChatWindow = By.xpath("//android.widget.EditText");
	
	private By searchForBatch = By.id("co.classplus.app.test:id/search_src_text");
	
	private By specificBatch = By.xpath("//android.widget.TextView[@text = 'Rupa Batch']");
	
	private By studentsTab = By.xpath("//android.widget.TextView[@text = 'STUDENTS']");
	 
	private By chatIconInProfile  = By.xpath("co.classplus.app.test:id/item_start_conversation");
	
	private AppiumDriver<MobileElement> driver = null;
	


	private static final Logger logger = Logger.getLogger(TutorToStudentConversationPage.class.getName());

	public TutorToStudentConversationPage(AppiumDriver<MobileElement> driver) {

		this.driver = driver;

	}

	public void clickOnChatsIcon(){
		logger.info("Starting of clickOnChatsIcon method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(chatsIcon).click();

		logger.info("Ending of clickOnChatsIcon method");
	}
	
	public void clickOnSearchForBatch(){
		logger.info("Starting of clickOnSearchForBatch method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(searchForBatch).sendKeys("Rupa Batch");

		logger.info("Ending of clickOnSearchForBatch method");
	}
	
	public void clickOnSpecificBatch(){
		logger.info("Starting of clickOnSpecificBatch method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(specificBatch).click();

		logger.info("Ending of clickOnSpecificBatch method");
	}
	
	public void clickOnStudentsTab(){
		logger.info("Starting of clickOnStudentsTab method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(studentsTab).click();

		logger.info("Ending of clickOnStudentsTab method");
	}
	
	public void clickOnStudentProfile(){
		logger.info("Starting of clickOnStudentProfile method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(specificUserProfile).click();

		logger.info("Ending of clickOnStudentProfile method");
	}
	
	public void clickOnChatIconInProfile(){
		logger.info("Starting of clickOnChatIconInProfile method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(chatIconInProfile).click();

		logger.info("Ending of clickOnChatIconInProfile method");
	}
	
	
	public void clickOnMoreOptionsIcon(){
		logger.info("Starting of clickOnMoreOptionsIcon method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(moreOptionsIcon).click();

		logger.info("Ending of clickOnMoreOptionsIcon method");
	}

	public void clickOnStartConversation(){
		logger.info("Starting of clickOnStartConversation method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(startConversation).click();

		logger.info("Ending of clickOnStartConversation method");
	}

	public void clickOnFiltersIcon(){
		logger.info("Starting of clickOnFiltersIcon method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(filtersIcon).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(selectRecipient).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(applyButton).click();

		logger.info("Ending of clickOnFiltersIcon method");
	}

	public void clickOnSearchForStudent(String studentName){
		logger.info("Starting of clickOnSearchForStudent method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(searchStudent).sendKeys(studentName);

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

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

	//	driver.findElement(textFile).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(selectTextFile).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(doneButton).click();

		try {
			Thread.sleep(10000);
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

	public void clickOnCancelButton(){
		logger.info("Starting of clickOnCancelButton method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(attachFile).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(cancelButton).click();

		logger.info("Ending of clickOnCancelButton method");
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
	
	public void clickOnSpecificStudentMessageCard(){
		logger.info("Starting of clickOnSpecificStudentMessageCard method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		driver.findElement(specificUserProfile).click();

		logger.info("Ending of clickOnSpecificStudentMessageCard method");
	}

	public void clickOnMuteOrUnmuteConversation(){
		  logger.info("Starting of clickOnMuteOrUnmuteConversation method");
		  
		  driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		 
		  driver.findElement(threeDotsIcon).click();

		  driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		  
		  driver.findElement(muteOrUnmuteConversation).click();
		  
		  logger.info("Ending of clickOnMuteOrUnmuteConversation method");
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
		 
	public void clickOnTurnOffOnReplies(){ 
		 logger.info("Starting of clickOnTurnOffOnReplies method");
			
		 driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		 driver.findElement(threeDotsIcon).click();
		 
		 driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		 driver.findElement(turnOffOrOnReplies).click();
			
		 logger.info("Starting of clickOnTurnOffOnReplies method");	
	}

	public void clickOnDeleteConversation(){
			logger.info("Starting of clickOnDeleteConversation method");

			driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
			
			driver.findElement(threeDotsIcon).click();

			driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
			
			driver.findElement(deleteConversation).click();

			driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
			
			driver.findElement(deleteButton).click();
		
			logger.info("Ending of clickOnDeleteConversation method");
	}
	
	public void clickOnDocumentFile() {
		logger.info("Starting of clickOnDocumentFile method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(downloadDocFile).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(viewDocFile).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(openDocFile).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(navigateFromDoc).click();
		
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		logger.info("Ending of clickOnDocumentFile method");
	}

	public void clickOnImageFile() {
		logger.info("Starting of clickOnImageFile method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(downloadImgFile).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(viewImgFile).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(openImgFile).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(navigateFromImgGallery).click();
		
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		logger.info("Ending of clickOnImageFile method");
	}

	public void clickOnAudioFile() {
		logger.info("Starting of clickAudioFile method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(downloadAudioFile).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(viewAudioFile).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(openAudioFile).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.navigate().back();
		
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		logger.info("Ending of clickAudioFile method");
	}
	
	public void selectMessageToDelete() {
		logger.info("Starting of selectMessageToDelete method");
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		WebElement holdElement= driver.findElement(selectMessage);
		AndroidTouchAction t = new AndroidTouchAction(driver);   
		
		 t.longPress(LongPressOptions.longPressOptions()
				  .withElement(ElementOption.element(holdElement))
				  .withDuration(Duration.ofMillis(3000)))
				  .release()
				  .perform();
		 
		 
		 driver.findElement(threeDotsIcon).click();
			
		 driver.findElement(deleteMessage).click();
			
		logger.info("Ending of selectMessageToDelete method");
	}
	
	public void clickOnBackIcon() {
		logger.info("Starting of clickOnBackIcon method");
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(backIcon).click();

		logger.info("Ending of clickOnBackIcon method");
	}

	public void selectMessageToCopy() {
		
		logger.info("Starting of selectMessageToCopy method");
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		WebElement holdElement= driver.findElement(selectMessage);
		AndroidTouchAction t = new AndroidTouchAction(driver);   
		
		 t.longPress(LongPressOptions.longPressOptions()
				  .withElement(ElementOption.element(holdElement))
				  .withDuration(Duration.ofMillis(3000)))
				  .release()
				  .perform();
		 
		 
		 driver.findElement(threeDotsIcon).click();
		 
		 driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		 driver.findElement(copyMessage).click();
	
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		 driver.findElement(editTextChatWindow).click();
			
		 WebElement holdElement1= driver.findElement(editTextChatWindow);
		 AndroidTouchAction t1 = new AndroidTouchAction(driver);   
			
			 t1.longPress(LongPressOptions.longPressOptions()
					  .withElement(ElementOption.element(holdElement1))
					  .withDuration(Duration.ofMillis(3000)))
					  .release()
					  .perform();
			 
			 logger.info("longpress completed");
			 
			 driver.findElement(pasteOption).click();
			 
			 driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
			 
			 driver.findElement(fabSendButton).click();
		 
			
		logger.info("Ending of selectMessageToCopy method");
		
	}
}

