package config;

import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Paths;
import java.time.Duration;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.asserts.SoftAssert;

import pageObjects.LoginPages;

public class BaseClass {
public WebDriver driver;
public WebDriverWait wait;
public SoftAssert softAssert;
		
	
	@BeforeTest
	public void url() {
		String headless="tru";
		if(headless.equals("true")) {
			ChromeOptions options = new ChromeOptions();
	        options.addArguments("--no-sandbox");
	        options.addArguments("--headless"); // headless flag for chrome
	        options.addArguments("disable-gpu");
	        driver= new ChromeDriver(options);
		}
		else {
		driver = new ChromeDriver();
		}
		driver.get("https://secure.ebillity.com/web/session/new");
		driver.manage().window().maximize();
		wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		softAssert = new SoftAssert();
		//System.out.println(headless);
	}
	
	
	
	DataFormatter formatter = new DataFormatter();
	@DataProvider(name="timerCreds")
	public Object[][] gettimerCreds() throws IOException{
		
		String filePath = Paths.get("src", "test", "resources", "loginCredentials.xlsx").toString();
		FileInputStream fis = new FileInputStream(filePath);
		XSSFWorkbook workbook = new XSSFWorkbook(fis);
		XSSFSheet sheet = workbook.getSheetAt(0);
		XSSFRow row = sheet.getRow(1);
		XSSFCell cell1 = row.getCell(0);
		XSSFCell cell2 = row.getCell(1);
		String email = cell1.toString();
		String pword = cell2.toString();
		workbook.close();
        fis.close();
		return new Object [][] {{email,pword}};
	}
	@DataProvider(name="timeCardCreds")
	public Object[][] getTimeCardCreds() throws IOException{
		
		String filePath = Paths.get("src", "test", "resources", "loginCredentials.xlsx").toString();
		FileInputStream fis = new FileInputStream(filePath);
		XSSFWorkbook workbook = new XSSFWorkbook(fis);
		XSSFSheet sheet = workbook.getSheetAt(0);
		XSSFRow row = sheet.getRow(2);
		XSSFCell cell1 = row.getCell(0);
		XSSFCell cell2 = row.getCell(1);
		String email = cell1.toString();
		String pword = cell2.toString();
		workbook.close();
        fis.close();
		return new Object [][] {{email,pword}};
	}
	
	public void baseLogin(String email, String pword) {
		PageFactory.initElements(driver, LoginPages.class);
		LoginPages.userID.sendKeys(email);
		LoginPages.password.sendKeys(pword);
		LoginPages.submitButton.click();
		}
	
	public void getServer(String servers) {
		while(!driver.getPageSource().contains(servers)) {
			driver.manage().deleteAllCookies();
			driver.navigate().refresh();
		}
	}

}
