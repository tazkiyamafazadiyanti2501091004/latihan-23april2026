/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication2;
/**
 *
 * @author Lenovo
 */
public class Pegawai {
    private String nik;
    private String nama;
    private String golongan;
    private double gajiPokok;
    private double tunjangan;
    private double potongan;
    private double gajiBersih;

    public Pegawai (String nik, String nama, String golongan) {
        this.nik = nik;
        this.nama = nama;
        this.golongan = golongan;
        
        hitungGaji();
    }

    public void hitungGaji() {
        if (golongan.equalsIgnoreCase("IIIA")) {
            gajiPokok = 2000000;
        } else if (golongan.equalsIgnoreCase("IIIB")) {
            gajiPokok = 2500000;
        } else if (golongan.equalsIgnoreCase("IIIC")) {
            gajiPokok = 3000000;
        } else {
            gajiPokok = 0;
        }

        tunjangan = 0.1 * gajiPokok;
        potongan = 0.02 * (gajiPokok + tunjangan);
        gajiBersih = gajiPokok + tunjangan - potongan;
    }

    public void tampil() {
        System.out.println("NIK         : " + nik);
        System.out.println("Nama        : " + nama);
        System.out.println("Golongan    : " + golongan);
        System.out.println("Gaji Pokok  : " + gajiPokok);
        System.out.println("Tunjangan   : " + tunjangan);
        System.out.println("Potongan    : " + potongan);
        System.out.println("Gaji Bersih : " + gajiBersih);
    }
}
