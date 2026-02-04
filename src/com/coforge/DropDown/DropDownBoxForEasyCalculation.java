//write a selenium program using webdriver to select india from dropdown list of easy calculator and print no of countries

package com.coforge.DropDown;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import utility.helperClass;

public class DropDownBoxForEasyCalculation {
	public WebDriver driver;
	
	@Test
	public void FBlaunch() {
		driver = helperClass.startBrowser("Google Chrome");
		driver.navigate().to("https://www.easycalculation.com/");
		driver.findElement(By.xpath("//span[contains(text(),'Sign in')]")).click();
		
		driver.findElement(By.xpath("//input[@name='log_rgstr']")).click();
		
		WebElement country_DropDown = driver.findElement(By.id("xreg_cnt"));
		Select countrylist = new Select(country_DropDown);
		countrylist.selectByIndex(101);
		
		WebElement option = countrylist.getFirstSelectedOption();
		String countryIndex = option.getText();
		System.out.println(countryIndex);
		
	
		List<WebElement> county_list = countrylist.getOptions();
		int total_country = county_list.size();
		System.out.println("Total countries in DropDownList: " + total_country);
		
		System.out.println("Name of the countries are: ");
		for(WebElement ele : county_list) {
			String country_name = ele.getText();
			System.out.println(country_name);
		}
		
		driver.quit();
		
	}
}
