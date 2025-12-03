import java.util.Scanner;

public class Kubus19 {
    public static int hitungVolume(int x) {
        int volume = x * x * x;
        return volume;
    }

    public static int hitungLuasPermukaan(int x) {
        int luasPermukaan = 6 * x * x;
        return luasPermukaan;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan panjang sisi kubus: ");
        int x = sc.nextInt();

        int volumeKubus = hitungVolume(x);
        int luasPermukaanKubus = hitungLuasPermukaan(x);

        System.out.println();
        System.out.println("Volume Kubus: " + volumeKubus);
        System.out.println("Luas Permukaan Kubus: " + luasPermukaanKubus);

        sc.close();
    }
}
