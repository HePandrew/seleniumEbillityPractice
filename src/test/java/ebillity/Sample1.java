package ebillity;

import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Paths;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import config.BaseClass;
import pageObjects.LoginPages;

public class Sample1 {
	WebDriver driver;
	
	DataFormatter formatter = new DataFormatter();
	@DataProvider(name="validCred")
	public Object[][] getData() throws IOException{
		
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
	
	@Test (dataProvider = "validCred")
	public void url(String email, String pword) {
		//driver = new ChromeDriver();
		System.out.println(email+pword);
	} 
	

}
