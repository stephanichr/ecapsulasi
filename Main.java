// package: berbeda, bukan class
import base.Produk;


// package: berbeda, bukan subclass - class Main

public class Main {
    public static void main(String[] args) {
        Produk p = new  Produk("Indomie Goreng",  3500,  100, "Makanan");

        System.out.println(p.stok); //public - boleh
        // System.out.println(p.harga); //ERROR - protected, bukan subclass
        // System.out.println(p.kategori); //ERROR - defauld, beda package
        // System.out.println(p.nama); //ERROR - private
        p.tampilkanInfo();
    }
}