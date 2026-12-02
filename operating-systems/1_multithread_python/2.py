"""
Örnek 2: Thread'lere Parametre Aktarımı (args ve kwargs Kullanımı)
Konu: İşletim Sistemleri - İş Parçacıklarına Veri / Argüman Geçirme

Bu örnekte:
- 1. örnekteki 3 ayrı fonksiyon (dosya_indir, veri_isle, log_yaz) parametre alacak
  şekilde genişletilir.
- Thread nesneleri yine liste kullanılmadan t1, t2 ve t3 değişkenlerinde tutulur.
- threading.Thread() içinde args (tuple) ve kwargs (sözlük) ile parametre aktarımı
  gösterilir.
"""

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

    # 1. Thread: konumsal parametreler (args) ile
    t1 = threading.Thread(
        target=dosya_indir,
        args=("ders_notlari.pdf", 120, 40),
        name="Thread-1-Indirme",
    )

    # 2. Thread: konumsal parametreler (args) ile liste ve çarpan aktarımı
    t2 = threading.Thread(
        target=veri_isle,
        args=([10, 20, 30, 40], 2),
        name="Thread-2-Isleme",
    )

    # 3. Thread: isimli parametreler (kwargs) ile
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