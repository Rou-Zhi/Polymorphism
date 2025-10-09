public class Motor {
     public String tipeTransmisi;
     public String tipeBaterai;
     public String masaMaintainance;
     public String[] merk = new String[100];
     public int jmlMerk = 0;

     public Motor(String tipeTransmisi, String tipeBaterai, String masaMaintainance) {
          this.tipeTransmisi = tipeTransmisi;
          this.tipeBaterai = tipeBaterai;
          this.masaMaintainance = masaMaintainance;
     }
   
     String getTipeTransmisi() {
          return tipeTransmisi;
     }

     String getTipeBaterai() {
          return tipeBaterai;
     }
   
     String getMasaMaintainance() {
          return masaMaintainance;
     }
   
     void addMerk(String m) {
          this.merk[jmlMerk] = m;
          jmlMerk++;
     }   

     void tampilkanSpek() {
          System.out.println("Tipe Transmisi : " + tipeTransmisi);
          System.out.println("Tipe Baterai : " + tipeBaterai);
          System.out.println("Masa Maintainance : " + masaMaintainance);
          System.out.println("Daftar Merk:");
          for(int i = 0; i < jmlMerk; i++) {
            System.out.println(" - " + merk[i]);
          }
          System.out.println();
     }
}