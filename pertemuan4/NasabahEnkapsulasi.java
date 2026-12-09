/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pertemuan4;

/**
 *
 * @author LENOVO
 */
public class NasabahEnkapsulasi {

    private String Nama;
        private String Pin;
        private RekeningEnkapsulasi[] daftarRekening;
        private int jumlahRekening = 0;
        
        public NasabahEnkapsulasi(String nama, String pin, int kapasitas) {
            this.Nama = nama;
            this.Pin = pin;
            this.daftarRekening = new RekeningEnkapsulasi[kapasitas];
        }
        
        public void tambahRekening(RekeningEnkapsulasi rek) {
            if (jumlahRekening < daftarRekening.length) {
                daftarRekening[jumlahRekening] = rek;
                jumlahRekening++;
            }
        }
        
        public boolean verifikasiPin(String inputPin) {
            return this.Pin.equals(inputPin);
        }
        
        public String getNama() {
            return Nama;
        }
        
        // method baru untuk mencari rekening berdasarkan nama bank
        public RekeningEnkapsulasi cariRekeningBerdasarkanBank(String namaBank) {
            for (int i = 0; i < jumlahRekening; i++) {
                //cek apakah nomor rekening mengandung nama bank yang diinput(misal : "BCA")
                if (daftarRekening[i].getRekeningNomor().toUpperCase().contains(namaBank.toUpperCase())) {
                        return daftarRekening[i];
                }
            }
            return null; //kalau bannk tidak ditemukan di daftar ini
        }
}
