package com.classplusapp.mobile.chat.pages.student;

import java.time.Duration;
import java.util.concurrent.TimeUnit;
import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileElement;
import io.appium.java_client.android.AndroidTouchAction;
import io.appium.java_client.touch.LongPressOptions;
import io.appium.java_client.touch.offset.ElementOption;

public class StudentConversationPage{

	private By lblChats = By.xpath("//android.widget.FrameLayout[2]/android.widget.ImageView");

	private By searchEditBox = By.xpath("//android.widget.TextView[@text = 'Search by name']");

	private By lblSpecificUserProfile = By	.xpath("//android.widget.TextView[@text = 'Gunjan Gupta']");
	
	private By imgDownloadDocFile = By.id("co.classplus.app.test:id/imageView_download_left");
	
	private By imgDownloadImgFile = By.id("co.classplus.app.test:id/imageView_download_left");
	
	private By imgDownloadAudioFile = By.id("co.classplus.app.test:id/imageView_download_left");
	
	private By imgViewDocFile = By.id("co.classplus.app.test:id/imageView_message_left");
	
	private By imgViewAudioFile = By.id("co.classplus.app.test:id/imageView_message_left");

	private By openDocFile = By.id("android:id/button_once");
	
	private By openImgFile = By.id("co.classplus.app.test:id/imageView_message_left");
	
	private By btnNavigateFromDoc = By.id("com.yozo.vivo.office:id/yozopdf_title_bar_return");

	private By btnNavigateFromDocToChatPage =By.id("com.yozo.vivo.office:id/icon_back_im");
	
	private By btnNavigateBack = By.xpath("//android.widget.ImageButton[@content-desc = 'Navigate up']");
	
	private By btnEnablePermissionsAccept = By.id("co.classplus.app.test:id/btn_accept");

	private By btnStaggingClassplusAllow = By.id("com.android.permissioncontroller:id/permission_allow_button");

	private By lblTextMsg = By.xpath("//android.widget.EditText[@text = 'Write something here…']");

	private By btnSend= By.id("co.classplus.app.test:id/layoutSendChatMessage");

	private By btnFabSend = By.id("co.classplus.app.test:id/fabDoneDoodle");

	private By imgAttachFile = By.id("co.classplus.app.test:id/layoutAttachment");

	private By lblSelectDocument = By.id("co.classplus.app.test:id/tv_option_1");

	private By imgshowRootsIcon = By.xpath("//android.widget.ImageButton[@content-desc = 'Show roots']");
	
	private By lblDownloads = By.xpath("//android.widget.LinearLayout/android.widget.LinearLayout/android.widget.TextView[@text = 'Downloads']");
		
	private By lblSelectTextFile = By.xpath("//android.widget.TextView[@text = 'sample.pdf']");

	private By btnDone = By.id("co.classplus.app.test:id/action_done");
	
	private By lblSelectImage = By.id("co.classplus.app.test:id/tv_option_2");

	private By lblSelectMedia = By.xpath("//android.widget.RelativeLayout[2]/android.view.View");

	private By lblSelectimageFromMedia = By.xpath(	"//android.widget.ImageView");

	private By btnCancel = By.xpath("//android.widget.TextView[@text = 'CANCEL']");

	private By btnAudioRecord= By.xpath("//android.widget.LinearLayout[2]/android.widget.ImageView");

	private By btnRecord= By.xpath("//android.widget.Button[@text = 'TAP AND HOLD TO RECORD']");
	
	private By threeDotsIcon = By.id("co.classplus.app.test:id/imageViewInfo");
	 
	private By lblMuteOrUnmuteConversation = By.id("co.classplus.app.test:id/tv_option_2");
	  
	private By lblClearConversation = By.id("co.classplus.app.test:id/tv_option_3");
	  
	private By lblReportConversation = By.id("co.classplus.app.test:id/tv_option_5");
	  
	private By chkReport = By.xpath("//android.view.ViewGroup[1]/android.widget.CheckBox");
	  
