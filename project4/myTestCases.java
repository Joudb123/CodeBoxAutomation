package project4;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class myTestCases {
	
	String myWebsite="https://codenboxautomationlab.com/practice/";
	WebDriver driver=new ChromeDriver();
	Random rand=new Random();
	String name="ahmad";
	
	@BeforeTest
	public void mySetUp() {
		
		driver.get(myWebsite);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		
		
	}
	@Test(enabled = false)
	public void RadioButton() {
		WebElement DivRadioButton=driver.findElement(By.id("radio-btn-example"));
		List<WebElement>AllRadioButtons=DivRadioButton.findElements(By.tagName("input"));
		int randomRadioButton=rand.nextInt(DivRadioButton.findElements(By.tagName("input")).size());
		AllRadioButtons.get(randomRadioButton).click();
		
		boolean actualResult=AllRadioButtons.get(randomRadioButton).isSelected();
		boolean expected=true;
		Assert.assertEquals(actualResult, expected);
		
		
	}
	@Test(enabled = false)
	public void DynamicDropDown() throws InterruptedException {
		String [] countries= {"jo","united"};
		int randomCountry=rand.nextInt(countries.length);
		WebElement AutoComplete=driver.findElement(By.id("autocomplete"));
		AutoComplete.sendKeys(countries[randomCountry]);
		Thread.sleep(3000);
		AutoComplete.sendKeys(Keys.ARROW_DOWN,Keys.ARROW_DOWN,Keys.ENTER);
	}
	@Test(enabled = false)
	public void SelectButton() {
		WebElement selectButton=driver.findElement(By.id("dropdown-class-example"));
		Select selector=new Select(selectButton);
		int allOption=selectButton.findElements(By.tagName("option")).size();
		int randomOption=rand.nextInt(1,allOption);
		selector.selectByIndex(randomOption);
		
	
	}
	@Test(enabled = false)
	public void checkBox() {
		WebElement CheckBox=driver.findElement(By.id("checkbox-example"));
		List<WebElement> allCheckBox =CheckBox.findElements(By.tagName("input"));
		for(int i=0;i<allCheckBox.size();i++) {
			if(i==1) {
				continue;
				
			}
			allCheckBox.get(i).click();
		}
		
		
	}
	@Test(enabled=false)
	public void OpenWindow() throws InterruptedException {
		driver.findElement(By.id("openwindow")).click();;
		Set<String> handles=driver.getWindowHandles();
		List<String> allTabs=new ArrayList<>(handles);
		Thread.sleep(3000);
		driver.switchTo().window(allTabs.get(1));
	    driver.findElement(By.xpath("//*[@id=\"menu-item-9947\"]/a")).click();
		//System.out.println(driver.getTitle());
		driver.switchTo().window(allTabs.get(0));
		checkBox();
		driver.switchTo().window(allTabs.get(1));
	}
	@Test(enabled=false)
	public void OpenTab() {
		driver.findElement(By.id("opentab")).click();
		Set<String>handles=driver.getWindowHandles();
		List<String>allTabs=new ArrayList<>(handles);
		driver.switchTo().window(allTabs.get(1));
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getTitle());
	}
	@Test(enabled = false)
	public void Alert() throws InterruptedException {
		WebElement alertField=driver.findElement(By.id("name"));
		alertField.sendKeys(name);
		Thread.sleep(3000);
		WebElement alertbox=driver.findElement(By.id("alertbtn"));
				alertbox.click();
		Thread.sleep(3000);
		driver.switchTo().alert().accept();
		//Thread.sleep(3000);
		//driver.findElement(By.id("confirmbtn")).click();
		//Thread.sleep(3000);
		//driver.switchTo().alert().dismiss();
		String Expected="Hello ahmad, share this practice page who love to learn automation";
		Assert.assertEquals(alertbox.getText(), Expected);
		
	}
	@Test 
	public void Table() {
		WebElement TheTable = driver.findElement(By.id("product"));

		List<WebElement> AllData = TheTable.findElements(By.tagName("td"));

		for (int i =1; i < AllData.size(); i=i+2) {
			System.out.println(AllData.get(i).getText());
		}
	}
		
	
	@AfterTest
	public void afterTest() {
		
	}

}
