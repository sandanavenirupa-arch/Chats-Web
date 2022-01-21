package com.classplusapp.mobile.chat.tests.tutor;

import org.apache.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import com.classplusapp.mobile.chat.pages.login.LoginPage;
import com.classplusapp.mobile.chat.pages.tutor.StartBroadCastPage;
import com.classplusapp.mobile.chat.tests.login.BaseMobileAutomationTest;
import com.classplusapp.vo.MobileConfigurationVO;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;

@Epic("Chats Start a BroadCast Test at Tutor End")
@Feature("Start a BroadCast")
public class StartBroadCastTest extends BaseMobileAutomationTest {
	public static final Logger logger = Logger.getLogger(StartBroadCastTest.class.getName());

		private StartBroadCastPage startBroadCastPage = null;
		private LoginPage tutorLoginPage = null;

		@BeforeClass 
		@Parameters({ "tutorNumber","otp","deviceName1", "udid1", "platformName1", "platformVersion1"})
		public void initStartBroadCastClass(String tutorNumber,String otp,String deviceName1, String udid1, String platformName1, String platformVersion1)throws Exception {
			logger.info("Starting of initStartBroadCastClass method in ChatsLoginTest");

			MobileConfigurationVO mobileConfigurationVO = new MobileConfigurationVO(deviceName1, udid1, platformName1,	platformVersion1);
			this.initMobileDriver(mobileConfigurationVO);

			this.tutorLoginPage = new LoginPage(this.getMobileDriver(udid1));
			this.startBroadCastPage = new StartBroadCastPage(this.getMobileDriver(udid1));
			
			logger.info("Ending of initStartBroadCastClass method in ChatsLoginTest");
		}
		
		@Test(priority = 1, description = "Verify Change Environment in CLP-Staging")
		@Severity(SeverityLevel.BLOCKER)
		@Description("Test Description:Verify Change Environment in CLP-Staging.") 
		@Story("Verify Change Environment in CLP-Staging.")
		public void testChangeEnvironment() {
			logger.info("Starting of testChangeEnvironment method ");
			
			try {
				tutorLoginPage.clickOnInformationIcon();
				
				//Assertion for 1-clp.staging Page Title
				String lblClpStaging = tutorLoginPage.assertChangeEnvironment();
				Assert.assertEquals(lblClpStaging, expectedAssertionsProp.getProperty("1-clp.staging"));
				
				tutorLoginPage.clickOnChangeEnvironment();

				//Assertion for LoginOrSignUp Page Title
				String lblLoginOrSignUp = tutorLoginPage.assertLoginOrSignUp();
				Assert.assertEquals(lblLoginOrSignUp, expectedAssertionsProp.getProperty("login.or.signup"));
				
			} catch (Exception e) {
				
					Assert.fail("Exception occured while testing  Change Environment : " + e.getMessage());
					logger.error("Error occured while testing Change Environment ",e);
				
				}
			

			logger.info("Ending of testChangeEnvironment method");
		}

		@Parameters({ "tutorNumber"})
		@Test(priority = 2, description = " Verify Login With Valid Number in Login or SignUp.")
		@Severity(SeverityLevel.BLOCKER)
		@Description("Test Description: Verify Login With Valid Number in Login or SignUp.") 
		@Story(" Verify Login With Valid Number in Login or SignUp.")
		public void testLoginWithValidNumber(String tutorNumber) {
			logger.info("Starting of testLoginWithValidNumber method");

			try {
				tutorLoginPage.setMobileNumber(tutorNumber);
				
				//Assertion for Verify Your Mobile Number Page Title
				String lblverifyNumber = tutorLoginPage.assertVerifyYourMobileNumber();
				Assert.assertEquals(lblverifyNumber, expectedAssertionsProp.getProperty("verify.your.mobilenumber"));
	
			} catch (Exception e) {
				Assert.fail("Exception occured while testing  Login With ValidNumber : " + e.getMessage());
				logger.error("Error occured while testing Login With Valid Number",e);
			}
			
			logger.info("Ending of testLoginWithValidNumber method");
		}

		@Parameters({ "otp"})
		@Test(priority = 3, description = "Verify OTP.")
		@Severity(SeverityLevel.BLOCKER)
		@Description("Test Description: Verify OTP.") 
		@Story(" Verify OTP.")
		public void testVerifyOTP(String otp) {
			logger.info("Starting of testOTPVerify method");
			
			try {
				tutorLoginPage.verifyYourMobileNumberPage(otp);

				//Assertion for CongratesInfo PopUp  Page Info
				String lblCongratesInfoPopUp = tutorLoginPage.assertCongratesPopup();
				Assert.assertEquals(lblCongratesInfoPopUp, expectedAssertionsProp.getProperty("congratesInfo.popup"));
				
				tutorLoginPage.clickOnCloseButton();
				
				//Assertion for btnClose in PopUp Page Info
				String btnClose=tutorLoginPage.assertCloseButton();
				Assert.assertEquals(btnClose,expectedAssertionsProp.getProperty("homePage.title"));
			} catch (Exception e) {
				Assert.fail("Exception occured while testing Verify OTP : " + e.getMessage());
				logger.error("Error occured while testing  Verify OTP ",e);
			}

			logger.info("Ending of testOTPVerify method");
		}
		
