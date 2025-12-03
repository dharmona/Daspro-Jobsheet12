import java.util.Scanner;

public class NilaiMahasiswa19 {
    public static void isiArray(int nilaiMatkul[], Scanner sc){
        System.out.println();
        System.out.println("Masukkan nilai mahasiswa untuk mata kuliah A:");
        for (int i = 0; i < nilaiMatkul.length; i++) {
            System.out.print("Masukkan nilai mahasiswa ke-" + (i + 1) + " : ");
            nilaiMatkul[i] = sc.nextInt();
        }
    }
    
    public static void tampilArray(int nilaiMatkul[]){
        System.out.println();
        System.out.println("Nilai Mahasiswa Mata Kuliah A:");
        for (int i = 0; i < nilaiMatkul.length; i++) {
            System.out.println("Mahasiswa ke-" + (i + 1) + " : " + nilaiMatkul[i]);
        }
    }
    
    public static int hitungTotal(int nilaiMatkul[]){
        int totalNilai = 0;
        for (int i = 0; i < nilaiMatkul.length; i++) {
            totalNilai += nilaiMatkul[i];
        }
        return totalNilai;
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan jumlah mahasiswa: ");
        int jmlMahasiswa = sc.nextInt();
        int nilaiMatkul[] = new int[jmlMahasiswa];
        isiArray(nilaiMatkul, sc);
        tampilArray(nilaiMatkul);
        int totalNilai = hitungTotal(nilaiMatkul);

        System.out.println();
        System.out.println("Total nilai semua mahasiswa: " + totalNilai);
        sc.close();
    }
}
