package com.qa.blankFactor.stepDefinitions;

import com.qa.blankFactor.pages.BlankFactorMainPage;
import com.qa.blankFactor.pages.BlankFactorRetirementAndWealthPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import utils.DriverHelper;

public class BlankFactorStepDef {
   WebDriver driver = DriverHelper.getDriver();
   BlankFactorMainPage blankFactorMainPage = new BlankFactorMainPage(driver);
   BlankFactorRetirementAndWealthPage blankFactorRetirementAndWealthPage = new BlankFactorRetirementAndWealthPage(driver);


 @When("User navigate to industries and open the Retirement and Wealth section")
 public void user_navigate_to_industries_and_open_the_retirement_and_wealth_section() {
  blankFactorMainPage.clickRetirementAndWealthSection(driver);
 }
 @When("scroll down until the section Powering innovation in retirement services")
 public void scroll_down_until_the_section_powering_innovation_in_retirement_services(){
  blankFactorRetirementAndWealthPage.scrollDownToSection(driver);
 }
 @When("copy the text from the 3rd tile in the section \\(AI & Machine learning) by hovering it with the mouse")
 public void copy_the_text_from_the_3rd_tile_in_the_section_ai_machine_learning_by_hovering_it_with_the_mouse() throws InterruptedException {
  blankFactorRetirementAndWealthPage.getTextFromSection(driver);
 }
 @When("scroll to the bottom of the page and click on the 'Let's get started' button")
 public void scroll_to_the_bottom_of_the_page_and_click_on_the_button() {
  blankFactorRetirementAndWealthPage.scrollAndHitStartButton(driver);
 }
 @Then("once the page is loaded, verify the page URL and the title")
 public void once_the_page_is_loaded_verify_the_page_url_and_the_title() {
  blankFactorRetirementAndWealthPage.getUrlAndTitle(driver);
 }
 @Then("print the text from the title")
 public void print_the_text_from_the_title() {
  blankFactorRetirementAndWealthPage.printTitle(driver);
 }

}
