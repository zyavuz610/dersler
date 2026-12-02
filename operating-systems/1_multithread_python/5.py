"""
Örnek 5: Ortak Kaynağa Erişim Probleminin Farklı Senkronizasyon Yöntemleriyle Çözümü
Konu: İşletim Sistemleri - Senkronizasyon Mekanizmaları (Lock, RLock, Semaphore, Condition)

Bu örnek, 4. örneğin doğrudan devamıdır:
- Aynı problem: 4 thread, ortak global 'sayac' değişkenini 1000'er kez artırır (Beklenen: 4000).
- Önce korumasız (senkronizasyonsuz) durum gösterilir, ardından 4 farklı senkronizasyon
  seçeneği uygulanarak kritik bölge (critical section) korunur ve tutarlılığın
  sağlandığı doğrulanır.
"""

import threading
import time

# Tüm thread'lerin ortak eriştiği global değişken
sayac = 0

# Farklı senkronizasyon mekanizmaları için nesneler
kilit = threading.Lock()                # 1) Standart Mutex Kilidi
reentrant_kilit = threading.RLock()     # 2) Yeniden Girilebilir Kilit (RLock)
ikili_semafor = threading.Semaphore(1)  # 3) İkili Semafor (Binary Semaphore, değer=1)
kosul = threading.Condition()           # 4) Koşul Değişkeni (Monitor / Condition)


# ------------------------------------------------------------------------------
# 0. KARŞILAŞTIRMA: Senkronizasyonsuz (4. Örnekteki Hatalı Durum)
# ------------------------------------------------------------------------------
def artir_korumasiz(tekrar: int):
    """Kritik bölge korunmaz -> Yarış durumu (Race Condition) oluşur."""
    global sayac
    for _ in range(tekrar):
        gecici = sayac
        time.sleep(0)
        sayac = gecici + 1


# ------------------------------------------------------------------------------
# 1. SEÇENEK: threading.Lock() — Standart Mutex (Karşılıklı Dışlama)
# ------------------------------------------------------------------------------
# Neler oluyor?
# - 'with kilit:' bloğuna ilk giren thread kilidi alır (acquire).
# - Kritik bölge içindeki Oku -> Artır -> Yaz adımları bitene kadar diğer
#   thread'ler kilit kapısında bekletilir (blocked).
# - Blok bittiğinde kilit otomatik serbest bırakılır (release) ve sıradaki
#   thread içeri girer. Böylece kayıp güncelleme (lost update) önlenir.
def artir_lock_ile(tekrar: int):
    global sayac
    for _ in range(tekrar):
        with kilit:
            gecici = sayac
            time.sleep(0)
            sayac = gecici + 1


# ------------------------------------------------------------------------------
# 2. SEÇENEK: threading.RLock() — Yeniden Girilebilir Kilit (Reentrant Lock)
# ------------------------------------------------------------------------------
# Neler oluyor?
# - Normal Lock, aynı thread tarafından iç içe iki kez alınırsa kendini kilitler (deadlock).
# - RLock ise kilidin sahibini ve kaç kez alındığını takip eder; aynı thread
#   yardımcı bir fonksiyonda kilidi tekrar alabilir.
# - Diğer thread'ler yine kritik bölgeye giremez; sahip thread tüm çıkışları
#   tamamlayınca kilit serbest kalır.
def _ic_artirma():
    """RLock'un aynı thread içinde tekrar alınabildiğini gösteren yardımcı fonksiyon."""
    global sayac
    with reentrant_kilit:  # Aynı thread kilidi 2. kez güvenle alır
        gecici = sayac
        time.sleep(0)
        sayac = gecici + 1


def artir_rlock_ile(tekrar: int):
    for _ in range(tekrar):
        with reentrant_kilit:  # Kilidi 1. kez al
            _ic_artirma()      # İçeride 2. kez al -> Deadlock oluşmaz


