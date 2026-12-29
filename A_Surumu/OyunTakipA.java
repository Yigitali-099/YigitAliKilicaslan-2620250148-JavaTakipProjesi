import java.util.Scanner;

// AI ile hazırlanmış çalışma örneği. Teslimde A sürümünü öğrenci yazmalıdır.
public class OyunTakipA {
    public static void main(String[] args) {
        Scanner giris = new Scanner(System.in);
        String[] adlar = new String[50];
        String[] platformlar = new String[50];
        String[] turler = new String[50];
        String[] durumlar = new String[50];
        int kayitSayisi = 0;
        boolean devam = true;

        while (devam) {
            System.out.println("\n1. Oyun ekle\n2. Listele\n3. Ada göre ara\n4. Durumu güncelle\n5. Çıkış");
            System.out.print("Seçim: ");
            String secim = giris.nextLine().trim();
            switch (secim) {
                case "1":
                    if (kayitSayisi == adlar.length) {
                        System.out.println("Dizi dolu.");
                    } else {
                        System.out.print("Oyun adı: ");
                        String ad = giris.nextLine().trim();
                        System.out.print("Platform: ");
                        String platform = giris.nextLine().trim();
                        System.out.print("Tür: ");
                        String tur = giris.nextLine().trim();
                        System.out.print("Durum (Oynanacak/Oynanıyor/Bitirildi): ");
                        String durum = giris.nextLine().trim();
                        if (ad.isEmpty() || platform.isEmpty() || tur.isEmpty()
                                || !(durum.equalsIgnoreCase("Oynanacak") || durum.equalsIgnoreCase("Oynanıyor") || durum.equalsIgnoreCase("Bitirildi"))) {
                            System.out.println("Boş alan veya geçersiz durum. Kayıt eklenmedi.");
                        } else {
                            adlar[kayitSayisi] = ad;
                            platformlar[kayitSayisi] = platform;
                            turler[kayitSayisi] = tur;
                            durumlar[kayitSayisi] = durum;
                            kayitSayisi++;
                            System.out.println("Oyun eklendi.");
                        }
                    }
                    break;
                case "2":
                    if (kayitSayisi == 0) System.out.println("Henüz oyun yok.");
                    for (int i = 0; i < kayitSayisi; i++) {
                        System.out.println((i + 1) + ". " + adlar[i] + " | " + platformlar[i] + " | " + turler[i] + " | " + durumlar[i]);
                    }
                    break;
                case "3":
                    System.out.print("Aranacak oyun adı: ");
                    String aranan = giris.nextLine().trim();
                    if (aranan.isEmpty()) {
                        System.out.println("Arama boş olamaz.");
                        break;
                    }
                    boolean bulundu = false;
                    for (int i = 0; i < kayitSayisi; i++) {
                        if (adlar[i].equalsIgnoreCase(aranan)) {
                            System.out.println((i + 1) + ". " + adlar[i] + " | " + platformlar[i] + " | " + turler[i] + " | " + durumlar[i]);
                            bulundu = true;
                        }
                    }
                    if (!bulundu) System.out.println("Oyun bulunamadı.");
                    break;
                case "4":
                    if (kayitSayisi == 0) {
                        System.out.println("Henüz oyun yok.");
                        break;
                    }
                    for (int i = 0; i < kayitSayisi; i++) System.out.println((i + 1) + ". " + adlar[i]);
                    System.out.print("Oyun numarası: ");
                    String numaraMetni = giris.nextLine().trim();
                    int numara;
                    try {
                        numara = Integer.parseInt(numaraMetni);
                    } catch (NumberFormatException e) {
                        System.out.println("Geçersiz numara.");
                        break;
                    }
                    if (numara < 1 || numara > kayitSayisi) {
                        System.out.println("Geçersiz numara.");
                        break;
                    }
                    System.out.print("Yeni durum (Oynanacak/Oynanıyor/Bitirildi): ");
                    String yeniDurum = giris.nextLine().trim();
                    if (yeniDurum.equalsIgnoreCase("Oynanacak") || yeniDurum.equalsIgnoreCase("Oynanıyor") || yeniDurum.equalsIgnoreCase("Bitirildi")) {
                        durumlar[numara - 1] = yeniDurum;
                        System.out.println("Durum güncellendi.");
                    } else System.out.println("Geçersiz durum.");
                    break;
                case "5":
                    devam = false;
                    System.out.println("Görüşürüz.");
                    break;
                default:
                    System.out.println("Geçersiz menü seçimi.");
            }
        }
        giris.close();
    }
}
