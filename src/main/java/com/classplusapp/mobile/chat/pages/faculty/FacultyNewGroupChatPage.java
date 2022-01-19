package com.classplusapp.mobile.chat.pages.faculty;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.classplusapp.mobile.chat.pages.student.StudentInNewGroupChatPage;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileElement;
import io.appium.java_client.android.AndroidTouchAction;
import io.appium.java_client.touch.LongPressOptions;
import io.appium.java_client.touch.offset.ElementOption;

public class FacultyNewGroupChatPage {

	private By chatsIcon =  By.xpath("//android.widget.FrameLayout[2]/android.widget.ImageView");
	
	private By moreOptionsIcon = By.id("co.classplus.app.test:id/fabChat");
	
	private By newGroupChat =  By.xpath("//android.widget.TextView[@text = 'New group chat']");
	
	private By filtersIcon = By.xpath("//android.widget.TextView[@text = 'FILTERS']");

	private By selectRecipient = By.xpath("//android.widget.LinearLayout[1]/androidx.recyclerview.widget.RecyclerView[1]/android.widget.LinearLayout[1]/android.widget.CheckBox");;

	private By applyButton = By.xpath("//android.widget.Button[@text = 'APPLY']");
	
	private By searchStudent = By.id("co.classplus.app.test:id/et_search");
	
	private By addParticipantCheckBox =  By.xpath("//android.widget.TextView[@text = 'Raghuna']");
	
	private By addParticipantCheckBox1 =  By.xpath("//android.widget.TextView[@text = 'Kiran']");
	
	private By nextButton =  By.xpath("//android.widget.Button[@text = 'Next']");
	
	private By entergroupName =  By.xpath("//android.widget.EditText[@text = 'Enter group name (required)']");
	
	private By createGroup =  By.id("co.classplus.app.test:id/btn_done");
	
	private By newGroupChatName = By.xpath("//android.widget.TextView[@text = 'FacultyGrp']");
	
	private By textMsg = By.xpath("//android.widget.EditText[@text = 'Write something here…']");

	private By sendButton = By.id("co.classplus.app.test:id/layoutSendChatMessage");
	
	private By enablePermissionsAcceptButton = By.id("co.classplus.app.test:id/btn_accept");
	
	private By whileUsingThisApp = By.id("com.android.permissioncontroller:id/permission_allow_foreground_only_button");
	
	private By showRootsIcon = By.xpath("//android.widget.ImageButton[@content-desc = 'Show roots']");
	
	private By Downloads = By.xpath("//android.widget.LinearLayout/android.widget.LinearLayout/android.widget.TextView[@text = 'Downloads']");

	private By staggingClassplusAllowButton1 = By.id("com.android.permissioncontroller:id/permission_allow_button");
	
	private By fabSendButton = By.id("co.classplus.app.test:id/fabDoneDoodle");

	private By attachFile = By.id("co.classplus.app.test:id/layoutAttachment");

	private By selectDocument = By.id("co.classplus.app.test:id/tv_option_1");

	private By selectTextFile = By.xpath("//android.widget.TextView[@text = 'soc2_csa_ccm_report (1).pdf']");

	private By doneButton = By.xpath("//android.widget.TextView[@text = 'DONE']");

	private By selectImage = By.id("co.classplus.app.test:id/tv_option_2");

	private By selectMedia = By.xpath("//android.widget.RelativeLayout[2]/android.view.View");

	private By selectimageFromMedia = By.xpath(	"//android.widget.FrameLayout[1]/android.widget.LinearLayout[1]/android.widget.FrameLayout[1]/android.widget.LinearLayout[1]/android.widget.FrameLayout[1]/android.widget.RelativeLayout[1]/androidx.recyclerview.widget.RecyclerView[1]/android.widget.RelativeLayout[1]/android.widget.ImageView[1]");

	private By cancelButton = By.xpath("//android.widget.TextView[@text = 'CANCEL']");

	private By audioRecordButton = By.xpath("//android.widget.LinearLayout[2]/android.widget.ImageView");

	private By recordButton = By.xpath("//android.widget.Button[@text = 'TAP AND HOLD TO RECORD']");
	
	private By threeDotsIcon = By.id("co.classplus.app.test:id/imageViewInfo");
	
	private By threeDotsIconInGroup = By.id("co.classplus.app.test:id/ivOptions");

	private By turnOffOrOnReplies =  By.id("co.classplus.app.test:id/tv_option_1");
	
	private By muteOrUnmuteConversation =  By.id("co.classplus.app.test:id/tv_option_2");
	
	private By clearConversation =  By.id("co.classplus.app.test:id/tv_option_3");
	
	private By groupInformation =  By.id("co.classplus.app.test:id/tv_option_5");
	
	private By editButton = By.id("co.classplus.app.test:id/tv_edit");
	
	private By enterGroupName = By.id("co.classplus.app.test:id/et_grp_name");
	
	private By saveButton = By.id("co.classplus.app.test:id/tv_edit");
	
	private By deleteGroup =  By.id("co.classplus.app.test:id/tv_option_6");
	
	private By confirmationDeleteGroup =  By.id("co.classplus.app.test:id/tv_done");
	
	private By reportConversation =  By.id("co.classplus.app.test:id/tv_option_7");
	
