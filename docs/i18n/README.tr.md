# MenuAtlas — Yemek Dekoderi &amp; Şiddetli Alerjen Atlası

**Yabancı restoran menülerini çözün, gizli mutfak alerjenlerini tespit edin ve şefinize sunabileceğiniz yerel dilde acil durum kartlarını anında gösterin — %100 çevrimdışı.**

MenuAtlas (`com.northfield.menuatlas`), çölyak hastalığı veya şiddetli gıda alerjileri olan uluslararası gezginler, aileler ve yemek severler için **Northfield Software LTD** tarafından geliştirilmiştir. Kritik güvenlik uyarılarını ücretli duvarların arkasında saklayan tarayıcıların aksine MenuAtlas; 14 ana alerjen uyarısının tümünü, gizli baz tespitini ve 26 dilde Şef Kartlarını **%100 ücretsiz ve çevrimdışı** tutar.

## Temel Özellikler

- **Flip-to-Chef Tam Ekran Yerel Alerjen Kartı**: Gezgin İngilizce özeti ile 26 dilde (`ja`, `es`, `fr`, `it`, `de`, `pt`, `zh`, `ko`, `th`, `vi`, `hi`, `id`, `tr`, `ar` vb.) yüksek kontrastlı Mutfak Uyarısı arasında 3 boyutlu geçiş yapabilen interaktif Compose `Canvas` kartı.
- **Çevrimdışı CameraX + ML Kit Çoklu Komut Dosyası OCR Tarayıcı**: Latin, Japonca, Korece, Çince veya Devanagari komut dosyalarındaki kağıt menüleri tarayın veya 14 ana alerjeni işaretlemek için yemek metnini yapıştırın.
- **Ana Ekran Glance Acil Durum Widget&apos;ı ve Uygulama Kısayolu**: Tam ekran Şef Kartınızı ana ekranınızdan tek dokunuşla başlatın.
- **MenuAtlas Pro (Google Play Billing v8 ile İsteğe Bağlı Yükseltme)**:
  - Pişirme yöntemlerini, lezzet profillerini ve gizli riskleri açıklayan çok modlu **Gemini 2.5 Flash** menü fotoğrafı çözücü.
  - Çoklu gezgin **Birleştirilmiş Grup Alerjen Matrisi** ve refakatçi profilleri.
  - Yazdırılabilir cüzdan boyutunda **PDF Seyahat Alerjen Kartı Paketi** ve temizlenmiş CSV yedeği.
  - Google ile Oturum Açma ve Cloud Firestore aracılığıyla isteğe bağlı şifreli çoklu cihaz bulut senkronizasyonu.

## Gizlilik ve Açık Mimari

- Sıfır reklam, sıfır üçüncü taraf reklam izleyicisi, sıfır zorunlu kayıt duvarı.
- Temel OCR, alerjen analizi, Room veritabanı ve 26 dilde deyimler kitaplığı çevrimdışı çalışır.
- Tüm detaylar için [PRIVACY_POLICY.md](PRIVACY_POLICY.md) dosyasını okuyun.

## Kaynaktan Oluşturma

```bash
./gradlew spotlessCheck detekt lintDebug testDebugUnitTest
./gradlew assembleDebug
```