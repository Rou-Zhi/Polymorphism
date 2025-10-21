public class NonMatic extends Motor {
    public String jenisMotor;

    public NonMatic (String jenisMotor, String tipeTransmisi, String tipeBaterai, String masaMaintainance) {
        super(tipeTransmisi, tipeBaterai, masaMaintainance);
        this.jenisMotor = jenisMotor;
    } 

    @Override
    void tampilkanSpek() {
        System.out.println("Jenis Motor : " + jenisMotor);
        super.tampilkanSpek();
    }
}
