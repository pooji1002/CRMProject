//package stepdefinitions;
//
//import java.io.IOException;
//import java.time.Duration;
//
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//
//import io.cucumber.java.en.And;
//import io.cucumber.java.en.Given;
//import io.cucumber.java.en.Then;
//import io.cucumber.java.en.When;
//import pages.CompaniesPage;
//import pages.ContactsPage;
//import pages.DealsPage;
//import pages.HomePage;
//import pages.LoginPage;
//import utils.ConfigProperties;
//import utils.ExcelData;
//
//public class FreeCRM {
//	WebDriver driver;
////	TakesScreenshot ts = (TakesScreenshot) driver;
//
//	ExcelData ed = new ExcelData();
//	ConfigProperties cp = new ConfigProperties();
//	ContactsPage pgCntcs;
//	HomePage pgHome;
//	LoginPage pgLogin;
//	CompaniesPage pgCmpny;
//	DealsPage pgDeals;
//
//	@Given("User launches the browser")
//	public void user_launches_the_browser() {
//		if ((cp.getBrowserName()).equalsIgnoreCase("chrome")) {
//			driver = new ChromeDriver();
//		}
//	}
//
//	@And("User navigates to FreeCRM")
//	public void user_navigates_to_free_crm() {
//		driver.get(cp.getAppUrl());
//		driver.manage().window().maximize();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
//	}
//
//	@When("User logs in with username  and password")
//	public void user_logs_in_with_username_and_password() {
//		pgLogin = new LoginPage(driver);
//		pgLogin.login(cp.getEmail(), cp.getPassword());
//	}
//
//	@Then("User should be redirected to HomePage")
//	public void user_should_be_redirected_to_home_page() {
//		String title = driver.getTitle().trim();
//		System.out.println(title);
//	}
//
//	@When("User adds a new contacts")
//	public void user_adds_a_new_contacts() throws Exception {
//		ed.loadExcel("Contacts");
//		pgCntcs = new ContactsPage(driver);
//		pgHome = new HomePage(driver);
//
//		for (int i = 1; i <= ed.shCount(); i++) {
//			pgHome.contactClick();
//			pgCntcs.clickCreate();
//
//			String fn = ed.getStringValue(i, 0);
//			String ln = ed.getStringValue(i, 1);
//			String mail = ed.getStringValue(i, 2);
//			String category = ed.getStringValue(i, 3);
//			String status = ed.getStringValue(i, 4);
//			String desc = ed.getStringValue(i, 5);
//
//			pgCntcs.enterFirstName(fn);
//			pgCntcs.enterLastName(ln);
//			pgCntcs.enterEmail(mail);
//			pgCntcs.selectCategory(category);
//			pgCntcs.selectStatus(status);
//			pgCntcs.enterDescription(desc);
//			pgCntcs.clickSave();
//			Thread.sleep(3000);
//
//		}
//
//	}
//
//	@Then("contact should be created successfully")
//	public void contact_should_be_created_successfully() throws IOException {
//		System.out.println("Contacts Created successfully");
//		pgLogin.logout();
//		driver.close();
//	}
//
//
//	@When("User adds a new companies")
//	public void user_adds_a_new_companies() throws Exception {
//		pgHome = new HomePage(driver);
//		pgCmpny = new CompaniesPage(driver);
//		ed.loadExcel("Companies");
//
//		for (int i = 1; i <= ed.shCount(); i++) {
//			pgHome.companiesClick();
//			pgCmpny.clickCreate();
//
//			String name = ed.getStringValue(i, 0);
//			String mail = ed.getStringValue(i, 1);
//			String emp = ed.getNumericValue(i, 2);
//			String status = ed.getStringValue(i, 3);
//			String cat = ed.getStringValue(i, 4);
//			String src = ed.getStringValue(i, 5);
//			String desc = ed.getStringValue(i, 6);
//
//			pgCmpny.enterCompanyName(name);
//			pgCmpny.enterEmail(mail);
//			pgCmpny.enterEmployees(emp);
//			pgCmpny.selectStatus(status);
//			pgCmpny.selectCategory(cat);
//			pgCmpny.selectSource(src);
//			pgCmpny.enterDescription(desc);
//			pgCmpny.clickSave();
//			Thread.sleep(3000);
//
//		}
//
//	}
//
//	@Then("companies should be created successfully")
//	public void companies_should_be_created_successfully() {
//		System.out.println("Companies created successfully");
//		pgLogin.logout();
//		driver.close();
//	}
//
//	@When("User adds a new deals")
//	public void user_adds_a_new_deals() throws Exception {
//		pgHome = new HomePage(driver);
//		pgDeals = new DealsPage(driver);
//		ed.loadExcel("Deals");
//
//		for (int i = 1; i <= ed.shCount(); i++) {
//
//			pgHome.dealsClick();
//			Thread.sleep(2000);
//			pgDeals.clickCreateDeal();
//
//			String name = ed.getStringValue(i, 0);
////			String assn = ed.getStringValue(i, 1);
//			String st = ed.getStringValue(i, 2);
//			String prb = ed.getNumericValue(i, 3);
//			String stg = ed.getStringValue(i, 4);
//			String desc = ed.getStringValue(i, 5);
//
//			pgDeals.enterTitle(name);
//			pgDeals.selectAssignedTo();
//			pgDeals.selectStatus(st);
//			pgDeals.enterProbability(prb);
//			pgDeals.selectStage(stg);
//			pgDeals.enterDescription(desc);
//			pgDeals.clickSave();
//			Thread.sleep(3000);
//
//		}
//
//	}
//
//	@Then("deals should be created successfully")
//	public void deals_should_be_created_successfully() throws Exception {
//		System.out.println("created deals successfully");
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
//	}
//
//	@And("User logs out from the application")
//	public void user_logs_out_from_the_application() {
//		System.out.println("wait");
//		pgLogin.logout();
//		driver.close();
//		driver.quit();
//	}
//}


