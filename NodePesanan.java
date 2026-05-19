public class NodePesanan {
    // Menyimpan dataPesanan
    Pesanan data;
    // Pointer ke node sebelumnya dan berikutnya (double linkedlist)
    NodePesanan prev, next;
    // konstruktor untuk mengisi node dengan objek Pesanan
    public NodePesanan(Pesanan p) {
        this.data = p; } }