import time
import threading

def foo():
  time.sleep(1)
  print("thread 1 içinden merhaba")
  
def foo2():
  time.sleep(1)
  print("thread 2 içinden merhaba")

t1 = threading.Thread(target=foo); t1.start()
t2 = threading.Thread(target=foo2); t2.start()
time.sleep(1)
print("ana fonksiyondan merhaba")
t1.join()
print("Thread 1 bitti")
t2.join()
print("Thread 2 bitti")
print("Ana Thread bitti")