# İşletim Sistemleri Dersi: Python ile İş Parçacığı (Thread) ve Senkronizasyon Rehberi

Bu ders notu, İşletim Sistemleri dersi kapsamında **çoklu iş parçacığı (*multithreading*)**, **paylaşılan bellek (*shared memory*)**, **yarış durumu (*race condition*)** ve **senkronizasyon mekanizmaları** konularını 5 aşamalı Python örneği üzerinden adım adım anlatmak üzere hazırlanmıştır.

## Dersin Öğrenme Hedefleri

- İş parçacığı (*thread*) kavramını süreçten (*process*) ayırt etmek ve bellek paylaşımını kavramak.
- Python `threading` modülü ile thread oluşturma, parametre geçirme ve yaşam döngüsünü (`start`, `join`) yönetmek.
- Dinamik sayıda thread üretirken eşzamanlı yürütmeyi bozmadan senkronizasyon noktalarını kurgulamak.
- Paylaşılan global verilerde yarış durumunun (*race condition*) nasıl ortaya çıktığını gözlemlemek.
- `Lock`, `RLock`, `Semaphore` ve `Condition` mekanizmalarını kullanarak kritik bölge (*critical section*) problemini çözmek.

---

## 1. Örnek: Temel Thread Kullanımı (3 Ayrı Fonksiyon ve 3 Ayrı Değişken)

**Dosya:** `01_uc_thread_ayri_fonksiyon.py`

### İşletim Sistemi Bağlamı

Aynı süreç (*process*) içinde oluşturulan thread'ler kod, veri ve açık dosya kaynaklarını paylaşırken her birinin kendi yığını (*stack*) ve program sayacı (*program counter*) bulunur. Bu ilk örnekte, karmaşıklığı en aza indirmek için her iş parçacığı ayrı bir fonksiyona bağlanır ve liste yerine doğrudan `t1`, `t2`, `t3` değişkenlerinde tutulur.

### Kod

```python
import threading
import time


def dosya_indir():
    """1. thread'in çalıştıracağı fonksiyon."""
    ad = threading.current_thread().name
    for adim in range(1, 4):
        print(f"[{ad}] Dosya indiriliyor... (%{adim * 33})")
        time.sleep(0.25)
    print(f"[{ad}] Dosya indirme tamamlandı.")


def veri_isle():
    """2. thread'in çalıştıracağı fonksiyon."""
    ad = threading.current_thread().name
    for paket in range(1, 4):
        print(f"[{ad}] Veri paketi #{paket} işleniyor...")
        time.sleep(0.20)
    print(f"[{ad}] Veri işleme tamamlandı.")


def log_yaz():
    """3. thread'in çalıştıracağı fonksiyon."""
    ad = threading.current_thread().name
    for kayit in range(1, 4):
        print(f"[{ad}] Sistem günlüğü (log) #{kayit} kaydedildi.")
        time.sleep(0.15)
    print(f"[{ad}] Günlük kaydı tamamlandı.")


if __name__ == "__main__":
    print("[Ana Thread] Program başladı.\n")

    # 3 thread, liste kullanmadan doğrudan ayrı değişkenlerde oluşturulur
    t1 = threading.Thread(target=dosya_indir, name="Thread-1-Indirme")
    t2 = threading.Thread(target=veri_isle, name="Thread-2-Isleme")
    t3 = threading.Thread(target=log_yaz, name="Thread-3-Log")

    # Thread'leri başlat (run() değil, start() çağrılır!)
    t1.start()
    t2.start()
    t3.start()

    # Ana thread'in, 3 thread de işini bitirene kadar beklemesini sağla
    t1.join()
    t2.join()
    t3.join()

    print("\n[Ana Thread] Tüm thread'ler tamamlandı, program sonlandı.")
```

### Adım Adım Açıklama

