package com.classplusapp.mobile.chat.pages.tutor;

import java.util.concurrent.TimeUnit;
import io.appium.java_client.touch.offset.ElementOption;
import io.appium.java_client.touch.offset.PointOption;
import java.time.*;  
import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileElement;
import io.appium.java_client.TouchAction;
import io.appium.java_client.android.AndroidTouchAction;
import io.appium.java_client.touch.LongPressOptions;

public class TutorConversationPage {
	
	private By lblChats = By.xpath("//android.widget.FrameLayout[2]/android.widget.ImageView");

	private By btnmoreOptions = By.id("co.classplus.app.test:id/fabChat");

	private By lblStartConversation = By.xpath("//android.widget.TextView[@text = 'Start a Conversation']");

	private By lblfilters = By.xpath("//android.widget.TextView[@text = 'FILTERS']");

	private By chkSelectStudentRecipient = By.xpath("//android.widget.LinearLayout[1]/androidx.recyclerview.widget.RecyclerView[1]/android.widget.LinearLayout[1]/android.widget.CheckBox");;

	private By chkSelectFacultyRecipient = By.xpath("//android.widget.LinearLayout[1]/androidx.recyclerview.widget.RecyclerView[1]/android.widget.LinearLayout[3]/android.widget.CheckBox");
	
	private By btnApply = By.xpath("//android.widget.Button[@text = 'APPLY']");

	private By lblSearchContainer = By.id("co.classplus.app.test:id/layout_search_container");
	
	private By lblSearchHeader = By.id("co.classplus.app.test:id/llHeader");

	private By edtSearchElement = By.xpath("//android.widget.EditText");

	private By lblStudentUserProfile = By	.xpath("//android.widget.TextView[@text = 'Roopa']");
	
	private By lblParentUserProfile = By.xpath("//android.widget.TextView[@text = 'ShivamParent']");
	
	private By lblFacultyUserProfile = By.xpath("//android.widget.TextView[@text = 'Swapna']");

	private By btnEnablePermissionsAccept = By.id("co.classplus.app.test:id/btn_accept");

	private By btnWhileUsingThisApp = By.id("com.android.permissioncontroller:id/permission_allow_foreground_only_button");
	
	private By btnstaggingClassplusAllow = By.id("com.android.permissioncontroller:id/permission_allow_button");

	private By lbltxtMsg = By.xpath("//android.widget.EditText[@text = 'Write something here…']");

	private By btnsend = By.id("co.classplus.app.test:id/layoutSendChatMessage");

	private By btnfabDoneDoddle = By.id("co.classplus.app.test:id/fabDoneDoodle");

	private By imgAttachFile = By.id("co.classplus.app.test:id/layoutAttachment");

	private By lblDocument = By.id("co.classplus.app.test:id/tv_option_1");
	
	private By imgshowRoots = By.xpath("//android.widget.ImageButton[@content-desc = 'Show roots']");
	
	private By lblDownloads = By.xpath("//android.widget.LinearLayout/android.widget.LinearLayout/android.widget.TextView[@text = 'Downloads']");
	
	private By lblTxtFile = By.xpath("//android.widget.TextView[@text = 'soc2_csa_ccm_report (1).pdf']");

	private By lblImage = By.id("co.classplus.app.test:id/tv_option_2");

	private By lblSelectMedia = By.xpath("//android.widget.RelativeLayout[2]/android.view.View");

	private By imgSelectimageFromMedia = By.xpath("//android.widget.RelativeLayout[4]/android.widget.ImageView");

	private By btnCancel = By.xpath("//android.widget.TextView[@text = 'CANCEL']");

	private By imgaudioRecord = By.xpath("//android.widget.LinearLayout[2]/android.widget.ImageView");

	private By btnrecord = By.xpath("//android.widget.Button[@text = 'TAP AND HOLD TO RECORD']");
	
	private By imgDownloadDocFile = By.id("co.classplus.app.test:id/imageView_download_left");
	
	private By imgDownloadImgFile = By.id("co.classplus.app.test:id/imageView_download_left");
	
	private By imgDownloadAudioFile = By.id("co.classplus.app.test:id/imageView_download_left");

	private By imgViewDocFile = By.id("co.classplus.app.test:id/imageView_message_left");
	
	private By imgViewImgFile = By.id("co.classplus.app.test:id/imageView_message_left");
	
	private By imgViewAudioFile = By.id("co.classplus.app.test:id/imageView_message_left");

	private By btnClose = By.id("com.search.music.mp3.musicplayer:id/play_close");
	
