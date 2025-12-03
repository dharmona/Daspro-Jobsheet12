import java.util.Scanner;

public class RekapPenjualan19 {
    public static void isiRekapPenjualan(int rekapPenjualan[][], String menu[], Scanner sc) {

        System.out.println();

        for (int i = 0; i < rekapPenjualan.length; i++) {
            System.out.println("Masukkan data penjualan untuk menu " + menu[i] + ":");
            for (int j = 0; j < rekapPenjualan[i].length; j++) {
                System.out.print("Hari ke-" + (j + 1) + ": ");
                rekapPenjualan[i][j] = sc.nextInt();
            }
        }
    }

    public static void tampilRekapPenjualan(int rekapPenjualan[][], String menu[]) {

        System.out.println();

        System.out.println("Rekap Penjualan Kafe:");
        System.out.printf("%-20s", "Menu\\Hari");
        for (int j = 0; j < rekapPenjualan[0].length; j++) {
            System.out.printf("%-10s", "Hari " + (j + 1));
        }

        System.out.println();
        System.out.println("-".repeat(35 * 2));
        for (int i = 0; i < rekapPenjualan.length; i++) {
            System.out.printf("%-20s", menu[i]);
            for (int j = 0; j < rekapPenjualan[i].length; j++) {
                System.out.printf("%-10d", rekapPenjualan[i][j]);
            }

            System.out.println();
        }
        System.out.println("-".repeat(35 * 2));
    }

    public static String menuTerlaris(int rekapPenjualan[][], String menu[]) {
        int maxPenjualan = 0;
        String namaMenuTerlaris = "";
        for (int i = 0; i < rekapPenjualan.length; i++) {
            int totalPenjualanMenu = 0;
            for (int j = 0; j < rekapPenjualan[i].length; j++) {
                totalPenjualanMenu += rekapPenjualan[i][j];
            }
            if (totalPenjualanMenu > maxPenjualan) {
                maxPenjualan = totalPenjualanMenu;
                namaMenuTerlaris = menu[i];
            }
        }
        return "Menu terlaris adalah " + namaMenuTerlaris + " dengan total penjualan " + maxPenjualan + " item.";
    }

    public static double rataRataPenjualan(int rekapPenjualan[][], int indexMenu) {
        int totalPenjualanMenu = 0;
        for (int j = 0; j < rekapPenjualan[indexMenu].length; j++) {
            totalPenjualanMenu += rekapPenjualan[indexMenu][j];
        }
        return (double) totalPenjualanMenu / rekapPenjualan[indexMenu].length;
    }

    public static String[] masukanNamaMenu(Scanner sc, int jmlMenu) {
        String menu[] = new String[jmlMenu];
        System.out.println("Masukan nama menu kafe : ");
        for (int i = 0; i < menu.length; i++) {
            System.out.print("Menu ke-" + (i + 1) + ": ");
            menu[i] = sc.nextLine();
        }
        return menu;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan Jumlah Hari : ");
        int jmlHari = sc.nextInt();
        sc.nextLine();
        System.out.print("Masukkan jumlah menu : ");
        int jmlMenu = sc.nextInt();
        sc.nextLine();

        System.out.println();

        String menu[] = masukanNamaMenu(sc, jmlMenu);
        int rekapPenjualan[][] = new int[jmlMenu][jmlHari];

        isiRekapPenjualan(rekapPenjualan, menu, sc);
        tampilRekapPenjualan(rekapPenjualan, menu);

        String hasilmenuTerlaris = menuTerlaris(rekapPenjualan, menu);
        System.out.println(hasilmenuTerlaris);

        System.out.println();

        System.out.println("Rata-rata penjualan setiap menu selama " + jmlHari + " hari :");
        
        for (int i = 0; i < menu.length; i++) {
            double rataRata = rataRataPenjualan(rekapPenjualan, i);
            System.out.printf("%-25s: %.2f item%n", menu[i], rataRata);
        }

        sc.close();
    }

}
