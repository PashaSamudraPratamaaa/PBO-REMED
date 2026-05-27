public class Kendaraan {
    private String namaKendaraan;
    private String platNomor;
    private double hargaSewaPerHari;

    public Kendaraan(String namaKendaraan, String platNomor, double hargaSewaPerHari){
        this.namaKendaraan = namaKendaraan;
        this.platNomor = platNomor;
        this.hargaSewaPerHari = hargaSewaPerHari;
    }
    public String getNamaKendaraan(){
        return namaKendaraan;
    }
    public String getPlatNommor(){
        return platNomor;
    }
    public double getHargaSewaPerHari(){
        return hargaSewaPerHari;
    }
    public void setNamaKendaraan (String namaKendaraan){
        this.namaKendaraan = namaKendaraan;
    }
    public void setPlatNomor (String platNomor){
        this.platNomor = platNomor;
    }
    public void setHargaSewaPerHari (double hargaSewaPerHari){
        this. hargaSewaPerHari = hargaSewaPerHari;
    }
}