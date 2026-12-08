public class StringDizi {
    public static void main(String[] args) {
        // 3 elemanlı boş bir String dizisi açılır (Tüm elemanlar başlangıçta 'null'dır):
        String[] sehirler = new String[3];
        int[] yaslar = new int[3];

        sehirler[0] = "Trabzon";
        sehirler[1] = "Muş";
        sehirler[2] = "Ankara";

        for(int i=0;i<sehirler.length;i++){
            System.out.println("sehirler["+i+"]: "+sehirler[i] + " -- " + sehirler[i].length());
            System.out.println("yaslar["+i+"]: "+ yaslar[i]);
        }
        for (String sehir : sehirler){
            System.out.println(sehir);
        }
    }
}