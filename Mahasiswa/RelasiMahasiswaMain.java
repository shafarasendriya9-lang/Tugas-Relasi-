/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package shafa;

/**
 *
 * @author LKS_2022
 */
public class RelasiMahasiswaMain {
    public static void main(String[] argv){
        Matakuliah mk1 = new Matakuliah("OOP",7);
        Matakuliah mk2 = new Matakuliah("Basis Data", 6);
        Matakuliah mk3 = new Matakuliah("Bahasa Inggris",3);
        Matakuliah mkArr[] = {mk1, mk2, mk3};
        Mahasiswa mhs = new Mahasiswa("Shafa", mkArr);
        mhs.tampilData();
    }
}
