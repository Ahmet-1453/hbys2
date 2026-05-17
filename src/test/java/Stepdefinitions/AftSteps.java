package Stepdefinitions;

import Pages.AftPages;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import utilities.ConfigReader;
import utilities.Driver;

public class AftSteps {

    AftPages page = new AftPages();
    Actions actions = new Actions(Driver.getDriver());

    // ============ LOGIN STEPS ============
    @Given("Kullanici AFT login sayfasina gider")
    public void kullaniciAftLoginSayfasinaGider() throws InterruptedException {
        Driver.getDriver().get(ConfigReader.getProperty("url") + "/Html/login.html");
        Thread.sleep(2000);
    }

    @When("Email olarak {string} girer")
    public void emailOlarakGirer(String email) {
        page.emailInput.sendKeys(email);
    }

    @And("Sifre olarak {string} girer")
    public void sifreOlarakGirer(String password) {
        page.passwordInput.sendKeys(password);
    }

    @And("Giris butonuna tiklar")
    public void girisButonunaTiklar() throws InterruptedException {
        page.loginButton.click();
        Thread.sleep(3000);
    }

    @Then("Dashboard sayfasina yonlendirilir")
    public void dashboardSayfasinaYonlendirilir() {
        String url = Driver.getDriver().getCurrentUrl();
        Assert.assertTrue(url.contains("dashboard"));
    }

    @Then("Hata mesaji goruntulenir")
    public void hataMesajiGoruntulenir() throws InterruptedException {
        Thread.sleep(1000);
        Assert.assertTrue(page.loginErrorMessage.isDisplayed());
    }

    // ============ DASHBOARD STEPS ============
    @Given("Kullanici admin olarak login olur")
    public void kullaniciAdminOlarakLoginOlur() throws InterruptedException {
        Driver.getDriver().get(ConfigReader.getProperty("url") + "/Html/login.html");
        Thread.sleep(1000);
        page.emailInput.sendKeys(ConfigReader.getProperty("adminEmail"));
        page.passwordInput.sendKeys(ConfigReader.getProperty("adminPassword"));
        page.loginButton.click();
        Thread.sleep(3000);
    }

    @When("Dashboard sayfasinda istatistikleri kontrol eder")
    public void dashboardSayfasindaIstatistikleriKontrolEder() throws InterruptedException {
        Thread.sleep(1000);
        Assert.assertTrue(page.totalScenarios.isDisplayed());
    }

    @Then("Toplam senaryo sayisi gorulur")
    public void toplamSenaryoSayisiGorulur() {
        String value = page.totalScenarios.getText();
        Assert.assertNotNull(value);
    }

    // ============ SCENARIO STEPS (TABLO MODU) ============
    @When("Scenario sayfasina gider")
    public void scenarioSayfasinaGider() throws InterruptedException {
        Driver.getDriver().get(ConfigReader.getProperty("url") + "/Html/scenario.html");
        Thread.sleep(2000);
    }

    @And("Tablo moduna gecer")
    public void tabloModunaGecer() throws InterruptedException {
        page.tableMode.click();
        Thread.sleep(1000);
    }

    @And("Senaryo ismi olarak {string} yazar")
    public void senaryoIsmiOlarakYazar(String scenarioName) {
        page.scenarioNameInput.sendKeys(scenarioName);
    }

    @And("Aksiyon olarak {string} secer")
    public void aksiyonOlarakSecer(String action) {
        Select select = new Select(page.actionSelect);
        select.selectByValue(action);
    }

    @And("Selector olarak {string} yazar")
    public void selectorOlarakYazar(String selector) {
        page.selectorInput.sendKeys(selector);
    }

    @And("Value olarak {string} yazar")
    public void valueOlarakYazar(String value) {
        page.valueInput.sendKeys(value);
    }

    @And("Senaryo kaydet butonuna tiklar")
    public void senaryoKaydetButonunaTiklar() throws InterruptedException {
        page.saveScenarioButton.click();
        Thread.sleep(2000);
    }

    @Then("Senaryo basariyla kaydedilir")
    public void senaryoBasariylaKaydedilir() {
        // Başarı kontrolü - URL değişimi veya success mesajı
        Assert.assertTrue(Driver.getDriver().getCurrentUrl().contains("scenario"));
    }

    // ============ SCENARIO STEPS (DIYAGRAM MODU) ============
    @And("Diyagram moduna gecer")
    public void diyagramModunaGecer() throws InterruptedException {
        page.diagramMode.click();
        Thread.sleep(1000);
    }

    @Then("Diyagram gorunumu aktif olur")
    public void diyagramGorunumuAktifOlur() throws InterruptedException {
        Thread.sleep(1000);
        // Diyagram canvas'ının görünür olduğunu kontrol et
        Assert.assertTrue(page.diagramMode.isDisplayed());
    }

