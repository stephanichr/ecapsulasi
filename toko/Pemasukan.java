package toko;

import base.Produk; // import class produk dari package elektronik

// package: elektronik (berbeda)- subclass dari Produk
class Pemasukan extends Produk {
// Produk deve essere definito nella stesso package o importato
    private double totalPemasukan;

    public Pemasukan( String nama , double harga , int stok, String kategori) {
        super(nama,harga,stok,kategori);
        this.totalPemasukan = 0;
    }

    void tambahPemasukan(int jumlah) {
        if (jumlah <= stok){
            totalPemasukan += jumlah * harga; // protected - boleh,Karena Pemasukan
            stok -= jumlah; // public-boleh
        } else{
            System.out.println("stok tidak cukup");
        }
    }
    
}