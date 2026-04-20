package base;

public class Kasir {
    
    void cekProduk(Produk p) {
        System.out.println(p.stok); //public - boleh
        System.out.println(p.harga); //protected - boleh
        System.out.println(p.kategori); //defauld - boleh
        // System.out.println(p.nama); //error private
    }
}
