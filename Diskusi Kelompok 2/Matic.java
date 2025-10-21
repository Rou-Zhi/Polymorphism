public class Matic extends Motor {
    public String jenisMotor;

    public Matic (String jenisMotor, String tipeTransmisi, String tipeBaterai, String masaMaintainance) {
        super(tipeTransmisi, tipeBaterai, masaMaintainance);
        this.jenisMotor = jenisMotor;
    }

    @Override
    void tampilkanSpek() {
        System.out.println("Jenis Motor : " + jenisMotor);
        super.tampilkanSpek();
    }

}
