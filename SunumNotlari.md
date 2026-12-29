# Sunum çalışma notları

## Rubrikteki sorular

### Yeni kayıt hangi indekse yazılıyor?

`kayitSayisi` ilk boş konumu gösterir. Başlangıçta sıfırdır. Kayıt yazıldıktan sonra bir artırılır. Örneğin iki kayıt varsa sonraki indeks 2 olur.

### Dizi dolunca ne oluyor?

`kayitSayisi == adlar.length` koşulu doluluğu kontrol eder. Koşul doğruysa uyarı gösterilir ve diziye yazılmaz.

### Menüye harf girilirse ne oluyor?

Menü seçimi `nextLine()` ile metin olarak okunur. `switch` içinde 1 ile 5 arasındaki seçeneklerden hiçbiriyle eşleşmezse `default` uyarı verir. `while` döngüsü menüyü tekrar gösterir.

### Bulunamadı mesajı neden bir kez yazılıyor?

`bulundu` başlangıçta `false` olur. Arama döngüsünde eşleşme varsa `true` yapılır. Döngü bitince hâlâ `false` ise mesaj bir kez yazılır.

### İki örneğin önemli farkı ne?

A örneği dört paralel dizi kullanır. B örneği oyun bilgilerini `Oyun` nesnelerinde tutar ve işlemleri ayrı metotlara ayırır. Teslimde kendi A sürümünüz ile B sürümünüzün gerçek farklarını anlatın.

## Canlı gösterim sırası

1. Programı açıp boş listeyi gösterin.
2. Bir oyun ekleyip listeleyin.
3. Var olan ve olmayan bir oyunu arayın.
4. Geçersiz menü girdisini ve boş alan kontrolünü gösterin.
5. Durumu güncelleyip programdan çıkın.

Sunum süresi yönergede 5–7 dakika olarak verilir. Kodunuzu açıp ilgili satırları göstererek prova edin.
