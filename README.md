# Zincir Mağaza Yönetim Sistemi (Java GUI)

**Nesne Yönelimli Programlama (OOP)** prensipleri uygulanarak geliştirilen; çok şubeli perakende mağazalarının ürün, stok, personel, satış ve şubeler arası transfer süreçlerini yöneten **Java Swing** tabanlı masaüstü yönetim uygulamasıdır.

## 🚀 Öne Çıkan Modüller

* **Ana Kontrol Paneli (`AnaEkran.java`):** Uygulamanın başlangıç noktası ve tüm yönetim modülleri arasında geçiş sağlayan merkezi grafik arayüz (GUI).
* **Şube ve Ürün Yönetimi (`Sube.java`, `Urun.java`, `SubePaneli.java`, `UrunPaneli.java`):** Şube tanımlama, ürün kataloğu oluşturma ve stok takibi işlemleri.
* **Şubeler Arası Transfer (`TransferPaneli.java`):** Mağaza şubeleri arasındaki ürün sevkiyat ve stok aktarım yönetimi.
* **Satış ve Raporlama (`SatisPaneli.java`, `RaporPaneli.java`):** Günlük satış kayıtlarının oluşturulması ve genel durum raporlarının görüntülenmesi.
* **Personel Yönetimi (`Personel.java`, `PersonelPaneli.java`):** Şube bazlı çalışan kayıtları ve görev yönetimi.
* **Merkezi Veri Katmanı (`VeriDeposu.java`):** Uygulama genelindeki nesne koleksiyonlarını yöneten bellek içi veri saklama yapısı.

## 🛠️ Kullanılan Teknolojiler

* **Programlama Dili:** Java (JDK)
* **Arayüz Kütüphanesi:** Java Swing / AWT
* **Mimari Yaklaşım:** Nesne Yönelimli Programlama (OOP)

## 📂 Proje Yapısı

* `AnaEkran.java` — Uygulamanın başlangıç noktası ve ana menü arayüzü
* `Urun.java`, `Sube.java`, `Personel.java` — Temel nesne yönelimli (OOP) varlık modelleri
* `UrunPaneli.java`, `SubePaneli.java`, `PersonelPaneli.java` — CRUD yönetim ekranları
* `SatisPaneli.java`, `TransferPaneli.java`, `RaporPaneli.java` — İşlem ve raporlama panelleri
* `VeriDeposu.java` — Uygulama içi veri saklama ve yönetim katmanı

## ▶️ Çalıştırma

1. Proje dizininde terminali açın ve Java dosyalarını derleyin:
   ```bash
   javac *.java
