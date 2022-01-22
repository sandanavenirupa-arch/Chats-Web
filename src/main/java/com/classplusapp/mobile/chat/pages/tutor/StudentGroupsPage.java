package com.classplusapp.mobile.chat.pages.tutor;

import java.util.concurrent.TimeUnit;
import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileElement;

public class StudentGroupsPage {

	private By lblChats = By.xpath("//android.widget.FrameLayout[2]/android.widget.ImageView");

	private By lblStudentGroups = By.id("co.classplus.app.test:id/tvStudentGroups");

	private By lblSearchElement = By.id("co.classplus.app.test:id/tv_search");

	private By lblSearchSendKeys = By.id("co.classplus.app.test:id/search_src_text");

	private By lblStudentGrp = By.xpath("//android.widget.TextView[@text = 'OrangeGrp']");

	private By lblLeaveStudentGrp = By.xpath("//android.widget.TextView[@text = 'leaveGrp']");

	private By btnCancel = By.id("co.classplus.app.test:id/tv_cancel");

	private By mnuVerticalIcon = By.id("co.classplus.app.test:id/imageViewInfo");

	private By lblMuteOrUnmuteConversation = By.id("co.classplus.app.test:id/tv_option_2");

	private By lblClearConversation = By.id("co.classplus.app.test:id/tv_option_3");

	private By btnLeaveGroup = By.id("co.classplus.app.test:id/tv_option_4");

	private By btnConfirmationLeaveGroup = By.id("co.classplus.app.test:id/tv_done");

	private By lblGroupInformation = By.id("co.classplus.app.test:id/tv_option_5");

	private By btnDeleteGroup = By.id("co.classplus.app.test:id/tv_option_6");

	private By btnconfirmationDeleteGroup = By.id("co.classplus.app.test:id/tv_done");

	private By lblReportConversation = By.id("co.classplus.app.test:id/tv_option_7");

	private By chkReport = By.xpath("//android.view.ViewGroup[1]/android.widget.CheckBox");

	private By btnReportSubmit = By.id("co.classplus.app.test:id/btn_submit");

	private By btnBackIcon = By.id("co.classplus.app.test:id/iv_back");

	private By btnBackIconInGroup = By.xpath("//android.widget.ImageButton[@content-desc = 'Navigate up']");

	private By btnclose = By.id("co.classplus.app.test:id/search_close_btn");
	
	private AppiumDriver<MobileElement> driver = null;

	private static final Logger logger = Logger.getLogger(StudentGroupsPage.class.getName());

	public String lblAssertChat, lblAssertStudentGroups, lblAssertInfo;

	public StudentGroupsPage(AppiumDriver<MobileElement> driver) {
		this.driver = driver;

	}

	public void clickOnChatsTab() {
		logger.info("Starting of clickOnChatsTab method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblChats).click();

		logger.info("Ending of clickOnChatsTab method");
	}

	public void clickOnStudentGroups() {
		logger.info("Starting of clickOnStudentGroups method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblStudentGroups).click();

		logger.info("Ending of clickOnStudentGroups method");
	}

	public void clickOnSearchForStudentGroup(String GroupName) {
		logger.info("Starting of clickOnSearchForStudentGroup method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblSearchElement).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblSearchSendKeys).sendKeys(GroupName);

		logger.info("Ending of clickOnSearchForStudentGroup method");
	}

	public void clickOnCloseButton() {
		logger.info("Starting of clickOnCloseButton method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblSearchSendKeys).clear();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnclose).click();

		logger.info("Ending of clickOnCloseButton method");
	}

	public void clickOnStudentGroup() {
		logger.info("Starting of clickOnStudentGroup method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			logger.error(e.getMessage());
		}
		driver.findElement(lblStudentGrp).click();

		logger.info("Ending of clickOnStudentGroup method");
	}

	public void clickOnStudentGroupForLeaveGroup() {
		logger.info("Starting of clickOnStudentGroupLblLeaveGroup method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			logger.error(e.getMessage());
		}
		driver.findElement(lblLeaveStudentGrp).click();

		logger.info("Ending of clickOnStudentGroupLblLeaveGroup method");
	}

	public void clickOnMuteOrUnmuteConversation() {
		logger.info("Starting of clickOnMuteOrUnmuteConversation method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(mnuVerticalIcon).click();
	
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblMuteOrUnmuteConversation).click();

		logger.info("Ending of clickOnMuteOrUnmuteConversation method");
	}

	public void clickOnClearConversation() {
		logger.info("Starting of clickOnClearConversation method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(mnuVerticalIcon).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblClearConversation).click();

		logger.info("Ending of clickOnClearConversation method");
	}

	public void clickOnLeaveGroup() {
		logger.info("Starting of clickOnLeaveGroup method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(mnuVerticalIcon).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnLeaveGroup).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnConfirmationLeaveGroup).click();

		logger.info("Ending of clickOnLeaveGroup method");
	}

	public void clickOnGroupInformation() {
		logger.info("Starting of clickOnGroupInformation method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(mnuVerticalIcon).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblGroupInformation).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnBackIconInGroup).click();

		logger.info("Ending of clickOnGroupInformation method");
	}

	public void clickOnDeleteGroup() {
		logger.info("Starting of clickOnDeleteGroup method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(mnuVerticalIcon).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnDeleteGroup).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnconfirmationDeleteGroup).click();

		logger.info("Ending of clickOnDeleteGroup method");
	}

	public void clickOnReportConversation() {
		logger.info("Starting of clickOnReportConversation method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(mnuVerticalIcon).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblReportConversation).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(chkReport).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnReportSubmit).click();

		logger.info("Ending of clickOnReportConversation method");
	}

	public void clickOnCancelButton() {
		logger.info("Starting of clickOnCancelButton method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(mnuVerticalIcon).click();
	
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnCancel).click();

		logger.info("Ending of clickOnCancelButton method");
	}

	public void clickOnBackIcon() {
		logger.info("Starting of clickOnBackIcon method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnBackIcon).click();

		logger.info("Ending of clickOnBackIcon method");
	}

	public String assertChatsButton() {
		logger.info("Starting of assertChatsButton method");

		WebElement lblChats = null;
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		try {
			Thread.sleep(3000);
			lblChats = driver.findElement(By.xpath("//android.widget.TextView[@text = 'Chats']"));

		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		lblAssertChat = lblChats.getText();
		System.out.println(lblAssertChat);

		logger.info("ending of assertChatsButton method");
		return lblAssertChat;
	}

	public String assertStudentGroups() {
		logger.info("Starting of assertStudentGroups method");

		WebElement studentGroupsTitle = null;
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		try {
			Thread.sleep(3000);
			studentGroupsTitle = driver.findElement(By.xpath("//android.widget.TextView[@text = 'Student Groups']"));

		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		lblAssertStudentGroups = studentGroupsTitle.getText();
		System.out.println(lblAssertStudentGroups);

		logger.info("ending of assertStudentGroups method");
		return lblAssertStudentGroups;
	}

	public String assertInfoLabel() {
		logger.info("Starting of assertInfoLabel method");

		WebElement InfoLabel = null;
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		try {
			Thread.sleep(3000);
			InfoLabel = driver.findElement(By.xpath(
					"//android.widget.TextView[@text = 'You won’t be able to interact with students in this group.']"));

		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		lblAssertInfo = InfoLabel.getText();
		System.out.println(lblAssertInfo);

		logger.info("ending of assertInfoLabel method");
		return lblAssertInfo;
	}
}
