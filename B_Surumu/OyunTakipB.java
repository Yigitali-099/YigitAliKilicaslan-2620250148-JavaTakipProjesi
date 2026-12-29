import java.util.Scanner;
import java.util.NoSuchElementException;

public class OyunTakipB {
    static class Oyun {
        String ad, platform, tur, durum;

        Oyun(String ad, String platform, String tur, String durum) {
            this.ad = ad;
            this.platform = platform;
            this.tur = tur;
            this.durum = durum;
        }

        String bilgi() { return ad + " | " + platform + " | " + tur + " | " + durum; }
    }

    static final Oyun[] oyunlar = new Oyun[50];
    static int sayi = 0;
    static final Scanner giris = new Scanner(System.in);

    static String oku(String soru) {
        System.out.print(soru);
        return giris.nextLine().trim();
    }

    static boolean gecerliDurum(String durum) {
        return durum.equalsIgnoreCase("Oynanacak") || durum.equalsIgnoreCase("Oynanıyor")
                || durum.equalsIgnoreCase("Bitirildi");
    }

    static void ekle() {
        if (sayi >= oyunlar.length) {
            System.out.println("Dizi dolu.");
            return;
        }
        String ad = oku("Oyun adı: ");
        String platform = oku("Platform: ");
        String tur = oku("Tür: ");
        String durum = oku("Durum (Oynanacak/Oynanıyor/Bitirildi): ");
        if (ad.isEmpty() || platform.isEmpty() || tur.isEmpty() || !gecerliDurum(durum)) {
            System.out.println("Boş alan veya geçersiz durum. Kayıt eklenmedi.");
            return;
        }
        oyunlar[sayi++] = new Oyun(ad, platform, tur, durum);
        System.out.println("Oyun eklendi.");
    }

    static void yaz(int i) { System.out.println((i + 1) + ". " + oyunlar[i].bilgi()); }

    static void listele() {
        if (sayi == 0) {
            System.out.println("Henüz oyun yok.");
            return;
        }
        for (int i = 0; i < sayi; i++) yaz(i);
    }

    static boolean kismiEslesir(String ad, String aranan) {
        for (int i = 0; i <= ad.length() - aranan.length(); i++) {
            if (ad.regionMatches(true, i, aranan, 0, aranan.length())) return true;
        }
        return false;
    }

    static void ara() {
        String aranan = oku("Aranacak oyun adı: ");
        if (aranan.isEmpty()) {
            System.out.println("Arama boş olamaz.");
            return;
        }
        boolean bulundu = false;
        for (int i = 0; i < sayi; i++) {
            if (kismiEslesir(oyunlar[i].ad, aranan)) {
                yaz(i);
                bulundu = true;
            }
        }
        if (!bulundu) System.out.println("Oyun bulunamadı.");
    }

    static void guncelle() {
        if (sayi == 0) {
            System.out.println("Henüz oyun yok.");
            return;
        }
        listele();
        int numara;
        try {
            numara = Integer.parseInt(oku("Oyun numarası: "));
        } catch (NumberFormatException e) {
            System.out.println("Geçersiz numara.");
            return;
        }
        if (numara < 1 || numara > sayi) {
            System.out.println("Geçersiz numara.");
            return;
        }
        String durum = oku("Yeni durum (Oynanacak/Oynanıyor/Bitirildi): ");
        if (!gecerliDurum(durum)) {
            System.out.println("Geçersiz durum.");
            return;
        }
        oyunlar[numara - 1].durum = durum;
        System.out.println("Durum güncellendi.");
    }

    public static void main(String[] args) {
        boolean devam = true;
        try {
            while (devam) {
                System.out.println("\n1. Oyun ekle\n2. Listele\n3. Ada göre ara\n4. Durumu güncelle\n5. Çıkış");
                switch (oku("Seçim: ")) {
                    case "1": ekle(); break;
                    case "2": listele(); break;
                    case "3": ara(); break;
                    case "4": guncelle(); break;
                    case "5": devam = false; System.out.println("Görüşürüz."); break;
                    default: System.out.println("Geçersiz menü seçimi.");
                }
            }
        } catch (NoSuchElementException e) {
            System.out.println("\nGirdi sona erdi. Program kapatıldı.");
        } finally {
            giris.close();
        }
    }
}
