package stepDefination;

import org.openqa.selenium.WebDriver;

import helper.AuthenticatorAppHelper;
import helper.Base;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import page.Login;

public class LoginPageSteps extends Base {
	
	  private String totpSecretKey = "Q42QB6TUP2RZBXT6";
	
	WebDriver driver;
	
	Login login= new Login();
	
	@Given("User launches the website URL")
	public void user_launches_the_website_URL() throws InterruptedException{
	   
		setup();
		
	}

	@When("User Enters correct ID and Password")
	public void user_enters_correct_id_and_password() throws InterruptedException {
		
		login.user_enters_correct_id_and_password();
		
	}

	@Then("User Enters TOTP")
	public void user_enters_totp() throws InterruptedException {
		
		String otpCode = new AuthenticatorAppHelper().getCurrentCode(totpSecretKey);
        login.user_enters_totp(otpCode);
		
	}

	
	@And("User Click on Login button")
	public void user_click_on_login_button() throws InterruptedException {
	   
		login.user_click_on_login_button();
		
	}


	//@And("User Agree for Risk")
	//public void accept_risk_disclouser() throws InterruptedException {
	   
		//login.accept_risk_disclouser();
		
	//}

}
