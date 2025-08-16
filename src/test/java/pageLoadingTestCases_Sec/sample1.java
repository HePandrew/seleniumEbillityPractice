package pageLoadingTestCases_Sec;

import static org.testng.Assert.assertNotEquals;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.Test;

import config.BaseClass;

public class sample1 extends BaseClass{
	
	String server = "Server 6V";

	@Test(dataProvider = "timerCreds")
	public void login(String email, String pword) {
		getServer(server);
		baseLogin(email, pword);
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("WidgetContainerDiv")));
		System.out.println("Dashboard page loading");
		String title = driver.getTitle();
		System.out.println("titel is - "+title);
		softAssert.assertEquals(title, "Dashboard", "This is test hard assert");
		System.out.println("hard assert next line");
		softAssert.assertAll();
		assertNotEquals(title, "Time Tracker Billing System");
	}

}
