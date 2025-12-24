/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package yuliuspbo;

/**
 *
 * @author ICEBEAR
 */
public abstract class Penumpang {
    protected String nama;
    protected String tujuan;
    protected double hargaDasar;

    public Penumpang(String nama, String tujuan, double hargaDasar) {
        this.nama = nama;
        this.tujuan = tujuan;
        this.hargaDasar = hargaDasar;
    }

    // Abstract method
    public abstract double hitungHargaTiket();

    // Overloading method
    public void tampilkanData() {
        System.out.println("Nama     : " + nama);
        System.out.println("Tujuan  : " + tujuan);
        System.out.println("Harga   : " + hitungHargaTiket());
    }

    public void tampilkanData(String tipe) {
        tampilkanData();
        System.out.println("Tipe    : " + tipe);
    }
}
