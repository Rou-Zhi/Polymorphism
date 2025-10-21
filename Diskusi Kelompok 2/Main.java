public class Main {
    public static void main(String[] args) {
        Motor motor1 = new Matic(
            "Matic",
            "Otomatis (CVT)", 
            "Lithium-ion",
            "Setiap 2.500-4.000 km atau 2-3 bulan"
            );

        motor1.addMerk("Honda Vario");
        
        Motor motor2 = new NonMatic(
            "Non-Matic",
            "Manual (4-6 percepatan)", 
            "Lead Acid",
            "Setiap 2.000-3.000 km atau 2 bulan"
            );
        
        motor2.addMerk("Honda Supra");

        motor1.tampilkanSpek();
        motor2.tampilkanSpek();
    }
}
