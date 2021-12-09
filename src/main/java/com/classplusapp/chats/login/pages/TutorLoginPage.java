package com.classplusapp.chats.login.pages;

import java.util.concurrent.TimeUnit;
import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileBy;
import io.appium.java_client.MobileElement;


public class TutorLoginPage {

	private By loginWithDifferentUser = By.xpath("//android.widget.TextView[@text = 'Login as a different user']");

	private By noneOfTheAbove = By.xpath("//android.widget.Button[@text = 'NONE OF THE ABOVE']");
	
	private By informationIcon = By.id("co.classplus.app.test:id/iv_build_info");

	private By mobileNumber = By.id("co.classplus.app.test:id/et_mobile");
	                                   
	private By enterMobileNumberField = By.xpath("//android.widget.EditText[@text = 'Mobile Number']");

	private By proceedSecurelyButton = By.id("co.classplus.app.test:id/text_view");

	private By otpField = By.id("co.classplus.app.test:id/et_enter_otp");
 
	private By verifyOTPButton = By.id("co.classplus.app.test:id/btnRoot");

	private By close = By.xpath("//android.widget.ScrollView/android.view.ViewGroup/android.widget.ImageView");

	private By menuBar = By.xpath("//android.widget.ImageButton[@content-desc = 'open']");

	private By settingsButton = By.xpath("//android.widget.TextView[@text = 'Settings']");
	
	private By changeEnvironment = By.id("co.classplus.app.test:id/bt_change_env");
	
	private By staggingEnvironment = By.xpath("//android.widget.RadioButton[@text = 'STAGING']");
	
	private By baseUrl = By.xpath("	//android.widget.RadioButton[@text = 'https://wl-gcp-staging.classplus.co/']");

	private By	chatUrl = By.xpath("//android.widget.RadioButton[@text = 'https://chat-api-staging.classplus.co/']");
	
	private By	chatSocketUrl = By.xpath("//android.widget.RadioButton[@text = 'https://chat-socket-staging.classplusapp.com/']"); 
		
	private By saveButton = By.id("co.classplus.app.test:id/bt_save");
	
	private By signOutButton = By.xpath("//android.widget.TextView[@text = 'Sign Out']");

	private By cancelButton = By.xpath("//android.widget.Button[@text = 'CANCEL']");

	private By signOut = By.xpath("//android.widget.Button[@text = 'SIGN OUT']");
	
	private AppiumDriver<MobileElement> driver = null;
	
	public MobileElement scrollToElement = null;

	private VisualComparisionPage visualComparision = null;

	private static final Logger logger = Logger.getLogger(TutorLoginPage.class.getName());

	public TutorLoginPage(AppiumDriver<MobileElement> driver) {

		this.driver = driver;

		visualComparision = new VisualComparisionPage(driver);
	}

	public void clickOnInformationIcon(){
		logger.info("Starting of clickOnInformationIcon method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		driver.findElement(informationIcon).click();
		
		logger.info("Ending of changeEnvironment method");
		
	}
	
	public void clickOnChangeEnvironment(){
		logger.info("Starting of changeEnvironment method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		driver.findElement(changeEnvironment).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		driver.findElement(staggingEnvironment).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
	
		try {

			scrollToElement = driver.findElement(MobileBy.AndroidUIAutomator(
					"new UiScrollable(new UiSelector()).scrollIntoView(new UiSelector().text(\"CAMS URL\"));\""));

		} catch (Exception e) {
			logger.error(e.getMessage());
		}
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		driver.findElement(baseUrl).click();
		
		
		try {

			scrollToElement = driver.findElement(MobileBy.AndroidUIAutomator(
					"new UiScrollable(new UiSelector()).scrollIntoView(new UiSelector().text(\"SAVE\"));\""));

		} catch (Exception e) {
			logger.error(e.getMessage());
		}
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		driver.findElement(chatUrl).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		driver.findElement(chatSocketUrl).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		driver.findElement(saveButton).click();
	
		logger.info("Ending of changeEnvironment method");	
	}
	
	public void clickOnWithDifferentUser(Enum<?> SCREEN_ID, String pDeviceName) {
		logger.info("Starting of clickOnWithDifferentUser method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
	
		visualComparision.takeScreenShot(SCREEN_ID, pDeviceName);
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		driver.findElement(loginWithDifferentUser).click();
		
		logger.info("Ending of clickOnWithDifferentUser method");
	}

	public void clickOnNoneOfTheAbove(Enum<?> SCREEN_ID, String pDeviceName) {
		logger.info("Starting of clickOnNoneOfTheAbove method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		visualComparision.takeScreenShot(SCREEN_ID, pDeviceName);
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		driver.findElement(noneOfTheAbove).click();

		logger.info("Ending of clickOnNoneOfTheAbove method");

	}

	public void setMobileNumber(String mobilenumber, Enum<?> SCREEN_ID, String pDeviceName) {
		logger.info("Starting of setMobileNumber method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		visualComparision.takeScreenShot(SCREEN_ID, pDeviceName);
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		driver.findElement(mobileNumber).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		driver.findElement(enterMobileNumberField).sendKeys(mobilenumber);
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		driver.hideKeyboard();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		driver.findElement(proceedSecurelyButton).click();

		logger.info("Ending of setMobileNumber method");
	}

	public void verifyYourMobileNumberPage(String otp, Enum<?> SCREEN_ID, String pDeviceName) {
		logger.info("Starting of verifyYourMobileNumberPage method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		visualComparision.takeScreenShot(SCREEN_ID, pDeviceName);
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
	
		driver.findElement(otpField).sendKeys(otp);
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		driver.hideKeyboard();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		driver.findElement(verifyOTPButton).click();
		
		logger.info("Ending of verifyYourMobileNumberPage method");
	}

	public void clickOnClose() {
		logger.info("Starting of clickOnClose method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		driver.findElement(close).click();

		logger.info("Ending of clickOnClose method");
	}

	public void clickOnMenuBar(Enum<?> SCREEN_ID, String pDeviceName) {
		logger.info("Starting of clickOnMenuBar method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		driver.findElement(menuBar).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		visualComparision.takeScreenShot(SCREEN_ID, pDeviceName);

		logger.info("Ending of clickOnMenuBar method");
	}

	public void clickOnSettingsButton(Enum<?> SCREEN_ID, String pDeviceName) {
		logger.info("Starting of clickOnSettingsButton method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		driver.findElement(settingsButton).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		visualComparision.takeScreenShot(SCREEN_ID, pDeviceName);

		logger.info("Ending of clickOnSettingsButton method");
	}

	public void clickOnSignOutButton(Enum<?> SCREEN_ID, String pDeviceName) {
		logger.info("Starting of clickOnSignOutButton method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		driver.findElement(signOutButton).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		visualComparision.takeScreenShot(SCREEN_ID, pDeviceName);

		logger.info("Ending of clickOnSignOutButton method");
	}

	public void clickOnCancelButton() {
		logger.info("Starting of clickOnCancelButton method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
	
		driver.findElement(cancelButton).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		logger.info("Ending of clickOnCancelButton method");
	}

	public void clickOnSignOutButton() {
		logger.info("Starting of clickOnSignOutButton method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		driver.findElement(signOutButton).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		driver.findElement(signOut).click();

		logger.info("Ending of signOut method");
	}
}
