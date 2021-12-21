package com.classplusapp.mobile.chat.pages.student;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.touch.TouchActions;

import com.classplusapp.mobile.chat.pages.login.VisualComparisionPage;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileElement;
import io.appium.java_client.android.AndroidTouchAction;
import io.appium.java_client.touch.LongPressOptions;
import io.appium.java_client.touch.offset.ElementOption;

public class StudentToTutorConversationPage{

	private By chatsIcon = By.xpath("//android.widget.FrameLayout[2]/android.widget.ImageView");

	private By searchEditBox = By.xpath("//android.widget.TextView[@text = 'Search by name']");

	private By specificUserProfile = By	.xpath("//android.widget.TextView[@text = 'Gunjan Gupta']");
	
	private By downloadDocFile = By.id("co.classplus.app.test:id/imageView_download_left");
	
	private By downloadImgFile = By.xpath("	//android.widget.RelativeLayout[2]/android.widget.LinearLayout[1]/android.widget.LinearLayout[1]/android.widget.LinearLayout[1]/android.widget.RelativeLayout/android.widget.ImageView");
	
	private By downloadAudioFile = By.xpath("//android.widget.RelativeLayout[3]/android.widget.LinearLayout[1]/android.widget.LinearLayout[1]/android.widget.LinearLayout[1]/android.widget.RelativeLayout/android.widget.ImageView");

	private By viewDocFile = By.id("co.classplus.app.test:id/message_left");

	private By viewImgFile = By.xpath("//android.widget.RelativeLayout[2]//android.widget.ImageView");
	
	private By viewAudioFile = By.xpath("//android.widget.RelativeLayout[3]//android.widget.ImageView");

	private By openDocFile = By.xpath("//android.widget.TextView[@text = 'Drive PDF Viewer']");
	
	private By openImgFile = By.xpath("//android.widget.LinearLayout[1]/android.widget.FrameLayout/android.widget.ImageView");
	
	private By openAudioFile = By.xpath("//android.widget.LinearLayout[1]/android.widget.FrameLayout/android.widget.ImageView");

	private By navigateFromDoc = By.xpath("//android.widget.ImageButton");
	
	private By navigateFromImgGallery = By.xpath("com.miui.gallery:id/iv_back");
	
	private By enablePermissionsAcceptButton = By.id("co.classplus.app.test:id/btn_accept");

	private By staggingClassplusAllowButton1 = By.id("com.android.permissioncontroller:id/permission_allow_button");

	private By textMsg = By.xpath("//android.widget.EditText[@text = 'Write something here…']");

	private By sendButton = By.id("co.classplus.app.test:id/layoutSendChatMessage");

	private By fabSendButton = By.id("co.classplus.app.test:id/fabDoneDoodle");

	private By attachFile = By.id("co.classplus.app.test:id/layoutAttachment");

	private By selectDocument = By.id("co.classplus.app.test:id/tv_option_1");

	private By showRootsIcon = By.xpath("//android.widget.ImageButton[@content-desc = 'Show roots']");
	
	private By Downloads = By.xpath("//android.widget.LinearLayout/android.widget.LinearLayout/android.widget.TextView[@text = 'Downloads']");
		
	private By selectTextFile = By.xpath("//android.widget.TextView[@text = 'sample (1).pdf']");

	private By doneButton = By.id("co.classplus.app.test:id/action_done");
	
	private By selectImage = By.id("co.classplus.app.test:id/tv_option_2");

	private By selectMedia = By.xpath("//android.widget.RelativeLayout[2]/android.view.View");

	private By selectimageFromMedia = By.xpath(	"//android.widget.ImageView");

	private By cancelButton = By.xpath("//android.widget.TextView[@text = 'CANCEL']");

	private By audioRecordButton = By.xpath("//android.widget.LinearLayout[2]/android.widget.ImageView");

	private By recordButton = By.xpath("//android.widget.Button[@text = 'TAP AND HOLD TO RECORD']");
	
	private By threeDotsIcon = By.id("co.classplus.app.test:id/imageViewInfo");
	 
	private By muteOrUnmuteConversation = By.id("co.classplus.app.test:id/tv_option_2");
	  
	private By clearConversation = By.id("co.classplus.app.test:id/tv_option_3");
	  
	private By reportConversation = By.id("co.classplus.app.test:id/tv_option_5");
	  
	private By reportCheckBox = By.xpath("//android.view.ViewGroup[1]/android.widget.CheckBox");
	  
