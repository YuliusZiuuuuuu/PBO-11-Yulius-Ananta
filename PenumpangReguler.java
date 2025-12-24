/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package yuliuspbo;

/**
 *
 * @author ICEBEAR
 */
public class PenumpangReguler extends Penumpang {

    public PenumpangReguler(String nama, String tujuan, double hargaDasar) {
        super(nama, tujuan, hargaDasar);
    }

    // Overriding
    @Override
    public double hitungHargaTiket() {
        return hargaDasar;
    }
}