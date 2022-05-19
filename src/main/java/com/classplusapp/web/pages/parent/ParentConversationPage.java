package com.classplusapp.web.pages.parent;

import org.apache.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.classplusapp.web.pages.BaseClassplusAutomationPage;

public class ParentConversationPage extends BaseClassplusAutomationPage {

	@FindBy(xpath = "(//i[@class='dropdown icon'])[last()]")
	private WebElement lblUerProfile;

	@FindBy(xpath = "//p[text()='Profile']")
	private WebElement lblProfile;

	@FindBy(xpath = "//img[@src='data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAABgAAAAYCAYAAADgdz34AAAACXBIWXMAAAsTAAALEwEAmpwYAAAAAXNSR0IArs4c6QAAAARnQU1BAACxjwv8YQUAAAHcSURBVHgBtZVPTsJQEMa/KfgnUSMmJkY3lo1r0QPAAUzkBsJCjSvwBJQbsDPiAk5g8ATAAVTWbigbXaE1EhP593zTgqC02Er9raDvzff1debNEKZRqIfQVVKAiEFAlU/UwYoBQg19cYM+SjgL604SZPv0oq4iSAUpGoMrqIheP2tnpEzszTdSCNC9e3FGJMyYy3p6wvrbv6tGBkJomAUiDcfb2UkDfnOIHPxAiHOchnMjA/7mfEQgBH8w0BMRzomVg4CS8VEcplZAFgn4BNbb1+GRxM4SKo8f0Ftd501zYk2RdRSHR2KbiyhE11E+2IC6HHTe2EZaGtAhPJDZCyG6tYDs7SvUlSB21+edNxNFg7Led+ESFtf2V83f2p2ByPUTas32tBCVk+wquePiTOOt95v4l4Fn8WS1ieJDy02o2Sr0/xKXGFMNuBRnEOdLUFPkta46rY+XoGdxRrZzMnt+h17s1rneY5sLqD13UNLf4ZmeCFu9KK+XWQ++ImfEyXZSGTglwQ3KPwxzAGE4cHgSCZGFX7DWYLqN7gH3bz9MWGMwC5jJmcxjj+gv7dv4KW5vwHALV6BJoyO4gVBBV+bRZujT1EDLKG52XKspDk+ly0hd1nkV88ghGXYskE/Bh7Jkw6pdFAAAAABJRU5ErkJggg==']")
	private WebElement btnEdit;

	@FindBy(xpath = "//div[@class='menu-item']")
	private WebElement lblUploadPhoto;
	
	@FindBy(xpath = "//input[@type='file']")
	private WebElement etInputFile;

	public ParentConversationPage(WebDriver driver) {
		super(driver);
		logger.info("Starting of ParentConversationPage method");

		PageFactory.initElements(driver, this);

		logger.info("Starting of ParentConversationPage method");
	}

	private static final Logger logger = Logger.getLogger(ParentConversationPage.class.getName());

	public void clickOnProfile() {
		logger.info("Starting of clickOnProfile method");

		this.clickOnWebElement(lblUerProfile);
		this.lblProfile.click();

		logger.info("Ending of clickOnProfile method");
	}

	public void clickOnEditButton() {
		logger.info("Starting of clickOnProfile method");

		
		this.clickOnWebElement(btnEdit);
	//	this.btnEdit.click();

		logger.info("Ending of clickOnProfile method");
	}

	public void setProfilePhote(String filePath) {
		logger.info("Starting of clickOnProfile method");

		this.lblUploadPhoto.click();
		this.etInputFile.sendKeys(filePath);
		this.closeOSWindow();

		
	}
}
