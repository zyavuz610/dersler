import threading
import time

THREAD_SAYISI = 3
HEDEF_SAYI = 100
BEKLEME_SURESI = 3

# Thread'lerin ekrana aynı anda yazıp çıktıları karıştırmasını önleyen kilit
ekran_kilidi = threading.Lock()


def sayac_gorevi(thread_no):
    """1'den 100'e kadar sayar, her adımda en son saydığı sayıyı ekrana yazar ve 3 saniye bekler."""
    with ekran_kilidi:
        print(f"[Thread-{thread_no}] Başladı -> 1'den {HEDEF_SAYI}'e kadar sayıyor...")

    son_sayi = 0
    for sayi in range(1, HEDEF_SAYI + 1):
        son_sayi = sayi
        with ekran_kilidi:
            print(f"[Thread-{thread_no}] En son sayılan sayı: {son_sayi}")
        time.sleep(BEKLEME_SURESI)

    with ekran_kilidi:
        print(f"[Thread-{thread_no}] Saymayı tamamladı! (Son sayı: {son_sayi})")


if __name__ == "__main__":
    thread_listesi = []

    print(f"Toplam {THREAD_SAYISI} adet thread başlatılıyor...\n" + "-" * 50)

    for i in range(1, THREAD_SAYISI + 1):
        t = threading.Thread(target=sayac_gorevi, args=(i,))
        thread_listesi.append(t)
        t.start()

    for t in thread_listesi:
        t.join()

    print("-" * 50 + "\nTüm thread'ler işlemlerini tamamladı.")
