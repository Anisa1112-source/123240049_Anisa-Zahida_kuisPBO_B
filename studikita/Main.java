/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package studikita;

/**
 *
 * @author Praktikum
 */
public class Main {
    import java.util*;
    
    public class Main {
        public static void main(String[] args){
            
            Scanner input = new Scanner(System.in);
            
            //array buat nyimpan semua datanya
            ArrayList<String> namaPeserta = new ArrayList<>();
            ArrayList<String> nomorTelepon= new ArrayList<>();
            ArrayList<Double> hargaKhusus= new ArrayList<>();
            ArrayList<Boolean> jenispaket(1 = Online / 2 = Offline / 3 = Bundle) = new ArrayList<> ();
            
            int pilihan;
            do {
                System.out.println("\n===SISTEM KURSUS===");
                System.out.println("1. Daftar Peserta ");
                System.out.println("2. Keluar");
                System.out.print("Pilih menu: ");
                pilihan = input.nextlnt();
                input.nexLine();
                
                if (pilihan == 1){
                  try {
                      
                      //inpiut nama
                      System.out.print("Nama Peserta:");
                      String nama = input.nextLine();
                      
                      //input nomorTelepon
                      System.out.print("Nomor Telepon:");
                      String telp = input.nextLine();
                      
                      //validasi nomor telepon angka
                      if(!telp.matches("[0-9]+")) {
                          System.out.println("error:Nomor Telepon harus angka!");
                          
                          continue;
                      }
                  }
                  Peserta p = new Peserta(nama,telp);
                  
                  //input harga
                  System.out.print("Harga Dasar :");
                  double harga input.nextDouble();
                  
                  //pilih paket
                  System.out.println("Jenis Paket");
                  System.out.println("1. Online");
                  System.out.println("2. Ofline");
                  System.out.println("3.Bundle");
                  System.out.print("pilih:");
                  int jenis = input.nextInt();
                  
                  PaketKursus paket;
                  
                  if (jenis == 1){
                      paket = new Online(harga);
                      akses.add(false);
                  } else {
                      paket = new Ofline(harga);
                      akses.add(false);
                  } 
                  
                  //simpan data
                  namaPeserta.add(p.getNama());
                  namaPaket.add(paket.getNamaPaket());
                  totalBiaya.add(paket.hitungTotalBiaya());
                  System.out.println("Peserta Berhasil diTambahkan!");
            } catch (DataPaketTidakValidException e){
                    System.out.println("Error: " + e.getMessage());
                    }  
            }
            
        } while (pilihan!=2);
        
        //buat na,i[in rekap
        
        System.out.println("\n===REKAP PESERTA===");
        
        for (int i = 0; i <namaPeserta.size(); i++){
        
        System.out.println("Nama Peserta : " + namaPeserta.get(i));
            System.out.println("Paket   : " +namaPaket.get(i));
            System.out.println("Total Biaya : " + totalBiaya.get(i));
        
       
    }
        System.out.println(".....................");
    }
    }
    
}
