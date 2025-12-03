import java.util.Scanner;

public class HitungBalok19 {
    public static int hitungLuas(int panjang, int lebar){
        int luas = panjang * lebar;
        return luas;
    }
    
    public static int hitungVolume(int tinggi, int a, int b){
        int volume = hitungLuas(a, b) * tinggi;
        return volume;
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int p, l, t, L, vol;
        
        System.out.println("Masukkan panjang: ");
        p = sc.nextInt();
    
        System.out.println("Masukkan lebar: ");
        l = sc.nextInt();
    
        System.out.println("Masukkan tinggi: ");
        t = sc.nextInt();
    
        L = hitungLuas(p, l);
        System.out.println("Luas Persegi Panjang adalah: " + L);
        vol = hitungVolume(t, p, l);
        System.out.println("Volume Balok adalah: " + vol);
        sc.close();
    }    
}
