import java.util.Scanner;
public class RoyalDelishMain { 
    public static void main(String[] args) {  
        Scanner sc = new Scanner(System.in); 
        Antrian antrean = new Antrian(); // membuat objek baru antrean untuk daftar pembeli
        DaftarPesanan daftar = new DaftarPesanan(); // membuat objek baru untuk daftar pesanan 
        int pilih; // variabel untuk menampung pilihan menu dari user
        do { // menampilkan menu
            System.out.println("\nSISTEM ANTRIAN ROYAL DELISH");
            System.out.println("1. Tambah Antrian");
            System.out.println("2. Cetak Antrian");
            System.out.println("3. Hapus Antrian dan Pesan");
            System.out.println("4. Laporan Pesanan");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu : ");
            pilih = sc.nextInt(); sc.nextLine(); // membaca input pilihan user
switch (pilih) {
        case 1: // input data pembeli baru
            System.out.print("Nama Pembeli : ");
            String nama = sc.nextLine();
            System.out.print("No HP : ");
            String hp = sc.nextLine();
            antrean.tambah(nama, hp); // menambahkan pembeli ke antrian
break;
        case 2:
            antrean.cetak(); // menampilkan seluruh data pembeli
break;
        case 3:
            NodePembeli hapus = antrean.hapus(); // menghapus pembeli dr antrian depan
            if (hapus != null) {
                // input data pesanan pembeli yang barusan dihapus
            System.out.print("Kode Pesanan : ");
            String kode = sc.nextLine();
            System.out.print("Nama Pesanan : ");
            String np = sc.nextLine();
            System.out.print("Harga : ");
            int h = sc.nextInt(); sc.nextLine();
            Pesanan p = new Pesanan(kode, np, h); // buat objek baru pesanan
            daftar.tambah(p); // menyimpan pesanan
            System.out.println(hapus.data.namaPembeli + " telah memesan " + np); } // menampilkan info pesanan 
break;
        case 4:
            daftar.laporan(); // menampilkan daftar laporan
break;
        case 0:
            System.out.println("Keluar.."); // keluar dari pilihan
break;
default:
            System.out.println("Pilihan tidak valid.");} // ini terjadi jika user menginput selain pilihan
        } while (pilih != 0); // Mengulang user sampai pilih 0
        sc.close(); 
 } }