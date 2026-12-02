import time
import threading
def bolenSayisi(num):
  bs=0
  for i in range(2,num):
    if num%i == 0: 
      bs = bs +1
  return bs

def foo(tno):
  print(f"thread {tno} içinden merhaba")
  for i in range(tno*10,tno*10+10):
    if bolenSayisi(i) == 0:
      print(f"{tno} -> {i} ")
  print(f"Thread {tno} bitti")
  
THREAD_NUM = 5
thread_list = []
for t in range(1, THREAD_NUM+1):
  tr = threading.Thread(target=foo, args=(t,))
  tr.start()
  thread_list.append(tr)
print("ana fonksiyondan merhaba")
for tr in thread_list:
  tr.join()
print("Ana Thread bitti")