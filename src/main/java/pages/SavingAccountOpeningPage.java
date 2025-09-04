package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import base.DriverFactory;
import utils.ElementUtil;

public class SavingAccountOpeningPage {    
    private WebDriver driver;
    private ElementUtil elementUtil;
    // Locators from HTML
    private By fullName = By.id("fullname");
    private By fatherName = By.id("fathername");
    private By occupation = By.id("occupation");
    private By companyName = By.id("companyname");
    private By dob = By.id("dob");
    private By email = By.id("email");
    private By phone = By.id("phone");
    private By address = By.id("address");
    private By idProof = By.id("idProof");
    private By accountType = By.id("accountType");
    private By initialDeposit = By.id("initialDeposit");
    private By submitButton = By.xpath("//button[normalize-space()='Submit Application']");
    
    public SavingAccountOpeningPage(WebDriver driver) {
        this.driver = DriverFactory.getDriver();
        this.elementUtil = new ElementUtil(this.driver);
        PageFactory.initElements(driver, this);
    }
    public void enterFullName(String value) {
        elementUtil.enterText(driver.findElement(fullName), value);
    }
    public void enterFatherName(String value) {
        elementUtil.enterText(driver.findElement(fatherName), value);
    }
    public void enterOccupation(String value) {
        elementUtil.enterText(driver.findElement(occupation), value);
    }
    public void enterCompanyName(String value) {
        elementUtil.enterText(driver.findElement(companyName), value);
    }
    public void enterDateOfBirth(String value) {
        driver.findElement(dob).sendKeys(value); // yyyy-MM-dd
    }
    public void enterEmail(String value) {
        elementUtil.enterText(driver.findElement(email), value);
    }
    public void enterMobile(String value) {
        elementUtil.enterText(driver.findElement(phone), value);
    }
    public void enterAddress(String value) {
        elementUtil.enterText(driver.findElement(address), value);
    }
    public void enterIdProof(String value) {
        elementUtil.enterText(driver.findElement(idProof), value);
    }
    //Updated: wait for dropdown and re-locate fresh
    public void selectAccountType(String type) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.presenceOfElementLocated(accountType));
        Select select = new Select(driver.findElement(accountType));
        select.selectByVisibleText(type);
    }

    public void enterInitialDeposit(String value) {
        elementUtil.enterText(driver.findElement(initialDeposit), value);
    }

    // Updated: wait for button and re-locate fresh
    public void clickSubmitApplication() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(submitButton)).click();
    }
}
