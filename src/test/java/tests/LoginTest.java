package tests;




import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import utils.ExcelUtils;

public class LoginTest extends BaseTest {
	
	@DataProvider(name="LoginData")
	public Object [][] getLoginData() throws IOException {
		
		String filePath = System.getProperty("user.dir") + "/testdata/TestData.xlsx";
		ExcelUtils.loadExcel(filePath, "Sheet1");
		int rowCount = ExcelUtils.getRowCount();
		Object [][] data = new Object[rowCount-1][2];
		
		for (int i=1; i<rowCount; i++) {
			
			data[i-1][0] = ExcelUtils.getCellData(i, 0); //Email
			data[i-1][1] = ExcelUtils.getCellData(i, 1); //Password
		}
		ExcelUtils.closeExcel();
		return data;
	}
	
	@DataProvider(name="LoginData1")
	public Object [][] getLoginData1() {
		
		return new Object[][] {
			{"admin@yourstore.com","admin"}
		};
		
	}
	
	
//	@Test(dataProvider = "LoginData1")
	@Test
	@Parameters({"email","password"}) 
	public void testValidLogin(String email, String password) {
				
		
		LoginPage loginPage = new LoginPage(driver);
//		loginPage.enterEmail("admin@yourstore.com");
//		loginPage.enterPassword("admin");
		loginPage.enterEmail(email);
		loginPage.enterPassword(password);
		loginPage.clickLogin();
		System.out.println("Logging in wiht Email: "+email+ "and Password: " + password);
		System.out.println("Title of the page is: "+ driver.getTitle());
		Assert.assertEquals(driver.getTitle(), "Just a moment...");
	}

}