	private By lbldone = By.xpath("//android.widget.TextView[@text = 'DONE']");
	
	private By btnFabDoodleRight = By.id("co.classplus.app.test:id/fabDoodleRight");
	
	private By imgcrop = By.id("co.classplus.app.test:id/iv_crop");
	
	private By mnubtncrop = By.id("co.classplus.app.test:id/crop_image_menu_crop");
	
	private By lbTtxtOnImage = By.id("co.classplus.app.test:id/iv_text");
	
	private By etTxtOnImage = By.id("co.classplus.app.test:id/et_text");
	
	private By imgColorOfText = By.xpath("//android.widget.LinearLayout[3]/android.widget.ImageView");

	private By imgDrawMarker = By.id("co.classplus.app.test:id/iv_draw");
	
	private By btnNavigateFromDoc = By.xpath("//android.widget.ImageButton");
	
	private By btnNavigateBack = By.xpath("//android.view.ViewGroup/android.widget.ImageButton");
	
	private By mnuVerticalIcon = By.id("co.classplus.app.test:id/imageViewInfo");
	 
	private By lblTurnOffOrOnReplies =  By.id("co.classplus.app.test:id/tv_option_1");
	 
	private By lblMuteOrUnmuteConversation = By.id("co.classplus.app.test:id/tv_option_2");
	  
	private By lblClearConversation = By.id("co.classplus.app.test:id/tv_option_3");
	  
	private By lblDeleteConversation = By.id("co.classplus.app.test:id/tv_option_4");
	  
	private By btnDone = By.id("co.classplus.app.test:id/tv_done");
	  
	private By lblReportConversation = By.id("co.classplus.app.test:id/tv_option_5");
	  
	private By chkReport = By.xpath("//android.view.ViewGroup[1]/android.widget.CheckBox");
	  
	private By btnSubmit = By.id("co.classplus.app.test:id/btn_submit");
	  
	private By btnBack =  By.id("co.classplus.app.test:id/iv_back");
	
	private By btnNavigateUp = By.xpath("//android.widget.ImageButton[@content-desc = 'Navigate up']");
	
	private By lblMessage = By.xpath("//android.widget.TextView[@text = 'hey']");
	
	private By lblDeleteMessage = By.id("co.classplus.app.test:id/tv_option_1");
	
	private By lblCopyMessage = By.id("co.classplus.app.test:id/tv_option_2");
	
	private By lblpaste = By.xpath("//androidx.recyclerview.widget.RecyclerView/android.widget.RelativeLayout/android.widget.RelativeLayout");
	
	private By edtTxtChatWindow = By.xpath("//android.widget.EditText");
	
	private By lblbatches = By.xpath("//android.widget.TextView[@text = 'Batches']");
	
	private By lblSpecificBatch = By.xpath("//android.widget.TextView[@text = 'Rupa Batch']");
	
	private By lblStudentsTab = By.xpath("//android.widget.TextView[@text = 'STUDENTS']");
	 
	private By imgChat  = By.id("co.classplus.app.test:id/iv_chat");
	
	private By btnclearQuery = By.id("co.classplus.app.test:id/search_close_btn");
	
	public String lblAssertChat,lblAssertDeleteConfirmation,lblAssertReportConversation,lblAssertTurnOffReplies,lblAssertSelectRecepients,lblAssertStartConversation;
	
	private AppiumDriver<MobileElement> driver = null;

	private static final Logger logger = Logger.getLogger(TutorConversationPage.class.getName());

	public TutorConversationPage(AppiumDriver<MobileElement> driver) {
		
		this.driver = driver;
	}