	private By reportCheckBox = By.xpath("//android.view.ViewGroup[1]/android.widget.CheckBox");
	
	private By reportSubmitButton = By.id("co.classplus.app.test:id/btn_submit");
	
	private By backIcon =  By.id("co.classplus.app.test:id/iv_back");
	
	private By backIconInGroup =By.xpath("//android.widget.ImageButton[@content-desc = 'Navigate up']");
	
	private By okayButton = By.id("co.classplus.app.test:id/tv_done");
	
	private AppiumDriver<MobileElement> driver = null;

	private static final Logger logger = Logger.getLogger(FacultyNewGroupChatPage.class.getName());
	
	public FacultyNewGroupChatPage(AppiumDriver<MobileElement> driver) {
		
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
	
	public void clickOnNewGroupChat()
	{
		logger.info("Starting of clickOnNewGroupChat method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		driver.findElement(newGroupChat).click();

		logger.info("Ending of clickOnNewGroupChat method");
	}
	
	public void clickOnAddParticipantCheckBox(String studentName1,String studentName2)
	{
		logger.info("Starting of clickOnaddParticipantCheckBox method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		driver.findElement(searchStudent).sendKeys(studentName1);
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		driver.findElement(addParticipantCheckBox).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		driver.findElement(searchStudent).clear();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		driver.findElement(searchStudent).sendKeys(studentName2);
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		driver.findElement(addParticipantCheckBox1).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		driver.findElement(searchStudent).clear();
		
		logger.info("Ending of clickOnaddParticipantCheckBox method");
	}
	
	public void clickOnNextButton()
	{
		logger.info("Starting of clickOnNextButton method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(nextButton).click();

		logger.info("Ending of clickOnNextButton method");
	}
	
	public void clickOnEnterGroupName(String newGroupName)
	{
		logger.info("Starting of clickOnGroupName method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(entergroupName).sendKeys(newGroupName);

		logger.info("Ending of clickOnGroupName method");
	}
	
	public void clickOnCreateGroup()
	{
		logger.info("Starting of clickOnCreateGroup method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(createGroup).click();

		logger.info("Ending of clickOnCreateGroup method");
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
	
	public void clickOnNewGroupChatCreatedByFaculty(){
		logger.info("Starting of clickOnNewGroupChatCreatedByTutor method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(newGroupChatName).click();

		logger.info("Ending of clickOnNewGroupChatCreatedByTutor method");
	}
	
	public void clickOnCancelButton(){
		logger.info("Starting of clickOnCancelButton method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(attachFile).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(cancelButton).click();

		logger.info("Ending of clickOnCancelButton method");
	}
	
	
	public void clickOnBackIcon() {
		logger.info("Starting of clickOnBackIcon method");
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(backIcon).click();

		logger.info("Ending of clickAudioFile method");
	}
	
	public void clickOnBackIconInGroup() {
		
	logger.info("Starting of clickOnBackIcon method");
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(backIconInGroup).click();

		logger.info("Ending of clickAudioFile method");
	}
	public void clickOnTurnOffOnReplies(){ 
		 logger.info("Starting of clickOnTurnOffOnReplies method");
			
		 driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		 driver.findElement(threeDotsIcon).click();
		 
		 driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		 driver.findElement(turnOffOrOnReplies).click();
			
		 logger.info("Starting of clickOnTurnOffOnReplies method");	
	}
	
	public void clickOnIndividualTurnOffOnReplies()
	{
		 logger.info("Starting of clickOnIndividualTurnOffOnReplies method");
			
		 driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		 
		 driver.findElement(addParticipantCheckBox).click();
		
		 driver.findElement(turnOffOrOnReplies).click();
			
		 logger.info("Starting of clickOnIndividualTurnOffOnReplies method");	
	}

	public void clickOnMuteOrUnmuteConversation()
	{ 
		logger.info("Starting of clickOnMuteOrUnmuteConversation method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
	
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
	public void clickOnGroupInformation()
	{
		logger.info("Starting of clickOnGroupInformation method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(threeDotsIcon).click();
		driver.findElement(groupInformation).click();

		logger.info("Ending of clickOnGroupInformation method");
	}
	
	public void clickOnEditGroupName(String newGroupName)
	{
		
		logger.info("Starting of clickOnEditGroupName method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(editButton).click();
		driver.findElement(enterGroupName).sendKeys(newGroupName);
		driver.findElement(saveButton).click();
		
		logger.info("Ending of clickOnEditGroupName method");
		
	}
	
	public void clickOnSearchParticipant(String searchParticipant)
	{
		logger.info("Starting of clickOnSearchParticipant method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(searchStudent).sendKeys(searchParticipant);
				
		logger.info("Ending of clickOnSearchParticipant method");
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
		driver.findElement(reportSubmitButton).click();;

		logger.info("Ending of clickOnMoreOptionsIcon method");
	}

	public void clickOnDeleteConversation() {
		
		 logger.info("Starting of clickOnDeleteConversationStudentEnd method");
		 
		 driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
			
		 driver.findElement(okayButton).click();
			
		 logger.info("Ending of clickOnDeleteConversationStudentEnd method"); 
		
	}
	
}