	private By reportSubmitButton = By.id("co.classplus.app.test:id/btn_submit");
	  
	private By backIcon =  By.id("co.classplus.app.test:id/iv_back");
	
	private By okayButton = By.id("co.classplus.app.test:id/tv_done");
	
	private By studentGrp = By.xpath("//android.widget.TextView[@text = 'OrangeGrp']");
	
	private By batchesIcon = By.xpath("//android.widget.TextView[@text = 'Batches']");
	
	private By searchEditBoxInBatches = By.id("co.classplus.app.test:id/search_src_text");
	
	private By specificBatch = By.xpath("//android.widget.TextView[@text = 'Rupa Batch']");
			
	private By assignmentTab = By.xpath("//android.widget.TextView[@text = 'ASSIGNMENTS']");
	
	private By assignmentCard = By.xpath("//android.widget.TextView[@text = 'Test one']");
	
	private By talkToTutor = By.id("co.classplus.app.test:id/tv_talk");
	
	private AppiumDriver<MobileElement> driver = null;
	
	public MobileElement scrollToElement = null;

	private static final Logger logger = Logger.getLogger(StudentToTutorConversationPage.class.getName());
	
	public StudentToTutorConversationPage(AppiumDriver<MobileElement> driver) {
		
		this.driver = driver;
		 
	}
	
	public void clickOnChatsIcon(){
		logger.info("Starting of clickOnChatsIcon method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(chatsIcon).click();
		
		try {
			Thread.sleep(10000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		logger.info("Ending of clickOnChatsIcon method");
	}

	public void clickOnSpecificTutorMessageCard(){
		logger.info("Starting of clickOnSpecificTutorMessageCard method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		driver.findElement(specificUserProfile).click();

		logger.info("Ending of clickOnSpecificTutorMessageCard method");
	}
	
	public void clickOnBatchesIcon(){
		logger.info("Starting of clickOnBatchesIcon method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(batchesIcon).click();

		logger.info("Ending of clickOnBatchesIcon method");
	}

	public void clickOnSearchForBatch(){
		logger.info("Starting of clickOnSearchForBatch method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(searchEditBox).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		driver.findElement(searchEditBoxInBatches).sendKeys("Rupa Batch");

		logger.info("Ending of clickOnSearchForBatch method");
	}
	
	public void clickOnSpecificBatch(){
		logger.info("Starting of clickOnSpecificBatch method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		driver.findElement(specificBatch).click();

		logger.info("Ending of clickOnSpecificBatch method");
	}
	
	public void clickOnAssignmentTab(){
		logger.info("Starting of clickOnAssignmentTab method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(assignmentTab).click();

		logger.info("Ending of clickOnAssignmentTab method");
	}
	
	public void clickOnAssignment(){
		logger.info("Starting of clickOnAssignment method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		driver.findElement(assignmentCard).click();

		logger.info("Ending of clickOnAssignment method");
	}
	
	public void clickOnTalkToTutor(){
		logger.info("Starting of clickOnTalkToTutor method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(talkToTutor).click();

		logger.info("Ending of clickOnTalkToTutor method");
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
		
		driver.findElement(showRootsIcon).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		driver.findElement(Downloads).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(selectTextFile).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(doneButton).click();

		try {
			Thread.sleep(1000);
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
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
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
		
	public void clickOnDeleteConversationStudentEnd(){
		 logger.info("Starting of clickOnDeleteConversationStudentEnd method");
			 
		 driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
			
		 driver.findElement(okayButton).click();
			
		 logger.info("Ending of clickOnDeleteConversationStudentEnd method"); 
	}
		
	public void clickOnDocumentFile(){
		logger.info("Starting of clickOnDocumentFile method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		try {
			Thread.sleep(10000);
		} catch (InterruptedException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}

		driver.findElement(downloadDocFile).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(enablePermissionsAcceptButton).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(staggingClassplusAllowButton1).click();
		
		//driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(viewDocFile).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		//driver.findElement(openDocFile).click();
		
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

	public void clickOnImageFile(){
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

	public void clickOnAudioFile(){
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
		
	public void clickOnBackIcon(){
		logger.info("Starting of clickOnBackIcon method");
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		driver.findElement(backIcon).click();

		logger.info("Ending of clickOnBackIcon method");
	}
	
	//student group card
	public void clickOnStudentGroup()
	{
		logger.info("Starting of clickOnStudentGroup method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		driver.findElement(studentGrp).click();
		
		logger.info("Ending of clickOnStudentGroup method");
	}
}