	public void clickOnChatsIcon(){
		logger.info("Starting of clickOnChatsIcon method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblChats).click();

		logger.info("Ending of clickOnChatsIcon method");
	}
	
	public void clickOnBatchesIcon(){
		logger.info("Starting of clickOnBatchesIcon method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblbatches).click();

		logger.info("Ending of clickOnBatchesIcon method");
	}
	
	
	public void clickOnSearchForBatch(){
		logger.info("Starting of clickOnSearchForBatch method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblSearchContainer).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		driver.findElement(edtSearchElement).sendKeys("Rupa Batch");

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
	
	public void clickOnSpecificFacultyMessageCard(){
		logger.info("Starting of clickOnChatsIcon method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		driver.findElement(lblFacultyUserProfile).click();

		logger.info("Ending of clickOnChatsIcon method");
	}

	
	public void clickOnStudentsTab(){
		logger.info("Starting of clickOnStudentsTab method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblStudentsTab).click();

		logger.info("Ending of clickOnStudentsTab method");
	}
	
	public void clickOnStudentProfile(){
		logger.info("Starting of clickOnStudentProfile method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblStudentUserProfile).click();

		logger.info("Ending of clickOnStudentProfile method");
	}
	
	public void clickOnChatIconInProfile(){
		logger.info("Starting of clickOnChatIconInProfile method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(imgChat).click();

		logger.info("Ending of clickOnChatIconInProfile method");
	}
	
	public void clickOnMoreOptionsIcon(){
		logger.info("Starting of clickOnMoreOptionsIcon method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnmoreOptions).click();

		logger.info("Ending of clickOnMoreOptionsIcon method");
	}

	public void clickOnStartConversation(){
		logger.info("Starting of clickOnStartConversation method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblStartConversation).click();

		logger.info("Ending of clickOnStartConversation method");
	}

	public void clickOnFiltersIcon(){
		logger.info("Starting of clickOnFiltersIcon method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblfilters).click();

		logger.info("Ending of clickOnFiltersIcon method");
	}
	
	public void chkSelectStudentRecipient(){
		logger.info("Starting of clickOnFiltersIcon method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(chkSelectStudentRecipient).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnApply).click();

		logger.info("Ending of clickOnFiltersIcon method");
	}
	
	public void chkSelectFacultyRecipient(){
		logger.info("Starting of clickOnFiltersIcon method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(chkSelectFacultyRecipient).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnApply).click();

		logger.info("Ending of clickOnFiltersIcon method");
	}
	
	public void chkSelectParentRecipient(){
		logger.info("Starting of clickOnFiltersIcon method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(chkSelectFacultyRecipient).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnApply).click();

		logger.info("Ending of clickOnFiltersIcon method");
	}

	public void clickOnSpecificParentMessageCard(){
		logger.info("Starting of clickOnChatsIcon method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		driver.findElement(lblParentUserProfile).click();

		logger.info("Ending of clickOnChatsIcon method");
	}
	
	public void setSearchForStudent(String studentName){
		logger.info("Starting of clickOnSearchForStudent method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(edtSearchElement).sendKeys(studentName);
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblStudentUserProfile).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnEnablePermissionsAccept).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnWhileUsingThisApp).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnstaggingClassplusAllow).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblStudentUserProfile).click();

		logger.info("Ending of clickOnSearchForStudent method");
	}
	
	public void setSearchForParent(String parentName){
		logger.info("Starting of clickOnSearchForStudent method");

		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(edtSearchElement).sendKeys(parentName);
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblParentUserProfile).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnEnablePermissionsAccept).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnWhileUsingThisApp).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnstaggingClassplusAllow).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblParentUserProfile).click();

		logger.info("Ending of clickOnSearchForStudent method");
	}
	
	public void setSearchForFaculty(String studentName){
		logger.info("Starting of clickOnSearchForStudent method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(edtSearchElement).sendKeys(studentName);
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblFacultyUserProfile).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnEnablePermissionsAccept).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnWhileUsingThisApp).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnstaggingClassplusAllow).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblFacultyUserProfile).click();

		logger.info("Ending of clickOnSearchForStudent method");
	}
	
	public void clickOnSearchUserInChatPage(String studentName){
		logger.info("Starting of clickOnSearchUserInChatPage method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblSearchHeader).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(edtSearchElement).sendKeys(studentName);
		 
		logger.info("Ending of clickOnSearchUserInChatPage method");
	}

	public void clickOnSendTextMessage(String message){
		logger.info("Starting of clickOnSendTextMessage method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lbltxtMsg).sendKeys(message);

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnsend).click();

		logger.info("Ending of clickOnSendTextMessage method");

	}

	public void clickOnAttachDocumentFile(){
		logger.info("Starting of clickOnAttachDocumentFile method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(imgAttachFile).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblDocument).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(imgshowRoots).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		driver.findElement(lblDownloads).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblTxtFile).click();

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
		driver.findElement(imgAttachFile).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblImage).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblSelectMedia).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		driver.findElement(imgSelectimageFromMedia).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS); 
		driver.findElement(lbldone).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnfabDoneDoddle).click();
		
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		logger.info("Ending of clickOnAttachImageFile method");
	}

	public void clickOnDoddulingButton() {
		logger.info("Starting of clickOnDoddulingButton method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnFabDoodleRight).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(imgcrop).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(By.id("co.classplus.app.test:id/ImageView_image")).getScreenshotAs(OutputType.FILE);
		 
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(mnubtncrop).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lbTtxtOnImage).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(etTxtOnImage).sendKeys("Welcome");
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(imgColorOfText).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lbldone).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(imgDrawMarker).click();
		
