# `0_giris` Modülü — Örnek Sınav Soruları İndeksi

Bu dizin, `0_giris` modülündeki Java konu anlatımları temel alınarak sınav sorusu hazırlamayı kolaylaştırmak amacıyla oluşturulmuştur.

Her alt dizinde 4 temel soru tarzının tamamından örnekler yer alır:
- **Ekran Çıktısı:** Kodun konsol çıktısını izleme (tracing)
- **Kod Değişikliği:** Belirli bir satır değiştirildiğinde davranış/çıktı farkı
- **Hata Bulma:** Derleme zamanı veya çalışma zamanı hatalarını tespit etme
- **Mantık Hatası:** Derlenip çalışan ancak yanlış sonuç üreten kodları inceleme

> **Çalıştırma Notu:** Dosyalar rakamla başladığı için içeride `public class` yerine paket-özel `class` tanımı kullanılmıştır. Derleme hatası içermeyen soruları doğrudan `java DosyaAdi.java` (JDK 11+) veya `javac DosyaAdi.java` + `java SinifAdi` ile çalıştırabilirsiniz.

---

## Özet Dağılım

| Alt Dizin | Konu | Soru Sayısı |
| :--- | :--- | :---: |
| [`1_java_giris`](./1_java_giris) | Java'ya Giriş, `print`/`println`, `main`, OOP Temelleri | 6 |
| [`3_degisken`](./3_degisken) | Değişkenler, Veri Tipleri, Tür Dönüşümü | 8 |
| [`4_sabitler`](./4_sabitler) | Sabitler (`final`), Literaller, Sayı Tabanları, Kaçış Dizileri | 7 |
| [`5_operatörler`](./5_operatörler) | Aritmetik, Unary, İlişkisel, Mantıksal, Bitwise, Ternary | 9 |
| [`6_string`](./6_string) | `String` Havuzu, Değişmezlik, Metotlar, `==` vs `.equals()` | 9 |
| **Toplam** | **5 Alt Konu** | **39** |

---

## 1. `1_java_giris` (6 Soru)

| # | Dosya | Soru Türü | Odak Kavram |
| :---: | :--- | :--- | :--- |
| 1 | [`1_PrintVePrintlnCikti.java`](./1_java_giris/1_PrintVePrintlnCikti.java) | Ekran Çıktısı | `print` vs `println`, tek/çok satırlı yorumlar |
| 2 | [`2_SinifVeNesneCikti.java`](./1_java_giris/2_SinifVeNesneCikti.java) | Ekran Çıktısı | `class`, `new` ile nesne üretimi ve metot çağrısı |
| 3 | [`3_PrintPrintlnDegisiklik.java`](./1_java_giris/3_PrintPrintlnDegisiklik.java) | Kod Değişikliği | `println` yerine `print` kullanmanın çıktıya etkisi |
| 4 | [`4_MainImzaVeNoktaliVirgulHata.java`](./1_java_giris/4_MainImzaVeNoktaliVirgulHata.java) | Hata Bulma (Derleme) | Büyük/küçük harf (`Main`, `system`), eksik `;` |
| 5 | [`5_StaticMetotErisimHata.java`](./1_java_giris/5_StaticMetotErisimHata.java) | Hata Bulma (Derleme) | `static` `main` içinden `non-static` metoda erişim |
| 6 | [`6_NesneReferansMantikHatasi.java`](./1_java_giris/6_NesneReferansMantikHatasi.java) | Mantık Hatası | İkinci nesne yerine birinci nesnenin alanlarını ezme |

---

## 2. `3_degisken` (8 Soru)

