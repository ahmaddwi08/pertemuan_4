/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pertemuan4;

/**
 *
 * @author LENOVO
 */
public class RekeningEnkapsulasi {
    
    private String nomorRekening;
    private double Saldo;
    
    public RekeningEnkapsulasi(String nomorRekening, double saldo) {
        this.nomorRekening = nomorRekening;
        if (saldo >= 0) {
            this.Saldo = saldo;
        }else {this.Saldo = 0;
        }
    }
    
    public void setNama(String noRek){
        if (noRek == null || noRek.trim().isEmpty()){
            System.out.println("Nama Tidak Boleh Kosong!");
        }else{
            this.nomorRekening = noRek;
        }
    }
    public void setSaldo(double saldo){
        if(saldo < 0){
            System.out.println("Saldo Tidak Boleh Negatif");
        }else {
            this.Saldo = saldo;
        }
    }
    public String getRekeningNomor() {
        return nomorRekening;
    }
    
    public double getSaldo() {
        return Saldo;
    }
    
    public void Setor(double jumlah) {
        if (jumlah > 0) {
            Saldo += jumlah;
            System.out.println(" setor berhasil saldo anda :"+ Saldo);
    }else {
        System.out.println("setor gagal");
        }
    }
    
    public void tarik(double jumlah) {
        if (jumlah > 0) {
            if (Saldo >= jumlah) {
                Saldo -= jumlah;
                System.out.println("tark tinai berhasil sisa saldo " + Saldo);
            }else {
                System.out.println("nominal setor tidak valid");
            }
        }else {
            System.out.println(" nominal penarikan tidak valid ");
        }
    }
    
}