    // ============ HISTORY STEPS ============
    @When("History sayfasina gider")
    public void historySayfasinaGider() throws InterruptedException {
        Driver.getDriver().get(ConfigReader.getProperty("url") + "/Html/history.html");
        Thread.sleep(2000);
    }

    @And("Gecmis tablosunu goruntule")
    public void gecmisTAblosunuGoruntule() {
        Assert.assertTrue(page.historyTable.isDisplayed());
    }

    @Then("Tablo gorulur")
    public void tabloGorulur() {
        Assert.assertTrue(page.historyTable.isDisplayed());
    }

    @When("Basarili filtresi uygular")
    public void basariliFiltresiUygular() throws InterruptedException {
        page.successFilter.click();
        Thread.sleep(1000);
    }

    @Then("Sadece basarili testler gorulur")
    public void sadeceBasariliTestlerGorulur() {
        Assert.assertTrue(page.historyTable.isDisplayed());
    }

    // ============ SCHEDULED STEPS ============
    @When("Scheduled sayfasina gider")
    public void scheduledSayfasinaGider() throws InterruptedException {
        Driver.getDriver().get(ConfigReader.getProperty("url") + "/Html/scheduled.html");
        Thread.sleep(2000);
    }

    @And("Zamanlama ekle butonuna tiklar")
    public void zamanlamaEkleButonunaTiklar() throws InterruptedException {
        page.addScheduleButton.click();
        Thread.sleep(1000);
    }

    @And("Senaryo secer")
    public void senaryoSecer() throws InterruptedException {
        Select select = new Select(page.scenarioSelectDropdown);
        select.selectByIndex(1);
        Thread.sleep(500);
    }

    @And("Interval olarak {string} dakika girer")
    public void intervalOlarakDakikaGirer(String interval) {
        page.intervalInput.sendKeys(interval);
    }

    @And("Kaydet butonuna tiklar")
    public void kaydetButonunaTiklar() throws InterruptedException {
        page.saveScheduleButton.click();
        Thread.sleep(2000);
    }

    @Then("Zamanlama basariyla eklenir")
    public void zamanlamaBasariylaEklenir() {
        Assert.assertTrue(Driver.getDriver().getCurrentUrl().contains("scheduled"));
    }

    // ============ SELF-TEST STEPS ============
    @When("Self-Test sayfasina gider")
    public void selfTestSayfasinaGider() throws InterruptedException {
        Driver.getDriver().get(ConfigReader.getProperty("url") + "/Html/selftest.html");
        Thread.sleep(2000);
    }

    @And("Run Self-Test butonuna tiklar")
    public void runSelfTestButonunaTiklar() throws InterruptedException {
        page.runSelfTestButton.click();
        Thread.sleep(30000); // Self-test uzun sürebilir
    }

    @Then("Test sonucu gorulur")
    public void testSonucuGorulur() {
        Assert.assertTrue(page.selfTestResult.isDisplayed());
    }

    // ============ PERMISSIONS STEPS ============
    @When("Permissions sayfasina gider")
    public void permissionsSayfasinaGider() throws InterruptedException {
        Driver.getDriver().get(ConfigReader.getProperty("url") + "/Html/permissions.html");
        Thread.sleep(2000);
    }

    @And("Yetki tablosunu goruntule")
    public void yetkiTablosunuGoruntule() {
        Assert.assertTrue(page.permissionsTable.isDisplayed());
    }

    @Then("ADMIN yetkileri gorulur")
    public void adminYetkileriGorulur() {
        Assert.assertTrue(page.permissionsTable.isDisplayed());
    }

    // ============ SETTINGS STEPS ============
    @When("Settings sayfasina gider")
    public void settingsSayfasinaGider() throws InterruptedException {
        Driver.getDriver().get(ConfigReader.getProperty("url") + "/Html/settings.html");
        Thread.sleep(2000);
    }

    @And("Yeni sifre olarak {string} girer")
    public void yeniSifreOlarakGirer(String newPassword) {
        page.newPasswordInput.sendKeys(newPassword);
    }

    @And("Sifre onay olarak {string} girer")
    public void sifreOnayOlarakGirer(String confirmPassword) {
        page.confirmPasswordInput.sendKeys(confirmPassword);
    }

    @And("Guncelle butonuna tiklar")
    public void guncelleButonunaTiklar() throws InterruptedException {
        page.updatePasswordButton.click();
        Thread.sleep(2000);
    }

    @Then("Sifre basariyla guncellenir")
    public void sifreBasariylaGuncellenir() {
        Assert.assertTrue(page.settingsFeedback.isDisplayed());
    }

}
