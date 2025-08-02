Feature: Inspect BlankFactor
  Scenario: Happy Path BlankFactor
    When User navigate to industries and open the Retirement and Wealth section
    And scroll down until the section Powering innovation in retirement services
    And copy the text from the 3rd tile in the section (AI & Machine learning) by hovering it with the mouse
    And scroll to the bottom of the page and click on the 'Let's get started' button
    Then once the page is loaded, verify the page URL and the title
    And print the text from the title