1. **Fonksiyon tanımları (`dosya_indir`, `veri_isle`, `log_yaz`):** Her thread kendi bağımsız iş mantığına sahiptir. `threading.current_thread().name` çağrısı, o anda çalışan thread'in adını döndürür.
2. **`time.sleep(...)` kullanımı:** Gerçek sistemlerdeki G/Ç (*I/O*) veya ağ beklemesini taklit eder; işletim sistemi zamanlayıcısının (*scheduler*) diğer thread'lere geçiş yapmasını görünür kılar.
3. **Thread nesnelerinin oluşturulması:** `target` parametresine fonksiyonun kendisi (parantezsiz!) verilir. `dosya_indir()` yazılırsa fonksiyon hemen ana thread içinde çalışır, yeni thread oluşturulmaz.
4. **`start()` vs `run()` farkı:** `start()` işletim sisteminden yeni bir iş parçacığı ister ve hedef fonksiyonu o iş parçacığında yürütür. Doğrudan `run()` çağrılırsa kod ana thread üzerinde sırayla çalışır.
5. **`join()` ile bekleme:** Ana thread, `t1`, `t2` ve `t3` tamamlanmadan son mesajı yazmasın diye her biri için `join()` çağrılır.

### Örnek Çıktı ve Gözlem

```text
[Ana Thread] Program başladı.

[Thread-1-Indirme] Dosya indiriliyor... (%33)
[Thread-2-Isleme] Veri paketi #1 işleniyor...
[Thread-3-Log] Sistem günlüğü (log) #1 kaydedildi.
[Thread-3-Log] Sistem günlüğü (log) #2 kaydedildi.
[Thread-2-Isleme] Veri paketi #2 işleniyor...
[Thread-1-Indirme] Dosya indiriliyor... (%66)
...
[Ana Thread] Tüm thread'ler tamamlandı, program sonlandı.
```

Bekleme süreleri farklı olduğu için (0.15 sn < 0.20 sn < 0.25 sn) `Thread-3-Log` en erken, `Thread-1-Indirme` en geç tamamlanır. Çıktı satırlarının iç içe geçmesi eşzamanlı (*concurrent*) yürütmenin doğrudan kanıtıdır.

---

## 2. Örnek: Thread'lere Parametre Aktarımı (`args` ve `kwargs`)

**Dosya:** `02_parametreli_threadler.py`

### İşletim Sistemi Bağlamı

Gerçek uygulamalarda thread'ler sabit işler yerine dışarıdan aldıkları verilere (dosya yolu, veri parçası, bağlantı ayarı) göre çalışır. Python'da `threading.Thread` yapıcısı bu verileri `args` (konumsal demet) ve `kwargs` (isimli sözlük) parametreleriyle hedef fonksiyona aktarır.

### Kod

```python
import threading
import time


def dosya_indir(dosya_adi: str, toplam_mb: int, parca_mb: int):
    """Verilen boyut ve parça miktarına göre dosya indirme işlemini simüle eder."""
    ad = threading.current_thread().name
    indirilen = 0
    while indirilen < toplam_mb:
        indirilen = min(indirilen + parca_mb, toplam_mb)
        yuzde = int((indirilen / toplam_mb) * 100)
        print(f"[{ad}] {dosya_adi} indiriliyor: {indirilen}/{toplam_mb} MB (%{yuzde})")
        time.sleep(0.20)
    print(f"[{ad}] {dosya_adi} indirme tamamlandı.")


def veri_isle(sayilar: list[int], carpan: int):
    """Gelen sayı listesini verilen çarpanla işleyip toplamını hesaplar."""
    ad = threading.current_thread().name
    toplam = 0
    for sayi in sayilar:
        islenen = sayi * carpan
        toplam += islenen
        print(f"[{ad}] {sayi} x {carpan} = {islenen} (Ara toplam: {toplam})")
        time.sleep(0.18)
    print(f"[{ad}] Veri işleme bitti. Nihai toplam: {toplam}")


def log_yaz(seviye: str, kayit_sayisi: int, bekleme_sn: float):
    """Belirtilen log seviyesi ve tekrar sayısına göre sistem günlüğü yazar."""
    ad = threading.current_thread().name
    for i in range(1, kayit_sayisi + 1):
        print(f"[{ad}] [{seviye}] Sistem olayı #{i} kaydedildi.")
        time.sleep(bekleme_sn)
    print(f"[{ad}] Toplam {kayit_sayisi} adet {seviye} kaydı tamamlandı.")


if __name__ == "__main__":
    print("[Ana Thread] Parametreli thread örnekleri başlıyor...\n")

    t1 = threading.Thread(
        target=dosya_indir,
        args=("ders_notlari.pdf", 120, 40),
        name="Thread-1-Indirme",
    )

    t2 = threading.Thread(
        target=veri_isle,
        args=([10, 20, 30, 40], 2),
        name="Thread-2-Isleme",
    )

    t3 = threading.Thread(
        target=log_yaz,
        kwargs={"seviye": "INFO", "kayit_sayisi": 4, "bekleme_sn": 0.15},
        name="Thread-3-Log",
    )

    t1.start()
    t2.start()
    t3.start()

    t1.join()
    t2.join()
    t3.join()

    print("\n[Ana Thread] Tüm parametreli thread'ler tamamlandı.")
```