		@Test(priority = 4, description = "Verify Chats in Home Page")
		@Severity(SeverityLevel.MINOR)
		@Description("Test Description: Verify Chats in Home Page.") 
		@Story(" Verify Chats in Home Page.")
		public void testBottomNavigationChats() {
			logger.info("Starting of testChatsBottomNavigationIcon method");
			
			try {
				startBroadCastPage.clickOnChatsIcon();
				
				//Assertion for label Chats in Home Page
				String lblChats=startBroadCastPage.assertChatsButton();
				Assert.assertEquals(lblChats,expectedAssertionsProp.getProperty("bottomNavigation.lblChats"));		
			} catch (Exception e) {
				Assert.fail("Exception occured while testing  Bottom Navigation Chats : " + e.getMessage());
				logger.error("Error occured while testing  Bottom Navigation Chats",e);
			}
			logger.info("Ending of testChatsBottomNavigationIcon method");
		}
		
		@Test(priority = 5, description = "Start a BroadCast in MoreOptions ")
		@Severity(SeverityLevel.CRITICAL)
		@Description("Test Description:Start a BroadCast in MoreOptions .") 
		@Story("Verify Start a BroadCast .")
		public void testStartBroadCast() {
			logger.info("Starting of testStartBroadCast method");
			try {
				startBroadCastPage.clickOnMoreOptionsIcon();
				
				//Assertion for label StartBroadCast in MoreOptionsFAB PopUp
				String lblStartBroadCast=startBroadCastPage.assertStartBroadCast();
				Assert.assertEquals(lblStartBroadCast,expectedAssertionsProp.getProperty("chats.moreOptions.lblStartBroadCast"));
				
				startBroadCastPage.clickOnStartBroadCast();
				
				//Assertion for Title Select Recepients
				String lblSelectRecepientt=startBroadCastPage.assertSelectRecepient();
				Assert.assertEquals(lblSelectRecepientt,expectedAssertionsProp.getProperty("chats.moreOptions.lblStartBroadcast.SelectRecepient"));
			} catch (Exception e) {
				Assert.fail("Exception occured while testing Select Recepients : " + e.getMessage());
				logger.error("Error occured while testing  Select Recepients",e);
			}
			logger.info("Ending of testStartBroadCast method");
		}
		
		@Test(priority = 6, description = "Select Rcepients in Start a BroadCast ")
		@Severity(SeverityLevel.MINOR)
		@Description("Select Rcepients in Start a BroadCast.") 
		@Story("Verify Select Rcepients ")
		public void testSelectRecepients() {
			logger.info("Starting of testSelectRecepients method");
			try {
				startBroadCastPage.clickOnSelectRecipients();
				startBroadCastPage.clickOnNextButton();

				//Assertion for label  in Start a BroadCast Page Title
				String lblStartBroadCast=startBroadCastPage.assertStartBroadCastTitle();
				Assert.assertEquals(lblStartBroadCast,expectedAssertionsProp.getProperty("chats.moreOptions.lblStartBroadcast.SelectRecepient.lblStartBroadCastTitle"));
		
				startBroadCastPage.clickOnAddRecipients();
				startBroadCastPage.clickOnNextButton();
			
				//Assertion for label  in Start a BroadCast Page Title
				String lblStartBroadCast1=startBroadCastPage.assertStartBroadCastTitle();
				Assert.assertEquals(lblStartBroadCast1,expectedAssertionsProp.getProperty("chats.moreOptions.lblStartBroadcast.SelectRecepient.lblStartBroadCastTitle"));
				
			} catch (Exception e) {
				Assert.fail("Exception occured while testing  Select Recepients : " + e.getMessage());
				logger.error("Error occured while testing  SelectRecepients",e);
			}
			
			logger.info("Ending of testSelectRecepients method");
		}
		
		@Test(priority = 7, description = "Send a BroadCast with message/document/image/audio")
		@Severity(SeverityLevel.CRITICAL)
		@Description("Test Description:Send a BroadCast with message/document/image/audio .") 
		@Story("Verify SendingOn StartBroadCast Mrssages .")
		public void testSendStartBroadCast() {
			logger.info("Starting of testSendStartBroadCast method");	
			try {
				startBroadCastPage.clickOnAttachDocumentFile();
				
				//Assertion for label  in Start a BroadCast Page Title
				String lblStartBroadCast1=startBroadCastPage.assertStartBroadCastTitle();
				Assert.assertEquals(lblStartBroadCast1,expectedAssertionsProp.getProperty("chats.moreOptions.lblStartBroadcast.SelectRecepient.lblStartBroadCastTitle"));
				
				startBroadCastPage.setTextMessage(testDataProp.getProperty("sending.broadcast.message"));
				
				//Assertion for label  in Start a BroadCast Page
				String lblHomeTitle=startBroadCastPage.assertHomeTitle();
				Assert.assertEquals(lblHomeTitle,expectedAssertionsProp.getProperty("chats.homeTitle"));	
				
			} catch (Exception e) {
				Assert.fail("Exception occured while testing  Send Start Broad Cast : " + e.getMessage());
				logger.error("Error occured while testing  Send Start BroadCast",e);
			}
			
			logger.info("Ending of testSendStartBroadCast method");
		}
		
		@AfterClass
		@Parameters({ "udid1"})
		public void quitDriver(String udid1) {
			logger.info("Starting of quitDriver method");
			try {
				quitMobileDriver(udid1);
			} catch (Exception e) {
				logger.error("Error occured while testing quitDriver",e);
			}
			logger.info("Ending of quitDriver method");
		}
}

