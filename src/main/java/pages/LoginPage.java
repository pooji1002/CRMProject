package pages;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {

    WebDriver driver;
    WebDriverWait wait;
    JavascriptExecutor js;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        js = (JavascriptExecutor) driver;
    }

    @FindBy(xpath = "//input[@name='email']")
    WebElement email;

    @FindBy(xpath = "//input[@name='password']")
    WebElement password;

    @FindBy(xpath = "//div[text()='Login']")
    WebElement loginBtn;

    @FindBy(xpath = "//div[@class='ui basic button floating item dropdown']")
    WebElement settings;

    @FindBy(xpath = "//span[text()='Log Out']")
    WebElement logoutBtn;


    // Highlight element using JavaScript
    public void highlightElement(WebElement element) {
        js.executeScript("arguments[0].style.border='3px solid red'", element);
    }


    // Login Method
    public void login(String uname, String passwd) {

        wait.until(ExpectedConditions.visibilityOf(email));
        highlightElement(email);
        email.sendKeys(uname);

        highlightElement(password);
        password.sendKeys(passwd);

        highlightElement(loginBtn);
        loginBtn.click();
    }


    // Logout Method
    public void logout() {

        wait.until(ExpectedConditions.elementToBeClickable(settings));
        highlightElement(settings);
        settings.click();

        wait.until(ExpectedConditions.elementToBeClickable(logoutBtn));
        highlightElement(logoutBtn);
        logoutBtn.click();
    }
}