### Adım Adım Açıklama

1. **`args` ile konumsal aktarım (`t1`, `t2`):** Parametreler fonksiyon tanımındaki sırayla bir `tuple` içinde verilir. Tek parametre gönderilecekse sonuna virgül koymak zorunludur: `args=(100,)` (aksi halde Python bunu `tuple` değil `int` olarak algılar ve hata verir).
2. **Koleksiyon aktarımı (`t2`):** Bir liste (`[10, 20, 30, 40]`) thread'e argüman olarak verilebilir. Her thread kendi yerel değişkeni (`toplam`) üzerinde hesaplama yaptığı için burada veri çakışması oluşmaz.
3. **`kwargs` ile isimli aktarım (`t3`):** Parametre sırasını ezberlemeye gerek kalmadan anahtar-değer sözlüğüyle okunaklı biçimde argüman geçirilir.

### Örnek Çıktı (Özet)

```text
[Thread-1-Indirme] ders_notlari.pdf indiriliyor: 40/120 MB (%33)
[Thread-2-Isleme] 10 x 2 = 20 (Ara toplam: 20)
[Thread-3-Log] [INFO] Sistem olayı #1 kaydedildi.
...
[Thread-1-Indirme] ders_notlari.pdf indirme tamamlandı.
[Thread-3-Log] Toplam 4 adet INFO kaydı tamamlandı.
[Thread-2-Isleme] Veri işleme bitti. Nihai toplam: 200
```

---

## 3. Örnek: Döngü ile Dinamik Sayıda Thread Oluşturma

**Dosya:** `03_dongu_ile_coklu_thread.py`

### İşletim Sistemi Bağlamı

Sunucular veya işçi havuzları (*worker pools*) çalışırken kaç thread açılacağı genellikle bir yapılandırma değişkenine (örneğin CPU çekirdek sayısına veya gelen istek adedine) bağlıdır. Bu durumda `t1`, `t2`, `t3` şeklinde tek tek değişken tanımlamak sürdürülebilir değildir; thread referansları bir listede toplanır ve iki ayrı döngüyle yönetilir.

### Kod

```python
import threading
import time


def gorev_calistir(is_no: int, tekrar: int):
    """Her işçi thread'in kendi numarasıyla çalıştırdığı görev fonksiyonu."""
    ad = threading.current_thread().name
    toplam = 0

    for adim in range(1, tekrar + 1):
        toplam += is_no * adim
        print(f"[{ad}] Adım {adim}/{tekrar} işleniyor... (Ara toplam: {toplam})")
        time.sleep(0.15)

    print(f"[{ad}] Görev tamamlandı. Nihai sonuç: {toplam}")


if __name__ == "__main__":
    THREAD_SAYISI = 5
    ADIM_SAYISI = 3

    print(f"[Ana Thread] {THREAD_SAYISI} adet thread oluşturuluyor...\n")

    threadler = []

    # 1. Döngü: Thread'leri oluştur, listeye ekle ve başlat
    for i in range(1, THREAD_SAYISI + 1):
        t = threading.Thread(
            target=gorev_calistir,
            args=(i, ADIM_SAYISI),
            name=f"Isci-Thread-{i}",
        )
        threadler.append(t)
        t.start()

    # 2. Döngü: Tüm thread'lerin işini bitirmesini bekle
    for t in threadler:
        t.join()

    print(f"\n[Ana Thread] {THREAD_SAYISI} thread'in tamamı işini bitirdi.")
```

### Adım Adım Açıklama

