/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package studikita;

/**
 *
 * @author Praktikum
 */
public class ValidasiData {
    public class DataPaketTidakValidException extends Exception {
        
    }
    public class PaketKursus(double harga Dasar) throws DataPaketTidakValidException {
        
        //validasi harga tidakboleh 0 atau negatif
        if(hargaDasar <=0){
            throw new
        DataPaketTidakValidException("Harga dasar tidak boleh 0 atau Negatif|");
        }
    
    public DataPaketTidakvalidException(String pesan){
        super(pesan)
    }
    
}
