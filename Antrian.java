public class Antrian {
    // pointer awal (head) dan akhir (tail) dari antrean (double linked list)
    NodePembeli head, tail;
    int jumlahAntrian = 0; // counter jumlah antrian

    // method untuk menambah pembeli baru ke antrean
public void tambah(String nama, String hp) {
    jumlahAntrian++;   // setiap kali tambah, naik 1
    NodePembeli baru = new NodePembeli(jumlahAntrian, new Pembeli(nama, hp)); // buat node baru
    if (head == null) head = tail = baru; // jika list kosong, head & tail menunjuk node baru
    else {
        tail.next = baru; // sambungkan node baru ke ujung list
        baru.prev = tail; // set pointer prev ke node sebelumnya
        tail = baru; } // geser tail ke node baru
    System.out.println("Antrian berhasil ditambahkan dengan nomor: " + jumlahAntrian); }

    // method untuk mencetak seluruh antrean pembeli
public void cetak() {
    System.out.println("Daftar Antrian Pembeli");
    NodePembeli temp = head; // mulai node pertama
    while (temp != null) {
    System.out.println(temp.noAntrian + " | " + temp.data.namaPembeli + " | " + temp.data.noHp);
    temp = temp.next; } } // maju ke node berikutnya

     // method untuk menghapus pembeli dari antrean (FIFO → hapus dari head)
public NodePembeli hapus() {
        if (head == null) return null; // jika kosong, return null
        NodePembeli hapus = head;// simpan node yang akan dihapus
        head = head.next;// geser head ke node berikutnya
        if (head != null) head.prev = null; // jika masih ada node, prev direset
        else tail = null; // jika kosong, tail juga null
        return hapus; }} // kembalikan node yang dihapus