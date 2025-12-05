package pageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import stepdefinition.hooks;

public class homePage {
	WebDriver driver;
	public homePage(WebDriver driver){
		this.driver=driver;
	}
	public static void clickAotomobile() {
		hooks.driver.findElement(By.id("nav_automobile")).click();
	}
	public static void clickTruck() {
		hooks.driver.findElement(By.id("nav_truck")).click();
	}
	public static void clickMotorcycle() {
		hooks.driver.findElement(By.id("nav_motorcycle")).click();
	}
	public static void clickCamper() {
		hooks.driver.findElement(By.id("nav_camper")).click();
	}
}
