#   Percobaan 1 : Membuat Fungsi Tanpa Parameter

---

##  Soal

1.  Apakah fungsi tanpa parameter selalu harus bertipe void?
2.  Apakah daftar menu pada program kafe dapat ditampilkan tanpa menggunakan fungsi Menu()? Modifikasi kode program tersebut untuk dapat menampilkan daftar menu tanpa menggunakan fungsi!
3.  Jelaskan keuntungan menggunakan fungsi Menu() dibandingkan menulis semua perintah penampilan menu langsung di dalam fungsi main.
4.  Uraikan secara singkat alur eksekusi program ketika fungsi Menu() dipanggil dari main (mulai dari program dijalankan sampai daftar menu tampil di layar).

---

##  Jawaban

1. **Tidak selalu.**
   Fungsi yang tidak memiliki parameter **boleh saja mengembalikan nilai** atau tidak sama sekali.

   * Kalau fungsi **mengembalikan nilai**, maka **tidak menggunakan `void`**.
   * Kalau fungsi **tidak mengembalikan nilai apa pun**, baru menggunakan `void`.

2. **Bisa tanpa fungsi Menu().**
   Caranya adalah dengan **memindahkan seluruh perintah yang ada di dalam fungsi `Menu()` langsung ke dalam `main()`**, sehingga menu tetap bisa tampil walaupun tanpa dipanggil lewat fungsi.

3. **Keuntungan memakai fungsi `Menu()` antara lain:**

   * Program jadi **lebih rapi dan terstruktur** karena setiap tugas punya fungsi sendiri.
   * **Kode tidak perlu ditulis berulang-ulang**, cukup panggil fungsinya saja.
   * Lebih **mudah diperbaiki** jika suatu saat ada perubahan pada menu.

4. **Alur kerja program saat `Menu()` dipanggil:**

   * Program mulai dijalankan dari fungsi `main()`.
   * Di dalam `main()`, perintah `Menu();` dipanggil.
   * Program pindah sementara ke fungsi `Menu()`.
   * Semua perintah `System.out.println()` di dalam `Menu()` dijalankan satu per satu.
   * Setelah selesai, program kembali lagi ke `main()`.
   * Program melanjutkan baris berikutnya sampai akhirnya selesai.

---

#   Percobaan 2 : Membuat Fungsi Dengan Parameter

---

##  Soal

1.  Apakah kegunaan parameter di dalam fungsi?  
2.  Jelaskan mengapa pada percobaan ini fungsi _Menu()_ menggunakan parameter _namaPelanggan_ dan _isMember_? 
3.  Apakah parameter sama dengan variabel? Jelaskan. 

---

##  Jawaban

1. **Parameter berfungsi sebagai jalan masuk data ke dalam fungsi.**
   Dengan parameter, fungsi bisa bekerja menggunakan nilai yang dikirim dari luar, jadi fungsinya tidak kaku.

2. Karena fungsi `Menu()` pada percobaan ini membutuhkan **nama pelanggan dan status member**, supaya:

   * Tampilan menunya bisa **menyesuaikan dengan pengguna**
   * Output menjadi **lebih fleksibel dan personal**

3. **Parameter dan variabel memang mirip, tapi tidak sama:**

   * **Parameter** ditulis di bagian definisi fungsi.
   * **Variabel** ditulis di dalam blok program seperti `main`, `loop`, atau fungsi.
   * **Parameter bertugas menerima nilai dari luar fungsi**, sedangkan **variabel menyimpan data di dalam program**.

---

#   Percobaan 3 : Membuat Fungsi dengan Nilai Kembalian

---

##  Soal

