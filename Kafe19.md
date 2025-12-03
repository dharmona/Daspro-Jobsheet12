#   Percobaan 1 : Membuat Fungsi Tanpa Parameter

---

##  Soal

1.  Apakah fungsi tanpa parameter selalu harus bertipe void?
2.  Apakah daftar menu pada program kafe dapat ditampilkan tanpa menggunakan fungsi Menu()? Modifikasi kode program tersebut untuk dapat menampilkan daftar menu tanpa menggunakan fungsi!
3.  Jelaskan keuntungan menggunakan fungsi Menu() dibandingkan menulis semua perintah penampilan menu langsung di dalam fungsi main.
4.  Uraikan secara singkat alur eksekusi program ketika fungsi Menu() dipanggil dari main (mulai dari program dijalankan sampai daftar menu tampil di layar).

---

##  Jawaban

Berikut versi **jawaban singkat dalam bentuk paragraf**:

1. **Fungsi tanpa parameter tidak harus bertipe void** karena tipe fungsi ditentukan oleh apakah ia mengembalikan nilai atau tidak. Jika mengembalikan nilai maka menggunakan tipe data tertentu, dan jika tidak mengembalikan nilai baru menggunakan void.

2. **Daftar menu tetap bisa ditampilkan tanpa fungsi Menu()**, yaitu dengan menuliskan langsung perintah output di dalam fungsi main. Misalnya cukup menuliskan `System.out.print()` untuk setiap item menu langsung di main tanpa memanggil fungsi terpisah.

3. **Keuntungan menggunakan fungsi Menu()** adalah kode menjadi lebih rapi, mudah dipelihara, dan tidak perlu menulis ulang menu jika ingin menampilkannya berkali-kali. Dengan fungsi khusus, perubahan menu juga cukup dilakukan di satu tempat sehingga program lebih efisien dan terstruktur.

4. **Alur eksekusi ketika Menu() dipanggil** dimulai dari main, kemudian saat mencapai pemanggilan fungsi, eksekusi berpindah ke fungsi Menu() yang menampilkan daftar menu. Setelah selesai menjalankan semua perintah di dalam Menu(), eksekusi kembali lagi ke main untuk melanjutkan perintah berikutnya.


---