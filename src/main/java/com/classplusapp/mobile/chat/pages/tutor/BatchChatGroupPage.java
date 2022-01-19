package com.classplusapp.mobile.chat.pages.tutor;

import java.util.concurrent.TimeUnit;

import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import java.time.Duration;
import java.util.concurrent.TimeUnit;
import io.appium.java_client.touch.offset.ElementOption;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileElement;
import io.appium.java_client.android.AndroidTouchAction;
import io.appium.java_client.touch.LongPressOptions;

public class BatchChatGroupPage {

	
	private By chatsIcon = By.xpath("//android.widget.FrameLayout[2]/android.widget.ImageView");

	private By searchByName = By.id("co.classplus.app.test:id/tv_search");
	
	private By searchParticipants = By.id("co.classplus.app.test:id/et_search");

	private By specificGroup = By.id("co.classplus.app.test:id/search_src_text");
	
	private By closeBtn = By.id("co.classplus.app.test:id/search_close_btn");

	private By specificBatchChatGroup = By.xpath("//android.widget.TextView[@text = 'Rupa Batch']");

	private By textMsg = By.xpath("//android.widget.EditText[@text = 'Write something here…']");

	private By sendButton = By.id("co.classplus.app.test:id/layoutSendChatMessage");

	private By attachFile = By.id("co.classplus.app.test:id/layoutAttachment");

	private By selectDocument = By.id("co.classplus.app.test:id/tv_option_1");
	
	private By showRootsIcon = By.xpath("//android.widget.ImageButton[@content-desc = 'Show roots']");
	
	private By Downloads = By.xpath("//android.widget.LinearLayout/android.widget.LinearLayout/android.widget.TextView[@text = 'Downloads']");
	
	private By selectTextFile = By.xpath("//android.widget.TextView[@text = 'soc2_csa_ccm_report (1).pdf']");

	private By doneButton = By.xpath("//android.widget.TextView[@text = 'DONE']");

	private By selectImage = By.id("co.classplus.app.test:id/tv_option_2");

	private By selectMedia = By.xpath("//android.widget.RelativeLayout[2]/android.view.View");

	private By selectimageFromMedia = By.xpath(	"//android.widget.FrameLayout[1]/android.widget.LinearLayout[1]/android.widget.FrameLayout[1]/android.widget.LinearLayout[1]/android.widget.FrameLayout[1]/android.widget.RelativeLayout[1]/androidx.recyclerview.widget.RecyclerView[1]/android.widget.RelativeLayout[1]/android.widget.ImageView[1]");

	private By audioRecordButton = By.xpath("//android.widget.LinearLayout[2]/android.widget.ImageView");

	private By recordButton = By.xpath("//android.widget.Button[@text = 'TAP AND HOLD TO RECORD']");
	
	private By fabSendButton = By.id("co.classplus.app.test:id/fabDoneDoodle");
	
	private By enablePermissionsAcceptButton = By.id("co.classplus.app.test:id/btn_accept");
	
	private By whileUsingThisApp = By.id("com.android.permissioncontroller:id/permission_allow_foreground_only_button");
	
	private By staggingClassplusAllowButton1 = By.id("com.android.permissioncontroller:id/permission_allow_button");

	private By threeDotsIcon =  By.id("co.classplus.app.test:id/imageViewInfo");

	private By reportConversation = By.xpath("//android.widget.TextView[@text = 'Report conversation']");

	private By reportCheckBox = By.xpath("//android.view.ViewGroup[1]/android.widget.CheckBox");

	private By reportSubmitButton = By.xpath("//android.widget.Button[@text = 'Submit']");

	private By clearConversation = By.xpath("//android.widget.TextView[@text = 'Clear conversation']");

	private By batchInformation = By.xpath("//android.widget.TextView[@text = 'Batch Information']");

	private By specificUserProfile = By.xpath("//android.widget.TextView[@text = 'Roopa']");

	private By cancelButton = By.id("co.classplus.app.test:id/tv_cancel");

	private By backIcon =  By.id("co.classplus.app.test:id/iv_back");
	
	private By backIconInBatchInformation = By.xpath("//android.widget.ImageButton[@content-desc = 'Navigate up']");

	private By turnOffOrOnReplies = By.id("co.classplus.app.test:id/tv_option_1");

	private By muteOrUnmuteConversation = By.id("co.classplus.app.test:id/tv_option_2");

	private AppiumDriver<MobileElement> driver = null;

	private static final Logger logger = Logger.getLogger(TutorConversationPage.class.getName());

	public BatchChatGroupPage(AppiumDriver<MobileElement> driver) {

		this.driver = driver;

	}

