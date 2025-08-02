package com.qa.blankFactor.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class BlankFactorMainPage {
    public BlankFactorMainPage(WebDriver driver){
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//div[@class='cky-notice-btn-wrapper']//button[contains(text(),'Accept All')]")
    WebElement acceptCookies;
    @FindBy(xpath = "//li[@id='menu-item-4871']//a[@href='https://blankfactor.com/industries/']//span[text()='Industries']")
    WebElement industriesSection;
    @FindBy(xpath = "//a[@href='https://blankfactor.com/industries/retirement-and-wealth/']//div[@class='industry-item__thumbnail']")
    WebElement retirementAndWealthSection;

    public void clickRetirementAndWealthSection(WebDriver driver){
        acceptCookies.click();
        Actions actions = new Actions(driver);
        actions.moveToElement(industriesSection).perform();
        retirementAndWealthSection.click();
    }
}
