public class DiziTanimla {
    public static void main(String[] args){
        String[] isimler = {"Zafer "," Yaman","Zeyd","İlter","Görkem","Nisa Gülbanu","Berkay Can"};
        int siraNo, karakterSayi;
        System.out.println("Eleman Sayısı: " + isimler.length);
        System.out.println("--------------------------------");
        System.out.println("-------    Elemanlar     -------");
        System.out.println("--------------------------------");
        for(int i=0;i<isimler.length;i++){
            siraNo = i+1;
            karakterSayi = isimler[i].length();
            System.out.println(siraNo + ". " + isimler[i] + "(" + karakterSayi +")");
        }
        System.out.println("--------------------------------");
        System.out.println("--    Z ile Başlayan Elemanlar -");
        System.out.println("--------------------------------");
        for(String isim : isimler){
            if(isim.startsWith("Z")){
                System.out.println(isim);
            }
        }
        System.out.println("--------------------------------");
        System.out.println("--------------------------------");
        System.out.println("-- 2 İsmi Olan Elemanlar -------");
        for(String isim : isimler){
            if(isim.trim().contains(" ")){
                System.out.println(isim);
            }
        }

    }
}