	private By btnReportSubmit = By.id("co.classplus.app.test:id/btn_submit");
	  
	private By btnBackIcon =  By.id("co.classplus.app.test:id/iv_back");
	
	private By btnOkay= By.id("co.classplus.app.test:id/tv_done");
	
	private By lblStudentGrp = By.xpath("//android.widget.TextView[@text = 'OrangeGrp']");
	
	private By lblBatchesIcon = By.xpath("//android.widget.TextView[@text = 'Batches']");
	
	private By searchEditBoxInBatches = By.id("co.classplus.app.test:id/search_src_text");
	
	private By lblSpecificBatch = By.xpath("//android.widget.TextView[@text = 'Rupa Batch']");
			
	private By assignmentTab = By.xpath("//android.widget.TextView[@text = 'ASSIGNMENTS']");
	
	private By assignmentCard = By.xpath("//android.widget.TextView[@text = 'Test one']");
	
	private By talkToTutor = By.id("co.classplus.app.test:id/tv_talk");
	
	private By btnNavigateUp = By.xpath("//android.widget.ImageButton[@content-desc = 'Navigate up']");
	
	public String lblAssertChat;
	
	private AppiumDriver<MobileElement> driver = null;
	
	public MobileElement scrollToElement = null;

	private static final Logger logger = Logger.getLogger(StudentConversationPage.class.getName());
	
	public StudentConversationPage(AppiumDriver<MobileElement> driver) {
		
		this.driver = driver;
	}
	
	public void waitForAnElement() {
		logger.info("Starting of clickOnChatsIcon method");

		try {
			Thread.sleep(50000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		logger.info("Ending of clickOnChatsIcon method");
	}
	
	public void clickOnChatsIcon(){
		logger.info("Starting of clickOnChatsIcon method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblChats).click();
		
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
		driver.findElement(lblSpecificUserProfile).click();

		logger.info("Ending of clickOnSpecificTutorMessageCard method");
	}
	
	public void clickOnBatchesIcon(){
		logger.info("Starting of clickOnBatchesIcon method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblBatchesIcon).click();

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
		driver.findElement(lblSpecificBatch).click();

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
		driver.findElement(lblTextMsg).sendKeys(message);

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnSend).click();

		logger.info("Ending of clickOnSendTextMessage method");
	}
	
	public void clickOnAttachDocumentFile(){
		logger.info("Starting of clickOnAttachDocumentFile method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(imgAttachFile).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblSelectDocument).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnEnablePermissionsAccept).click();
		  
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnStaggingClassplusAllow).click();
		
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(imgshowRootsIcon).click();
		
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS); 
		driver.findElement(lblDownloads).click();
		
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblSelectTextFile).click();
		
		logger.info("Ending of clickOnAttachDocumentFile method");
	}

	public void clickOnAttachImageFile(){
		logger.info("Starting of clickOnAttachImageFile method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(imgAttachFile).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblSelectImage).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblSelectMedia).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		driver.findElement(lblSelectimageFromMedia).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS); 
		driver.findElement(btnDone).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnFabSend).click();	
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
		driver.findElement(btnAudioRecord).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnEnablePermissionsAccept).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnStaggingClassplusAllow).click();