1.  Jelaskan secara singkat kapan suatu fungsi membutuhkan nilai kembalian (return value) dan kapan fungsi tidak perlu mengembalikan nilai. Berikan minimal satu contoh dari program kafe pada Percobaan 3 untuk masing-masing kasus.
2.  Fungsi _hitungTotalHargaNoAbsen_ saat ini mengembalikan total harga berdasarkan _pilihanMenu_ dan _jumlahPesanan_. Sebutkan tipe data nilai kembalian dan dua buah parameter yang digunakan fungsi tersebut. Jelaskan arti masing-masing parameter dalam konteks program kafe.
3.  Modifikasi kode di atas sehingga fungsi _hitungTotalHarga_ dapat menerima kodePromo. Jika kodePromo adalah "DISKON50", maka mendapat diskon 50% dari _totalHarga_ dan tampilkan diskon. Jika kodePromo adalah "DISKON30", maka mendapat diskon 30% dari _totalHarga_ dan tampilkan diskon. Jika tidak ada kode promo yang berlaku, tampilkan kode invalid dan tidak ada pengurangan total harga _totalHarga_.
4.  Modifikasi kode di atas sehingga bisa memilih beberapa jenis menu berbeda serta menampilkan total keseluruhan pesanan. Bagaimana memodifikasi program sehingga pengguna dapat: memesan lebih dari satu jenis menu (misalnya menu 1 dan 3 sekaligus), dan menampilkan total keseluruhan pesanan (gabungan dari semua jenis menu)? 

---

##  Jawaban

1. **Fungsi perlu nilai kembalian jika hasilnya ingin digunakan lagi.**
   Misalnya fungsi `hitungTotalHarga()` karena hasil hitungannya dipakai di luar fungsi.

   **Fungsi tidak perlu nilai kembalian (void)** jika hanya menampilkan sesuatu saja, misalnya fungsi `Menu()` yang hanya mencetak tampilan menu.

2. * **Tipe data nilai kembaliannya adalah `int`** karena total harga berupa angka bulat.
   * Dua parameternya yaitu:

     * `pilihanMenu` → untuk menentukan menu apa yang dipilih.
     * `jumlahPesanan` → untuk menentukan berapa banyak menu yang dipesan.

3. ✅ **Sudah dimodifikasi sesuai perintah.**

4. ✅ **Sudah dimodifikasi agar bisa memesan lebih dari satu menu dan menghitung total keseluruhan.**


---

#   Percobaan 4 : Fungsi Varargs

---

##  Soal

1.  Jelaskan mengapa penulisan parameter di praktikum 4 ditulis dengan _String... namaPengunjung_!
2.  Modifikasi method _daftarPengunjung_ menggunakan _for-each_ loop.
3.  Bisakah menggunakan dua tipe data _varaargs_ dalam satu fungsi? Jelaskan jawaban Anda berdasarkan aturan _varargs_ di Java, dan berikan contohnya!
4.  Jelaskan apa yang terjadi jika fungsi _daftarPengunjung_ dipanggil tanpa argumen. Apakah program akan error saat kompilasi, error saat dijalankan, atau tetap berjalan? Jika tetap berjalan, bagaimana output yang dihasilkan?

---

##  Jawaban

1. Penulisan `String... namaPengunjung` berarti:

   * Fungsi bisa menerima **jumlah data yang tidak tetap**
   * Bisa 1 data, banyak data, bahkan **tanpa data sama sekali**
   * Di dalam fungsi, data tersebut otomatis dianggap **sebagai array**

2. ✅ **Sudah dimodifikasi menggunakan perulangan `for-each`.**

3. **Tidak bisa menggunakan dua varargs dalam satu fungsi.**
   Karena:

   * Varargs diubah menjadi array oleh Java
   * Jika ada dua varargs, Java **tidak bisa membedakan data masuk ke yang mana**
   * Aturan Java: **varargs hanya boleh satu dan harus di parameter terakhir**

4. Jika fungsi dipanggil tanpa argumen:

   * **Tidak akan error**
   * Program tetap berjalan normal
   * Varargs dianggap sebagai **array kosong**
   * Perulangan tidak dijalankan

   Output yang muncul hanya bagian judulnya saja, misalnya:

   ```
   Daftar Nama Pengunjung :
   ```

---

#   Percobaan 5 : Pembuatan Kode Program, dengan Fungsi versus Tanpa Fungsi

---

##  Soal