1. **Tek noktadan kontrol:** `THREAD_SAYISI = 5` değerini değiştirmek, oluşturulan işçi thread sayısını kodun geri kalanına dokunmadan ölçekler.
2. **Aynı fonksiyon, farklı veri:** Tüm thread'ler aynı `gorev_calistir` fonksiyonunu çalıştırır ancak `args=(i, ADIM_SAYISI)` ile her biri kendi iş numarasını alır.
3. **Neden iki ayrı `for` döngüsü?**
   - **Doğru yaklaşım:** İlk döngüde tüm thread'ler başlatılır (`start()`), ikinci döngüde hepsi beklenir (`join()`). Böylece 5 thread aynı anda çalışır.
   - **Sık yapılan hata:** `t.join()` ilk döngünün içine yazılırsa, `Isci-Thread-1` bitmeden `Isci-Thread-2` hiç başlatılamaz ve program tamamen **seri (sıralı)** hale gelir.

---

## 4. Örnek: Ortak Global Değişken ve Yarış Durumu (*Race Condition*)

**Dosya:** `04_global_degisken_tutarlilik.py`

### İşletim Sistemi Bağlamı

Önceki üç örnekte her thread yalnızca kendi yerel değişkenlerini değiştirdiği için hiçbir veri çakışması yaşanmadı. Oysa işletim sistemlerinde thread'ler ortak bellek alanını paylaşır. Birden fazla thread aynı global değişkeni eşzamanlı olarak okuyup değiştirdiğinde **kritik bölge (*critical section*)** ve **yarış durumu (*race condition*)** problemi ortaya çıkar.

### Kod

```python
import threading
import time

# Tüm thread'lerin ortak eriştiği global değişken (Paylaşılan Kaynak)
sayac = 0


def sayaci_artir(tekrar: int):
    """Global sayac değişkenini verilen tekrar sayısı kadar 1 artırır."""
    global sayac

    for _ in range(tekrar):
        # 'sayac += 1' işlemi arka planda tek bir atomik adım değildir:
        # 1) Bellekten mevcut değeri oku (Read)
        # 2) Değeri 1 artır (Modify)
        # 3) Yeni değeri belleğe geri yaz (Write)
        gecici = sayac
        time.sleep(0)  # İşletim sistemi bağlam değişimini (context switch) tetikler
        sayac = gecici + 1


if __name__ == "__main__":
    THREAD_SAYISI = 4
    ARTIS_SAYISI = 1000
    beklenen = THREAD_SAYISI * ARTIS_SAYISI

    print(f"[Ana Thread] {THREAD_SAYISI} thread, ortak sayacı {ARTIS_SAYISI}'er kez artırıyor...\n")

    threadler = []

    for i in range(1, THREAD_SAYISI + 1):
        t = threading.Thread(
            target=sayaci_artir,
            args=(ARTIS_SAYISI,),
            name=f"Isci-Thread-{i}",
        )
        threadler.append(t)
        t.start()

    for t in threadler:
        t.join()

    print(f"Beklenen son değer : {beklenen}")
    print(f"Gerçekleşen değer  : {sayac}")
    print(f"Tutarlı mı?        : {'EVET' if sayac == beklenen else 'HAYIR (Veri kaybı: ' + str(beklenen - sayac) + ')'}")
```

### Adım Adım Açıklama ve Tutarsızlık Sebepleri

Bu kod 3 kez üst üste çalıştırıldığında beklenen **4000** yerine **1000**, **1001**, **1000** gibi tutarsız sonuçlar üretir. Bunun temel sebepleri şunlardır:

