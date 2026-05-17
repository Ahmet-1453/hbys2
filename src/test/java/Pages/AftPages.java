package Pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilities.Driver;

public class AftPages {

    public AftPages() {
        PageFactory.initElements(Driver.getDriver(), this);
    }

    // ============ LOGIN PAGE ============
    @FindBy(xpath = "//input[@id='username']")
    public WebElement emailInput;

    @FindBy(xpath = "//input[@id='password']")
    public WebElement passwordInput;

    @FindBy(xpath = "//button[@type='submit']")
    public WebElement loginButton;

    @FindBy(xpath = "//div[@id='loginMesaj']")
    public WebElement loginErrorMessage;

    // ============ DASHBOARD PAGE ============
    @FindBy(xpath = "//div[@class='stat-card'][1]//p[@class='stat-value']")
    public WebElement totalScenarios;

    @FindBy(xpath = "//div[@class='stat-card'][2]//p[@class='stat-value']")
    public WebElement successRuns;

    @FindBy(xpath = "//div[@class='stat-card'][3]//p[@class='stat-value']")
    public WebElement failedRuns;

    // ============ SCENARIO PAGE ============
    @FindBy(xpath = "//input[@id='scenarioName']")
    public WebElement scenarioNameInput;

    @FindBy(xpath = "//button[contains(text(),'Tablo Modu')]")
    public WebElement tableMode;

    @FindBy(xpath = "//button[contains(text(),'Diyagram Modu')]")
    public WebElement diagramMode;

    @FindBy(xpath = "//select[@id='actionSelect']")
    public WebElement actionSelect;

    @FindBy(xpath = "//input[@id='selectorInput']")
    public WebElement selectorInput;

    @FindBy(xpath = "//input[@id='valueInput']")
    public WebElement valueInput;

    @FindBy(xpath = "//button[@id='saveScenario']")
    public WebElement saveScenarioButton;

    // ============ HISTORY PAGE ============
    @FindBy(xpath = "//table[@id='historyTable']")
    public WebElement historyTable;

    @FindBy(xpath = "//input[@id='searchInput']")
    public WebElement historySearch;

    @FindBy(xpath = "//button[contains(text(),'Başarılı')]")
    public WebElement successFilter;

    // ============ SCHEDULED PAGE ============
    @FindBy(xpath = "//button[contains(text(),'Zamanlama Ekle')]")
    public WebElement addScheduleButton;

    @FindBy(xpath = "//select[@id='scenarioSelect']")
    public WebElement scenarioSelectDropdown;

    @FindBy(xpath = "//input[@id='intervalInput']")
    public WebElement intervalInput;

    @FindBy(xpath = "//button[contains(text(),'Kaydet')]")
    public WebElement saveScheduleButton;

    // ============ SELF-TEST PAGE ============
    @FindBy(xpath = "//button[@id='runSelfTest']")
    public WebElement runSelfTestButton;

    @FindBy(xpath = "//div[@id='selfTestResult']")
    public WebElement selfTestResult;

    // ============ PERMISSIONS PAGE ============
    @FindBy(xpath = "//table[@id='permissionsTable']")
    public WebElement permissionsTable;

    @FindBy(xpath = "//select[@id='roleSelect']")
    public WebElement roleSelect;

    // ============ SETTINGS PAGE ============
    @FindBy(xpath = "//input[@id='newPassword']")
    public WebElement newPasswordInput;

    @FindBy(xpath = "//input[@id='confirmPassword']")
    public WebElement confirmPasswordInput;

    @FindBy(xpath = "//button[@id='updatePassword']")
    public WebElement updatePasswordButton;

    @FindBy(xpath = "//div[@id='settingsFeedback']")
    public WebElement settingsFeedback;

}
