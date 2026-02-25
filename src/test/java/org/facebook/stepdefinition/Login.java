package org.facebook.stepdefinition;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.Map;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Login {
	public static WebDriver driver;

	// scenario 1==========================>

	@Given("Launch the Facebook Application {string}")
	public void launch_the_facebook_application(String string) {
		System.setProperty("webdriver.chrome.driver",
				"C:\\Users\\VME\\eclipse-workspace1\\Facebookcucumberexample\\Driver\\chromedriver.exe");
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--remote-allow-origins=*");
		driver = new ChromeDriver(options);
		driver.manage().window().maximize();
		driver.get(string);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

	}

	@When("Enter Mailid")
	public void enter_mailid() {
		driver.findElement(By.id("email")).sendKeys("gokilamailu@gmail.com");
	}

	@Then("Enter password")
	public void enter_password() {
		driver.findElement(By.id("pass")).sendKeys("rudhu08008");
	}

	@When("user clicks on login")
	public void user_clicks_on_login() throws IOException {
		driver.findElement(By.xpath("//button[text()='Log in']")).click();
		System.out.println("======Login successfully=========");

		TakesScreenshot tk = (TakesScreenshot) driver;
		File screenshot = tk.getScreenshotAs(OutputType.FILE);
		File destination = new File("C:\\Users\\VME\\eclipse-workspace1\\Facebookcucumberexample\\target\\ss1.png");
		FileUtils.copyFile(screenshot, destination);

	}

//scenario 2==========================>

	@When("user clicks on Create a new account with one dim map")
	public void user_clicks_on_create_a_new_account_with_one_dim_map() {
		driver.findElement(By.xpath("//a[@data-testid=\"open-registration-form-button\"]")).click();

	}

	@When("user enters signup details")
	public void user_enters_signup_details(DataTable dataTable) throws InterruptedException, IOException {
		Map<String, String> data = dataTable.asMap(String.class, String.class);

		driver.findElement(By.name("firstname")).sendKeys(data.get("First name"));

		driver.findElement(By.name("lastname")).sendKeys(data.get("Surname"));

		driver.findElement(By.name("birthday_day")).sendKeys(data.get("Day"));

		driver.findElement(By.name("birthday_month")).sendKeys(data.get("Month"));

		driver.findElement(By.name("birthday_year")).sendKeys(data.get("Year"));

		driver.findElement(By.xpath("//label[text()='Female']")).click();

		driver.findElement(By.name("reg_email__")).sendKeys(data.get("Email"));

		driver.findElement(By.name("reg_passwd__")).sendKeys(data.get("Password"));

		driver.findElement(By.name("websubmit")).click();
		Thread.sleep(3000);
		System.out.println("======Login successfully=========");

		TakesScreenshot tk = (TakesScreenshot) driver;
		File screenshot = tk.getScreenshotAs(OutputType.FILE);
		File destination = new File("C:\\Users\\VME\\eclipse-workspace1\\Facebookcucumberexample\\target\\ss2.png");
		FileUtils.copyFile(screenshot, destination);
	}

//scenario 3==========================>

	@When("user enters first name {string}")
	public void user_enters_first_name(String firstName) {
		driver.findElement(By.name("firstname")).sendKeys(firstName);
	}

	@When("user enters last name {string}")
	public void user_enters_last_name(String lastName) {
		driver.findElement(By.name("lastname")).sendKeys(lastName);
	}

	@When("user enters date of birth day {string}")
	public void user_enters_day(String day) {
		driver.findElement(By.name("birthday_day")).sendKeys(day);
	}

	@When("user enters date of birth month {string}")
	public void user_enters_month(String month) {
		driver.findElement(By.name("birthday_month")).sendKeys(month);
	}

	@When("user enters date of birth year {string}")
	public void user_enters_year(String year) {
		driver.findElement(By.name("birthday_year")).sendKeys(year);
	}

	@When("user selects gender {string}")
	public void user_selects_gender(String Gender) {
		driver.findElement(By.xpath("//label[text()='Female']")).click();
	}

	@When("user enters email {string}")
	public void user_enters_email(String email) {
		driver.findElement(By.name("reg_email__")).sendKeys(email);
	}

	@When("user enters password {string}")
	public void user_enters_password(String password) {
		driver.findElement(By.name("reg_passwd__")).sendKeys(password);
	}

	@Then("account should be created")
	public void account_should_be_created() throws InterruptedException, IOException {
		driver.findElement(By.name("websubmit")).click();
		Thread.sleep(3000);
		System.out.println("======Login successfully=========");

		TakesScreenshot tk = (TakesScreenshot) driver;
		File screenshot = tk.getScreenshotAs(OutputType.FILE);
		File destination = new File("C:\\Users\\VME\\eclipse-workspace1\\Facebookcucumberexample\\target\\ss3.png");
		FileUtils.copyFile(screenshot, destination);
	}

//scenario 4==========================>

	@When("user clicks on Create a new account with one dim list")
	public void user_clicks_on_create_a_new_account_with_one_dim_list() {
		driver.findElement(By.xpath("//a[@data-testid=\"open-registration-form-button\"]")).click();

	}

	@When("enter the user detail to signup")
	public void enter_the_user_detail_to_signup(DataTable dataTable) throws InterruptedException, IOException {
		List<String> datas = dataTable.asList(String.class);

		String firstname = datas.get(0);
		WebElement fn = driver.findElement(By.name("firstname"));
		fn.sendKeys(firstname);

		String surname = datas.get(1);
		WebElement sn = driver.findElement(By.name("lastname"));
		sn.sendKeys(surname);

		String day = datas.get(2);
		Select dayDropdown = new Select(driver.findElement(By.name("birthday_day")));
		dayDropdown.selectByVisibleText(day);

		String month = datas.get(3);
		Select monthDropdown = new Select(driver.findElement(By.name("birthday_month")));
		monthDropdown.selectByVisibleText(month);

		String year = datas.get(4);
		Select yearDropdown = new Select(driver.findElement(By.name("birthday_year")));
		yearDropdown.selectByVisibleText(year);

		String gender = datas.get(5);
		WebElement s = driver.findElement(By.xpath("//label[text()='" + gender + "']"));
		s.click();

		String email = datas.get(6);
		driver.findElement(By.name("reg_email__")).sendKeys(email);

		String pass = datas.get(7);
		driver.findElement(By.name("reg_passwd__")).sendKeys(pass);

		driver.findElement(By.name("websubmit")).click();
		Thread.sleep(3000);
		System.out.println("======Login successfully=========");

		TakesScreenshot tk = (TakesScreenshot) driver;
		File screenshot = tk.getScreenshotAs(OutputType.FILE);
		File destination = new File("C:\\Users\\VME\\eclipse-workspace1\\Facebookcucumberexample\\target\\ss4.png");
		FileUtils.copyFile(screenshot, destination);
	}

//scenario 5==========================>

	@When("user clicks on Create a new account")
	public void user_clicks_on_create_a_new_account() {
		driver.findElement(By.xpath("//a[@data-testid=\"open-registration-form-button\"]")).click();
	}

	@When("user enters user details {string}")
	public void user_enters_user_details(String userdatas) throws InterruptedException {

		String[] data = userdatas.split(",");

		String firstName = data[0];
		WebElement fn = driver.findElement(By.name("firstname"));
		fn.sendKeys(firstName);
		String lastName = data[1];
		WebElement sn = driver.findElement(By.name("lastname"));
		sn.sendKeys(lastName);
		String day = data[2];
		Select dayDropdown = new Select(driver.findElement(By.name("birthday_day")));
		dayDropdown.selectByVisibleText(day);
		String month = data[3];
		Select monthDropdown = new Select(driver.findElement(By.name("birthday_month")));
		monthDropdown.selectByVisibleText(month);
		String year = data[4];
		Select yearDropdown = new Select(driver.findElement(By.name("birthday_year")));
		yearDropdown.selectByVisibleText(year);
		String gender = data[5];
		WebElement s = driver.findElement(By.xpath("//label[text()='" + gender + "']"));
		s.click();
		String email = data[6];
		driver.findElement(By.name("reg_email__")).sendKeys(email);
		String password = data[7];
		driver.findElement(By.name("reg_passwd__")).sendKeys(password);

		driver.findElement(By.name("websubmit")).click();
		Thread.sleep(3000);
		System.out.println("======Login successfully=========");

	}

	@When("user account should be created successfully")
	public void user_account_should_be_created_successfully() {
		System.out.println("======Login successfully=========");
	}

}
