# B sürümü geliştirme oturumu

Kullanıcı projenin tamamlanmasını istedi. Aşağıdaki üç teknik promptu Codex asistanı bu istek üzerine hazırladı ve sırayla uyguladı. Bunlar kullanıcının ayrı ayrı gönderdiği mesajlar değildir.

## 1. İlk sürüm

Java ile oyun koleksiyonu takip konsol uygulaması oluştur. Oyun adı, platform, tür ve oynama durumunu en fazla 50 kayıt alan standart bir dizide tut. Menüde ekleme, listeleme, ada göre arama, durum güncelleme ve çıkış bulunsun. Karar yapıları ve döngüler kullan. Boş alanları ve geçersiz menü girişlerini kontrol et. Dosya veya koleksiyon sınıfı kullanma.

İlk sürüm derlendi. Oyun adı girildikten sonra girdi bittiğinde `NoSuchElementException` oluştu ve çıkış kodu 1 oldu. `asama1-girdi-biter.txt` çıktısında görülüyor.

## 2. Hata düzeltme

İlk sürümde ekleme sırasında girdi sona erince `NoSuchElementException` oluşuyor. Programın hata izi yerine açıklayıcı bir mesajla düzgün kapanmasını sağla. Menü ve kayıt işlemlerini koru. Aynı girdiyi yeniden dene.

İkinci sürüm aynı girdide kapanış mesajı verdi ve çıkış kodu 0 oldu. `asama2-girdi-biter.txt` bu sonucu içerir. `Portal` kaydı varken `Port` araması hâlâ sonuç vermedi.

## 3. Arama iyileştirmesi

Ada göre aramayı kısmi eşleşmeyi destekleyecek şekilde güncelle. Büyük ve küçük harf farkını gözetme. Portal kaydı için Port aramasını önce ve sonra çalıştır. Menü ve diğer işlemleri koru.

Üçüncü sürümde `Port` araması `Portal` kaydını buldu. `asama2-kismi-arama.txt` ve `asama3-kismi-arama.txt` aynı girdinin önceki ve sonraki çıktılarıdır. Son sürüm tekrar derlendi ve temel senaryolardan geçirildi.
