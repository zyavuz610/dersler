# 1. Modül: Koşul ve Döngü — Sınav Örnek Soruları İndeksi

Bu dizin, `1_koşul ve döngü` modülündeki 5 alt konu için sınav sorusu hazırlamaya uygun, odaklanmış `.java` örneklerini içerir. Her soru dosyasının üstünde **soru metni**, altında ise **cevap ve adım adım açıklama** yer alır.

Her alt dizinde 4 temel soru türü kapsanmıştır:
- **Ekran Çıktısı**
- **Kod Değişikliği**
- **Hata Bulma (Derleme / Çalışma Zamanı)**
- **Mantık Hatası**

> 💡 **Çalıştırma Notu:** Dosya adları sıralı önek (`1_`, `2_`, ...) ile başladığı için sınıflar paket-özel (`class ...`) tanımlanmıştır. Derleme hatası içermeyen sorular doğrudan `java DosyaAdi.java` komutuyla çalıştırılabilir.

---

## 1. `1_if-else` (8 Soru)

| # | Dosya | Soru Türü | Odak Kavram |
| :-: | :--- | :--- | :--- |
| 1 | [1_KisaDevreVePostfixCikti.java](./1_if-else/1_KisaDevreVePostfixCikti.java) | Ekran Çıktısı | Kısa devre (`&&`, `\|\|`), `b++` vs `++b` |
| 2 | [2_DanglingElseCikti.java](./1_if-else/2_DanglingElseCikti.java) | Ekran Çıktısı | Parantezsiz iç içe `if-else` (Dangling Else) |
| 3 | [3_NotSiralamaMantikHatasi.java](./1_if-else/3_NotSiralamaMantikHatasi.java) | Mantık Hatası | Basamaklı `if - else if` koşul sıralaması |
| 4 | [4_BooleanAtamaVeNoktaliVirgulMantik.java](./1_if-else/4_BooleanAtamaVeNoktaliVirgulMantik.java) | Mantık Hatası | `if (aktif = true)` ve `if (...);` tuzakları |
| 5 | [5_AralikVeKapsamDerlemeHatasi.java](./1_if-else/5_AralikVeKapsamDerlemeHatasi.java) | Hata Bulma (Derleme) | `10 <= x <= 50` yazımı ve değişken kapsamı (scope) |
| 6 | [6_NullStringKisaDevreDegisiklik.java](./1_if-else/6_NullStringKisaDevreDegisiklik.java) | Kod Değişikliği | `&&` vs `&` ve `null` kontrolü sırası (`NullPointerException`) |
| 7 | [7_StringEsitlikVeTernaryDegisiklik.java](./1_if-else/7_StringEsitlikVeTernaryDegisiklik.java) | Kod Değişikliği | `String` karşılaştırmada `==` vs `.equals()` ve ternary |
| 8 | [8_BiletIndirimKademesiCikti.java](./1_if-else/8_BiletIndirimKademesiCikti.java) | Ekran Çıktısı | `&&` ve `\|\|` operatör önceliği ile kademeli karar |

---

## 2. `2_switch-case` (7 Soru)

| # | Dosya | Soru Türü | Odak Kavram |
| :-: | :--- | :--- | :--- |
| 1 | [1_FallThroughCikti.java](./2_switch-case/1_FallThroughCikti.java) | Ekran Çıktısı | `break` eksikliğinde fall-through (aşağı düşme) |
| 2 | [2_DefaultKonumDegisiklik.java](./2_switch-case/2_DefaultKonumDegisiklik.java) | Kod Değişikliği | En başta yazılan `default` bloğu ve `break` etkisi |
| 3 | [3_ModernSwitchYieldCikti.java](./2_switch-case/3_ModernSwitchYieldCikti.java) | Ekran Çıktısı | Java 14+ ok (`->`), çoklu etiket ve `yield` |
| 4 | [4_DesteklenmeyenTipVeSabitHatasi.java](./2_switch-case/4_DesteklenmeyenTipVeSabitHatasi.java) | Hata Bulma (Derleme) | `double` ile `switch`, sabit olmayan `case`, duplicate `case` |
| 5 | [5_NullStringCalismaZamaniHatasi.java](./2_switch-case/5_NullStringCalismaZamaniHatasi.java) | Hata Bulma (Çalışma Zamanı) | `null` olan `String` üzerinde `switch` (`NullPointerException`) |
| 6 | [6_KapsamVeSyntaxKaristirmaHatasi.java](./2_switch-case/6_KapsamVeSyntaxKaristirmaHatasi.java) | Hata Bulma (Derleme) | `case` arası değişken kapsam çakışması, `->` ve `:` karışımı |
| 7 | [7_HesapMakinesiBreakMantikHatasi.java](./2_switch-case/7_HesapMakinesiBreakMantikHatasi.java) | Mantık Hatası | Hesap makinesinde unutulan `break` yüzünden sonucun ezilmesi |

---

## 3. `3_for` (8 Soru)

