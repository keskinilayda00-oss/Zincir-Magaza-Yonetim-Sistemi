import java.util.ArrayList;
import java.util.List;

public class VeriDeposu {
    public static List<Urun> urunler = new ArrayList<>();
    public static List<Sube> subeler = new ArrayList<>();
    public static List<String[]> personeller = new ArrayList<>(); 
    public static List<Object[]> satisKayitlari = new ArrayList<>(); 
    public static List<Object[]> subeStoklari = new ArrayList<>();
    public static double toplamCiro = 0;

    public static void ornekVerileriYukle() {
        // 1. ÜRÜNLER 
        if(urunler.isEmpty()) {
            urunler.add(new Urun(1, "Laptop", 15000, 20));
            urunler.add(new Urun(2, "Akıllı Telefon", 8000, 50));
            urunler.add(new Urun(3, "Kablosuz Kulaklık", 1200, 100));
        }

        // 2. ŞUBELER 
        if(subeler.isEmpty()) {
            subeler.add(new Sube(0, "ANA DEPO (Genel)", "Genel Merkez")); 
            subeler.add(new Sube(1, "Merkez Şube", "İstanbul"));
            subeler.add(new Sube(2, "Kadıköy Şube", "İstanbul"));
            subeler.add(new Sube(3, "Çankaya Şube", "Ankara"));
        }

        // 3. PERSONELLER
        if(personeller.isEmpty()) {
            personeller.add(new String[]{"Abdullah Yılmaz", "Müdür", "Merkez Şube"});
            personeller.add(new String[]{"Ayşe Demir", "Kasiyer", "Kadıköy Şube"});
        }

        // 4. ŞUBE STOKLARI 
        if(subeStoklari.isEmpty()) {

            subeStoklari.add(new Object[]{"Merkez Şube", "Laptop", 10});
            subeStoklari.add(new Object[]{"Merkez Şube", "Akıllı Telefon", 20});
            subeStoklari.add(new Object[]{"Kadıköy Şube", "Laptop", 5});
        }
    }
}