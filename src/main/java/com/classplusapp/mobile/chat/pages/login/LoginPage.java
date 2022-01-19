package com.classplusapp.mobile.chat.pages.login;

import java.util.concurrent.TimeUnit;
import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileBy;
import io.appium.java_client.MobileElement;

public class LoginPage {
	
	private By imgInformationIcon = By.id("co.classplus.app.test:id/iv_build_info");

	private By edtMobileNumber = By.id("co.classplus.app.test:id/et_mobile");
	                                   
	private By edtEnterMobileNumberField = By.xpath("//android.widget.EditText[@text = 'Mobile Number']");

	private By btnProceedSecurelyButton = By.id("co.classplus.app.test:id/text_view");

	private By edtOTPField = By.id("co.classplus.app.test:id/et_enter_otp");
 
	private By btnVerifyOTP = By.id("co.classplus.app.test:id/btnRoot");

	private By btnClose = By.xpath("//android.widget.ScrollView/android.view.ViewGroup/android.widget.ImageView");
	
	private By btnChangeEnvironment = By.id("co.classplus.app.test:id/bt_change_env");
	
	private By lblStaging = By.xpath("//android.widget.RadioButton[@text = 'STAGING']");
	
	private By lblBaseURL = By.xpath("	//android.widget.RadioButton[@text = 'https://wl-gcp-staging.classplus.co/']");

	private By lblChatURL = By.xpath("//android.widget.RadioButton[@text = 'https://chat-api-staging.classplus.co/']");
	
	private By lblChatSocketURL = By.xpath("//android.widget.RadioButton[@text = 'https://chat-socket-staging.classplusapp.com/']"); 
		
	private By btnSave = By.id("co.classplus.app.test:id/bt_save");

	private String lblAssertClpStagingEnv , lblAssertloginOrSignUp,lblAssertVerifyNumber,lblAssertPopUpDescription,lblAssertHomePageTitle;
	
	public MobileElement scrollToElement = null;

	private AppiumDriver<MobileElement> driver = null;
	
	private static final Logger logger = Logger.getLogger(LoginPage.class.getName());

	public LoginPage(AppiumDriver<MobileElement> driver) {
		this.driver = driver;
	}

	public void clickOnInformationIcon(){
		logger.info("Starting of clickOnInformationIcon method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(imgInformationIcon).click();
		
		logger.info("Ending of clickOnInformationIcon method");
	}
	
	public void clickOnChangeEnvironment(){
		logger.info("Starting of clickOnChangeEnvironment method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnChangeEnvironment).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblStaging).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblBaseURL).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		try {
			
			scrollToElement = driver.findElement(MobileBy.AndroidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(new UiSelector().text(\"CAMS URL\"));\""));

		} catch (Exception e) {
			logger.error(e.getMessage());
		}
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblChatURL).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblChatSocketURL).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		try {

			scrollToElement = driver.findElement(MobileBy.AndroidUIAutomator(
					"new UiScrollable(new UiSelector()).scrollIntoView(new UiSelector().text(\"SAVE\"));\""));

		} catch (Exception e) {
			logger.error(e.getMessage());
		}
		driver.findElement(btnSave).click();
	
		logger.info("Ending of clickOnChangeEnvironment method");	
	}
	
	public void setMobileNumber(String mobilenumber) {
		logger.info("Starting of setMobileNumber method");
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(edtMobileNumber).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(edtEnterMobileNumberField).sendKeys(mobilenumber);
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnProceedSecurelyButton).click();

		logger.info("Ending of setMobileNumber method");
	}

	public void verifyYourMobileNumberPage(String otp) {
		logger.info("Starting of verifyYourMobileNumberPage method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(edtOTPField).sendKeys(otp);
	
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnVerifyOTP).click();
		
		logger.info("Ending of verifyYourMobileNumberPage method");
	}

	public void clickOnCloseButton() {
		logger.info("Starting of clickOnCloseButton method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnClose).click();

		logger.info("Ending of clickOnCloseButton method");
	}

	public String assertChangeEnvironment() {
		logger.info("Starting of AssertChangeEnvironment method");
	
		WebElement lblClpStaging = driver.findElement(By.xpath("//android.widget.TextView[@text = '1 - clp | STAGING']"));
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		lblAssertClpStagingEnv = lblClpStaging.getText();
		
		logger.info("ending of AssertChangeEnvironment method");
		return lblAssertClpStagingEnv;
	}
	
	public String assertLoginOrSignUp() {
		logger.info("Starting of AssertChangeEnvironment method");

		WebElement lblLoginOrSignUp = driver.findElement(By.xpath("//android.widget.TextView[@text = 'Login or Signup']"));
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		lblAssertloginOrSignUp =lblLoginOrSignUp.getText();
		
		logger.info("ending of AssertChangeEnvironment method");
		return lblAssertloginOrSignUp;
	}
	
	public String assertVerifyYourMobileNumber() {
		logger.info("Starting of assertVerifyYourMobileNumber method");

		WebElement lblVerifyNumber =  driver.findElement(By.xpath("//android.widget.TextView[@text = 'Verify your mobile number']"));
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		lblAssertVerifyNumber =lblVerifyNumber.getText();
		
		logger.info("ending of assertVerifyYourMobileNumber method");
		return lblAssertVerifyNumber;
	}
	
	public String assertCongratesPopup() {
		logger.info("Starting of assertCongratesPopup method");
		
		WebElement lblPopUpDescription =  driver.findElement(By.id("co.classplus.app.test:id/tvDescription"));
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		lblAssertPopUpDescription = lblPopUpDescription.getText();
		
		logger.info("ending of assertCongratesPopup method");
		return lblAssertPopUpDescription;
	}
	
	public String assertCloseButton() {
		logger.info("Starting of assertCloseButton method");

		WebElement lblHomeTitle =  driver.findElement(By.xpath("//android.widget.TextView[@text = 'Classplus']"));
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		lblAssertHomePageTitle =lblHomeTitle.getText();
		
		logger.info("ending of assertCloseButton method");
		return lblAssertHomePageTitle;
	}
	
	public void loginToClassplusUsingMobileNumber(String strMobileNumber, String strOTP) {
		logger.info("Starting of LoginToClassplusUsingMobileNumber method");
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.setMobileNumber(strMobileNumber);
	
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.verifyYourMobileNumberPage(strOTP);
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.clickOnCloseButton();

		logger.info("Ending of LoginToClassplusUsingMobileNumber method");
	}
}
