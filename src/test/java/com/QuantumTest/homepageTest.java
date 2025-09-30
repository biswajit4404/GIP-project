package com.QuantumTest;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.Quantumsoft.BaseClass;
import com.Quantumsoft.Homepage;
import com.Quantumsoft.Searchjob;

public class homepageTest extends BaseClass {
	
	@Test(priority = 1)
	public void clikonhomepagecareer() throws Exception {
		Homepage cr= new Homepage(driver);
		
		cr.career();
		Thread.sleep(3000);
		
		
	}
		@DataProvider(name = "job data")
		public Object[][] getData() {
	        return new Object[][] {
	            { "SOFTWARE ENGINEER"} ,
	            {"SOFTWARE ENGINEER"},
	            {"NETWORK ENGINEER"},
	            	};
	            }
		
		 @Test(priority=2,dataProvider = "job data")
		    public void testJobSearch(String jobl) throws Exception {
			 Searchjob sb=new Searchjob(driver);
			 Thread.sleep(3000);
			 sb.searchforjob(jobl);
			 Thread.sleep(3000);
			
			 Thread.sleep(3000);
			 sb.ClickOnsearch();
			 Thread.sleep(3000);
			 
			 
			 
		 }
		 @DataProvider(name = "formData")
		    public Object[][] getFormData() {
		        return new Object[][] {
		            {"John", "Doe", "john.doe@example.com", "USA", "1234567890", "Engineer", "NewYork", "1", "C:\\Users\\Admin\\Documents\\BISWAJIT UPDATE.pdf"},
		            {"Alice", "Smith", "alice.smith@example.com", "UK", "9876543210", "Manager", "London", "2", "C:\\Users\\Admin\\Documents\\BISWAJIT UPDATE.pdf"},
		            {"Bob", "Johnson", "bob.johnson@example.com", "Canada", "5551234567", "Developer", "Toronto", "3", "C:\\Users\\Admin\\Documents\\BISWAJIT UPDATE.pdf"}
		        };
		    }
		 @Test(priority=3,dataProvider = "formData")
		    public void testFormSubmission(String firstN,String lastN,String email,String contry,String mobile,String pos,String loc,String adminId,String filePath ) throws Exception {
			 Searchjob sb=new Searchjob(driver);
			 Thread.sleep(3000);
			 sb.fillup(firstN, lastN, email, contry, mobile, pos, loc, adminId);
			 Thread.sleep(3000);
			 sb.uploadFile(filePath);
			 Thread.sleep(3000);     
		     sb.submit();
		     Thread.sleep(3000);
		     driver.navigate().refresh();
		     sb.scrollup();
		
	
		
	}
}