# ------------------------------------------------------------------------------
# 3. SEÇENEK: threading.Semaphore(1) — İkili Semafor (Binary Semaphore)
# ------------------------------------------------------------------------------
# Neler oluyor?
# - İşletim sistemlerindeki klasik Dijkstra semaforudur.
# - Başlangıç değeri 1 verildiğinde aynı anda en fazla 1 thread'e izin verir.
# - acquire() (P / wait): Semafor sayacını 1'den 0'a düşürür; 0 iken gelen
#   diğer thread'ler bekler.
# - release() (V / signal): Semafor sayacını 0'dan 1'e çıkarır ve bekleyen
#   bir thread'i uyandırır.
def artir_semafor_ile(tekrar: int):
    global sayac
    for _ in range(tekrar):
        with ikili_semafor:
            gecici = sayac
            time.sleep(0)
            sayac = gecici + 1


# ------------------------------------------------------------------------------
# 4. SEÇENEK: threading.Condition() — Koşul Değişkeni (Monitor Yaklaşımı)
# ------------------------------------------------------------------------------
# Neler oluyor?
# - Condition nesnesi kendi içinde dahili bir kilit (varsayılan olarak RLock) barındırır.
# - 'with kosul:' kritik bölgeye karşılıklı dışlama (mutual exclusion) uygular.
# - Ayrıca gerektiğinde wait() ve notify() ile belirli bir koşul gerçekleşene
#   kadar thread'ler arası sinyalizasyon yapılmasını sağlar (İşletim sistemlerindeki
#   Monitör yapısının Python karşılığıdır).
def artir_condition_ile(tekrar: int):
    global sayac
    for _ in range(tekrar):
        with kosul:
            gecici = sayac
            time.sleep(0)
            sayac = gecici + 1


def testi_calistir(baslik: str, hedef_fonksiyon, thread_sayisi: int, artis_sayisi: int):
    """Verilen senkronizasyon fonksiyonunu 4 thread ile çalıştırıp sonucu raporlar."""
    global sayac
    sayac = 0
    beklenen = thread_sayisi * artis_sayisi

    threadler = []
    baslangic = time.perf_counter()

    for i in range(1, thread_sayisi + 1):
        t = threading.Thread(
            target=hedef_fonksiyon,
            args=(artis_sayisi,),
            name=f"Isci-Thread-{i}",
        )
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

    print(f"[Ana Thread] {THREAD_SAYISI} thread x {ARTIS_SAYISI} artış = {THREAD_SAYISI * ARTIS_SAYISI} bekleniyor:\n")
    print("-" * 86)

    testi_calistir("0. Korumasız (Hatalı)", artir_korumasiz, THREAD_SAYISI, ARTIS_SAYISI)
    testi_calistir("1. Lock (Mutex)", artir_lock_ile, THREAD_SAYISI, ARTIS_SAYISI)
    testi_calistir("2. RLock (Reentrant)", artir_rlock_ile, THREAD_SAYISI, ARTIS_SAYISI)
    testi_calistir("3. Semaphore(1)", artir_semafor_ile, THREAD_SAYISI, ARTIS_SAYISI)
    testi_calistir("4. Condition (Monitor)", artir_condition_ile, THREAD_SAYISI, ARTIS_SAYISI)

    print("-" * 86)
    print("\n[Ana Thread] Tüm senkronizasyon yöntemleri kritik bölgeyi başarıyla korudu.")

# ==============================================================================
# HANGİ SENKRONİZASYON YÖNTEMİ NE ZAMAN SEÇİLMELİ?
# ==============================================================================
# - Lock         : Basit kritik bölgeler için en hızlı ve en yaygın çözümdür.
# - RLock        : Aynı thread iç içe (ör. özyinelemeli/yardımcı) fonksiyonlarda
#                  aynı kilidi tekrar almak zorundaysa kullanılır.
# - Semaphore(N) : Aynı anda 1 yerine en fazla N thread'in kaynağa erişmesine izin
#                  verilmek istendiğinde (ör. bağlantı havuzu) tercih edilir.
#                  N=1 seçildiğinde ikili semafor (mutex benzeri) olarak çalışır.
# - Condition    : Sadece kilitleme yetmeyip, "tampon boş değilse devam et" gibi
#                  bir koşulun sağlanmasını beklemek ve diğer thread'lere haber
#                  vermek (wait/notify) gerektiğinde kullanılır.
# ==============================================================================