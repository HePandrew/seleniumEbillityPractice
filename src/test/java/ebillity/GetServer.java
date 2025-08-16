package ebillity;

import org.testng.annotations.Test;

import config.BaseClass;

public class GetServer extends BaseClass {
//String email = "lock@mailinator.com";//"29feb24@mailinator.com"//hanahjoy@mailinator.com
String server = "Server 10V";

@Test(dataProvider = "timerCreds")
public void login(String email, String pword) {
	getServer(server);
	baseLogin(email, pword);
	System.out.println(driver.getTitle());
	//driver.close();
}

}