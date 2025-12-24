/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package yuliuspbo;
import java.util.Scanner;
/**
 *
 * @author ICEBEAR
 */

    /**
     * @param args the command line arguments
     */
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Nama Penumpang: ");
        String nama = input.nextLine();

        System.out.print("Tujuan: ");
        String tujuan = input.nextLine();

        System.out.print("Harga Dasar: ");
        double harga = input.nextDouble();

        System.out.print("Jenis Penumpang (1 = Reguler, 2 = VIP): ");
        int jenis = input.nextInt();

        Penumpang penumpang;

        if (jenis == 1) {
            penumpang = new PenumpangReguler(nama, tujuan, harga);
            penumpang.tampilkanData("Reguler");
        } else {
            penumpang = new PenumpangVIP(nama, tujuan, harga);
            penumpang.tampilkanData("VIP");
        }

        input.close();
    }
}