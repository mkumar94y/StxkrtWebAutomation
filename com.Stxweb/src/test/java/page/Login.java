package page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import helper.Base;

public class Login extends Base {


		
		public void user_enters_correct_id_and_password() throws InterruptedException {
		
		//WebElement mobilenumber = driver.findElement(By.xpath("//input[@id=':r0:']"));

		//mobilenumber.sendKeys("9336590743");
			
			Thread.sleep(1000);
		
		WebElement loginwithclientIDlink = driver.findElement(By.xpath("//a[normalize-space()='Client ID']"));
		
		loginwithclientIDlink.click();

		//WebElement continuebutton = driver.findElement(By.xpath("//button[@type='submit']"));

		//continuebutton.click();

		//WebElement otpInput = driver.findElement(By.xpath("//input[@id=':r3:']"));
		//otpInput.sendKeys("112113");
		
		Thread.sleep(2000);

		WebElement enterclientID = driver.findElement(By.xpath("//input[@id=':r1:']"));
		enterclientID.sendKeys("RMAN123");
		
		WebElement enterpassword = driver.findElement(By.xpath("//input[@id=':r2:']"));
		enterpassword.sendKeys("Test@11");
		
		WebElement passwordcontinuebutton = driver.findElement(By.xpath("//button[@type='submit']"));
		passwordcontinuebutton.click();
		
		Thread.sleep(5000);
		}
		
		public void user_enters_totp(String otpCode) throws InterruptedException {
		WebElement otpInput = driver.findElement(By.xpath("//input[@id=':r3:']"));
		//new WebDriverWait(driver, Duration.ofSeconds(10))
       // .until(ExpectedConditions.visibilityOf(otpInput))
        otpInput.sendKeys(otpCode);
		
		//Thread.sleep(5000);
		}
		
		//WebElement selectprofile = driver.findElement(By.xpath("//body/div[@id='app']/div[@class='MuiGrid-root MuiGrid-container MuiGrid-direction-xs-[object Object] MuiGrid-wrap-xs-nowrap KmGKDmcDmS6URKAPF92D css-du5fd']/div[@class='MuiGrid-root MuiGrid-item MuiGrid-grid-xl-5 Bo_tsD21t5blEvkadW6N css-4amkep']/div[@class='_5YTYmqZ1OZn_PkM6mdWQ']/form[@class='inyZnuqz83AkrnuYb2v_']/div[@class='t587obiynoLoSBHS1lJG']/div/div[1]"));
		//selectprofile.click();
		
		//WebElement continueprofilebutton = driver.findElement(By.xpath("//button[@type='submit']"));
		//continueprofilebutton.click();

		//WebElement password = driver.findElement(By.xpath("//input[@id=':r7:']"));

		//password.sendKeys("Test@1");
		
		//public void user_enters_totp(String otpCode) throws InterruptedException {
			//new WebDriverWait(driver, Duration.ofSeconds(10))
            //.until(ExpectedConditions.visibilityOf(otpInput))
            //.sendKeys(otpCode);
		//}
		
		public void user_click_on_login_button() throws InterruptedException {
		
			WebElement otp_continuebutton = driver.findElement(By.xpath("//button[@type='submit']"));
			otp_continuebutton.click();
			
			Thread.sleep(5000);
			
			WebElement agreebutton = driver.findElement(By.xpath("//button[@class='MuiButtonBase-root MuiButton-root MuiButton-contained MuiButton-containedPrimary MuiButton-sizeSmall MuiButton-containedSizeSmall MuiButton-colorPrimary MuiButton-root MuiButton-contained MuiButton-containedPrimary MuiButton-sizeSmall MuiButton-containedSizeSmall MuiButton-colorPrimary css-1fvizkl']"));
			agreebutton.click();
			
		//WebElement continuepasswordbutton = driver.findElement(By.xpath("//button[@type='submit']"));
		//continuepasswordbutton.click();
		
		//WebElement skipbutton = driver.findElement(By.className("css-1fvizkl"));
		//skipbutton.click();
			
			Thread.sleep(5000);
		
		WebElement portfolio = driver.findElement(By.xpath("//p[normalize-space()='Portfolio']"));
		portfolio.click();
		
		Thread.sleep(5000);
		
		WebElement options = driver.findElement(By.xpath("//p[normalize-space()='Option Analysis']"));
		options.click();

	//}

		//public void accept_risk_disclouser() throws InterruptedException {
			
			//Thread.sleep(5000);
			
		    //WebElement agreebutton = driver.findElement(By.xpath("//button[@class='MuiButtonBase-root MuiButton-root MuiButton-contained MuiButton-containedPrimary MuiButton-sizeSmall MuiButton-containedSizeSmall MuiButton-colorPrimary MuiButton-root MuiButton-contained MuiButton-containedPrimary MuiButton-sizeSmall MuiButton-containedSizeSmall MuiButton-colorPrimary css-1fvizkl']"));
				
		          // agreebutton.click();

			}


}