package stepdefinitions;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.CompaniesPage;
import pages.ContactsPage;
import pages.DealsPage;
import pages.HomePage;
import pages.LoginPage;
import utils.ConfigProperties;
import utils.ExcelData;
import utils.ScreenShots;

public class FreeCRM {

	WebDriver driver;

	ExcelData ed = new ExcelData();
	ConfigProperties cp = new ConfigProperties();

	ContactsPage pgCntcs;
	HomePage pgHome;
	LoginPage pgLogin;
	CompaniesPage pgCmpny;
	DealsPage pgDeals;
	ScreenShots ss;

	@Given("User launches the browser")
	public void user_launches_the_browser() {
		
		ChromeOptions options = new ChromeOptions();
	    options.addArguments("--remote-allow-origins=*");

		if (cp.getBrowserName().equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver(options);
		}
	}

	@And("User navigates to FreeCRM")
	public void user_navigates_to_free_crm() {

		driver.get(cp.getAppUrl());
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	}

	@When("User logs in with username and password")
	public void user_logs_in_with_username_and_password() {

		pgLogin = new LoginPage(driver);
		pgLogin.login(cp.getEmail(), cp.getPassword());
	}

	@Then("User should be redirected to HomePage")
	public void user_should_be_redirected_to_home_page() {

		System.out.println(driver.getTitle());
		pgHome = new HomePage(driver);
	}

	// CONTACTS PAGE
	@Given("contacts page")
	public void contacts_page() {

		pgHome.contactClick();
	}

	@When("User adds a new contacts")
	public void user_adds_a_new_contacts() throws Exception {

		ed.loadExcel("Contacts");
		pgCntcs = new ContactsPage(driver);

		for (int i = 1; i <= ed.shCount(); i++) {

			pgCntcs.clickCreate();

			pgCntcs.enterFirstName(ed.getStringValue(i, 0));
			pgCntcs.enterLastName(ed.getStringValue(i, 1));
			pgCntcs.enterEmail(ed.getStringValue(i, 2));
			pgCntcs.selectCategory(ed.getStringValue(i, 3));
			pgCntcs.selectStatus(ed.getStringValue(i, 4));
			pgCntcs.enterDescription(ed.getStringValue(i, 5));

			pgCntcs.clickSave();
			Thread.sleep(3000);
			pgHome.contactClick();
		}
	}

	@Then("contact should be created successfully")
	public void contact_should_be_created_successfully() throws Exception {

		System.out.println("Contacts Created Successfully");
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		Thread.sleep(3000);
		ss = new ScreenShots();
		ss.takeScreenshot(driver, "Contacts");
	}

	// COMPANIES PAGE
	@Given("companies page")
	public void companies_page() {

		pgHome.companiesClick();
	}

	@When("User adds a new companies")
	public void user_adds_a_new_companies() throws Exception {

		pgCmpny = new CompaniesPage(driver);
		ed.loadExcel("Companies");

		for (int i = 1; i <= ed.shCount(); i++) {

			pgCmpny.clickCreate();

			pgCmpny.enterCompanyName(ed.getStringValue(i, 0));
			pgCmpny.enterEmail(ed.getStringValue(i, 1));
			pgCmpny.enterEmployees(ed.getNumericValue(i, 2));
			pgCmpny.selectStatus(ed.getStringValue(i, 3));
			pgCmpny.selectCategory(ed.getStringValue(i, 4));
			pgCmpny.selectSource(ed.getStringValue(i, 5));
			pgCmpny.enterDescription(ed.getStringValue(i, 6));

			pgCmpny.clickSave();
			Thread.sleep(3000);
			pgHome.companiesClick();
		}
	}

	@Then("companies should be created successfully")
	public void companies_should_be_created_successfully() throws Exception {

		System.out.println("Companies Created Successfully");
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		Thread.sleep(3000);
		ss = new ScreenShots();
		ss.takeScreenshot(driver, "Companies");
	}

	// DEALS PAGE
	@Given("deals page")
	public void deals_page() {

		pgHome.dealsClick();
	}

	@When("User adds a new deals")
	public void user_adds_a_new_deals() throws Exception {

		pgDeals = new DealsPage(driver);
		ed.loadExcel("Deals");

		for (int i = 1; i <= ed.shCount(); i++) {

			pgDeals.clickCreateDeal();

			pgDeals.enterTitle(ed.getStringValue(i, 0));
			pgDeals.selectAssignedTo();
			pgDeals.selectStatus(ed.getStringValue(i, 2));
			pgDeals.enterProbability(ed.getNumericValue(i, 3));
			pgDeals.selectStage(ed.getStringValue(i, 4));
			pgDeals.enterDescription(ed.getStringValue(i, 5));

			pgDeals.clickSave();
			Thread.sleep(3000);
			pgHome.dealsClick();
		}
	}

	@Then("deals should be created successfully")
	public void deals_should_be_created_successfully() throws Exception {

		System.out.println("Deals Created Successfully");
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		Thread.sleep(3000);
		ss = new ScreenShots();
		ss.takeScreenshot(driver, "Deals");
	}

	// LOGOUT
	@And("User logs out from the application")
	public void user_logs_out_from_the_application() {

		pgLogin.logout();
		driver.quit();
	}
}