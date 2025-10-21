public class Motor {
     protected String tipeTransmisi;
     protected String tipeBaterai;
     protected String masaMaintainance;
     protected String[] merk = new String[100];
     protected int jmlMerk = 1;

     public Motor(String tipeTransmisi, String tipeBaterai, String masaMaintainance) {
          this.tipeTransmisi = tipeTransmisi;
          this.tipeBaterai = tipeBaterai;
          this.masaMaintainance = masaMaintainance;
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
          for(int i = 1; i < jmlMerk; i++) {
            System.out.println( i + ". " + merk[i]);
          }
          System.out.println();
     }
}