	public void clickOnChatsIcon() {
		logger.info("Starting of clickOnChatsIcon method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(chatsIcon).click();

		logger.info("Ending of clickOnChatsIcon method");
	}

	public void clickOnSearchByName() {
		logger.info("Starting of clickOnSearchByName method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(searchByName).click();
		
		driver.findElement(specificGroup).sendKeys("Rupa Batch");
		
		driver.findElement(specificBatchChatGroup).click();
		
		logger.info("Ending of clickOnSearchByName method");
	}
	
	public void clickOnCloseBtn(){
		logger.info("Starting of tutorStudentChat method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(specificGroup).clear();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(closeBtn).click();
		
		logger.info("Ending of tutorStudentChat method");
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
		driver.findElement(whileUsingThisApp).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(staggingClassplusAllowButton1).click();

		try {
			Thread.sleep(2000);
		} catch (InterruptedException e2) {
			// TODO Auto-generated catch block
			e2.printStackTrace();
		}
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(showRootsIcon).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		driver.findElement(Downloads).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(selectTextFile).click();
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
		driver.findElement(whileUsingThisApp).click();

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
		
		driver.findElement(threeDotsIcon).click();

		driver.findElement(batchInformation).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
			
		//driver.findElement(specificUserProfile).click();

		logger.info("Ending of clickOnBatchInformation method");
	}
	
	public void clickOnSearchParticipant(String searchParticipant)
	{
		logger.info("Starting of clickOnSearchParticipant method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

	//	driver.findElement(searchByName).click();
		
		driver.findElement(searchParticipants).sendKeys(searchParticipant);
	
	//	driver.findElement(specificUserProfile).click();
				
		logger.info("Ending of clickOnSearchParticipant method");
	}
	public void clickOnIndividualTurnOffOnReplies()
	{
		 logger.info("Starting of clickOnIndividualTurnOffOnReplies method");
			
		 driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		 
		 driver.findElement(specificUserProfile).click();
		
		 driver.findElement(turnOffOrOnReplies).click();
			
		 logger.info("Starting of clickOnIndividualTurnOffOnReplies method");	
	}
	
	public void clickOnBackIconInBatch() {
		
		 logger.info("Starting of clickOnBackIconInBatch method");
			
		 driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		 
		 driver.findElement(backIconInBatchInformation).click();
			
		 logger.info("Starting of clickOnBackIconInBatch method");	
		
	}
/*	public void setSpecificGroup(String organic) throws InterruptedException {
		logger.info("Starting of setSpecificGroup method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		Thread.sleep(4000);
		driver.findElement(specificGroup).sendKeys(organic);

		logger.info("Ending of setSpecificGroup method");
	}

	public void clickOnSpecificBatchChatGroup() {
		logger.info("Staring of clickOnOrganic2 method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(organic).click();

		logger.info("Ending of clickOnOrganic2 method");
	}

	//public void clickOnTextMsg() {
		logger.info("Starting of clickOnTextMsg method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(textMsg).sendKeys("Hi");

		logger.info("Ending of clickOnTextMsg method");
	}

	public void clickOnSendMessage() {
		logger.info("Starting of clickOnSendMessage method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(sendMessage).click();

		logger.info("Ending of clickOnSendMessage method");
	}

	public void clickOnAttachementfile() {
		logger.info("Starting of clickOnAttachDocumentFile method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(attachFile).click();

		logger.info("Ending of clickOnAttachDocumentFile method");
	}

	public void clickOnSelectDocument() {
		logger.info("Starting of clickOnSelectDocument method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(selectDocument).click();

		logger.info("Ending of clickOnSelectDocument method");
	}

	public void clickOnAccept() throws InterruptedException {
		logger.info("Starting of clickOnAccept method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(accept).click();
		Thread.sleep(2000);
		logger.info("Ending of clickOnAccept method");
	}

	public void clickOnSelectPdf() {
		logger.info("Starting of clickOnSelectPdf method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(selectpdf).click();

		logger.info("Ending of clickOnSelectPdf method");
	}

	public void clickOnDoneButton() {
		logger.info("Starting of clickOnDoneButton method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(doneButton).click();

		logger.info("Ending of clickOnDoneButton method");
	}

	public void clickOnAttachment2() {
		logger.info("Starting of clickOnAttachment2 method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(attachementfile2).click();

		logger.info("Ending of clickOnAttachment2 method");
	}

	public void clickOnAttachImageFile() {
		logger.info("Starting of clickOnAttachImageFile method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(attachementfile).click();

		logger.info("Ending of clickOnAttachImageFile method");
	}

	public void clickOnSelectImage() {
		logger.info("Starting of clickOnSelectImage method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(selectImage).click();

		logger.info("Starting of clickOnSelectImage method");
	}

	public void clickOnSelectaMedia() {
		logger.info("Starting of clickOnSelectaMedia method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(selectaMedia).click();

		logger.info("Starting of clickOnSelectaMedia method");
	}

	public void clickOnSelectFromMedia() {
		logger.info("Starting of clickOnSelectFromMedia method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(selectfromMedia).click();

		logger.info("Starting of clickOnSelectFromMedia method");

	}

	public void clickOnDoneButton1() {
		logger.info("Staring of clickOnDoneButton1 method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(doneButton).click();

		logger.info("Ending of  clickOnDoneButton1 method");
	}

	public void clickOnSendButton() {
		logger.info("Staring of clickOnSendButton method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(sendButton).click();

		logger.info("Ending of  clickOnSendButton method");
	}

	public void clickOnVoiceRecordButton(){
		logger.info("Starting of clickOnVoiceRecordButton method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(voiceRecorder).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(enablePermissionsAcceptButton1).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(staggingClassplusAllowButton1).click();

		WebElement holdElement= driver.findElement(tapAndHold)
;
		AndroidTouchAction t = new AndroidTouchAction(driver);   

		  t.longPress(LongPressOptions.longPressOptions()
		  .withElement(ElementOption.element(holdElement))
		  .withDuration(Duration.ofMillis(5000)))
		  .release()
		  .perform();
		  
		logger.info("Ending of clickOnVoiceRecordButton method");
	}

	public void clickOntapAndHold() {

		logger.info("Staring of clickOntapAndHold method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(tapAndHold).click();
		logger.info("Ending clickOntapAndHold method");
	}

	public void clickOnThreeDotsIcon() {

		logger.info("Staring of clickOnThreeDotsIcon method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(threedotsicon).click();

		logger.info("Ending of clickOnThreeDotsIcon method");
	}

	public void clickOnReportConversation() {
		logger.info("Staring of clickOnReportConversation method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(reportconversation).click();

		logger.info("Ending of clickOnclickOnReportConversationvoiceRecorder method");
	}

	public void clickOnSelectCheckBox() {

		logger.info("Staring of clickOnSelectCheckBox method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(selectcheckbox).click();
		logger.info("Ending clickOnSelectCheckBox method");
	}

	public void clickOnSubmit() {

		logger.info("Staring of clickOnSubmit method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(submit).click();
		logger.info("Ending clickOnSubmit method");
	}

	public void clickOnThreedotsIcon1() {

		logger.info("Staring of clickOnThreedotsIcon1 method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(threedotsicon1).click();

		logger.info("Ending of clickOnThreedotsIcon1 method");
	}

	public void clickOnClearConversation() {

		logger.info("Staring of clickOnClearConversation method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(clearconversation).click();
		logger.info("Ending clickOnClearConversation method");
	}

	public void clickOnThreedotsIcon2() {

		logger.info("Staring of clickOnThreedotsIcon2 method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(threedotsicon2).click();

		logger.info("Ending of clickOnThreedotsIcon2 method");
	}

	public void clickOnBatchInformation() {

		logger.info("Staring of clickOnBatchInformation method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(batchinformation).click();

		logger.info("Ending of clickOnBatchInformation method");
	}

	public void clickOnHarish() {
		logger.info("Staring of clickOnHarish method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(roopa).click();

		logger.info("Ending of clickOnHarish method");
	}

	public void clickOnCancelButton() {

		logger.info("Staring of clickOnCancelButton method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(cancel).click();
		logger.info("Ending clickOnCancelButton method");
	}

	public void clickOnNavigateUp() {

		logger.info("Staring of clickOnNavigateUp method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(navigateup).click();

		logger.info("Ending of clickOnNavigateUp method");
	}

	public void clickOnThreeDotsIcon3() {
		logger.info("Staring of clickOnThreeDotsIcon3 method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(threedotsicon3).click();

		logger.info("Ending of clickOnThreeDotsIcon3 method");
	}

	public void clickOnTurnOffReplies() {
		logger.info("Staring of clickOnTurnOffReplies method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(turnoffreplies).click();

		logger.info("Ending of clickOnTurnOffReplies method");
	}

	public void clickOnCancel1() {
		logger.info("Staring of clickOnCancel1 method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(cancel1).click();

		logger.info("Ending of clickOfCancel1 method");
	}

	public void clickOnThreeDotsIcon4() {
		logger.info("Staring of clickOnThreeDotsIcon4 method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(threedotsicon3).click();

		logger.info("Ending of clickOnThreeDotsIcon4 method");
	}

	public void clickOnUnMuteConversation() {

		logger.info("Staring of clickOnUnMuteConversation method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(unmuteconversation).click();
		logger.info("Ending clickOnUnMuteConversation method");
	}

	public void clickOnCancel2() {
		logger.info("Staring of clickOfCancel2 method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(cancel2).click();

		logger.info("Ending of clickOfCancel2 method");
	}
	
	*/
}
