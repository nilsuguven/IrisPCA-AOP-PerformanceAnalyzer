# Iris PCA – AOP Performance Analyzer

## Proje Hakkında

Bu proje, Iris veri seti üzerinde Temel Bileşen Analizi (PCA) uygulayarak dört özellikli veriyi iki temel bileşene indirger. Spring Boot ve Aspect-Oriented Programming (AOP) kullanılarak analiz adımları ayrıca loglama, performans ölçümü, doğrulama ve hata yönetimi açısından izlenir.

Projenin amacı PCA algoritmasını uygulamak ve AOP yaklaşımının yazılım içerisindeki ortak işlemleri nasıl yönettiğini göstermektir.

## Kullanılan Teknolojiler

- Java 21
- Spring Boot 3.5.0
- Spring AOP
- Maven
- Apache Commons Math 3.6.1
- JFreeChart 1.5.5
- JUnit 5

## Kullanılan Veri Seti

Projede 150 kayıttan oluşan Iris veri seti kullanılmıştır. Her kayıt dört sayısal özellik içerir:

- Sepal Length
- Sepal Width
- Petal Length
- Petal Width

Veri seti `src/main/resources/dataset/iris.csv` konumunda bulunmaktadır.

Kaynak: UCI Machine Learning Repository – Iris Data Set  
https://archive.ics.uci.edu/ml/machine-learning-databases/iris/iris.data

## PCA İşlem Adımları

1. Iris veri setinin CSV dosyasından yüklenmesi
2. Verilerin standartlaştırılması
3. Kovaryans matrisinin hesaplanması
4. Özdeğer ve özvektörlerin hesaplanması
5. Verilerin ilk iki temel bileşene indirgenmesi
6. Sonuçların saçılım grafiği olarak görselleştirilmesi

## AOP Bileşenleri

Projede aşağıdaki aspect sınıfları kullanılmıştır:

- **LoggingAspect:** Metotların başlangıç, başarı ve hata durumlarını kaydeder.
- **PerformanceAspect:** Metotların çalışma sürelerini ölçer.
- **ValidationAspect:** Standardizasyon öncesinde veri listesini kontrol eder.
- **ExceptionHandlingAspect:** Metotlarda oluşan hataları yakalar, kaydeder ve yeniden fırlatır.

Bu yapı sayesinde temel analiz kodu ile ortak yazılım işlemleri birbirinden ayrılmıştır.

## Proje Sonuçları

Uygulamanın başarılı çalıştırılmasında elde edilen sonuçlar:

| Sonuç | Değer |
|---|---:|
| Veri kayıt sayısı | 150 |
| Başlangıç özellik sayısı | 4 |
| Temel bileşen sayısı | 2 |
| Birinci özdeğer | 2.9108 |
| İkinci özdeğer | 0.9212 |
| İlk iki bileşenin açıkladığı varyans | %95.80 |

İlk iki temel bileşen, verideki toplam varyansın %95.80'ini açıklamaktadır.

## Performans Ölçümü

Örnek çalıştırmada elde edilen süreler:

| Metot | Süre |
|---|---:|
| loadData | 1.2182 ms |
| standardize | 0.1830 ms |
| calculate | 0.0459 ms |
| reduceToTwoDimensions | 9.0323 ms |
| saveScatterPlot | 352.1375 ms |
| runAnalysis | 363.4508 ms |

Çalışma süreleri bilgisayarın ve çalıştırma koşullarının durumuna göre değişebilir. `runAnalysis` süresi, analiz akışının tamamını kapsar; alt metot süreleriyle toplanmamalıdır.

## Projeyi Çalıştırma

Java 21 ve Maven kurulu olmalıdır.

Projeyi çalıştırmak için:

```bash
mvn spring-boot:run
```

Testleri çalıştırmak için:

```bash
mvn test
```

Uygulama tamamlandığında PCA grafiği proje ana dizininde `pca-result.png` adıyla oluşturulur.

## Proje Yapısı

```text
src
├── main
│   ├── java
│   │   └── org.example
│   │       ├── aspect
│   │       ├── data
│   │       ├── metrics
│   │       ├── pca
│   │       ├── preprocessing
│   │       ├── service
│   │       ├── visualization
│   │       └── Main.java
│   └── resources
│       └── dataset
│           └── iris.csv
└── test
    └── java
        └── org.example
            └── ExceptionHandlingTest.java
```

## Test

`ExceptionHandlingTest` sınıfında boş veri listesi gönderildiğinde `IllegalArgumentException` oluşması beklenir. Test, hata yönetimi davranışını kontrol etmek amacıyla hazırlanmıştır.