# AFT Compact Test Otomasyon Projesi

Bu proje, **AFT Compact** web uygulamasını test etmek için **Selenium + Cucumber + JUnit** kullanarak geliştirilmiş basit bir test otomasyon projesidir.

---

## 📋 Test Edilen Özellikler

| Sayfa | Test Senaryoları |
|-------|------------------|
| **Login** | ✅ Başarılı giriş<br>✅ Başarısız giriş |
| **Dashboard** | ✅ İstatistik görüntüleme |
| **Scenario** | ✅ Tablo modunda senaryo oluşturma<br>✅ Diyagram moduna geçiş |
| **History** | ✅ Geçmiş tablosu<br>✅ Filtreleme |
| **Scheduled** | ✅ Zamanlama ekleme |
| **Self-Test** | ✅ Self-test çalıştırma |
| **Permissions** | ✅ Yetki tablosu (ADMIN) |
| **Settings** | ✅ Şifre değiştirme |

**Toplam: 11 test senaryosu**

---

## 🛠️ Teknoloji Stack

- **Java 17**
- **Selenium WebDriver 4.18.1**
- **Cucumber 7.15.0**
- **JUnit 4.13.2**
- **Maven**

---

## 📁 Proje Yapısı

```
aft-test-simple/
├── src/test/java/
│   ├── Pages/
│   │   └── AftPages.java           # Tüm sayfa elementleri (POM)
│   ├── Stepdefinitions/
│   │   └── AftSteps.java           # Tüm test adımları
│   ├── Runners/
│   │   └── Runner.java             # Test runner
│   └── utilities/
│       ├── Driver.java             # WebDriver yönetimi
│       └── ConfigReader.java       # Config okuma
├── src/test/resources/features/
│   └── aft.feature                 # Tüm test senaryoları
├── configuration.properties         # Test ayarları
├── pom.xml                         # Maven dependencies
└── README.md
```

---

## 🚀 PROJE KURULUM KILAVUZU (İntelliJ IDEA)

### Adım 1: IntelliJ IDEA'da Yeni Proje Oluştur

1. IntelliJ IDEA'yı aç
2. **New Project** tıkla
3. Sol menüden **Java** seç (Spring Boot DEĞİL!)
4. Sağ tarafta:
   - **Name:** aft-test-simple
   - **Location:** Desktop (veya istediğin yer)
   - **Build System:** Maven
   - **JDK:** 17 veya üstü
5. **Create** tıkla

### Adım 2: Maven pom.xml Düzenle

Proje açıldıktan sonra `pom.xml` dosyasını aç ve **TAMAMEN SİL**, sonra bu içeriği yapıştır:

```xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 http://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>

    <groupId>com.aft</groupId>
    <artifactId>aft-test</artifactId>
    <version>1.0-SNAPSHOT</version>

    <properties>
        <maven.compiler.source>17</maven.compiler.source>
        <maven.compiler.target>17</maven.compiler.target>
        <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
    </properties>

    <dependencies>
        <dependency>
            <groupId>org.seleniumhq.selenium</groupId>
            <artifactId>selenium-java</artifactId>
            <version>4.18.1</version>
            <scope>compile</scope>
        </dependency>

        <dependency>
            <groupId>io.github.bonigarcia</groupId>
            <artifactId>webdrivermanager</artifactId>
            <version>5.7.0</version>
            <scope>compile</scope>
        </dependency>

        <dependency>
            <groupId>io.cucumber</groupId>
            <artifactId>cucumber-java</artifactId>
            <version>7.15.0</version>
            <scope>compile</scope>
        </dependency>

        <dependency>
            <groupId>io.cucumber</groupId>
            <artifactId>cucumber-junit</artifactId>
            <version>7.15.0</version>
            <scope>test</scope>
        </dependency>

        <dependency>
            <groupId>junit</groupId>
            <artifactId>junit</artifactId>
            <version>4.13.2</version>
            <scope>test</scope>
        </dependency>
    </dependencies>
</project>
```

Sağ üstte **Load Maven Changes** (veya m harfi) tıkla, bağımlılıklar insin.

### Adım 3: Klasör Yapısını Oluştur

`src/test` klasörü içinde şu klasörleri manuel oluştur:

