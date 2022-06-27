package com.classplusapp.web.pages;

import org.apache.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ClassplusLoginPage extends BaseClassplusAutomationPage {

	@FindBy(xpath = "//p[@class=\"accountLogin-heading\"]")
	private WebElement lblLoginHeading;

	@FindBy(xpath = "//input[@class='accountLogin-input']")
	private WebElement txtOrgCode;

	@FindBy(xpath = "//input[@class='accountLogin-input accountLogin-input-mobile']")
	private WebElement txtMobileNumber;

	@FindBy(xpath = "//button[contains(text(),'Proceed Securely')]")
	private WebElement btnProceedSecurely;

	@FindBy(xpath = "//p[@class=\"accountLogin-type-text\"]")
	private WebElement txtAlternativeLogin;

	@FindBy(xpath = "//input[@data-cy=\"login_email\"]")
	private WebElement txtEmailInput;

	@FindBy(xpath = "//div[@class='accountLogin-org-error-text']")
	private WebElement txtInvalidOrgCode;

	@FindBy(xpath = "//label[@class='accountLogin-error-message']")
	private WebElement msgLoginError;

	@FindBy(xpath = "//button[@class=\"otp-back-button\"]")
	private WebElement btnBackToLogin;

	@FindBy(xpath = "//div[@class=\"otp-container\"]/input")
	private WebElement txtOTPInput;

	@FindBy(xpath = "//div[contains(text(), 'Send OTP again')]")
	private WebElement btnResendOTP;

	@FindBy(xpath = "//button[@data-cy='login_verify']")
	private WebElement btnVerifyOTP;

	@FindBy(xpath = "//button[@class='rrt-button rrt-ok-btn']")
	private WebElement btnOk;

	@FindBy(xpath = "//i[@class='dropdown icon']")
	private WebElement lblListBox;

	@FindBy(xpath = "//p[contains(text(),'Logout')]")
	private WebElement btnLogOut;

	@FindBy(xpath = "//div[contains(text(),'OTP Sent Successfully')]")
	private WebElement msgOTPSent;

	@FindBy(xpath = "//div[contains(text(),'OTP Verified Successfully')]")
	private WebElement msgOTPVerified;

	@FindBy(xpath = "//p[contains(text(),'Enter OTP here')]")
	private WebElement txtOTPHeading;

	@FindBy(xpath = "//div[contains(text(),'Something went wrong')]")
	private WebElement msgError;

	@FindBy(xpath = "//p[contains(text(),'Login to your account')]")
	private WebElement lblLoginToAccount;

	@FindBy(xpath = "//p[contains(text(),'Batches')]")
	private WebElement lblDashBoard;

	@FindBy(xpath = "//div[contains(text(),'Are you sure about logout?')]")
	private WebElement msgLogoutConfirmation;

	@FindBy(xpath = "(//i[@class='dropdown icon'])[last()]")
	private WebElement lblUerProfile;

	private static final Logger logger = Logger.getLogger(ClassplusLoginPage.class.getName());

	public ClassplusLoginPage(WebDriver driver) {
		super(driver);
		logger.info("Starting of ClassplusLogin method");

		PageFactory.initElements(driver, this);

		logger.info("Ending of ClassplusLogin method");
	}

	public String getLoginHeadingText() {
		logger.info("Starting of getLoginHeadingText method");
		logger.info("Ending of getLoginHeadingText method");

		return lblLoginHeading.getText();
	}

	public void setOrgCode(String strOrgCode) {
		logger.info("Starting of setOrgCode method");
      //  this.waitForElementVisibilty(txtOrgCode);
		this.txtOrgCode.clear();
		this.txtOrgCode.sendKeys(strOrgCode);

		logger.info("Ending of setOrgCode method");
	}

	public void setMobileNumber(String strMobileNumber) {
		logger.info("Starting of setMobileNumber method");

		this.explicitWait(txtMobileNumber);

		this.txtMobileNumber.clear();
		this.txtMobileNumber.sendKeys(strMobileNumber);

		logger.info("Ending of setMobileNumber method");
	}

	public void setEmailAddress(String strEmailAddress) {
		logger.info("Starting of setEmailAddress method");

		this.explicitWait(txtEmailInput);
		this.txtEmailInput.clear();
		this.txtEmailInput.sendKeys(strEmailAddress);

		logger.info("Ending of strEmailAddress method");
	}

	public void clickProceedSecurely() {
		logger.info("Starting of clickProceedSecurely method");

		try {
			Thread.sleep(1000);
			this.btnProceedSecurely.click();
		} catch (InterruptedException e) {
			this.clickOnWebElement(btnProceedSecurely);
		}

		logger.info("Ending of clickProceedSecurely method");
	}

	public void clickForAlterantiveLogin() {
		logger.info("Starting of clickEmailInstead method");

		this.explicitWait(txtAlternativeLogin);
		this.clickOnWebElement(txtAlternativeLogin);

		logger.info("Ending of clickEmailInsted method");
	}

	public void loginToClassplusUsingMobileNumber(String strOrgCode, String strMobileNumber, String strEmailAddress) {
		logger.info("Starting of LoginToClassplusUsingMobileNumber method");

		this.setOrgCode(strOrgCode);
		try {
			this.setMobileNumber(strMobileNumber);
		} catch (Exception e) {
			this.setEmailAddress(strEmailAddress);
			this.clickForAlterantiveLogin();
			try {
				this.setMobileNumber(strMobileNumber);
			} catch (Exception e1) {
				e1.printStackTrace();
			}
		}
		this.clickProceedSecurely();

		logger.info("Ending of LoginToClassplusUsingMobileNumber method");
	}

	public void loginToClassplusUsingEmailAddress(String strOrgCode, String strEmailAddress) {
		logger.info("Starting of loginToClassPlusUsingEmailAddress method");

		this.setOrgCode(strOrgCode);
		this.clickForAlterantiveLogin();
		this.setEmailAddress(strEmailAddress);
		this.clickProceedSecurely();

		logger.info("Ending of loginToClassPlusUsingEmailAddress method");
	}

	public void clickBackToLogin() {
		logger.info("Starting of clickBackToLoginPage method");

		this.btnBackToLogin.click();

		logger.info("Ending of clickBackToLoginPage method");
	}

	public void setOTP(String strOTP) {
		logger.info("Starting of setOTP  method");

		this.explicitWait(txtOTPInput);
		this.txtOTPInput.sendKeys(strOTP);

		logger.info("Ending of setOTP method");
	}

	public void clickResendOTP() {
		logger.info("Starting of clickResendOTP methond");

		this.btnResendOTP.click();

		logger.info("Ending of clickResendOTP methond");
	}

	public void clickVerifyOTP() {
		logger.info("Starting of clickVerifyOTP method");

		this.explicitWait(btnVerifyOTP);
		this.btnVerifyOTP.click();

		logger.info("Ending of clickVerifyOTP method");
	}

	public void clickOnListBox() {
		logger.info("Starting of clickOnListBox method");

		this.clickOnWebElement(lblListBox);

		logger.info("Ending of clickOnListBox method");
	}

	public void clickOnLogOut() {

		logger.info("Starting of clickOnLogOut method ");

		this.clickOnWebElement(lblUerProfile);
		this.explicitWait(btnLogOut);
		this.clickOnWebElement(btnLogOut);
		this.clickOnOk();

		logger.info("Ending of clickOnLogOut method");
	}

	public void clickOnOk() {
		logger.info("Starting of clickOnOK method");

		this.btnOk.click();

		logger.info("Ending of clickOnOk method");
	}

	public String getInvalidOrgCodeErrorMessage() {
		logger.info("Starting of getInvalidOrgCode method");
		logger.info("Ending of getInvalidOrgCode method");

		return txtInvalidOrgCode.getText();
	}

	public String getInvalidMobileNumberErrorMessage() {
		logger.info("Starting of getInvalidMobileNumber method");
		logger.info("Ending of getInvalidMobileNumber method");

		return msgError.getText();
	}

	public String getInvalidEmailAddressErrorMessage() {
		logger.info("Starting of getInvalidEmailAddressErrorMessage method");
		logger.info("Ending of getInvalidEmailAddressErrorMessage method");

		return msgError.getText();
	}

	public String getPageTitle(WebDriver driver) {
		logger.info("Starting of getPageTitle method");
		logger.info("Ending of getPageTitle method");

		return driver.getTitle();
	}

	public String getOTPSentMessageText() {
		logger.info("Starting of getOTPSentMessageText method");

		String otpMessageText = this.msgOTPSent.getText();

		logger.info("Ending of getOTPSentMessageText method");

		return otpMessageText;
	}

	public String getOTPVerifiedMessageText() {
		logger.info("Starting of getOTPVerifiedMessageText method");
		
		this.explicitWait(msgOTPVerified);
		String otpVerifiedMessageText = this.msgOTPVerified.getText();
		logger.info("Ending of getOTPVerifiedMessageText method");

		return otpVerifiedMessageText;
	}

	public String getOTPHeadingText() {
		logger.info("Starting of getOTPHeadingText method");

		this.explicitWait(txtOTPHeading);
		String otpHeadingText = this.txtOTPHeading.getText();

		logger.info("Ending of getOTPHeadingText method");

		return otpHeadingText;
	}

	public String getErrorMessageText() {
		logger.info("Starting of getErrorMessageText method");

		this.explicitWait(msgError);
		String errorMessageText = this.msgError.getText();

		logger.info("Ending of getErrorMessageText method");

		return errorMessageText;
	}

	public String getLoginToAccountText() {
		logger.info("Starting of getLoginToAccountText method");

		this.explicitWait(lblLoginToAccount);
		String loginToAccountText = this.lblLoginToAccount.getText();

		logger.info("Ending of getLoginToAccountText method");

		return loginToAccountText;
	}

	public String getDashBoardText() {
		logger.info("Starting of getDashBoardText method");

		this.explicitWait(lblDashBoard);
		String dashBoardText = this.lblDashBoard.getText();

		logger.info("Ending of getDashBoardText method");

		return dashBoardText;
	}

	public String getLogoutConfirmMessageText() {
		logger.info("Starting of getLogoutConfirmMessageText method");

		this.explicitWait(msgLogoutConfirmation);
		String logoutConfirmMessageText = this.msgLogoutConfirmation.getText();

		logger.info("Ending of getLogoutConfirmMessageText method");

		return logoutConfirmMessageText;
	}
}
