import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class MyTestCases {

	String website = "https://codenboxautomationlab.com/practice/";

	WebDriver driver = new ChromeDriver();

	Random rand = new Random();
	SoftAssert myAssert = new SoftAssert();

	@BeforeTest
	public void mysetup() {
		driver.get(website);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}

	@Test(invocationCount = 10, enabled = false)
	public void RadioButtonTest() throws InterruptedException {

		WebElement TheDivOfTheRadioButton = driver.findElement(By.id("radio-btn-example"));

		List<WebElement> MyRadioButtonList = TheDivOfTheRadioButton.findElements(By.tagName("input"));

		int TotalInputs = MyRadioButtonList.size();

		int myRandomItem = rand.nextInt(TotalInputs);

		System.out.println(myRandomItem);

		MyRadioButtonList.get(myRandomItem).click();

		Thread.sleep(1000);
	}

	@Test(enabled = false)
	public void DynamicDropDownList() throws InterruptedException {

		String[] countries = { "Jo", "CA", "SA", "EG", "US", "AE", "QA", "KU", "BH", "OM", "LB", "TR", "GB", "FR",
				"DE" };
		int TotalCountries = countries.length;
		int RandomCountry = rand.nextInt(TotalCountries);
		String TheSelectedCountry = countries[RandomCountry];
		System.out.println(TheSelectedCountry);

		WebElement InputOfAutoComplete = driver.findElement(By.id("autocomplete"));

		InputOfAutoComplete.sendKeys(TheSelectedCountry);
		Thread.sleep(2000);
		InputOfAutoComplete.sendKeys(Keys.chord(Keys.ARROW_DOWN, Keys.ENTER));
	}

	@Test(enabled = false)
	public void select() {

		WebElement mySelectTag = driver.findElement(By.id("dropdown-class-example"));

		Select mySelector = new Select(mySelectTag);

		mySelector.selectByVisibleText("Appium");
		// mySelector.selectByValue("option3");
//			for (int i =0 ; i< 10 ; i++) {
//				int myradomindex = rand.nextInt(1,4);
//				System.out.println(myradomindex);
//				
//				mySelector.selectByIndex(myradomindex);
//				
	}

	@Test(enabled = false)
	public void CheckBox() {

		WebElement CheckBoxDiv = driver.findElement(By.id("checkbox-example"));
		List<WebElement> AllCheckBoxes = CheckBoxDiv.findElements(By.tagName("input"));
		for (int i = 0; i < AllCheckBoxes.size(); i++) {
			if (i == 2 || i == 0) {
				break;
			}
			AllCheckBoxes.get(i).click();
		}
	}

	@Test(enabled = false)
	public void OpenWindow() throws InterruptedException {

		WebElement OpenWindowButton = driver.findElement(By.id("openwindow"));
		OpenWindowButton.click();

		Set<String> handles = driver.getWindowHandles();

		List<String> allTabs = new ArrayList<String>(handles);

		driver.switchTo().window(allTabs.get(1));
		Thread.sleep(2000);
		System.out.println(driver.getTitle());
		driver.findElement(By.partialLinkText("CONTA")).click();
	}

	@Test(enabled = false)
	public void OpenTab() throws InterruptedException {

		WebElement OpenTabButton = driver.findElement(By.id("opentab"));
		OpenTabButton.click();

//		Set<String> handles = driver.getWindowHandles();
//		
//		List<String> allTabs = new ArrayList<String>(handles);
//		
//		driver.switchTo().window(allTabs.get(1));
		Thread.sleep(2000);
		System.out.println(driver.getTitle());

	}

	@Test(enabled = false)
	public void ALretAndConfirm() throws InterruptedException {
		WebElement TheNameInput = driver.findElement(By.id("name"));
		String Thename = "ahmad";
		TheNameInput.sendKeys(Thename);

		WebElement AlertButton = driver.findElement(By.id("alertbtn"));
		WebElement ConfirmButton = driver.findElement(By.id("confirmbtn"));

		ConfirmButton.click();
		Thread.sleep(2000);
		String TheMessage = driver.switchTo().alert().getText();

		boolean ActualValue = TheMessage.contains("flksalka");

		boolean ExpectedValue = true;
		myAssert.assertEquals(ActualValue, ExpectedValue, "this is to test that the name in the message");
		System.out.println(TheMessage);

		driver.switchTo().alert().dismiss();
		myAssert.assertAll();
	}

	@Test(enabled = false)
	public void Thetable() {

		WebElement Thetable = driver.findElement(By.id("product"));

		List<WebElement> AllTableHead = driver.findElements(By.tagName("td"));

		for (int i = 2; i < AllTableHead.size(); i = i + 3) {

			System.out.println(AllTableHead.get(i).getText());
		}
	}

	@Test(enabled = false)
	public void HideAndShow() throws InterruptedException {

		JavascriptExecutor Js = (JavascriptExecutor) driver;

		Js.executeScript("window.scrollTo(0,1500)");

		WebElement HideButton = driver.findElement(By.id("hide-textbox"));

		WebElement TheTextBox = driver.findElement(By.id("displayed-text"));

		WebElement ShowButton = driver.findElement(By.id("show-textbox"));

		HideButton.click();

		boolean ExpectedValue = true;

		boolean ActualValue = TheTextBox.isDisplayed();

		Assert.assertEquals(ActualValue, ExpectedValue, "this is to check that the box is not displayed");

		Thread.sleep(3000);

		ShowButton.click();

		boolean ExpectedValue2 = true;

		boolean ActualValue2 = TheTextBox.isDisplayed();

		Assert.assertEquals(ActualValue2, ExpectedValue2, "this is to check that the box is displayed");

	}

	@Test(enabled = false)
	public void DisableAndEnable() throws InterruptedException {

		JavascriptExecutor Js = (JavascriptExecutor) driver;

		Js.executeScript("window.scrollTo(0,1500)");

		WebElement DisableButton = driver.findElement(By.id("disabled-button"));

		WebElement TheTextBox = driver.findElement(By.id("enabled-example-input"));

		WebElement EnableButton = driver.findElement(By.id("enabled-button"));

		DisableButton.click();

		boolean ExpectedValue = true;

		boolean ActualValue = TheTextBox.isDisplayed();

		Assert.assertEquals(ActualValue, ExpectedValue, "this is to check that the box is not enabled");

		Thread.sleep(3000);

		EnableButton.click();

		boolean ExpectedValue2 = true;

		boolean ActualValue2 = TheTextBox.isDisplayed();

		Assert.assertEquals(ActualValue2, ExpectedValue2, "this is to check that the box is enabled");

	}

	@Test (enabled = false)
	public void MouseHover() throws InterruptedException {

		JavascriptExecutor Js = (JavascriptExecutor) driver;

		Js.executeScript("window.scrollTo(0,1700)");
		
		WebElement mousehoverButton = driver.findElement(By.id("mousehover"));
		
		Actions action = new Actions(driver);
		action.moveToElement(mousehoverButton).build().perform();
		Thread.sleep(3000);
		WebElement Top = driver.findElement(By.linkText("Reload"));
		Top.click();
		
	}
	@Test  (enabled = false)
	public void Calender() throws InterruptedException {
		
		WebElement calenderButton = driver.findElement(By.linkText("Booking Calendar"));
		calenderButton.click();
		
		Thread.sleep(1000);		
//		WebElement OpenWindowButton = 	driver.findElement(By.id("openwindow"));
//		OpenWindowButton.click();
		
		Set <String> handles = 	driver.getWindowHandles();
		
		List<String> allTabs = new ArrayList<String>(handles);
		
		driver.switchTo().window(allTabs.get(1)) ; 
		
		String [] firstNames = {"Lara","Lolo","Lolita"};
		String [] lastNames = {"Mohmad","Mo","Momo"};
		
		int randomIndexForTheFirstName=rand.nextInt(firstNames.length);
		int randomIndexForTheLastName=rand.nextInt(lastNames.length);
		
		String RandomFirstName = firstNames[randomIndexForTheFirstName];
		String RandomLastName = lastNames[randomIndexForTheLastName];

		WebElement FirstNameInput = driver.findElement(By.id("name1"));
		WebElement LastNameInput = driver.findElement(By.id("secondname1"));
		
		FirstNameInput.sendKeys(RandomFirstName);
		LastNameInput.sendKeys(RandomLastName);
		int RandomNumberForTheEmail1 = rand.nextInt(1000);
		int RandomNumberForTheEmail2 = rand.nextInt(5488);
		int RandomNumberForTheEmail3 = rand.nextInt(98652);
		
		System.out.println(RandomNumberForTheEmail1);
		System.out.println(RandomNumberForTheEmail2);
		System.out.println(RandomNumberForTheEmail3);
		
		String Email = RandomFirstName + RandomLastName + RandomNumberForTheEmail1 +
				RandomNumberForTheEmail2 + RandomNumberForTheEmail3 + "@gmail.com";
		WebElement EmailInput = driver.findElement(By.id("email1"));
		EmailInput.sendKeys(Email);

//		WebElement date = 	driver.findElement(By.xpath("//a[@target='_blank']")) ; 
//		date.click();
//		//WebElement DateButton = driver.findElement(By.linkText("18"));
//		
//		WebElement Time = driver.findElement(By.id("rangetime1"));
//		
//		WebElement FirstName = driver.findElement(By.id("name1"));
//		FirstName.sendKeys("Lara");
//		
//		WebElement LastName = driver.findElement(By.id("secondname1"));
//		LastName.sendKeys("Mosleh");
//		
//		WebElement Email = driver.findElement(By.id("email1"));
//		Email.sendKeys("Lara.wasfi@yahoo.com");
//		
//		WebElement Phone = driver.findElement(By.id("phone1"));
//		Phone.sendKeys("0790916795");
//		
//		WebElement Details = driver.findElement(By.id("details1"));
//		Details.sendKeys("No-thing");
		
//		WebElement SendButton = driver.findElement(By.className("wpbc_button_light\r\n"));
//		SendButton.click();
	//	DateButton.click();
//		Time.click();
	}
	@Test
	public void Iframe () throws InterruptedException {
		
		JavascriptExecutor js = (JavascriptExecutor) driver;

		js.executeScript("window.scrollTo(0,2300)");
		
		driver.switchTo().frame("iframe-name");
		
		Thread.sleep(3000);
		
		js.executeScript("window.scrollTo(0,1000)");

		WebElement theburgerMenu = driver.findElement(By.cssSelector(".ct-mobile-meta-item.btn-nav-mobile.open-menu"));
		
		Actions action = new Actions(driver);

		action.moveToElement(theburgerMenu).build().perform();
		
		Thread.sleep(2000);

		driver.findElement(By.partialLinkText("Contact Us")).click();
		

	}
}
