package tests;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.DashboardPage;
import pages.PIMPage;
import utils.ConfigReader;

public class EmployeeTest extends BaseTest { 

    @Test
    public void testAddEditEmployee() throws InterruptedException {
        LoginPage lp = new LoginPage(driver);
        DashboardPage dp = new DashboardPage(driver);
        PIMPage pim = new PIMPage(driver); 

        // 1. Login - Fetching from Config
        lp.login(
            ConfigReader.getProperty("username"), 
            ConfigReader.getProperty("password")
        );

        // 2. Navigate to PIM
        dp.clickPIM();
        
        // 3. Add Employee - Fetching data from Config
        pim.addEmployee(
            ConfigReader.getProperty("emp_firstname"), 
            ConfigReader.getProperty("emp_lastname"), 
            ConfigReader.getProperty("emp_username"), 
            ConfigReader.getProperty("emp_password")
        );

        // 4. Edit Details
        pim.editPersonalDetails();
    }
}