| # | Dosya | Soru Türü | Odak Kavram |
| :---: | :--- | :--- | :--- |
| 1 | [`1_DegiskenVeBirlestirmeCikti.java`](./3_degisken/1_DegiskenVeBirlestirmeCikti.java) | Ekran Çıktısı | `+` ile toplama vs String birleştirme önceliği |
| 2 | [`2_NotOrtalamasiCikti.java`](./3_degisken/2_NotOrtalamasiCikti.java) | Ekran Çıktısı | `double` ağırlıklı ortalama ve `boolean` karşılaştırma |
| 3 | [`3_TamSayiBolmeDegisiklik.java`](./3_degisken/3_TamSayiBolmeDegisiklik.java) | Kod Değişikliği | `pay / payda` vs `(double) pay / payda` |
| 4 | [`4_DegiskenDegerGuncellemeDegisiklik.java`](./3_degisken/4_DegiskenDegerGuncellemeDegisiklik.java) | Kod Değişikliği | Ardışık atama satırlarının yer değiştirmesi |
| 5 | [`5_IlkDegerVeTipUyusmazligiHata.java`](./3_degisken/5_IlkDegerVeTipUyusmazligiHata.java) | Hata Bulma (Derleme) | `float` `f` eksikliği, `char` çift tırnak, uninitialized değişken |
| 6 | [`6_IsimlendirmeVeTekrarTanimHata.java`](./3_degisken/6_IsimlendirmeVeTekrarTanimHata.java) | Hata Bulma (Derleme) | İsimlendirme kuralları, anahtar kelime, `byte` sınırı, tekrar tanım |
| 7 | [`7_TamSayiBolmesiMantikHatasi.java`](./3_degisken/7_TamSayiBolmesiMantikHatasi.java) | Mantık Hatası | Tamsayı bölmesi tuzağı (`(vize + finalNotu) / 2`) |
| 8 | [`8_DegiskenTakasMantikHatasi.java`](./3_degisken/8_DegiskenTakasMantikHatasi.java) | Mantık Hatası | Geçici değişken (`temp`) kullanmadan takas (swap) |

---

## 3. `4_sabitler` (7 Soru)

| # | Dosya | Soru Türü | Odak Kavram |
| :---: | :--- | :--- | :--- |
| 1 | [`1_SayiTabanlariCikti.java`](./4_sabitler/1_SayiTabanlariCikti.java) | Ekran Çıktısı | `0b` (ikilik), `0` (sekizlik), `0x` (onaltılık), alt tire `_` |
| 2 | [`2_KacisDizileriVeBilimselCikti.java`](./4_sabitler/2_KacisDizileriVeBilimselCikti.java) | Ekran Çıktısı | `\n`, `\t`, `\"`, `\\`, `\u0041` ve `1.5e-3` |
| 3 | [`3_FinalVeKdvDegisiklik.java`](./4_sabitler/3_FinalVeKdvDegisiklik.java) | Kod Değişikliği | `final` sabite atama ve `final` kaldırıldığında yeni çıktı |
| 4 | [`4_FinalVeLiteralHata.java`](./4_sabitler/4_FinalVeLiteralHata.java) | Hata Bulma (Derleme) | `final` yeniden atama, `long` `L`, `boolean=1`, `int=null` |
| 5 | [`5_OctalSayiDerlemeHata.java`](./4_sabitler/5_OctalSayiDerlemeHata.java) | Hata Bulma (Derleme) | `09` sekizlik (octal) taban derleme hatası |
| 6 | [`6_OctalSayiMantikHatasi.java`](./4_sabitler/6_OctalSayiMantikHatasi.java) | Mantık Hatası | `012` sekizlik literalinin 12 yerine 10 olarak okunması |
| 7 | [`7_KacisKarakteriDosyaYoluMantikHatasi.java`](./4_sabitler/7_KacisKarakteriDosyaYoluMantikHatasi.java) | Mantık Hatası | Dosya yolunda `\\` yerine `\t` ve `\n` kaçışına düşme |

---

## 4. `5_operatörler` (9 Soru)

