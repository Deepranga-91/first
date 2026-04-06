package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class PIMPage {
    WebDriver driver;
    WebDriverWait wait;

    // Add Employee Locators
    By btn_add = By.xpath("//a[text()='Add Employee']");
    By txt_firstName = By.name("firstName");
    By txt_lastName = By.name("lastName");
    By chk_loginDetails = By.xpath("//span[contains(@class, 'oxd-switch-input')]");
    By txt_userName = By.xpath("//label[text()='Username']/../../div[2]/input");
    By txt_password = By.xpath("//label[text()='Password']/../../div[2]/input");
    By txt_confirmPass = By.xpath("//label[text()='Confirm Password']/../../div[2]/input");
    By btn_saveAdd = By.xpath("//button[@type='submit']"); // This is the save on Add page

    // Edit Locators
    
    By dd_nationality = By.xpath("//label[text()='Nationality']/../../div[2]//div[@class='oxd-select-text-input']");
    By opt_indian = By.xpath("//span[text()='Indian']");
    By dd_marital = By.xpath("//label[text()='Marital Status']/../../div[2]//div[@class='oxd-select-text-input']");
    By opt_single = By.xpath("//span[text()='Single']");
    By radio_male = By.xpath("//label[text()='Male']/span");
    By btn_saveEdit = By.xpath("(//button[@type='submit'])[1]"); // Specific save for Personal Details

    public PIMPage(WebDriver driver) { 
        this.driver = driver; 
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // Helper Method to handle clicks robustly
    private void safeClick(By locator) {
        WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
        try {
            wait.until(ExpectedConditions.elementToBeClickable(element)).click();
        } catch (Exception e) {
            // If standard click is intercepted, use JavaScript
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        }
    }

    public void addEmployee(String fname, String lname, String user, String pass) {
        safeClick(btn_add);
        driver.findElement(txt_firstName).sendKeys(fname);
        driver.findElement(txt_lastName).sendKeys(lname);
        
        // Toggle Login Details slider
        safeClick(chk_loginDetails);
        
        wait.until(ExpectedConditions.visibilityOfElementLocated(txt_userName)).sendKeys(user);
        driver.findElement(txt_password).sendKeys(pass);
        driver.findElement(txt_confirmPass).sendKeys(pass);
        
        // Final Save for Add Employee
        safeClick(btn_saveAdd);
    }

    public void editPersonalDetails() throws InterruptedException {
        // Wait for page to refresh to 'Personal Details' view
        wait.until(ExpectedConditions.visibilityOfElementLocated(dd_nationality));

        Thread.sleep(3000);
        // Nationality dropdown
        safeClick(dd_nationality);
        safeClick(opt_indian);

        // Marital Status dropdown
        safeClick(dd_marital);
        safeClick(opt_single);

        // Gender Radio
        safeClick(radio_male);

        // Final Save for Personal Details
        safeClick(btn_saveEdit);
    }
}