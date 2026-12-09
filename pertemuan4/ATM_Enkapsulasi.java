/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pertemuan4;
import java.util.Scanner;

/**
 *
 * @author LENOVO
 */
public class ATM_Enkapsulasi {
    private NasabahEnkapsulasi pemilik;
    private NasabahEnkapsulasi[]databaseNasabah; //meyimpan kumpulan semua nasabah
    
    // konstruktor ATM menerima daftar seluruh nasabah
    public ATM_Enkapsulasi(NasabahEnkapsulasi[] databaseNasabah) {
        this.databaseNasabah = databaseNasabah;
    }
    
    public void mulai() {
       //  this.databaseNasabah = databaseNasabah;    #1
        Scanner scanner = new Scanner (System.in);
        
        System.out.println(" selamat datang di mesin ATM ");
        
        //1.user diminta menginput nama bank
        System.out.println("masukkan nama bank");
        String inputBank = scanner.nextLine();
        
        //cari nasabah dan renening yang cocok di seluruh database
        NasabahEnkapsulasi NasabahAktif = null;
        RekeningEnkapsulasi RekeningTerkait = null;
        
        for (int i = 0; i < databaseNasabah.length; i++) {
            //cek apakah nasaabh ke 1 mempunyai rekening di bank tersebut
            RekeningEnkapsulasi rek = databaseNasabah[i].cariRekeningBerdasarkanBank(inputBank);
            if (rek != null) {
                NasabahAktif = databaseNasabah[i];
                RekeningTerkait = rek;
                break; //ketemu, hentikan pencarian
            }
        }
        
        // kalau setelah dicek semeua tidak ada yang cocok
        if (NasabahAktif == null) {
            System.out.println(" maaf, rekening bank " + inputBank + "tidak ditemukan di sistem");
            return; //keluar dari program
        }
        
        System.out.println(" -> rekening ditemukan atas nama: " + NasabahAktif.getNama());
        
        //2.user diminta menginput PIN milik nasabah tersebut 
        int kesempatan = 3;
        boolean isLogin = false;
        
        while (kesempatan > 0) {
            System.out.println("masukkan PIN anda: ");
            String inputPin = scanner.nextLine();
            
            if (NasabahAktif.verifikasiPin(inputPin)) {
                System.out.println("Login berhasil! Halo " + NasabahAktif.getNama());
                isLogin = true;
                break;
            } else {
                kesempatan--;
                System.out.println("PIN salah sisa kesempatan: " + kesempatan );
                if (kesempatan == 0) {
                    System.out.println("\n[PERINGATAN] PIN salah 3 kali. Kartu anda diblokir ");
                    System.exit(0); // end eksekusi
                }
            }
        }
        
        // 3.masuk ke menu transaksi
        if (isLogin) {
            int pilihan = 0;
            do {
                System.out.println("\n~~~~~~~~~~~~~~~~~~~~~~~~~~~");
                System.out.println("   MENU ATM BANK " +inputBank.toUpperCase());
                System.out.println("   No Rek: " + RekeningTerkait.getRekeningNomor());
                System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
                System.out.println("1.cek saldo");
                System.out.println("2.tarik tunai");
                System.out.println("3.setor tunai");
                System.out.println("4.keluar");
                System.out.print("pilih menu (1-4): ");
                pilihan = scanner.nextInt();
            
                switch (pilihan) {
                    case 1:
                        System.out.println("saldo anda saat ini :Rp " + RekeningTerkait.getSaldo() );
                        break;
                    case 2:
                        System.out.println("masukkan jumlah penarikan: Rp ");
                        double jumlahTarik = scanner.nextDouble();
                        RekeningTerkait.tarik(jumlahTarik);
                        break;
                    case 3:
                        System.out.println("masukkan jumlah setor: Rp ");
                        double jumlahSetor = scanner.nextDouble();
                        RekeningTerkait.Setor(jumlahSetor);
                        break;
                    case 4:
                        System.out.println("terima kasih telah menggunakan atm ini");
                        break;
                    default:
                        System.out.println("pilihan tidak valid");
                }
            }while (pilihan  !=4);
            
        }
        scanner.close();
    }
    
}
