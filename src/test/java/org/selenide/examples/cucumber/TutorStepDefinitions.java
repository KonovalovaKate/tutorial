package org.selenide.examples.cucumber;
import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
public class TutorStepDefinitions {
    @Given("an open browser with www.tutorialspoint.com")
  public void openPage() {
    open("https://www.tutorialspoint.com/css/index.htm");
  }
  @When("skip or accept consent popup")
  public void acceptConsentPopup() {
    SelenideElement consentPopup = $x("//div[contains(@class, 'fc-dialog-content')]");
    if (consentPopup.exists() && consentPopup.isDisplayed()) { // Проверяем, есть ли попап
      SelenideElement consentButton = $x("//button[contains(@class, 'fc-cta-consent')]");
      consentButton.shouldBe(visible, enabled).click();
    }
  }
  @Then("find category")
  public void searchCategory() {
    $(By.xpath("//button[@aria-controls='category']")).click();;
  }
  @Then("find devops")
  public void searchDevops() {
    $(By.xpath("//li[@class='category-button' and text()='DevOps']")).click();;
  }
  @Then("find Unix and verify")
  public void searchUnix() {
    $(By.xpath("//a[contains(text(), 'UNIX')]")).click();;
    $x("//img[contains(@src, '/unix/images/unix.jpg')]").shouldBe(visible);
    $x("//h1[normalize-space(text())='Linux/Unix Tutorial']")
            .shouldBe(visible)
            .shouldHave(text("Linux/Unix Tutorial"));
  }
}
