//package pages;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.support.FindBy;
//import org.openqa.selenium.support.PageFactory;
//
//public class CompaniesPage {
//
//	WebDriver driver;
//
//	public CompaniesPage(WebDriver driver) {
//		this.driver = driver;
//		PageFactory.initElements(driver, this);
//	}
//
//	@FindBy(xpath = "//button[normalize-space()='Create']")
//	WebElement createBn;
//
//	@FindBy(xpath = "//input[@name='name']")
//	WebElement pName;
//
//	@FindBy(xpath = "//input[@placeholder='Email address']")
//	WebElement email;
//
//	@FindBy(xpath = "//input[@name='num_employees']")
//	WebElement numEmployees;
//
//	@FindBy(xpath = "//div[@name='status']")
//	WebElement status;
//
//	@FindBy(xpath = "//div[@name='category']")
//	WebElement category;
//
//	@FindBy(xpath = "//div[@name='source']")
//	WebElement source;
//
//	@FindBy(xpath = "//textarea[@name='description']")
//	WebElement description;
//	@FindBy(xpath = "//button[contains(text(),'Save')]")
//	WebElement saveBtn;
//
//	public void clickCreate() {
//		createBn.click();
//	}
//
//	public void companyName(String name) {
//		pName.sendKeys(name);
//	}
//
//	public void companyEmail(String mail) {
//		email.sendKeys(mail);
//	}
//
//	public void employees(String emp) {
//		numEmployees.sendKeys(emp);
//	}
//
//	public void status(String statusName) {
//		status.click();
//		String optionXpath = "//div[@name='status']//span[contains(text(),'" + statusName + "')]";
//		driver.findElement(By.xpath(optionXpath)).click();
//	}
//
//	public void categories(String categoryName) {
//		category.click();
//		String optionXpath = "//div[@name='category']//span[contains(text(),'" + categoryName + "')]";
//		driver.findElement(By.xpath(optionXpath)).click();
//	}
//
//	public void source(String sourceName) {
//		source.click();
//		String optionXpath = "//div[@name='source']//span[contains(text(),'" + sourceName + "')]";
//		driver.findElement(By.xpath(optionXpath)).click();
//	}
//
//	public void description(String desc) {
//		description.sendKeys(desc);
//	}
//
//	public void clickSave() {
//		saveBtn.click();
//	}
//}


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

public class CompaniesPage {

	WebDriver driver;
	WebDriverWait wait;
	JavascriptExecutor js;

	public CompaniesPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		js = (JavascriptExecutor) driver;
	}

	@FindBy(xpath = "//button[normalize-space()='Create']")
	WebElement createBtn;

	@FindBy(xpath = "//input[@name='name']")
	WebElement companyName;

	@FindBy(xpath = "//input[@placeholder='Email address']")
	WebElement email;

	@FindBy(xpath = "//input[@name='num_employees']")
	WebElement numEmployees;

	@FindBy(xpath = "//div[@name='status']")
	WebElement status;

	@FindBy(xpath = "//div[@name='category']")
	WebElement category;

	@FindBy(xpath = "//div[@name='source']")
	WebElement source;

	@FindBy(xpath = "//textarea[@name='description']")
	WebElement description;

	@FindBy(xpath = "//button[contains(text(),'Save')]")
	WebElement saveBtn;


	// Highlight element
	public void highlight(WebElement element) {
		js.executeScript("arguments[0].style.border='3px solid green'", element);
	}


	// Click Create
	public void clickCreate() {
		wait.until(ExpectedConditions.elementToBeClickable(createBtn));
		highlight(createBtn);
		createBtn.click();
	}


	// Enter Company Name
	public void enterCompanyName(String name) {
		wait.until(ExpectedConditions.visibilityOf(companyName));
		highlight(companyName);
		companyName.sendKeys(name);
	}


	// Enter Email
	public void enterEmail(String mail) {
		highlight(email);
		email.sendKeys(mail);
	}


	// Enter Employees Count
	public void enterEmployees(String emp) {
		highlight(numEmployees);
		numEmployees.sendKeys(emp);
	}


	// Select Status
	public void selectStatus(String statusName) {
		highlight(status);
		status.click();

		WebElement option = wait.until(
				ExpectedConditions.visibilityOfElementLocated(
						By.xpath("//div[@name='status']//span[contains(text(),'" + statusName + "')]")
				));

		highlight(option);
		option.click();
	}


	// Select Category
	public void selectCategory(String categoryName) {
		highlight(category);
		category.click();

		WebElement option = wait.until(
				ExpectedConditions.visibilityOfElementLocated(
						By.xpath("//div[@name='category']//span[contains(text(),'" + categoryName + "')]")
				));

		highlight(option);
		option.click();
	}


	// Select Source
	public void selectSource(String sourceName) {
		highlight(source);
		source.click();

		WebElement option = wait.until(
				ExpectedConditions.visibilityOfElementLocated(
						By.xpath("//div[@name='source']//span[contains(text(),'" + sourceName + "')]")
				));

		highlight(option);
		option.click();
	}


	// Enter Description
	public void enterDescription(String desc) {
		highlight(description);
		description.sendKeys(desc);
	}


	// Click Save
	public void clickSave() {
		wait.until(ExpectedConditions.elementToBeClickable(saveBtn));
		highlight(saveBtn);
		saveBtn.click();
	}
}