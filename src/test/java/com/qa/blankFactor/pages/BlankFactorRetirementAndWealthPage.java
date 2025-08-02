package com.qa.blankFactor.pages;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.BrowserUtils;

public class BlankFactorRetirementAndWealthPage {
    public BlankFactorRetirementAndWealthPage(WebDriver driver){
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//h2[contains(text(),'Powering innovation')]")
    WebElement header;
    @FindBy(xpath = "//div[contains(text(),'AI')]")
    WebElement aISection;
    @FindBy(xpath = "//div[contains(text(),'Automate your operations')]")
    WebElement sectionText;
    @FindBy(xpath = "//a[@title=\"Let's get started\"]")
    WebElement letsGetStartedButton;

    public void scrollDownToSection(WebDriver driver){
        BrowserUtils.scrollWithJS(driver, header);
    }
    public void getTextFromSection(WebDriver driver) throws InterruptedException {
        Actions actions = new Actions(driver);
        actions.moveToElement(aISection);
        Thread.sleep(3000);
        String copiedText = sectionText.getText();
        System.out.println(copiedText);
    }
    public void scrollAndHitStartButton(WebDriver driver){
        BrowserUtils.scrollWithJS(driver, letsGetStartedButton);
        letsGetStartedButton.click();
    }
    public void getUrlAndTitle(WebDriver driver){
        String url = driver.getCurrentUrl();
        Assert.assertEquals(url, "https://blankfactor.com/contact/");
        String title = driver.getTitle();
        Assert.assertEquals(title, "Contact | Blankfactor");
    }
    public void printTitle(WebDriver driver){
        String title = driver.getTitle();
        System.out.println("Title is - " + title);
    }
}
