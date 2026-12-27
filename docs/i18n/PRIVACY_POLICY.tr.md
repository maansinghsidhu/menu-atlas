# Gizlilik Politikası — MenuAtlas

**Yürürlük Tarihi:** 27 Aralık 2026  
**Geliştirici:** Northfield Software LTD (Maani Singh)  
**Adres:** 89 Queens Head Road, Birmingham, UK  
**İletişim:** maanindersinghsidhu@gmail.com  
**Çevrimiçi URL:** https://maansinghsidhu.github.io/northfield-software-ltd/privacy-policy.html#menu-atlas

## 1. Çevrimdışı Öncelikli ve Minimum Veri Toplama
MenuAtlas, temel gıda alerjisi güvenliği için %100 çevrimdışı çalışacak şekilde tasarlanmıştır. Alerjen profilleri, taranan yemek analizleri ve kaydedilen restoran günlükleri, Android Room ve DataStore kullanılarak cihazınızda yerel olarak saklanır.

- **Reklam veya Analitik İzleyici Yoktur:** MenuAtlas, üçüncü taraf reklam SDK&apos;ları veya davranışsal izleyiciler içermez.
- **Zorunlu Hesap Yoktur:** Çevrimdışı Şef Kartlarını veya çevrimdışı menü taramalarını kullanmak için asla bir hesap oluşturmanız veya oturum açmanız gerekmez.

## 2. Kamera ve Cihaz İçi OCR
`CAMERA` izni verdiğinizde MenuAtlas, restoran menülerinden metin çıkarmak için CameraX ve cihaz içi ML Kit metin tanıma özelliğini kullanır. Kamera kareleri bellekte işlenir ve çevrimdışı taramalar sırasında harici sunuculara iletilmez veya saklanmaz.

## 3. İsteğe Bağlı Pro Özellikler (Gemini AI ve Bulut Senkronizasyonu)
- **Gemini 2.5 Flash Menü Çözücü (Pro):** Yalnızca *Gemini 2.5 Flash ile Çöz* öğesine açıkça dokunduğunuzda, seçilen menü fotoğrafı veya metni, yemek açıklamalarını ve alerjen bayraklarını döndürmek için TLS üzerinden güvenli bir şekilde Google Firebase AI Logic&apos;e gönderilir.
- **İsteğe Bağlı Bulut Senkronizasyonu:** Yalnızca Ayarlar&apos;da Google Credential Manager ile açıkça oturum açtığınızda alerjen profilleriniz, son taramalarınız ve yemek günlüğünüz özel, kiracı izolasyonlu Cloud Firestore hesabınıza (`users/{uid}/records/...`) senkronize edilir. İstediğiniz zaman oturumu kapatabilir veya senkronize edilen verilerinizi silebilirsiniz.
- **Google Play Faturalandırma:** Abonelikler ve ömür boyu kilit açma işlemleri doğrudan Google Play tarafından gerçekleştirilir. Northfield Software LTD, ödeme kartı bilgilerinizi asla almaz veya saklamaz.

## 4. Veri Dışa Aktarma ve Silme
Profillerinizi temizlenmiş CSV yedeği aracılığıyla dışa aktarabilir veya içe aktarabilir ya da uygulama içindeki günlük girişlerini doğrudan silebilirsiniz. İsteğe bağlı bulut senkronizasyon kayıtlarının silinmesini istemek için `maanindersinghsidhu@gmail.com` adresine başvurun.

## 5. Tıbbi Sorumluluk Reddi
MenuAtlas yardımcı bir iletişim ve menü okuma yardımcısıdır. Şiddetli veya hayati tehlike oluşturan alerjileriniz varsa, yemek yemeden önce malzemeleri her zaman doğrudan restoran mutfak personeli ile doğrulayın.