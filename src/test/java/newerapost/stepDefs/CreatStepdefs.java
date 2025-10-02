package newerapost.stepDefs;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import newerapost.pages.CreatPage;
import utilities.ConfigReader;
import utilities.Driver;

public class CreatStepdefs {

    CreatPage creatPage = new CreatPage();

    @Given("go to website")
    public void goToWebsite() {
        Driver.getDriver().get(ConfigReader.getProperty("baseurl"));
    }

    @When("Click on the Create button")
    public void clickOnTheCreateButton() {
        creatPage.loginButton.click();
      Driver.getDriver().get(ConfigReader.getProperty("username"));
        creatPage.createButton.click();

    }

    @And("Valid data is entered in the Title section.")
    public void validDataIsEnteredInTheTitleSection() {
    }

    @And("Valid data is entered in the Content section.")
    public void validDataIsEnteredInTheContentSection() {
    }

    @And("Valid data is entered in the Description section")
    public void validDataIsEnteredInTheDescriptionSection() {
    }

    @And("category is selected")
    public void categoryIsSelected() {
    }

    @And("Valid data is entered in the tags section.")
    public void validDataIsEnteredInTheTagsSection() {
    }

    @And("Privacy part is selected as public")
    public void privacyPartIsSelectedAsPublic() {
    }

    @And("The image is added to the Featured Image section.")
    public void theImageIsAddedToTheFeaturedImageSection() {
    }

    @And("Click on the Publish button")
    public void clickOnThePublishButton() {
    }

    @Then("The article is created successfully and the message Post published successfully appears.")
    public void theArticleIsCreatedSuccessfullyAndTheMessagePostPublishedSuccessfullyAppears() {
    }
}