| # | Dosya | Soru Türü | Odak Kavram |
| :-: | :--- | :--- | :--- |
| 1 | [1_IcIceForContinueBreakCikti.java](./3_for/1_IcIceForContinueBreakCikti.java) | Ekran Çıktısı | İç içe `for` içinde `continue` ve etiketsiz `break` |
| 2 | [2_EtiketliBreakDegisiklik.java](./3_for/2_EtiketliBreakDegisiklik.java) | Kod Değişikliği | `break disDongu;` vs normal `break;` farkı |
| 3 | [3_CiftYonluSayacCikti.java](./3_for/3_CiftYonluSayacCikti.java) | Ekran Çıktısı | Çoklu değişkenli ve çift yönlü `for` sayacı |
| 4 | [4_NoktaliVirgulVeScopeHatasi.java](./3_for/4_NoktaliVirgulVeScopeHatasi.java) | Hata Bulma (Derleme) | `for (...);` noktalı virgül ve sayaç kapsamı (scope) |
| 5 | [5_OffByOneCalismaZamaniHatasi.java](./3_for/5_OffByOneCalismaZamaniHatasi.java) | Hata Bulma (Çalışma Zamanı) | `i <= dizi.length` (`ArrayIndexOutOfBoundsException`) |
| 6 | [6_SonsuzDonguVeGovdeSayacMantik.java](./3_for/6_SonsuzDonguVeGovdeSayacMantik.java) | Mantık Hatası | Gövdede fazladan `i++` ve ters yönlü sayaçla sonsuz döngü |
| 7 | [7_FaktoriyelVeForEachMantikHatasi.java](./3_for/7_FaktoriyelVeForEachMantikHatasi.java) | Mantık Hatası | `faktoriyel = 0` başlatma ve `for-each` ile dizi değiştirme |
| 8 | [8_UcgenDeseniDegisiklik.java](./3_for/8_UcgenDeseniDegisiklik.java) | Kod Değişikliği | İç içe `for` ile dik üçgen / ters üçgen dönüşümü |

---

## 4. `4_while` (7 Soru)

| # | Dosya | Soru Türü | Odak Kavram |
| :-: | :--- | :--- | :--- |
| 1 | [1_BasamakToplamiVeTersCikti.java](./4_while/1_BasamakToplamiVeTersCikti.java) | Ekran Çıktısı | `% 10` ve `/= 10` ile basamak toplamı ve ters sayı |
| 2 | [2_ContinueSayacMantikHatasi.java](./4_while/2_ContinueSayacMantikHatasi.java) | Mantık Hatası | `while` içinde `continue` öncesi sayaç güncellemesini unutma |
| 3 | [3_NoktaliVirgulVeGuncellemeMantik.java](./4_while/3_NoktaliVirgulVeGuncellemeMantik.java) | Mantık Hatası | `while (kosul);` boş gövde ile sonsuz döngü |
| 4 | [4_OklidEbobCikti.java](./4_while/4_OklidEbobCikti.java) | Ekran Çıktısı | Öklid algoritması ile adım adım EBOB hesabı |
| 5 | [5_CollatzAdimDegisiklik.java](./4_while/5_CollatzAdimDegisiklik.java) | Kod Değişikliği | Collatz (3n+1) başlangıç değeri ve sonlanma koşulu değişikliği |
| 6 | [6_WhileKosulVeBaslatmaDerlemeHatasi.java](./4_while/6_WhileKosulVeBaslatmaDerlemeHatasi.java) | Hata Bulma (Derleme) | `while (1)` int koşulu ve başlatılmamış yerel değişken |
| 7 | [7_GuncellemeSirasiDegisiklik.java](./4_while/7_GuncellemeSirasiDegisiklik.java) | Kod Değişikliği | `sayac++` satırının yazdırma öncesi/sonrası etkisi |

---

## 5. `5_do-while` (6 Soru)

| # | Dosya | Soru Türü | Odak Kavram |
| :-: | :--- | :--- | :--- |
| 1 | [1_KosulBastanYanlisCikti.java](./5_do-while/1_KosulBastanYanlisCikti.java) | Ekran Çıktısı | Başlangıçta `false` olan koşulda 1 kez çalışma |
| 2 | [2_ContinueVeBreakCikti.java](./5_do-while/2_ContinueVeBreakCikti.java) | Ekran Çıktısı | `do-while` içinde `continue` ve `break` akışı |
| 3 | [3_ScopeVeNoktaliVirgulDerlemeHatasi.java](./5_do-while/3_ScopeVeNoktaliVirgulDerlemeHatasi.java) | Hata Bulma (Derleme) | `do` bloğu içi değişken kapsamı ve eksik `;` |
| 4 | [4_TersKosulMantikHatasi.java](./5_do-while/4_TersKosulMantikHatasi.java) | Mantık Hatası | Devam şartı yerine çıkış şartı yazma (`==` vs `!=`) |
| 5 | [5_WhileDonusumDegisiklik.java](./5_do-while/5_WhileDonusumDegisiklik.java) | Kod Değişikliği | Başlangıç değeri ve `do-while` -> `while` dönüşümü |
| 6 | [6_PinHakSayaciMantikHatasi.java](./5_do-while/6_PinHakSayaciMantikHatasi.java) | Mantık Hatası | 3 haklı PIN kontrolünde `\|\|` yerine `&&` gereksinimi |

---

**Toplam:** 5 alt dizin, **36 adet** sınav sorusu dosyası.
