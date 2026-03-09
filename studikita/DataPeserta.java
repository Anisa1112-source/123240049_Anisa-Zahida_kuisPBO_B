/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package studikita;

/**
 *
 * @author Praktikum
 */
public class DataPeserta {
    private String idDataPeserta ;
    private String nama;
    private String nomorTelepon;
    
    //variabell membuat id nya
    private static int counter = 1;
    
    //constructor
    public DataPeserta(String nama, String nomorTelepon) {
    this.nama = nama;
    this.nomorTelepon = nomorTelepon;
    // membuat id otomatis nya
    this.idDataPeserta = String.format("P%03d",counter);
        counter ++;
    }
    
    //getter
    public String getNama(){
        return nama;
    }
    public String getNomorTelepon(){   
        return nomorTelepon;
  }
    public String getidDataPeserta(){
        return idDataPeserta;
          }
}
