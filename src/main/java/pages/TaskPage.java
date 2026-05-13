package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TaskPage {

    WebDriver driver;
    WebDriverWait wait;
    JavascriptExecutor js;

    public TaskPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        js = (JavascriptExecutor) driver;
    }

    // Elements
    @FindBy(xpath = "//button[contains(text(),'Create')]")
    WebElement createBtn;

    @FindBy(xpath = "//input[@name='title']")
    WebElement title;

    @FindBy(xpath = "//label[text()='Type']/following::div[contains(@class,'dropdown')][1]")
    WebElement typeDropdown;

    @FindBy(xpath = "//textarea[@name='description']")
    WebElement description;

    @FindBy(xpath = "//label[text()='Priority']/following::div[contains(@class,'dropdown')][1]")
    WebElement priorityDropdown;

    @FindBy(xpath = "//input[@name='identifier']")
    WebElement identifier;

    @FindBy(xpath = "//button[text()='Save']")
    WebElement saveBtn;

    @FindBy(xpath = "//button[text()='Cancel']")
    WebElement cancelBtn;

    // Highlight Element
    public void highlight(WebElement element) {
        js.executeScript("arguments[0].style.border='3px solid red'", element);
    }

    // Click Create
    public void clickCreate() {
        wait.until(ExpectedConditions.elementToBeClickable(createBtn));
        highlight(createBtn);
        createBtn.click();
    }

    // Enter Title
    public void enterTitle(String t) {
        wait.until(ExpectedConditions.visibilityOf(title));
        highlight(title);
        title.sendKeys(t);
    }

    // Select Type
    public void selectType(String type) {
        wait.until(ExpectedConditions.elementToBeClickable(typeDropdown));
        highlight(typeDropdown);
        typeDropdown.click();

        WebElement option = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//span[text()='" + type + "']")
                )
        );

        highlight(option);
        option.click();
    }

    // Enter Description
    public void enterDescription(String d) {
        wait.until(ExpectedConditions.visibilityOf(description));
        highlight(description);
        description.sendKeys(d);
    }

    // Select Priority
    public void selectPriority(String priority) {
        wait.until(ExpectedConditions.elementToBeClickable(priorityDropdown));
        highlight(priorityDropdown);
        priorityDropdown.click();

        WebElement option = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//span[text()='" + priority + "']")
                )
        );

        highlight(option);
        option.click();
    }

    // Enter Identifier
    public void enterIdentifier(String id) {
        wait.until(ExpectedConditions.visibilityOf(identifier));
        highlight(identifier);
        identifier.sendKeys(id);
    }

    // Click Save
    public void clickSave() {
        wait.until(ExpectedConditions.elementToBeClickable(saveBtn));
        highlight(saveBtn);
        saveBtn.click();
    }

    // Click Cancel
    public void clickCancel() {
        wait.until(ExpectedConditions.elementToBeClickable(cancelBtn));
        highlight(cancelBtn);
        cancelBtn.click();
    }

    // Complete Task Creation
    public void createTask(String t, String type, String desc, String priority, String id) {
        clickCreate();
        enterTitle(t);
        selectType(type);
        enterDescription(desc);
        selectPriority(priority);
        enterIdentifier(id);
        clickSave();
    }
}