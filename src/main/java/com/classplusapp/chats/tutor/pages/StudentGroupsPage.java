package com.classplusapp.chats.tutor.pages;

import java.util.concurrent.TimeUnit;

import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.interactions.touch.TouchActions;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileElement;

public class StudentGroupsPage {

	private By chatsIcon =  By.xpath("//android.widget.FrameLayout[2]/android.widget.ImageView");
	
	private By studentGroups = By.id("co.classplus.app.test:id/tvStudentGroups");

	private By searchStudent = By.id("co.classplus.app.test:id/et_search");

	private By studentGrp = By.xpath("//android.widget.TextView[@text = 'OrangeGrp']");
	
	private By enablePermissionsAcceptButton = By.id("co.classplus.app.test:id/btn_accept");
	
	private By staggingClassplusAllowButton1 = By.id("com.android.packageinstaller:id/permission_allow_button");
	
	private By textMsg = By.xpath("//android.widget.EditText[@text = 'Write something here…']");
	
	private By sendButton = By.id("co.classplus.app.test:id/layoutSendChatMessage");
	
	private By attachFile = By.id("co.classplus.app.test:id/layoutAttachment");
	
	private By selectDocument = By.id("co.classplus.app.test:id/tv_option_1");
	
	private By textFile = By.xpath("//android.widget.TextView[@text = 'TXT']");
	
	private By selectTextFile = By.xpath("//androidx.viewpager.widget.ViewPager/android.widget.RelativeLayout");
	
	private By doneButton = By.xpath("//android.widget.TextView[@text = 'DONE']");
	
	private By selectImage = By.id("co.classplus.app.test:id/tv_option_2");
	
	private By selectMedia = By.xpath("//android.widget.RelativeLayout[2]/android.view.View");
	
	private By selectimageFromMedia = By.xpath("//android.widget.RelativeLayout[3]/android.widget.ImageView");
	
	private By cancelButton = By.id("co.classplus.app.test:id/tv_cancel");
	 
	private By audioRecordButton = By.xpath("//android.widget.LinearLayout[2]/android.widget.ImageView");
	
	private By recordButton = By.xpath("//android.widget.Button[@text = 'TAP AND HOLD TO RECORD']");
	
	private By threeDotsIcon = By.id("co.classplus.app.test:id/imageViewInfo");

	private By turnOffOrOnReplies =  By.id("co.classplus.app.test:id/tv_option_1");
	
	private By muteOrUnmuteConversation =  By.id("co.classplus.app.test:id/tv_option_2");
	
	private By clearConversation =  By.id("co.classplus.app.test:id/tv_option_3");
	
	private By leaveGroup = By.id("co.classplus.app.test:id/tv_option_4");
	
	private By confirmationLeaveGroup = By.id("co.classplus.app.test:id/tv_done");
	
	private By groupInformation =  By.id("co.classplus.app.test:id/tv_option_5");
	
	private By deleteGroup =  By.id("co.classplus.app.test:id/tv_option_6");
	
	private By confirmationDeleteGroup =  By.id("co.classplus.app.test:id/tv_done");
	
	private By reportConversation =  By.id("co.classplus.app.test:id/tv_option_7");
	
	private By reportCheckBox = By.xpath("//android.view.ViewGroup[1]/android.widget.CheckBox");
	
	private By reportSubmitButton = By.id("co.classplus.app.test:id/btn_submit");
	
	private By backIcon =  By.id("co.classplus.app.test:id/iv_back");
	
	private By backIconInGroup =By.xpath("//android.widget.ImageButton[@content-desc = 'Navigate up']");
	
	private AppiumDriver<MobileElement> driver = null;

	private static final Logger logger = Logger.getLogger(StudentGroupsPage.class.getName());
	
	public StudentGroupsPage(AppiumDriver<MobileElement> driver) {
		
		this.driver = driver;
		
	}
	
	public void clickOnChatsIcon()
	{
		logger.info("Starting of clickOnChatsIcon method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(chatsIcon).click();
		
		logger.info("Ending of clickOnChatsIcon method");
	}
	
	public void clickOnStudentGroups()
	{
		logger.info("Starting of clickOnStudentGroups method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(studentGroups).click();
		
		logger.info("Ending of clickOnStudentGroups method");
	}
	
	public void clickOnSearchForStudentGroup()
	{
		logger.info("Starting of tutorStudentChat method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		driver.findElement(searchStudent).sendKeys("OrangeGrp");
		
		logger.info("Ending of tutorStudentChat method");
	}
	
	public void clickOnStudentGroup()
	{
		logger.info("Starting of clickOnStudentGroup method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		driver.findElement(studentGrp).click();
		
		logger.info("Ending of clickOnStudentGroup method");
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
	
	public void clickOnLeaveGroup()
	{
		logger.info("Starting of clickOnClearConversation method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(threeDotsIcon).click();
		driver.findElement(leaveGroup).click();
		driver.findElement(confirmationLeaveGroup).click();
	
		logger.info("Ending of clickOnClearConversation method");
	}

	
	public void clickOnGroupInformation()
	{
		logger.info("Starting of clickOnGroupInformation method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(threeDotsIcon).click();
		driver.findElement(groupInformation).click();
		driver.findElement(backIconInGroup).click();

		logger.info("Ending of clickOnGroupInformation method");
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
	
	public void clickOnCancelButton()
	{
		logger.info("Starting of clickOnCancelButton method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(threeDotsIcon).click();
		driver.findElement(cancelButton).click();

		logger.info("Ending of clickOnCancelButton method");
	}
	
	public void clickOnBackIcon() {
		logger.info("Starting of clickOnBackIcon method");
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(backIcon).click();

		logger.info("Ending of clickAudioFile method");
	}
}
