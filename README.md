# Oyun Koleksiyonu ve Oynama Durumu Takip Uygulaması

Java konsol uygulaması oyun adı, platform, tür ve oynama durumunu bellekte tutar. En fazla 50 kayıt alınır. A örneği oyun adında tam eşleşme, B örneği kısmi eşleşme arar. Durumlar Oynanacak, Oynanıyor ve Bitirildi seçenekleridir. Program kapanınca kayıtlar silinir.

## Çalışmanın kaynağı

Bu klasördeki iki Java örneğini de yapay zekâ hazırladı. `A_Surumu` dosyası öğrenme örneğidir. Yönerge, teslim edilecek A sürümünün öğrencinin kendi çalışması olmasını istiyor. B sürümünün üç aşamalı geliştirme günlüğü ve önceki ve sonraki çıktıları dosyalara eklendi. Promptları Codex asistanı kullanıcı isteği üzerine hazırlayıp uyguladı.

## Çalıştırma

JDK 21 veya daha yeni bir JDK ile proje klasöründe terminal açın. PowerShell komutları

```powershell
cd A_Surumu
javac -encoding UTF-8 OyunTakipA.java
java OyunTakipA
cd ..
cd B_Surumu
javac -encoding UTF-8 OyunTakipB.java
java OyunTakipB
cd ..
```

Menüde 1 ekler, 2 listeler, 3 ada göre arar, 4 durumu günceller, 5 çıkar.

## Akış şeması

![Ana menü ve oyun ekleme akışı](gorseller/akis-semasi.png)

## A örneğindeki ekleme mantığı

`OyunTakipA.java` içinde `case "1"` önce `kayitSayisi` ile dizinin uzunluğunu karşılaştırır. Yer varsa `Scanner` üzerinden dört alan alınır. `if` boş alanları ve geçersiz durumu kontrol eder. Geçerli bilgiler dört dizide aynı indekse yazılır. Sayaç artırılınca program menüye döner. Teslim raporunda bu açıklamayı öğrencinin kendi yazdığı A koduna göre güncellemesi gerekir.

## B sürümü ve prompt günlüğü

Bu örnek Codex ile bu sohbet içinde üretildi. `B_Surumu/PromptCalismasi.md` üç promptun tam metnini ve sonuçlarını açıklar. Asistan önce ilk sürümü oluşturdu, ardından gözlenen girdi sonu hatasını düzeltti ve kısmi arama ekledi. Öncesi ve sonrası konsol çıktıları `gorseller` klasöründedir. Promptlar asistan tarafından hazırlandı. Öğrencinin kendi yazdığı ayrı promptlar gerekiyorsa bu kayıtlar o koşulu karşılamaz.

## Test sonuçları

İki örnek UTF-8 ile derlendi. Aşağıdaki sekiz senaryo iki programa aynı girdilerle uygulandı. Otomatik kontrol beklenen mesajları, bazı mesajların sayısını ve çıkış kodunu denetledi. Dolu dizi senaryosunda 50 ekleme ve bir ekleme denemesi yapıldı. Sonuçlar `gorseller/test-sonuclari.txt` dosyasındadır.

| Senaryo | Beklenen | A örneği | B örneği |
| --- | --- | --- | --- |
| Boş liste | Kayıt yok mesajı | Geçti | Geçti |
| Boş oyun adı | Kayıt eklenmez | Geçti | Geçti |
| Geçerli kayıt ve liste | Oyun listede görünür | Geçti | Geçti |
| Var ve yok araması | Eşleşme ve bulunamadı mesajı | Geçti | Geçti |
| 9 ve abc menü seçimi | Uyarı ve menüye dönüş | Geçti | Geçti |
| 50 kayıt sonrası ekleme | Dizi dolu mesajı | Geçti | Geçti |
| Çıkış | Program sonlanır | Geçti | Geçti |
| Durum güncelleme | Yeni durum listede görünür | Geçti | Geçti |

## Karşılaştırma

1. A örneğinde dört paralel dizi vardır. B örneğinde tek `Oyun[]` dizisi her oyunun alanlarını bir nesnede tutar.
2. A örneğinde menü işlemleri `switch` içinde yer alır. B örneğinde `ekle`, `listele`, `ara` ve `guncelle` metotları kullanılır. B örneğinde ayrı metotlar işlemleri bulmayı kolaylaştırır.
3. A örneği tam ad arar. B örneği adın bir bölümünü de bulur. B örneği girdi sona erdiğinde programı düzgün kapatır.

Her iki örnek de aynı temel işlemleri sağlar. Kendi A sürümünüzü yazdıktan sonra test tablosunu ve karşılaştırmayı o sürüme göre yeniden doldurun.

## Sunum hazırlığı

`sunum/OyunKoleksiyonu.pptx` sekiz slayt içerir. `SunumNotlari.md` içinde rubrikteki soruların açıklamaları bulunur. Sunumda kendi kodunuzdaki ilgili satırları göstererek açıklayın.

## Teslim durumu

- Kod örnekleri derlendi ve temel senaryoları geçti.
- Teslim edilecek A sürümünün öğrenci tarafından bağımsız yazılması ve test tablosunun o sürüme göre yenilenmesi gerekiyor.
- B için asistanın hazırladığı üç prompt ve uygulama çıktıları kaydedildi. Öğretim elemanı öğrencinin bizzat gönderdiği promptları istiyorsa bu kayıtların ayrıca tamamlanması gerekir.
- Depo henüz yayımlanmadı. Yönergede istenen ad ve öğrenci numarasıyla depo oluşturulup ders sistemine bağlantı gönderilmeli.
