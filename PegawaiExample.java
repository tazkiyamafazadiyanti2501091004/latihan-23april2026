/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication2;
import java.util.Scanner;
/**
 *
 * @author Lenovo
 */
public class PegawaiExample {
    public static void main(String[] args) {
        Pegawai p1 = new Pegawai ("001", "Budi", "IIIB");
        Pegawai p2 = new Pegawai ("002", "Alif", "IIIB");
        Pegawai p3 = new Pegawai ("003", "Cici", "IIIC");

        Scanner input = new Scanner(System.in);
        int pilih;

        do {
            System.out.println("\n=== MENU PEGAWAI ===");
            System.out.println("1. Tampil Pegawai 1");
            System.out.println("2. Tampil Pegawai 2");
            System.out.println("3. Tampil Pegawai 3");
            System.out.println("4. Tampil Semua");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            pilih = input.nextInt();

            switch (pilih) {
                case 1:
                    p1.tampil();
                    break;
                case 2:
                    p2.tampil();
                    break;
                case 3:
                    p3.tampil();
                    break;
                case 4:
                    System.out.println("\n--- Semua Data ---");
                    p1.tampil();
                    System.out.println();
                    p2.tampil();
                    System.out.println();
                    p3.tampil();
                    break;
                case 0:
                    System.out.println("Program selesai.");
                    break;
                default:
                    System.out.println("Menu tidak ada!");
            }

        } while (pilih != 0);
    }
}
