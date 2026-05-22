public class Antrian {
    // pointer awal (head) dan akhir (tail) dari antrean (double linked list)
    NodePembeli head, tail;
    int jumlahAntrian = 0; // counter jumlah antrian

    // MODIFIKASI: Konstruktor otomatis isi 4 data dummy pembeli 
    public Antrian() {
        tambah("Andi", "081234567890");   
        tambah("Budi", "082345678901");   
        tambah("Citra", "083456789012"); 
        tambah("Dewi", "084567890123"); }
        
    // method untuk menambah pembeli baru ke antrean
    public void tambah(String nama, String hp) {
        jumlahAntrian++;   // setiap kali tambah, naik 1
        NodePembeli baru = new NodePembeli(jumlahAntrian, new Pembeli(nama, hp)); // buat node baru
        if (head == null) head = tail = baru; // jika list kosong, head & tail menunjuk node baru
        else {
        tail.next = baru; // sambungkan node baru ke ujung list
        baru.prev = tail; // set pointer prev ke node sebelumnya
        tail = baru;      // geser tail ke node baru
}
        System.out.println("Antrian berhasil ditambahkan dengan nomor: " + jumlahAntrian);
    }
    // method untuk mencetak seluruh antrean pembeli
    public void cetak() {
        System.out.println("Daftar Antrian Pembeli");
        NodePembeli temp = head; // mulai node pertama
        while (temp != null) {
        System.out.println(temp.noAntrian + " | " + temp.data.namaPembeli + " | " + temp.data.noHp);
        temp = temp.next; // maju ke node berikutnya
        } }
    // method untuk menghapus pembeli dari antrean (FIFO → hapus dari head)
    public NodePembeli hapus() {
        if (head == null) return null; // jika kosong, return null
        NodePembeli hapus = head;      // simpan node yang akan dihapus
        head = head.next;              // geser head ke node berikutnya
        if (head != null) head.prev = null; // jika masih ada node, prev direset
        else tail = null;              // jika kosong, tail juga null
        return hapus;                  // kembalikan node yang dihapus
    }
    //METHOD BARU: cek posisi antrean berdasarkan nama pembeli 
    public void cekPosisi(String nama) {
        if (head == null) { // jika antrean kosong (head == null)
            System.out.println("Antrean kosong.");
            return; // keluar dari method
        }
        NodePembeli temp = head; // pointer temp mulai dari node pertama / head
        while (temp != null) { // loop selama masih ada node
            if (temp.data.namaPembeli.equalsIgnoreCase(nama)) { // cek apakah nama cocok
                System.out.println(nama + " berada di antrean ke-" + temp.noAntrian); // menampilkan posisi antrian
                return; // keluar dari method
            }
            temp = temp.next; } // geser pointer ke node berikutnya
        System.out.println("Pembeli dengan nama " + nama + " tidak ditemukan."); // jika loop selesai tapi nama tidak ada, tutup method cekPosisi
    }}