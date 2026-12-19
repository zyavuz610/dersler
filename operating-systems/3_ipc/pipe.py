# === unnamed_pipe_demo.py ===
import os
import sys

def main():
    # 1. Boru hattini olustur (r = okuma ucu, w = yazma ucu)
    r, w = os.pipe()

    # 2. Cocuk surec catalla (fork)
    pid = os.fork()

    if pid > 0:
        # --- EBEVEYN SUREC (YAZICI) ---
        # Kullanilmayan okuma ucunu kapat
        os.close(r)

        write_msg = "Merhaba! Bu mesaj isimsiz boru hatti ile iletildi."
        # Veriyi boru hattina yaz (bayt formatinda)
        os.write(w, write_msg.encode('utf-8'))
        print(f"[Ebeveyn] Cocuk surece mesaj gonderildi: '{write_msg}'")

        # Yazma ucunu kapat; boylece alici EOF alabilir
        os.close(w)

        # Cocuk surecin sonlanmasini bekle
        os.wait()
    else:
        # --- COCUK SUREC (OKUYUCU) ---
        # Kullanilmayan yazma ucunu kapat
        os.close(w)

        # Boru hattindan veriyi oku
        read_bytes = os.read(r, 1024)
        read_msg = read_bytes.decode('utf-8')
        print(f"[Cocuk] Ebeveynden alinan mesaj: '{read_msg}' (Toplam {len(read_bytes)} bayt)")

        # Okuma ucunu kapat ve cik
        os.close(r)
        sys.exit(0)
if __name__ == "__main__":
    main()