1.  Sebutkan tahapan dan urutan eksekusi program pada Percobaan 5, mulai dari program dijalankan hingga menampilkan luas persegi panjang dan volume balok!
2.  Tuliskan output yang dihasilkan program HitungBalokNoAbsen jika pengguna memasukkan panjang = 4, lebar = 3, dan tinggi = 5. Jelaskan secara singkat alur jalannya program sampai output tersebut muncul.
3.  Apakah output dari program di bawah ini kemudian jelaskan alur jalannya program tersebut!

    ```java
        public class programKu{
            public static void TampilHinggaKei(int i){
                for(int j = 1; j <= i; j ++){
                    System.out.print(j);
                }
            }

            public static int Jumlah(int bil1, int bil2){
                return (bil1 + bil2);
            }

            public static void TampilJumlah(int bil1, int bil2){
                TampilHinggaKei(Jumlah(bil1, bil2));
            }

            public static void main(String[] args){
                int temp = Jumlah(1, 1);
                TampilJumlah(temp, 5)
            }
        }
    ```

4.  Pada saat apakah fungsi yang kita buat harus menggunakan parameter atau tidak? Pada saat apakah fungsi yang kita buat harus memiliki nilai kembalian atau tidak? Jelaskan!
5.  Jelaskan kapan sebuah fungsi sebaiknya menggunakan parameter dan kapan fungsi boleh tanpa parameter, dengan mengacu pada fungsi hitungLuas dan hitungVolume di Percobaan 5.
6.  Jelaskan kapan sebuah fungsi sebaiknya memiliki nilai kembalian (return value) dan kapan tidak perlu memiliki nilai kembalian, dengan mengacu pada fungsi main, hitungLuas, dan hitungVolume.

---

##  Jawaban

1. **Urutan jalannya program:**

   * Program masuk ke `main()`
   * Scanner dibuat
   * User memasukkan panjang, lebar, dan tinggi
   * Program memanggil `HitungLuas(p, l)`
   * Fungsi menghitung luas lalu mengembalikan hasilnya
   * Hasil luas ditampilkan
   * Program memanggil `HitungVolume(t, p, l)`
   * Di dalamnya, luas dihitung ulang lalu dikali tinggi
   * Volume ditampilkan
   * Scanner ditutup dan program selesai

2. **Alurnya:**

   * User mengisi: 4, 3, dan 5
   * Luas = 4 × 3 = 12
   * Volume = 12 × 5 = 60

   **Outputnya:**

   ```
   Masukkan panjang: 4
   Masukkan lebar: 3
   Masukkan tinggi: 5
   Luas Persegi Panjang adalah: 12
   Volume Balok adalah: 60
   ```

3. **Alur program:**

   * `Jumlah(1,1)` menghasilkan 2
   * `TampilJumlah(2,5)` memanggil `Jumlah(2,5)` → hasilnya 7
   * `TampilHinggaKei(7)` mencetak angka dari 1 sampai 7

   **Output:**

   ```
   1234567
   ```

4. **Kapan fungsi perlu parameter?**

   * Jika fungsi membutuhkan data dari luar
     Contoh: `HitungLuas(p, l)`

   **Kapan fungsi tidak perlu parameter?**

   * Jika semua data sudah tersedia di dalam fungsi
   * Atau hanya untuk menampilkan sesuatu

   **Kapan fungsi perlu return?**

   * Jika hasilnya akan digunakan kembali

   **Kapan tidak perlu return?**

   * Jika hanya melakukan aksi seperti menampilkan teks

5. * `HitungLuas(p,l)` **wajib pakai parameter** karena butuh data panjang dan lebar.
   * `HitungVolume(t,p,l)` juga **wajib pakai parameter** karena menghitung dari beberapa data.

   Fungsi tanpa parameter cocok untuk fungsi yang **tidak bergantung pada input pengguna.**

6. * `HitungLuas` **harus punya return** karena hasilnya dipakai lagi.
   * `HitungVolume` **juga harus punya return** karena hasilnya akan ditampilkan.
   * `main` **tidak perlu return** karena hanya mengatur alur program, bukan menghasilkan nilai.

---
