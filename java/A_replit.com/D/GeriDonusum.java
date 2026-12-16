/**
 * Amaç: Geri Dönüşüm Hesabı
 * Adım 1: karşılama mesajı yazın, veda mesajı yaz
 * Adım 2: sonsuz döngü sistemini kur, q ile çıkış yap
 * Adım 3: GD türü ve sayısını al.
 *  plastik(12), karton(4), cam(32), elektronik(23)
 */
import java.util.Scanner;
import java.util.Arrays;
public class GeriDonusum{
    public static void main(String[] args){
        Scanner klavye = new Scanner(System.in);
        String giris;
        karsilamaMesaji();
        System.out.println("Karşılama Mesajı yazıldı");
        while(true){
            menu();
            giris = klavye.next();
            if (giris.equals("q")){
                break;
            }
            else if (giris.equals("1")){
                veriGirisi();
            }
        }
        vedaMesaji();
    }
    public static void karsilamaMesaji(){
        versiyonYaz();
        System.out.println("Hoşgeldiniz....");
    }
    public static void vedaMesaji(){
        System.out.println("Güle Güle");
        versiyonYaz();
    }
    public static void versiyonYaz(){
        System.out.println("=============================================");
        System.out.println("===== Geri Dönüşüm Programı (ver.1.3) =======");
        System.out.println("=============================================");
    }
    public static void menu(){
        System.out.println("1. Geri Dönüşüm türü ve katsayısı gir");
        System.out.println("2. Atık türü ve miktarı gir");
        System.out.println("3. Toplam gerikazanım fiyatı hesapla");
        System.out.println("q. Çıkış");
    }
    public static void veriGirisi(){
        int N = 3;
        Scanner k   = new Scanner(System.in);
        System.out.print("Kaç adet giriş yapacaksınız: ");
        N = k.nextInt();
        String[] geriDonusumTurleriDizisi = new String[N];
        int[]  geriDonusumDegerleriDizisi = new int[N];
        for(int i=0;i<N;i++){
            System.out.print((i+1) + ". Tür: ");
            geriDonusumTurleriDizisi[i] = k.next();
            System.out.print((i+1) + ". Değer: ");
            geriDonusumDegerleriDizisi[i] = k.nextInt();
        }
        System.out.println(Arrays.toString(geriDonusumTurleriDizisi));
        System.out.println(Arrays.toString(geriDonusumDegerleriDizisi));
    }
}