1. **Atomik Olmayan İşlem (*Non-Atomic Operation*):** Bir sayacı 1 artırmak işlemci/yorumlayıcı düzeyinde tek bir bölünemez komut değildir; **Oku (Read) → Artır (Modify) → Yaz (Write)** olmak üzere 3 adımda gerçekleşir.
2. **Kayıp Güncelleme (*Lost Update*):** `sayac = 10` iken `Thread-1` ve `Thread-2` aynı anda `10` değerini okur. İkisi de `11` hesaplar ve belleğe `11` yazar. İki artış yapıldığı halde sayaç yalnızca 1 artmıştır.
3. **Bağlam Değişimi (*Context Switch*):** İşletim sistemi zamanlayıcısı bir thread'i tam "oku" ve "yaz" adımları arasında kesintiye uğratıp (*preemption*) işlemciyi başka bir thread'e verebilir. Kodda `time.sleep(0)` bu bağlam değişimini öğrenciler için deterministik biçimde görünür kılar.
4. **Karşılıklı Dışlama (*Mutual Exclusion*) Eksikliği:** Kritik bölgeyi koruyan bir kilit mekanizması yoktur.
5. **Python GIL Notu:** Python'daki *Global Interpreter Lock (GIL)*, aynı anda tek bir thread'in bytecode çalıştırmasını sağlasa da bekleme noktalarında veya belirli süre dilimlerinde thread değiştirir. Dolayısıyla GIL, çok adımlı ortak veri güncellemelerini tek başına güvenli (*thread-safe*) yapmaz.

---

## 5. Örnek: Farklı Senkronizasyon Seçenekleriyle Çözüm

**Dosya:** `05_senkronizasyon_secenekleri.py`

### İşletim Sistemi Bağlamı

Ortak kaynağa erişim problemini çözmek için kritik bölgeye aynı anda yalnızca bir thread'in girmesini sağlayan **senkronizasyon primitifleri** kullanılır. Bu örnek, 4. koddaki aynı `4 thread × 1000 artış` problemini önce korumasız, ardından 4 farklı senkronizasyon yöntemiyle çalıştırıp karşılaştırır.

### Kod

```python
import threading
import time

sayac = 0

kilit = threading.Lock()                # 1) Standart Mutex Kilidi
reentrant_kilit = threading.RLock()     # 2) Yeniden Girilebilir Kilit (RLock)
ikili_semafor = threading.Semaphore(1)  # 3) İkili Semafor (Binary Semaphore)
kosul = threading.Condition()           # 4) Koşul Değişkeni (Monitor / Condition)


def artir_korumasiz(tekrar: int):
    global sayac
    for _ in range(tekrar):
        gecici = sayac
        time.sleep(0)
        sayac = gecici + 1


def artir_lock_ile(tekrar: int):
    global sayac
    for _ in range(tekrar):
        with kilit:
            gecici = sayac
            time.sleep(0)
            sayac = gecici + 1


def _ic_artirma():
    global sayac
    with reentrant_kilit:  # Aynı thread kilidi 2. kez güvenle alır
        gecici = sayac
        time.sleep(0)
        sayac = gecici + 1


def artir_rlock_ile(tekrar: int):
    for _ in range(tekrar):
        with reentrant_kilit:  # Kilidi 1. kez al
            _ic_artirma()


def artir_semafor_ile(tekrar: int):
    global sayac
    for _ in range(tekrar):
        with ikili_semafor:
            gecici = sayac
            time.sleep(0)
            sayac = gecici + 1


def artir_condition_ile(tekrar: int):
    global sayac
    for _ in range(tekrar):
        with kosul:
            gecici = sayac
            time.sleep(0)
            sayac = gecici + 1


def testi_calistir(baslik: str, hedef_fonksiyon, thread_sayisi: int, artis_sayisi: int):
    global sayac
    sayac = 0
    beklenen = thread_sayisi * artis_sayisi

    threadler = []
    baslangic = time.perf_counter()

    for i in range(1, thread_sayisi + 1):
        t = threading.Thread(target=hedef_fonksiyon, args=(artis_sayisi,), name=f"Isci-Thread-{i}")
        threadler.append(t)
        t.start()

    for t in threadler:
        t.join()

    sure_ms = (time.perf_counter() - baslangic) * 1000
    tutarli = "EVET" if sayac == beklenen else "HAYIR"
    print(f"{baslik:<26} | Beklenen: {beklenen} | Sonuç: {sayac:<4} | Tutarlı: {tutarli:<5} | Süre: {sure_ms:6.1f} ms")


if __name__ == "__main__":
    THREAD_SAYISI = 4
    ARTIS_SAYISI = 1000

    testi_calistir("0. Korumasız (Hatalı)", artir_korumasiz, THREAD_SAYISI, ARTIS_SAYISI)
    testi_calistir("1. Lock (Mutex)", artir_lock_ile, THREAD_SAYISI, ARTIS_SAYISI)
    testi_calistir("2. RLock (Reentrant)", artir_rlock_ile, THREAD_SAYISI, ARTIS_SAYISI)
    testi_calistir("3. Semaphore(1)", artir_semafor_ile, THREAD_SAYISI, ARTIS_SAYISI)
    testi_calistir("4. Condition (Monitor)", artir_condition_ile, THREAD_SAYISI, ARTIS_SAYISI)
```