| # | Dosya | Soru Türü | Odak Kavram |
| :---: | :--- | :--- | :--- |
| 1 | [`1_PrefixPostfixCikti.java`](./5_operatörler/1_PrefixPostfixCikti.java) | Ekran Çıktısı | `++a * 2 + a++` prefix/postfix izleme |
| 2 | [`2_KisaDevreVeMantiksalCikti.java`](./5_operatörler/2_KisaDevreVeMantiksalCikti.java) | Ekran Çıktısı | `&&` ve `||` kısa devre (short-circuit) davranışı |
| 3 | [`3_BilesikAtamaVeOncelikCikti.java`](./5_operatörler/3_BilesikAtamaVeOncelikCikti.java) | Ekran Çıktısı | `+=`, `/=`, `%=`, işlem önceliği ve ternary (`? :`) |
| 4 | [`4_BitwiseVeKaydirmaCikti.java`](./5_operatörler/4_BitwiseVeKaydirmaCikti.java) | Ekran Çıktısı | `&`, `|`, `^`, `<<`, `>>` bit düzeyinde işlemler |
| 5 | [`5_PrefixPostfixDegisiklik.java`](./5_operatörler/5_PrefixPostfixDegisiklik.java) | Kod Değişikliği | `x++ + 10` yerine `++x + 10` yazılması |
| 6 | [`6_KisaDevreDegisiklik.java`](./5_operatörler/6_KisaDevreDegisiklik.java) | Kod Değişikliği | `&&` yerine kısa devre yapmayan `&` kullanımı |
| 7 | [`7_SifiraBolmeCalismaZamaniHata.java`](./5_operatörler/7_SifiraBolmeCalismaZamaniHata.java) | Hata Bulma (Çalışma Zamanı) | Tamsayıda sıfıra bölme (`ArithmeticException`) |
| 8 | [`8_TernaryVeAtamaHata.java`](./5_operatörler/8_TernaryVeAtamaHata.java) | Hata Bulma (Derleme) | `=` ile `==` karışıklığı, ternary uyumsuz tip hatası |
| 9 | [`9_ArtikYilOncelikMantikHatasi.java`](./5_operatörler/9_ArtikYilOncelikMantikHatasi.java) | Mantık Hatası | Artık yıl koşulunda `&&` ve `||` bağlaç hatası |

---

## 5. `6_string` (9 Soru)

| # | Dosya | Soru Türü | Odak Kavram |
| :---: | :--- | :--- | :--- |
| 1 | [`1_PoolVeEqualsCikti.java`](./6_string/1_PoolVeEqualsCikti.java) | Ekran Çıktısı | String Pool, `new String()`, `==`, `.equals()`, `.equalsIgnoreCase()` |
| 2 | [`2_SubstringVeIndexOfCikti.java`](./6_string/2_SubstringVeIndexOfCikti.java) | Ekran Çıktısı | `length()`, `charAt()`, `substring()`, `indexOf()`, `lastIndexOf()` |
| 3 | [`3_SplitJoinVeBoslukCikti.java`](./6_string/3_SplitJoinVeBoslukCikti.java) | Ekran Çıktısı | `split()`, `String.join()`, `isEmpty()` vs `isBlank()` |
| 4 | [`4_ImmutabilityDegisiklik.java`](./6_string/4_ImmutabilityDegisiklik.java) | Kod Değişikliği | `ad.trim().toUpperCase()` geri atanmazsa vs geri atanırsa |
| 5 | [`5_ReplaceVeBuyukKucukHarfDegisiklik.java`](./6_string/5_ReplaceVeBuyukKucukHarfDegisiklik.java) | Kod Değişikliği | `replace()` harf duyarlılığı ve `toLowerCase()` ekleme |
| 6 | [`6_IndisAsimiCalismaZamaniHata.java`](./6_string/6_IndisAsimiCalismaZamaniHata.java) | Hata Bulma (Çalışma Zamanı) | `charAt(length())` ile `StringIndexOutOfBoundsException` |
| 7 | [`7_NullPointerCalismaZamaniHata.java`](./6_string/7_NullPointerCalismaZamaniHata.java) | Hata Bulma (Çalışma Zamanı) | `null` üzerinde `.equals()` ile `NullPointerException` |
| 8 | [`8_EqualsYerineEsitEsitMantikHatasi.java`](./6_string/8_EqualsYerineEsitEsitMantikHatasi.java) | Mantık Hatası | Şifre kontrolünde `.equals()` yerine `==` kullanma |
| 9 | [`9_ImmutabilityAtamaUnutmaMantikHatasi.java`](./6_string/9_ImmutabilityAtamaUnutmaMantikHatasi.java) | Mantık Hatası | `trim()` ve `toLowerCase()` sonucunu geri atamama |
