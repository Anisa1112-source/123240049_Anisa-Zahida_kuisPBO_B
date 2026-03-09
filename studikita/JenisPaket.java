/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package studikita;

/**
 *
 * @author Praktikum
 */
public class JenisPaket {
    public class JenisPaket extends PaketKursus {
        
        //constructor
        publicJenisPaket(double hargaDasar)
     throws DatapaketTidakValidException {
            super(hargaDasar);
            this.namaPaket = "Online";
        }
        public double hitungTotalBiaya(){
            return hargaDasar;
        }
         publicjenisPaket (double hargaDasar)
     throws DataPaketTidakvalidException{
             super(hargaDasar);
             this.namaPaket = "Ofline";
         }
         public double hitungTotalBiaya(){
             return hargaDasar + 50000;
         }
         
          publicjenisPaket (double hargaDasar)
     throws DataPaketTidakvalidException{
             super(hargaDasar);
             this.namaPaket = "Bundle";
         }
         public double hitungTotalBiaya(){
             return hargaDasar + 150000;
   
    }
}