		TouchAction obj = new TouchAction(driver);
	    obj.press(PointOption.point(551,1238)).moveTo(PointOption.point(640, 2000)).release().perform();
	    
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lbldone).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnfabDoneDoddle).click();

		logger.info("Ending of clickOnDoddulingButton method");
	}
	public void clickOnCancelButton(){
		logger.info("Starting of clickOnCancelButton method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(imgAttachFile).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnCancel).click();

		logger.info("Ending of clickOnCancelButton method");
	}

	public void clickOnAudioRecordButton(){
		logger.info("Starting of clickOnAudioRecordButton method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(imgaudioRecord).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnEnablePermissionsAccept).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnWhileUsingThisApp).click();

		WebElement holdElement= driver.findElement(btnrecord);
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
		driver.findElement(lblStudentUserProfile).click();

		logger.info("Ending of clickOnSpecificStudentMessageCard method");
	}

	public void clickOnMuteOrUnmuteConversation(){
		  logger.info("Starting of clickOnMuteOrUnmuteConversation method");
		  
		  driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		  driver.findElement(mnuVerticalIcon).click();

		  driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		  driver.findElement(lblMuteOrUnmuteConversation).click();
		  
		  logger.info("Ending of clickOnMuteOrUnmuteConversation method");
	}
		  
	public void clickOnClearConversation(){
		 logger.info("Starting of clickOnClearConversation method");
		 
		  driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		  try {
			Thread.sleep(3000);
			 driver.findElement(mnuVerticalIcon).click();
		  } catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		  }
		 
		  driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		  driver.findElement(lblClearConversation).click();
		  
		  logger.info("Ending of clickOnClearConversation method"); 
	}
		 
	public void clickOnReportConversation(){
		 logger.info("Starting of clickOnMoreOptionsIcon method");
		 
		 driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		 driver.findElement(mnuVerticalIcon).click();

		 driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		 driver.findElement(lblReportConversation).click();
		
		 driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		 driver.findElement(chkReport).click();

		 driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		 driver.findElement(btnSubmit).click();
		  
		 logger.info("Ending of clickOnMoreOptionsIcon method"); 
	}
		 
	public void clickOnTurnOffOnReplies(){ 
		 logger.info("Starting of clickOnTurnOffOnReplies method");
			
		 driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		 driver.findElement(mnuVerticalIcon).click();
		
		 driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		 driver.findElement(lblTurnOffOrOnReplies).click();
			
		 logger.info("Starting of clickOnTurnOffOnReplies method");	
	}

	public void clickOnDeleteConversation(){
		logger.info("Starting of clickOnDeleteConversation method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(mnuVerticalIcon).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblDeleteConversation).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnDone).click();
		
		logger.info("Ending of clickOnDeleteConversation method");
	}
	
	public void clickOnDocumentFile() {
		logger.info("Starting of clickOnDocumentFile method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(imgDownloadDocFile).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(imgViewDocFile).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnNavigateFromDoc).click();
		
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
		driver.findElement(imgDownloadImgFile).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(imgViewImgFile).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnNavigateBack).click();
		
		logger.info("Ending of clickOnImageFile method");
	}

	public void clickOnAudioFile() {
		logger.info("Starting of clickAudioFile method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(imgDownloadAudioFile).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(imgViewAudioFile).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnClose).click();

		logger.info("Ending of clickAudioFile method");
	}


	public void selectMessageToCopy(String copiedText) {
		logger.info("Starting of selectMessageToCopy method");
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		WebElement holdElement= driver.findElement(lblMessage);
		AndroidTouchAction t = new AndroidTouchAction(driver);   
		
		 t.longPress(LongPressOptions.longPressOptions()
				  .withElement(ElementOption.element(holdElement))
				  .withDuration(Duration.ofMillis(3000)))
				  .release()
				  .perform();
		 
		 driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		 driver.findElement(mnuVerticalIcon).click();
		 
		 driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		 driver.findElement(lblCopyMessage).click();
	
		 WebElement holdElement1= driver.findElement(edtTxtChatWindow);
		 AndroidTouchAction t1 = new AndroidTouchAction(driver);   
			
			 t1.longPress(LongPressOptions.longPressOptions()
					  .withElement(ElementOption.element(holdElement1))
					  .withDuration(Duration.ofMillis(3000)))
					  .release()
					  .perform();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS); 
		driver.findElement(lblpaste).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(edtTxtChatWindow).sendKeys(copiedText);
			
			 
		 driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		 driver.findElement(btnsend).click();
			
		logger.info("Ending of selectMessageToCopy method");	
	}
	
	public void selectMessageToDelete() {
		logger.info("Starting of selectMessageToDelete method");
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		WebElement holdElement= driver.findElement(lblMessage);
		AndroidTouchAction t = new AndroidTouchAction(driver);   
		
		 t.longPress(LongPressOptions.longPressOptions()
				  .withElement(ElementOption.element(holdElement))
				  .withDuration(Duration.ofMillis(3000)))
				  .release()
				  .perform();
		 
		 driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		 driver.findElement(mnuVerticalIcon).click();
			
		 driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		 driver.findElement(lblDeleteMessage).click();
			
		logger.info("Ending of selectMessageToDelete method");
	}
	
	public void clickonClearQuery()	{
		logger.info("Starting of clickonClearQuery method");
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnclearQuery).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnclearQuery).click();

		logger.info("Ending of clickonClearQuery method");
	}
	
	public void clickOnBackIcon() {
		logger.info("Starting of clickOnBackIcon method");
		
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		driver.findElement(btnBack).click();

		logger.info("Ending of clickOnBackIcon method");
	}

	public void backToHome() {
		logger.info("Starting of backToHome method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnBack).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnNavigateUp).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnBack).click();
		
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
	
	public String assertStartConversation() {
		logger.info("Starting of assertChatsButton method");
		
		WebElement lblStartConversation = null;
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		try {
			Thread.sleep(3000);
			 lblStartConversation =  driver.findElement(By.xpath("//android.widget.TextView[@text = 'Start a Conversation']"));

		} catch (Exception e) {
			// TODO Auto-generated catch block
						e.printStackTrace();
		}
		lblAssertStartConversation = lblStartConversation.getText();
	
		System.out.println(lblAssertStartConversation);
		
		logger.info("ending of assertChatsButton method");
		return lblAssertStartConversation;
	}

	public String assertSelectRecepient() {
		logger.info("Starting of assertChatsButton method");
		
		WebElement lblSelectRecepients = null;
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		try {
			Thread.sleep(3000);
			lblSelectRecepients =  driver.findElement(By.xpath("//android.widget.TextView[@text = 'Select Recipient']"));

		} catch (Exception e) {
			// TODO Auto-generated catch block
						e.printStackTrace();
		}
		lblAssertSelectRecepients = lblSelectRecepients.getText();
	
		System.out.println(lblAssertSelectRecepients);
		
		logger.info("ending of assertChatsButton method");
		return lblAssertSelectRecepients;
	}
	
	public String assertTurnOffReplies() {
		logger.info("Starting of assertChatsButton method");
		
		WebElement lblTurnOffReplies = null;
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		try {
			Thread.sleep(3000);
			lblTurnOffReplies =  driver.findElement(By.xpath("//android.widget.TextView[@text = 'You won’t be able to interact with students in this group.']"));

		} catch (Exception e) {
						e.printStackTrace();
		}
		lblAssertTurnOffReplies = lblTurnOffReplies.getText();
	
		System.out.println(lblAssertTurnOffReplies);
		
		logger.info("ending of assertChatsButton method");
		return lblAssertTurnOffReplies;
	}
	
	public String assertDeleteConfirmation() {
		logger.info("Starting of assertDeleteConfirmation method");
		
		WebElement lblDeleteConfirmation = null;
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		try {
			Thread.sleep(3000);
			 lblDeleteConfirmation =  driver.findElement(By.xpath("//android.widget.TextView[@text = 'Delete Confirmation']"));

		} catch (Exception e) {
						e.printStackTrace();
		}
		lblAssertDeleteConfirmation = lblDeleteConfirmation.getText();
	
		System.out.println(lblAssertDeleteConfirmation);
		
		logger.info("ending of assertDeleteConfirmation method");
		return lblAssertDeleteConfirmation;
	}
	public String assertReportConversation() {
		logger.info("Starting of assertReportConversation method");
		
		WebElement lblReportConversation = null;
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		try {
			Thread.sleep(3000);
			lblReportConversation =  driver.findElement(By.xpath("//android.widget.TextView[@text = 'Report Conversation']"));

		} catch (Exception e) {
			// TODO Auto-generated catch block
						e.printStackTrace();
		}
		lblAssertReportConversation = lblReportConversation.getText();
	
		System.out.println(lblAssertReportConversation);
		
		logger.info("ending of assertReportConversation method");
		return lblAssertReportConversation;
	}
}

