"""
Örnek 4: Ortak Global Değişkene Erişim ve Veri Tutarsızlığı (Race Condition)
Konu: İşletim Sistemleri - Paylaşılan Bellek, Kritik Bölge ve Yarış Durumu

Bu örnek, 3. örneğin devamı niteliğindedir:
- THREAD_SAYISI = 4 ve her thread ortak global 'sayac' değişkenini 1000 kez artırır.
- Beklenen son değer: 4 x 1000 = 4000.
- Ancak senkronizasyon (Lock/Mutex) olmadığı için sonuç çoğu çalıştırmada 4000'den
  küçük ve tutarsız çıkar.
"""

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

    # 1. Döngü: Thread'leri oluştur, listeye ekle ve başlat
    for i in range(1, THREAD_SAYISI + 1):
        t = threading.Thread(
            target=sayaci_artir,
            args=(ARTIS_SAYISI,),
            name=f"Isci-Thread-{i}",
        )
        threadler.append(t)
        t.start()

    # 2. Döngü: Tüm thread'lerin bitmesini bekle
    for t in threadler:
        t.join()

    print(f"Beklenen son değer : {beklenen}")
    print(f"Gerçekleşen değer  : {sayac}")
    print(f"Tutarlı mı?        : {'EVET' if sayac == beklenen else 'HAYIR (Veri kaybı: ' + str(beklenen - sayac) + ')'}")

# ==============================================================================
# SONUÇ NEDEN TUTARSIZ ÇIKIYOR? (OLASI SEBEPLER)
# ==============================================================================
# 1. Atomik Olmayan İşlem (Non-Atomic Operation):
#    Bir değişkeni 1 artırmak tek bir bölünemez (atomik) işlem değildir.
#    İşlemci/yorumlayıcı düzeyinde "Oku -> Artır -> Yaz" şeklinde 3 adımda yapılır.
#
# 2. Yarış Durumu (Race Condition) ve Kayıp Güncelleme (Lost Update):
#    Örneğin sayac = 10 iken Thread-1 ve Thread-2 aynı anda 10 değerini okur.
#    İkisi de 10 + 1 = 11 hesaplar ve sırayla belleğe 11 yazar. İki artış yapıldığı
#    halde sayaç 12 yerine 11 olur; bir artış kaybolur.
#
# 3. Bağlam Değişimi (Context Switch) ve Zamanlayıcı (Scheduler):
#    İşletim sistemi zamanlayıcısı bir thread'i tam "oku" ve "yaz" adımları arasında
#    kesintiye uğratıp (preemption) işlemciyi başka bir thread'e verebilir.
#    Bu zamanlama her çalıştırmada farklı olabileceği için sonuç deterministik değildir.
#
# 4. Kritik Bölge Korumasının Eksikliği (Mutual Exclusion Yok):
#    Ortak global değişkene erişilen kod parçası "kritik bölge"dir (critical section).
#    threading.Lock() gibi bir karşılıklı dışlama mekanizması kullanılmadığı için
#    birden fazla thread aynı anda kritik bölgeye girebilir.
#
# 5. Python GIL (Global Interpreter Lock) Notu:
#    Python'daki GIL aynı anda tek bir thread'in bytecode çalıştırmasını sağlasa da
#    belirli aralıklarla veya bekleme (sleep/I/O) noktalarında thread değiştirir.
#    Bu yüzden GIL, çok adımlı 'oku-artır-yaz' işlemlerini tek başına güvenli yapmaz.
#    (Not: time.sleep(0) kaldırılırsa 1000 tekrar çok hızlı bittiği için bazen
#    tesadüfen 4000 çıkabilir; ancak bu kodun thread-safe olduğu anlamına gelmez.)
# ==============================================================================