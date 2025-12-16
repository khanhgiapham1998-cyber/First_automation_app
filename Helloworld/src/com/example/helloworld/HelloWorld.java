package com.example.helloworld;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class HelloWorld {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		try {
			driver.get("https://www.google.com");
			try {
				List<WebElement> agreeButtons = driver.findElements(By.xpath("//button[.//div or .//span]"));
				if (!agreeButtons.isEmpty()) {
					agreeButtons.get(0).click();
				}
			} catch (Exception ignored) {
			
			}

			WebElement googleApps = wait
					.until(ExpectedConditions.elementToBeClickable(By.cssSelector("#gbwa > div > a")));
			googleApps.click();

			WebElement iframe = wait
					.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("iframe[role='presentation']")));
			driver.switchTo().frame(iframe);
			
			WebElement youtube = wait
					.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(@href,'youtube.com')]")));
			youtube.click();
			
			try {
				Thread.sleep(5000);
				System.out.println("Page title: " + driver.getTitle());
				driver.navigate().back();
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			// Print title
			System.out.println("Page title: " + driver.getTitle());

		} finally {
			// Close browser
			driver.quit();
		}
	}

}
