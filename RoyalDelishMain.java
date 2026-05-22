import java.util.Scanner;
public class RoyalDelishMain {
public static void main(String[] args) {  
    Scanner sc = new Scanner(System.in); 
    Antrian antrean = new Antrian(); // membuat objek baru antrean, otomatis isi 4 data dummy
    DaftarPesanan daftar = new DaftarPesanan(); // membuat objek baru untuk daftar pesanan 
    int pilih; // variabel untuk menampung pilihan menu dari user
        do { 
            // tampilkan menu utama
    System.out.println("\nSISTEM ANTRIAN ROYAL DELISH");
    System.out.println("1. Tambah Antrian");
    System.out.println("2. Cetak Antrian");
    System.out.println("3. Hapus Antrian dan Pesan");
    System.out.println("4. Laporan Pesanan");
    System.out.println("5. Cek Posisi Antrean"); // menu baru
    System.out.println("0. Keluar");
    System.out.print("Pilih menu : ");
    pilih = sc.nextInt(); 
    sc.nextLine(); // buang newline agar input berikutnya tidak lompat
switch (pilih) {
    case 1: // input data pembeli baru
        System.out.print("Nama Pembeli : ");
        String nama = sc.nextLine();
        System.out.print("No HP : ");
        String hp = sc.nextLine();
        antrean.tambah(nama, hp); // menambahkan pembeli ke antrean
break;
    case 2: // cetak seluruh antrean
        antrean.cetak();
break;
    case 3: 
        NodePembeli hapus = antrean.hapus();  // menghapus pembeli dr antrian depan
        if (hapus != null) {
            // input data pesanan pembeli yang barusan dihapus
        System.out.print("Kode Pesanan : ");
        String kode = sc.nextLine();
        System.out.print("Nama Pesanan : ");
        String np = sc.nextLine();
        System.out.print("Harga : ");
        int h = sc.nextInt(); 
        sc.nextLine();
        Pesanan p = new Pesanan(kode, np, h); // buat objek barupesanan
        daftar.tambah(p); // simpan pesanan ke daftar
        System.out.println(hapus.data.namaPembeli + " telah memesan " + np); // menampilkan info pesanan 
        } else {
        System.out.println("Antrean kosong."); } // hapus antrian untuk menangani kondisi jika antrean kosong
break;
    case 4: // tampilkan laporan pesanan
        daftar.laporan();
break;
    case 5: // Modifikasi cek posisi antrean berdasarkan nama
        System.out.print("Masukkan nama pembeli: ");
        String cariNama = sc.nextLine();
        antrean.cekPosisi(cariNama); // panggil method cekPosisi lewat objek antrean
break;
    case 0: // keluar dari program
        System.out.println("Keluar..");
break;
    default: // jika input tidak sesuai menu
        System.out.println("Pilihan tidak valid."); }
    } while (pilih != 0); // loop sampai user pilih 0
        sc.close();  } }