### Örnek Çıktı

```text
0. Korumasız (Hatalı)      | Beklenen: 4000 | Sonuç: 1002 | Tutarlı: HAYIR | Süre:   56.0 ms
1. Lock (Mutex)            | Beklenen: 4000 | Sonuç: 4000 | Tutarlı: EVET  | Süre:  219.7 ms
2. RLock (Reentrant)       | Beklenen: 4000 | Sonuç: 4000 | Tutarlı: EVET  | Süre:  219.7 ms
3. Semaphore(1)            | Beklenen: 4000 | Sonuç: 4000 | Tutarlı: EVET  | Süre:  232.8 ms
4. Condition (Monitor)     | Beklenen: 4000 | Sonuç: 4000 | Tutarlı: EVET  | Süre:  219.9 ms
```

### Senkronizasyon Yöntemlerinin Karşılaştırması

| Yöntem | İşletim Sistemi Karşılığı | Temel Özelliği | Ne Zaman Tercih Edilir? |
| :--- | :--- | :--- | :--- |
| `threading.Lock()` | Mutex (Karşılıklı Dışlama) | Aynı anda yalnızca 1 thread kritik bölgeye girer; aynı thread 2. kez alırsa kilitlenir. | Basit kritik bölgelerde en hızlı ve standart çözüm olarak. |
| `threading.RLock()` | Reentrant Mutex | Kilidin sahibini ve giriş sayısını takip eder; aynı thread iç içe tekrar alabilir. | Özyinelemeli veya kilitli yardımcı fonksiyon çağrılarında. |
| `threading.Semaphore(N)` | Sayıcı / İkili Semafor | Başlangıç değeri `N` kadar thread'e eşzamanlı izin verir (`N=1` ikili semafor olur). | Sınırlı kaynak havuzlarında (yazıcı, veritabanı bağlantısı). |
| `threading.Condition()` | Monitör + Koşul Değişkeni | Dahili kilit + `wait()` / `notify()` ile koşula bağlı bekleme ve uyandırma sunar. | Üretici-tüketici gibi olay/koşul tabanlı senkronizasyonda. |

> **Performans Notu:** Çıktıdaki süre farkı (56 ms vs ~220 ms), senkronizasyonun bir **maliyeti (*overhead*)** olduğunu gösterir. İşletim sistemlerinde doğru tasarım, kritik bölgeyi mümkün olduğunca kısa tutup veri tutarlılığı ile performans arasında denge kurmaktır.

---

## Öğrenciler İçin Sınıf İçi Alıştırmalar

### Alıştırma 1: `join()` Sırasının Etkisini Gözlemleme (Örnek 1 & 3)
- **Görev:** `03_dongu_ile_coklu_thread.py` kodunda `t.join()` satırını ikinci `for` döngüsünden çıkarıp ilk `for` döngüsünün içine (`t.start()` hemen sonrasına) taşıyın.
- **Soru:** Çıktı sırası ve toplam çalışma süresi nasıl değişti? Neden artık eşzamanlı çalışma gerçekleşmiyor?

### Alıştırma 2: Tek Elemanlı `args` ve `kwargs` Uygulaması (Örnek 2)
- **Görev:** `02_parametreli_threadler.py` dosyasına 4. bir fonksiyon (`asal_kontrol(sayi)`) ve `t4` değişkeni ekleyin. `args=(997,)` yazımındaki virgülü silip çalıştırın ve aldığınız `TypeError` hatasını yorumlayın.

### Alıştırma 3: Kilit Kapsamını (*Lock Granularity*) Karşılaştırma (Örnek 5)
- **Görev:** `05_senkronizasyon_secenekleri.py` içinde `with kilit:` bloğunu `for` döngüsünün *dışına* alan yeni bir fonksiyon yazın ve mevcut `artir_lock_ile` ile çalışma sürelerini karşılaştırın.
- **Soru:** Kilit döngünün dışına alındığında sonuç yine 4000 çıkıyor mu? Süre neden belirgin biçimde değişiyor ve bu yaklaşımın eşzamanlılık açısından dezavantajı nedir?

