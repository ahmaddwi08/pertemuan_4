/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pertemuan4;

/**
 *
 * @author LENOVO
 */
public class Sistem_ATM_Enkapsulasi {
    public static void main(String[] args) {
        //1. buat nasabah 1 (budi)
        NasabahEnkapsulasi Budi = new NasabahEnkapsulasi("Budi","1234", 2);
        RekeningEnkapsulasi rekBriBudi = new RekeningEnkapsulasi("Bri -201001a",15000000);
        Budi.tambahRekening(rekBriBudi);
        // contoh tambah rekening
        RekeningEnkapsulasi rekBriBapakBudi = new RekeningEnkapsulasi("Bri -201001b",10000000);
        Budi.tambahRekening(rekBriBapakBudi);
        
        //2.buat nasabah 2 (Yanto)
        NasabahEnkapsulasi Yanto = new NasabahEnkapsulasi("Yanto","5678", 2);
        RekeningEnkapsulasi rekBcaYanto = new RekeningEnkapsulasi("Bca -201002",1800000);
        Yanto.tambahRekening(rekBcaYanto);
        
        //3.nuat nasabah 2 (yani)
        NasabahEnkapsulasi Yani = new NasabahEnkapsulasi( " Yani","91011",2);
        RekeningEnkapsulasi rekMandiriyani = new RekeningEnkapsulasi(" Mandiri -201003",2000000);
        Yani.tambahRekening(rekMandiriyani);
        
        //masukkan semua nasabah kedalam array database ATM
        NasabahEnkapsulasi[] databaseBank = new NasabahEnkapsulasi[10];
        databaseBank[0] = Budi;
        databaseBank[1] = Yanto;
        databaseBank[2] = Yani;
        
        //4.buat satu mesin ATM untuk melayani seluruh database tersebut
        ATM_Enkapsulasi mesinATMpusat = new ATM_Enkapsulasi(databaseBank);
        
        //jalankan mesin ATM nya sekali aja
        mesinATMpusat.mulai();
        
    }
    
}
