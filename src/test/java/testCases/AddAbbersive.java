package testCases;

import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Paths;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import config.BaseClass;

public class AddAbbersive extends BaseClass  {
		
	@DataProvider(name="ss")
	public Object[][] getTimeCard() throws IOException{
		Object[][] data = null;
		String filePath = Paths.get("src", "test", "resources", "ttt.xlsx").toString();
		FileInputStream fis = new FileInputStream(filePath);
		XSSFWorkbook workbook = new XSSFWorkbook(fis);
		XSSFSheet sheet = workbook.getSheetAt(0);
		
		int rowCount = sheet.getPhysicalNumberOfRows();
        int colCount = 2;
        data = new Object[rowCount - 1][colCount];
        for (int i = 1; i < rowCount; i++) {
            XSSFRow row = sheet.getRow(i);
            for (int j = 0; j < colCount; j++) {
                XSSFCell cell = row.getCell(j);
                data[i - 1][j] = cell != null ? cell.toString() : "";
            }
        }
		workbook.close();
        fis.close();
		return data;
	}
	
	@Test(dataProvider = "timerCreds")
	public void a(String email, String pword) throws InterruptedException {
		baseLogin(email, pword);
		Thread.sleep(500);
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='username']/div")));
		driver.findElement(By.xpath("//*[@id='username']/div")).click();
		WebElement AutoText =   driver.findElement(By.xpath("//*[@id='main-panel']/li[5]/a"));
		wait.until(ExpectedConditions.visibilityOf(AutoText));
		AutoText.click();
		Thread.sleep(2000);
	}
	
	@Test(dataProvider = "ss")
		public void b(String num1, String num2) throws InterruptedException {
				Thread.sleep(1000);
				WebElement addAbb = driver.findElement(By.id("btnFulfill"));
				WebElement footer = driver.findElement(By.cssSelector(".paddingLeft5"));
				wait.until(ExpectedConditions.visibilityOf(footer));
				new Actions(driver)
                .scrollToElement(footer)
                .perform();
				Thread.sleep(500);
				wait.until(ExpectedConditions.visibilityOf(addAbb));
				addAbb.click();
				driver.findElement(By.id("abbrTextBox")).sendKeys(num1);
				driver.findElement(By.id("autoCmpTextBox")).sendKeys(num2);
				driver.findElement(By.xpath("//input[@type='button'][@value='Save']")).click();
				Thread.sleep(1000);		
		}
}
