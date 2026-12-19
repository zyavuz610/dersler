from multiprocessing import Process, Pipe

def cocuk_surec(okuma_ucu):
    # Boru hattından veriyi oku
    read_msg = okuma_ucu.recv()
    print(f"[Cocuk] Ebeveynden alinan mesaj: '{read_msg}'")
    okuma_ucu.close()

def main():
    # 1. Boru hattini olustur (duplex=False -> tek yonlu: okuma_ucu, yazma_ucu)
    okuma_ucu, yazma_ucu = Pipe(duplex=False)

    # 2. Cocuk sureci olustur ve baslat
    p = Process(target=cocuk_surec, args=(okuma_ucu,))
    p.start()

    # --- EBEVEYN SUREC (YAZICI) ---
    okuma_ucu.close()  # Kullanilmayan ucu kapat

    write_msg = "Merhaba! Bu mesaj isimsiz boru hatti ile iletildi."
    yazma_ucu.send(write_msg)
    print(f"[Ebeveyn] Cocuk surece mesaj gonderildi: '{write_msg}'")

    yazma_ucu.close()

    # Cocuk surecin sonlanmasini bekle
    p.join()

if __name__ == "__main__":
    main()