```
src/test/java/
    ├── Pages/
    ├── Stepdefinitions/
    ├── Runners/
    └── utilities/

src/test/resources/
    └── features/
```

**Nasıl oluşturulur:**
- `src/test/java` → Sağ tık → New → Package
- Package adı: `Pages` (sonra `Stepdefinitions`, `Runners`, `utilities`)
- `src/test/resources` → Sağ tık → New → Directory → `features`

### Adım 4: Dosyaları Oluştur

Şimdi her klasöre dosyalarını ekle:

#### 4.1 - Pages/AftPages.java

`Pages` klasörüne sağ tık → New → Java Class → İsim: `AftPages`

İçeriği yukardaki kod dosyalarından kopyala.

#### 4.2 - Stepdefinitions/AftSteps.java

`Stepdefinitions` klasörüne sağ tık → New → Java Class → İsim: `AftSteps`

#### 4.3 - Runners/Runner.java

`Runners` klasörüne sağ tık → New → Java Class → İsim: `Runner`

#### 4.4 - utilities/Driver.java

`utilities` klasörüne sağ tık → New → Java Class → İsim: `Driver`

#### 4.5 - utilities/ConfigReader.java

`utilities` klasörüne sağ tık → New → Java Class → İsim: `ConfigReader`

#### 4.6 - features/aft.feature

`src/test/resources/features/` klasörüne sağ tık → New → File → İsim: `aft.feature`

#### 4.7 - configuration.properties

**Proje ANA dizinine** (pom.xml'in yanına) → Sağ tık → New → File → İsim: `configuration.properties`

İçeriği:
```properties
browser = chrome
url = http://localhost:8080
adminEmail = hasan.oguz@akgun.com.tr
adminPassword = 144453
```

### Adım 5: Testleri Çalıştır

1. AFT Compact uygulamasının `http://localhost:8080` adresinde çalıştığından emin ol
2. `Runner.java` dosyasına sağ tık → **Run 'Runner'**

---

## ⚙️ Konfigürasyon

### Test Kullanıcısı

`configuration.properties` dosyasında:

```properties
adminEmail = hasan.oguz@akgun.com.tr
adminPassword = 144453
```

### Tag ile Test Çalıştırma

`Runner.java` içinde:

```java
tags = "@aft"          // Tüm testler
tags = "@login"        // Sadece login testleri
tags = "@scenario"     // Sadece scenario testleri
tags = "@diagram"      // Sadece diyagram testi
```

---

## 📊 Test Raporları

Testler çalıştıktan sonra:

- **HTML Rapor:** `target/cucumber-reports.html`
- **JSON Rapor:** `target/cucumber.json`

Raporları görmek için `target/cucumber-reports.html` dosyasına sağ tık → **Open in Browser**

---

## 🐛 Hata Çözümleri

### ChromeDriver bulunamıyor
- WebDriverManager otomatik indirir, internet bağlantını kontrol et

### Element bulunamıyor
- `Driver.java` içinde `implicitlyWait` süresini artır: `Duration.ofSeconds(20)`

### AFT uygulamasına bağlanamıyor
- `http://localhost:8080` adresinde AFT Compact'ın çalıştığından emin ol
- Terminal'de AFT projesini başlat

### Maven bağımlılıkları inmiyor
- IntelliJ sağ üstte Maven sekmesi → Reload All Maven Projects

---

## 📝 Yeni Test Senaryosu Ekleme

1. `aft.feature` dosyasını aç
2. Yeni senaryo ekle:

```gherkin
@aft @yeni
Scenario: Yeni Test
  Given Kullanici admin olarak login olur
  When Yeni sayfaya gider
  Then Basarili mesaj gorulur
```

3. `AftSteps.java` içine yeni step'leri ekle
4. `Runner.java` → Run

---

## 👤 Geliştirici

**Ahmet Hasan Oğuz**  
Test Otomasyon Mühendisi  
Gazi Üniversitesi - Bilgisayar Programcılığı

---

## 📄 Notlar

- Bu proje eğitim amaçlıdır
- AFT Compact uygulaması localhost'ta çalışmalı
- Chrome browser gereklidir
- Java 17+ ve Maven yüklü olmalı

---

**Başarılar! 🚀**
