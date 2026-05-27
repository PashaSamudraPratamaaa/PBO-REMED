public class Motor extends Kendaraan {
    private String jenisMotor;

    public Motor ( String namaKendaraan, String platNomor, double hargaSewaPerHari, String jenisMotor){

        super(namaKendaraan, platNomor, hargaSewaPerHari);
    }
    public String getJenisMotor(){
        return jenisMotor;
    }
    public void setJenisMotor (String jenisMotor){
        this.jenisMotor = jenisMotor;
    }
}
