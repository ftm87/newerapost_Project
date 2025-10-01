package newerapost.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilities.Driver;

public class CreatPage {

    public CreatPage() {
        PageFactory.initElements(Driver.getDriver(), this);

    }


    @FindBy(xpath = "//button[contains(normalize-space(.),'Login')]")
    public WebElement loginButton;


    @FindBy(name ="input[name=\"email\"]")
    public WebElement emailBox;

    @FindBy(xpath = "//a[@href=\"/create-post\" and @data-discover=\"true\"]")
    public WebElement createButton;



    @FindBy(xpath ="//input[@name='title']")
    public WebElement titleBox;


    @FindBy(xpath = "//div[normalize-space(text())='🌎 Public']")
    public WebElement publicButton;


    @FindBy(xpath = "//span[normalize-space(text())='Form']")
    public WebElement formButton;


    @FindBy(xpath = "//span[normalize-space(text())='Preview']")
    public WebElement previewButton;


    @FindBy(xpath = "//span[normalize-space(text())='Drafts']")
    public WebElement draftButton;


    @FindBy(xpath = "//input[@placeholder='Search options...']")
    public WebElement categoryButton;


}
