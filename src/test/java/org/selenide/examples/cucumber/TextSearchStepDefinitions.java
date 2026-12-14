package org.selenide.examples.cucumber;

import static com.codeborne.selenide.CollectionCondition.sizeGreaterThanOrEqual;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.open;

import org.openqa.selenium.By;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class TextSearchStepDefinitions {
  private static final String ORGANIC_RESULTS = "[data-testid=\"mainline\"] li[data-layout=\"organic\"]";

  @Given("an open browser with duckduckgo.com")
  public void openSearchPage() {
    open("https://duckduckgo.com");
  }

  @When("a keyword {string} is entered in input field")
  public void enterKeyword(String keyword) {
    $(By.name("q")).val(keyword).pressEnter();
  }

  @Then("at least top {int} matches should be shown")
  public void topTenMatchesShouldBeShown(int resultsCount) {
    $$(ORGANIC_RESULTS).shouldHave(sizeGreaterThanOrEqual(resultsCount));
  }

  @Then("the first one should contain {string}")
  public void theFirstOneShouldContainKeyword(String expectedText) {
    $(ORGANIC_RESULTS).shouldHave(text(expectedText));
  }
}