		WebElement holdElement= driver.findElement(btnRecord);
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
		driver.findElement(imgAttachFile).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnCancel).click();

		logger.info("Ending of clickOnCancelButton method");
	}
	
	public void clickOnMuteOrUnmuteConversation(){
		  logger.info("Starting of clickOnMuteOrUnmuteConversation method");
		  
		  driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);	 
		  driver.findElement(threeDotsIcon).click();
		 
		  driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);	  
		  driver.findElement(lblMuteOrUnmuteConversation).click();
		  
		  logger.info("Ending of clickOnMuteOrUnmuteConversation method");
	}
	
	public void clickOnClearConversation(){
		 logger.info("Starting of clickOnClearConversation method");
		 
		  driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);	
		  driver.findElement(threeDotsIcon).click();
		  
		  driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);	  
		  driver.findElement(lblClearConversation).click();
		  
		  logger.info("Ending of clickOnClearConversation method"); 
	}
		 
	public void clickOnReportConversation(){
		 logger.info("Starting of clickOnMoreOptionsIcon method");
		 
		 driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);		
		 driver.findElement(threeDotsIcon).click();
		 
		 driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		 driver.findElement(lblClearConversation).click();
		 
		 driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);		 
		 driver.findElement(chkReport).click();
		 
		 driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);		 
		 driver.findElement(btnReportSubmit).click();
		  
		 logger.info("Ending of clickOnMoreOptionsIcon method"); 
	}
		
	public void clickOnDeleteConversationStudentEnd(){
		 logger.info("Starting of clickOnDeleteConversationStudentEnd method");
			 
		 driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);		
		 driver.findElement(btnOkay).click();
			
		 logger.info("Ending of clickOnDeleteConversationStudentEnd method"); 
	}
		
	public void clickOnDocumentFile(){
		logger.info("Starting of clickOnDocumentFile method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(imgDownloadDocFile).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnEnablePermissionsAccept).click();
		  
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnStaggingClassplusAllow).click(); 
		
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(imgViewDocFile).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnNavigateFromDoc).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnNavigateFromDocToChatPage).click();

		logger.info("Ending of clickOnDocumentFile method");
	}

	public void clickOnImageFile(){
		logger.info("Starting of clickOnImageFile method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(imgDownloadImgFile).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(openImgFile).click();
	
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnNavigateBack).click();

		logger.info("Ending of clickOnImageFile method");
	}

	public void clickOnAudioFile(){
		logger.info("Starting of clickAudioFile method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(imgDownloadAudioFile).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(imgViewAudioFile).click();

		logger.info("Ending of clickAudioFile method");
	}
		
	public void clickOnBackIcon(){
		logger.info("Starting of clickOnBackIcon method");
		
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		driver.findElement(btnBackIcon).click();

		logger.info("Ending of clickOnBackIcon method");
	}
	
	//student group card
	public void clickOnStudentGroup(){
		logger.info("Starting of clickOnStudentGroup method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblStudentGrp).click();
		
		logger.info("Ending of clickOnStudentGroup method");
	}
	
	public void backToHome() {
		logger.info("Starting of backToHome method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnBackIcon).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnNavigateUp).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnBackIcon).click();
		
		logger.info("Ending of backToHome method");
	}
	
	public String assertChatsButton() {
		logger.info("Starting of assertChatsButton method");
		
		WebElement lblChats = null;
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		try {
			Thread.sleep(3000);
			 lblChats =  driver.findElement(By.xpath("//android.widget.TextView[@text = 'Chats']"));

		} catch (Exception e) {
			// TODO Auto-generated catch block
						e.printStackTrace();
		}
		lblAssertChat = lblChats.getText();
	
		System.out.println(lblAssertChat);
		
		logger.info("ending of assertChatsButton method");
		return lblAssertChat;
	}
	
}


/*
 * package com.classplusapp.mobile.chat.pages.student;
 * 
 * import java.time.Duration; import java.util.concurrent.TimeUnit; import
 * org.apache.log4j.Logger; import org.openqa.selenium.By; import
 * org.openqa.selenium.WebElement; import io.appium.java_client.AppiumDriver;
 * import io.appium.java_client.MobileElement; import
 * io.appium.java_client.android.AndroidTouchAction; import
 * io.appium.java_client.touch.LongPressOptions; import
 * io.appium.java_client.touch.offset.ElementOption;
 * 
 * public class StudentConversationPage{
 * 
 * private By chatsIcon =
 * By.xpath("//android.widget.FrameLayout[2]/android.widget.ImageView");
 * 
 * private By searchEditBox =
 * By.xpath("//android.widget.TextView[@text = 'Search by name']");
 * 
 * private By specificUserProfile = By
 * .xpath("//android.widget.TextView[@text = 'Gunjan Gupta']");
 * 
 * private By downloadDocFile =
 * By.id("co.classplus.app.test:id/imageView_download_left");
 * 
 * private By downloadImgFile =
 * By.id("co.classplus.app.test:id/imageView_download_left");
 * 
 * private By downloadAudioFile =
 * By.id("co.classplus.app.test:id/imageView_download_left");
 * 
 * private By viewDocFile =
 * By.id("co.classplus.app.test:id/imageView_message_left");
 * 
 * private By viewAudioFile =
 * By.id("co.classplus.app.test:id/imageView_message_left");
 * 
 * private By openDocFile = By.id("android:id/button_once");
 * 
 * private By openImgFile =
 * By.id("co.classplus.app.test:id/imageView_message_left");
 * 
 * private By navigateFromDoc =
 * By.id("com.yozo.vivo.office:id/yozopdf_title_bar_return");
 * 
 * private By navigateFromDocToChatPage
 * =By.id("com.yozo.vivo.office:id/icon_back_im");
 * 
 * private By navigateBack =
 * By.xpath("//android.widget.ImageButton[@content-desc = 'Navigate up']");
 * 
 * private By enablePermissionsAcceptButton =
 * By.id("co.classplus.app.test:id/btn_accept");
 * 
 * private By staggingClassplusAllowButton1 =
 * By.id("com.android.permissioncontroller:id/permission_allow_button");
 * 
 * private By textMsg =
 * By.xpath("//android.widget.EditText[@text = 'Write something here…']");
 * 
 * private By sendButton =
 * By.id("co.classplus.app.test:id/layoutSendChatMessage");
 * 
 * private By fabSendButton = By.id("co.classplus.app.test:id/fabDoneDoodle");
 * 
 * private By attachFile = By.id("co.classplus.app.test:id/layoutAttachment");
 * 
 * private By selectDocument = By.id("co.classplus.app.test:id/tv_option_1");
 * 
 * private By showRootsIcon =
 * By.xpath("//android.widget.ImageButton[@content-desc = 'Show roots']");
 * 
 * private By Downloads = By.
 * xpath("//android.widget.LinearLayout/android.widget.LinearLayout/android.widget.TextView[@text = 'Downloads']"
 * );
 * 
 * private By selectTextFile =
 * By.xpath("//android.widget.TextView[@text = 'sample.pdf']");
 * 
 * private By doneButton = By.id("co.classplus.app.test:id/action_done");
 * 
 * private By selectImage = By.id("co.classplus.app.test:id/tv_option_2");
 * 
 * private By selectMedia =
 * By.xpath("//android.widget.RelativeLayout[2]/android.view.View");
 * 
 * private By selectimageFromMedia = By.xpath( "//android.widget.ImageView");
 * 
 * private By cancelButton =
 * By.xpath("//android.widget.TextView[@text = 'CANCEL']");
 * 
 * private By audioRecordButton =
 * By.xpath("//android.widget.LinearLayout[2]/android.widget.ImageView");
 * 
 * private By recordButton =
 * By.xpath("//android.widget.Button[@text = 'TAP AND HOLD TO RECORD']");
 * 
 * private By threeDotsIcon = By.id("co.classplus.app.test:id/imageViewInfo");
 * 
 * private By muteOrUnmuteConversation =
 * By.id("co.classplus.app.test:id/tv_option_2");
 * 
 * private By clearConversation = By.id("co.classplus.app.test:id/tv_option_3");
 * 
 * private By reportConversation =
 * By.id("co.classplus.app.test:id/tv_option_5");
 * 
 * private By reportCheckBox =
 * By.xpath("//android.view.ViewGroup[1]/android.widget.CheckBox");
 * 
 * private By reportSubmitButton = By.id("co.classplus.app.test:id/btn_submit");
 * 
 * private By backIcon = By.id("co.classplus.app.test:id/iv_back");
 * 
 * private By okayButton = By.id("co.classplus.app.test:id/tv_done");
 * 
 * private By studentGrp =
 * By.xpath("//android.widget.TextView[@text = 'OrangeGrp']");
 * 
 * private By batchesIcon =
 * By.xpath("//android.widget.TextView[@text = 'Batches']");
 * 
 * private By searchEditBoxInBatches =
 * By.id("co.classplus.app.test:id/search_src_text");
 * 
 * private By specificBatch =
 * By.xpath("//android.widget.TextView[@text = 'Rupa Batch']");
 * 
 * private By assignmentTab =
 * By.xpath("//android.widget.TextView[@text = 'ASSIGNMENTS']");
 * 
 * private By assignmentCard =
 * By.xpath("//android.widget.TextView[@text = 'Test one']");
 * 
 * private By talkToTutor = By.id("co.classplus.app.test:id/tv_talk");
 * 
 * private By navigateUp =
 * By.xpath("//android.widget.ImageButton[@content-desc = 'Navigate up']");
 * 
 * public String lblAssertChat;
 * 
 * private AppiumDriver<MobileElement> driver = null;
 * 
 * public MobileElement scrollToElement = null;
 * 
 * private static final Logger logger =
 * Logger.getLogger(StudentConversationPage.class.getName());
 * 
 * public StudentConversationPage(AppiumDriver<MobileElement> driver) {
 * 
 * this.driver = driver; }
 * 
 * public void waitForAnElement() {
 * logger.info("Starting of clickOnChatsIcon method");
 * 
 * try { Thread.sleep(50000); } catch (InterruptedException e) { // TODO
 * Auto-generated catch block e.printStackTrace(); }
 * logger.info("Ending of clickOnChatsIcon method"); }
 * 
 * public void clickOnChatsIcon(){
 * logger.info("Starting of clickOnChatsIcon method");
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
 * driver.findElement(chatsIcon).click();
 * 
 * try { Thread.sleep(10000); } catch (InterruptedException e) { // TODO
 * Auto-generated catch block e.printStackTrace(); }
 * logger.info("Ending of clickOnChatsIcon method"); }
 * 
 * public void clickOnSpecificTutorMessageCard(){
 * logger.info("Starting of clickOnSpecificTutorMessageCard method");
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS); try {
 * Thread.sleep(3000); driver.findElement(specificUserProfile).click(); } catch
 * (InterruptedException e) { // TODO Auto-generated catch block
 * e.printStackTrace(); }
 * 
 * 
 * logger.info("Ending of clickOnSpecificTutorMessageCard method"); }
 * 
 * public void clickOnBatchesIcon(){
 * logger.info("Starting of clickOnBatchesIcon method");
 * 
 * try { Thread.sleep(3000); driver.findElement(batchesIcon).click(); } catch
 * (InterruptedException e) { // TODO Auto-generated catch block
 * e.printStackTrace(); }
 * 
 * logger.info("Ending of clickOnBatchesIcon method"); }
 * 
 * public void clickOnSearchForBatch(){
 * logger.info("Starting of clickOnSearchForBatch method");
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
 * driver.findElement(searchEditBox).click();
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS); try {
 * Thread.sleep(3000); } catch (InterruptedException e) { // TODO Auto-generated
 * catch block e.printStackTrace(); }
 * driver.findElement(searchEditBoxInBatches).sendKeys("Rupa Batch");
 * 
 * logger.info("Ending of clickOnSearchForBatch method"); }
 * 
 * public void clickOnSpecificBatch(){
 * logger.info("Starting of clickOnSpecificBatch method");
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS); try {
 * Thread.sleep(3000); } catch (InterruptedException e) { // TODO Auto-generated
 * catch block e.printStackTrace(); } driver.findElement(specificBatch).click();
 * 
 * logger.info("Ending of clickOnSpecificBatch method"); }
 * 
 * public void clickOnAssignmentTab(){
 * logger.info("Starting of clickOnAssignmentTab method");
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
 * driver.findElement(assignmentTab).click();
 * 
 * logger.info("Ending of clickOnAssignmentTab method"); }
 * 
 * public void clickOnAssignment(){
 * logger.info("Starting of clickOnAssignment method");
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS); try {
 * Thread.sleep(3000); } catch (InterruptedException e) { // TODO Auto-generated
 * catch block e.printStackTrace(); }
 * driver.findElement(assignmentCard).click();
 * 
 * logger.info("Ending of clickOnAssignment method"); }
 * 
 * public void clickOnTalkToTutor(){
 * logger.info("Starting of clickOnTalkToTutor method");
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
 * driver.findElement(talkToTutor).click();
 * 
 * logger.info("Ending of clickOnTalkToTutor method"); }
 * 
 * public void clickOnSendTextMessage(String message){
 * logger.info("Starting of clickOnSendTextMessage method");
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
 * driver.findElement(textMsg).sendKeys(message);
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
 * driver.findElement(sendButton).click();
 * 
 * logger.info("Ending of clickOnSendTextMessage method"); }
 * 
 * public void clickOnAttachDocumentFile(){
 * logger.info("Starting of clickOnAttachDocumentFile method");
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
 * driver.findElement(attachFile).click();
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
 * driver.findElement(selectDocument).click();
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
 * driver.findElement(enablePermissionsAcceptButton).click();
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
 * driver.findElement(staggingClassplusAllowButton1).click();
 * 
 * try { Thread.sleep(3000); } catch (InterruptedException e) { // TODO
 * Auto-generated catch block e.printStackTrace(); }
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
 * driver.findElement(showRootsIcon).click();
 * 
 * try { Thread.sleep(3000); } catch (InterruptedException e) { // TODO
 * Auto-generated catch block e.printStackTrace(); }
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
 * driver.findElement(Downloads).click();
 * 
 * try { Thread.sleep(3000); } catch (InterruptedException e) { // TODO
 * Auto-generated catch block e.printStackTrace(); }
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
 * driver.findElement(selectTextFile).click();
 * 
 * logger.info("Ending of clickOnAttachDocumentFile method"); }
 * 
 * public void clickOnAttachImageFile(){
 * logger.info("Starting of clickOnAttachImageFile method");
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
 * driver.findElement(attachFile).click();
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
 * driver.findElement(selectImage).click();
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
 * driver.findElement(selectMedia).click();
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS); try {
 * Thread.sleep(5000); } catch (InterruptedException e1) { // TODO
 * Auto-generated catch block e1.printStackTrace(); }
 * driver.findElement(selectimageFromMedia).click();
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
 * driver.findElement(doneButton).click();
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
 * driver.findElement(fabSendButton).click(); try { Thread.sleep(5000); } catch
 * (InterruptedException e) { // TODO Auto-generated catch block
 * e.printStackTrace(); }
 * logger.info("Ending of clickOnAttachImageFile method"); }
 * 
 * public void clickOnAudioRecordButton(){
 * logger.info("Starting of clickOnAudioRecordButton method");
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
 * driver.findElement(audioRecordButton).click();
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
 * driver.findElement(enablePermissionsAcceptButton).click();
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
 * driver.findElement(staggingClassplusAllowButton1).click();
 * 
 * WebElement holdElement= driver.findElement(recordButton); AndroidTouchAction
 * t = new AndroidTouchAction(driver);
 * 
 * t.longPress(LongPressOptions.longPressOptions()
 * .withElement(ElementOption.element(holdElement))
 * .withDuration(Duration.ofMillis(5000))) .release() .perform();
 * 
 * logger.info("Ending of clickOnAudioRecordButton method"); }
 * 
 * public void clickOnCancelButton(){
 * logger.info("Starting of clickOnCancelButton method");
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
 * driver.findElement(attachFile).click();
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
 * driver.findElement(cancelButton).click();
 * 
 * logger.info("Ending of clickOnCancelButton method"); }
 * 
 * public void clickOnMuteOrUnmuteConversation(){
 * logger.info("Starting of clickOnMuteOrUnmuteConversation method");
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
 * driver.findElement(threeDotsIcon).click();
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
 * driver.findElement(muteOrUnmuteConversation).click();
 * 
 * logger.info("Ending of clickOnMuteOrUnmuteConversation method"); }
 * 
 * public void clickOnClearConversation(){
 * logger.info("Starting of clickOnClearConversation method");
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
 * driver.findElement(threeDotsIcon).click();
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
 * driver.findElement(clearConversation).click();
 * 
 * logger.info("Ending of clickOnClearConversation method"); }
 * 
 * public void clickOnReportConversation(){
 * logger.info("Starting of clickOnMoreOptionsIcon method");
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
 * driver.findElement(threeDotsIcon).click();
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
 * driver.findElement(reportConversation).click();
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
 * driver.findElement(reportCheckBox).click();
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
 * driver.findElement(reportSubmitButton).click();
 * 
 * logger.info("Ending of clickOnMoreOptionsIcon method"); }
 * 
 * public void clickOnDeleteConversationStudentEnd(){
 * logger.info("Starting of clickOnDeleteConversationStudentEnd method");
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
 * driver.findElement(okayButton).click();
 * 
 * logger.info("Ending of clickOnDeleteConversationStudentEnd method"); }
 * 
 * public void clickOnDocumentFile(){
 * logger.info("Starting of clickOnDocumentFile method");
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
 * driver.findElement(downloadDocFile).click();
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
 * driver.findElement(enablePermissionsAcceptButton).click();
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
 * driver.findElement(staggingClassplusAllowButton1).click();
 * 
 * try { Thread.sleep(3000); } catch (InterruptedException e1) { // TODO
 * Auto-generated catch block e1.printStackTrace(); }
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
 * driver.findElement(viewDocFile).click();
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
 * driver.findElement(navigateFromDoc).click();
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
 * driver.findElement(navigateFromDocToChatPage).click();
 * 
 * logger.info("Ending of clickOnDocumentFile method"); }
 * 
 * public void clickOnImageFile(){
 * logger.info("Starting of clickOnImageFile method");
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
 * driver.findElement(downloadImgFile).click();
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
 * driver.findElement(openImgFile).click();
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
 * driver.findElement(navigateBack).click();
 * 
 * logger.info("Ending of clickOnImageFile method"); }
 * 
 * public void clickOnAudioFile(){
 * logger.info("Starting of clickAudioFile method");
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
 * driver.findElement(downloadAudioFile).click();
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
 * driver.findElement(viewAudioFile).click();
 * 
 * logger.info("Ending of clickAudioFile method"); }
 * 
 * public void clickOnBackIcon(){
 * logger.info("Starting of clickOnBackIcon method");
 * 
 * try { Thread.sleep(3000); } catch (InterruptedException e) { // TODO
 * Auto-generated catch block e.printStackTrace(); }
 * driver.findElement(backIcon).click();
 * 
 * logger.info("Ending of clickOnBackIcon method"); }
 * 
 * //student group card public void clickOnStudentGroup(){
 * logger.info("Starting of clickOnStudentGroup method");
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
 * driver.findElement(studentGrp).click();
 * 
 * logger.info("Ending of clickOnStudentGroup method"); }
 * 
 * public void backToHome() { logger.info("Starting of backToHome method");
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
 * driver.findElement(backIcon).click();
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
 * driver.findElement(navigateUp).click();
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
 * driver.findElement(backIcon).click();
 * 
 * logger.info("Ending of backToHome method"); }
 * 
 * public String assertChatsButton() {
 * logger.info("Starting of assertChatsButton method");
 * 
 * WebElement lblChats = null; driver.manage().timeouts().implicitlyWait(30,
 * TimeUnit.SECONDS); try { Thread.sleep(3000); lblChats =
 * driver.findElement(By.xpath("//android.widget.TextView[@text = 'Chats']"));
 * 
 * } catch (Exception e) { // TODO Auto-generated catch block
 * e.printStackTrace(); } lblAssertChat = lblChats.getText();
 * 
 * System.out.println(lblAssertChat);
 * 
 * logger.info("ending of assertChatsButton method"); return lblAssertChat; } }
 */