public class NodePembeli {
    int noAntrian; // nomor antrian pembeli
    Pembeli data; // menyimpan data pembeli
    NodePembeli prev, next; // pointer ke node sebelumnya dan berikutnya (double linked list)
public NodePembeli(int no, Pembeli p) {  // konstruktor untuk mengisi node dengan nomor antrian dan data pembeli
        this.noAntrian = no;
        this.data = p; } }