Feature: AFT Compact Test Otomasyon

  # ========== LOGIN TESTLERI ==========
  @aft @login
  Scenario: Basarili Login
    Given Kullanici AFT login sayfasina gider
    When Email olarak "hasan.oguz@akgun.com.tr" girer
    And Sifre olarak "144453" girer
    And Giris butonuna tiklar
    Then Dashboard sayfasina yonlendirilir

  @aft @login
  Scenario: Basarisiz Login
    Given Kullanici AFT login sayfasina gider
    When Email olarak "yanlis@email.com" girer
    And Sifre olarak "yanlissifre" girer
    And Giris butonuna tiklar
    Then Hata mesaji goruntulenir

  # ========== DASHBOARD TESTLERI ==========
  @aft @dashboard
  Scenario: Dashboard Istatistikleri Goruntule
    Given Kullanici admin olarak login olur
    When Dashboard sayfasinda istatistikleri kontrol eder
    Then Toplam senaryo sayisi gorulur

  # ========== SCENARIO TESTLERI (TABLO MODU) ==========
  @aft @scenario
  Scenario: Yeni Senaryo Olustur - Tablo Modu
    Given Kullanici admin olarak login olur
    When Scenario sayfasina gider
    And Tablo moduna gecer
    And Senaryo ismi olarak "Test Senaryosu 1" yazar
    And Aksiyon olarak "goto" secer
    And Selector olarak "#username" yazar
    And Value olarak "https://google.com" yazar
    And Senaryo kaydet butonuna tiklar
    Then Senaryo basariyla kaydedilir

  # ========== SCENARIO TESTLERI (DIYAGRAM MODU) ==========
  @aft @scenario @diagram
  Scenario: Senaryo Diyagram Moduna Gec
    Given Kullanici admin olarak login olur
    When Scenario sayfasina gider
    And Diyagram moduna gecer
    Then Diyagram gorunumu aktif olur

  # ========== HISTORY TESTLERI ==========
  @aft @history
  Scenario: Gecmis Tablosunu Goruntule
    Given Kullanici admin olarak login olur
    When History sayfasina gider
    And Gecmis tablosunu goruntule
    Then Tablo gorulur

  @aft @history
  Scenario: Basarili Testleri Filtrele
    Given Kullanici admin olarak login olur
    When History sayfasina gider
    And Basarili filtresi uygular
    Then Sadece basarili testler gorulur

  # ========== SCHEDULED TESTLERI ==========
  @aft @scheduled
  Scenario: Yeni Zamanlama Ekle
    Given Kullanici admin olarak login olur
    When Scheduled sayfasina gider
    And Zamanlama ekle butonuna tiklar
    And Senaryo secer
    And Interval olarak "30" dakika girer
    And Kaydet butonuna tiklar
    Then Zamanlama basariyla eklenir

  # ========== SELF-TEST TESTLERI ==========
  @aft @selftest
  Scenario: Self-Test Calistir
    Given Kullanici admin olarak login olur
    When Self-Test sayfasina gider
    And Run Self-Test butonuna tiklar
    Then Test sonucu gorulur

  # ========== PERMISSIONS TESTLERI ==========
  @aft @permissions
  Scenario: Yetki Tablosunu Goruntule
    Given Kullanici admin olarak login olur
    When Permissions sayfasina gider
    And Yetki tablosunu goruntule
    Then ADMIN yetkileri gorulur

  # ========== SETTINGS TESTLERI ==========
  @aft @settings
  Scenario: Sifre Degistir
    Given Kullanici admin olarak login olur
    When Settings sayfasina gider
    And Yeni sifre olarak "yenisifre123" girer
    And Sifre onay olarak "yenisifre123" girer
    And Guncelle butonuna tiklar
    Then Sifre basariyla guncellenir
