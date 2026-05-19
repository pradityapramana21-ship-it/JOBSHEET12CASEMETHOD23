public class DaftarPesanan {
    NodePesanan head, tail; // pointer awal dan akhir daftar pesanan (double linked list)
    public void tambah(Pesanan p) { // method untuk menambah pesanan baru
    NodePesanan baru = new NodePesanan(p); // buat node baru
    if (head == null) head = tail = baru;  // jika list kosong, head dan tail menunjuk node baru
    else {
        tail.next = baru;  // menyambungkan node baru ke ujung list
        baru.prev = tail; // set pointer prev ke node sebelumnya
        tail = baru; } }  // geser tail ke node baru

        // method untuk mencetak laporan pesanan dengan urut namaPesanan (bubble sort)
public void laporan() {
    if (head == null) return; // jika list kosong, langsung keluar
        boolean tukar; // menandai apakah ada pertukaran data
    do {
        tukar = false; // reset flag setiap iterasi
        NodePesanan temp = head; // mulai dari node pertama
        // loop untuk membandingkan node saat ini dengan node berikutnya
    while (temp.next != null) {
         // jika namaPesanan lebih besar daripada node berikutnya → tukar
    if (temp.data.namaPesanan.compareTo(temp.next.data.namaPesanan) > 0) {
        Pesanan tempData = temp.data; // simpan data sementara
        temp.data = temp.next.data;  // tukar data dgn node berikutnya
        temp.next.data = tempData; // masukkan data sementara ke node berikutnya
        tukar = true; } // menandai bahwa ada pertukaran
        temp = temp.next; } // maju ke node berikutnya
        } while (tukar); // ulangi sampai tidak ada pertukaran 
    System.out.println("LAPORAN PESANAN (URUT NAMA PESANAN)");
    NodePesanan tempCetak = head; // mulai dari node pertama
        while (tempCetak != null) {
             // Menampilkan kode, nama, dan harga pesanan
    System.out.println(tempCetak.data.kodePesanan + " | " 
    + tempCetak.data.namaPesanan + " | " + tempCetak.data.harga);
    tempCetak = tempCetak.next; } } } // maju ke node berikutnya