### Alıştırma 4: `Lock` ile Kendi Kendini Kilitleme (*Self-Deadlock*) Deneyi (Örnek 5)
- **Görev:** `artir_rlock_ile` ve `_ic_artirma` fonksiyonlarında `reentrant_kilit` yerine normal `kilit` (`threading.Lock()`) kullanın ve programı çalıştırın.
- **Soru:** Program neden donuyor? `RLock` bu kilitlenmeyi nasıl önlüyor?

### Alıştırma 5: Sayıcı Semaforla Kaynak Havuzu Genişletme
- **Görev:** 8 işçi thread'in aynı anda en fazla **3** veritabanı bağlantısı kullanabildiği bir `threading.Semaphore(3)` kodu yazın. Her thread bağlantıyı aldığında, işlem yaptığında (0.4 sn) ve bıraktığında ekrana zaman damgası (`time.strftime("%H:%M:%S")`) ile çıktı versin.

---

## Ödev Konuları

### Ödev 1: Banka Hesapları Arası Eşzamanlı Transfer ve Kilitlenme (*Deadlock*) Önleme
- **Senaryo:** 2 banka hesabı (`Hesap A` ve `Hesap B`, her biri 1000 TL) ve her hesap için ayrı bir `threading.Lock()` tanımlayın.
- **Aşama 1:** `Thread-1` A'dan B'ye, `Thread-2` B'den A'ya aynı anda 500 kez transfer yapsın ve kilitlerin ters sırada alınması nedeniyle **deadlock** oluşumunu gösterin.
- **Aşama 2:** Kaynak sıralama (*lock ordering* — her zaman küçük ID'li hesabın kilidini önce alma) veya `acquire(timeout=...)` stratejisiyle deadlock'u çözün ve toplam bakiyenin her zaman 2000 TL kaldığını doğrulayın.
- **Teslimat:** Hatalı kod, çözülmüş kod ve 1 sayfalık analiz raporu.

### Ödev 2: `Condition` ile Sınırlı Tamponlu Üretici-Tüketici (*Bounded Buffer*)
- **Senaryo:** `queue.Queue` kullanmadan, yalnızca standart Python listesi ve `threading.Condition()` ile maksimum kapasitesi 5 olan bir tampon geliştirin.
- **Gereksinimler:** 2 üretici thread toplam 20 görev üretsin; tampon dolduğunda `wait()` ile beklesin. 2 tüketici thread görevleri işlesin; tampon boşken `wait()` ile beklesin. Üretim bitince tüm thread'ler temiz biçimde sonlansın.

### Ödev 3: Çoklu Thread ile Paralel Metin/Log Analiz Aracı
- **Senaryo:** 100.000 satırlık sentetik bir sunucu log dosyası üretin (`INFO`, `WARNING`, `ERROR` satırları).
- **Gereksinimler:** Dosyayı `N` (1, 2, 4, 8) parçaya bölüp her parçayı ayrı bir thread ile tarayın ve ortak bir sözlükte (`sonuclar`) hata tiplerini sayın.
- **Değerlendirme:** Hem kilitli hem kilitsiz sonuçları karşılaştırın; her thread'in önce yerel sözlükte sayıp en sonda tek seferde kilit alarak ana sözlüğe eklemesinin (*map-reduce* yaklaşımı) performans farkını grafik veya tablo ile raporlayın.

### Ödev 4: Okuyucu-Yazıcı (*Readers-Writers*) Problemi Uygulaması
- **Senaryo:** Ortak bir veri yapısına aynı anda birden fazla okuyucu (*reader*) erişebilirken, bir yazıcı (*writer*) işlem yaparken ne başka bir yazıcı ne de okuyucu içeri girebilmelidir.
- **Gereksinimler:** `Lock` ve `Semaphore` kullanarak klasik *First Readers-Writers* çözümünü Python'da kodlayın ve yazıcı açlığı (*writer starvation*) riskini test senaryosuyla açıklayın.
