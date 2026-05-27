public class Main {
    public static void main(String[] args) {
        
        Mobil mobil1 = new Mobil(
    "Toyota Avanza",
    "B 1234 ABC",
    350000,
    7
);
        Mobil mobil2 = new Mobil(
            "Honda Brio",
            "B 5432 GGG",
            300000,
            4
        );

        Motor motor1 = new Motor(
        "Yamaha NMAX",
        "F 1234 CDE",
        150000,
        "Matic"
    );
    
        Motor motor2 = new Motor (
            "Honda CBR",
            "F 2342 BHU",
            200000,
            "Sport"
        );

        System.out.println("=== DATA MOBIL ===");
        System.out.println("Nama Kendaraan : " + mobil1.getNamaKendaraan());
        System.out.println("Plat Nomor : " + mobil1.getPlatNommor());
        System.out.println("Harga Sewa : Rp" + mobil1.getHargaSewaPerHari());
        System.out.println("Jumlah Kursi : " + mobil1.getJumlahKursi());

        System.out.println();

        System.out.println("Nama Kendaraan : " + mobil2.getNamaKendaraan());
        System.out.println("Plat Nomor : " + mobil2.getPlatNommor());
        System.out.println("Harga Sewa : Rp" + mobil2.getHargaSewaPerHari());
        System.out.println("Jumlah Kursi : " + mobil2.getJumlahKursi());

        System.out.println();

        System.out.println("=== DATA MOTOR ===");
        System.out.println("Nama Kendaraan : " + motor1.getNamaKendaraan());
        System.out.println("Plat Nomor : " + motor1.getPlatNommor());
        System.out.println("Harga Sewa :Rp " + motor1.getHargaSewaPerHari());
        System.out.println("Jenis Motor : " + motor1.getJenisMotor());

        System.out.println();

        System.out.println("Nama Kendaraan : " + motor2.getNamaKendaraan());
        System.out.println("Plat Nomor : " + motor2.getPlatNommor());
        System.out.println("Harga Sewa :Rp " + motor2.getHargaSewaPerHari());
        System.out.println("Jenis Motor : " + motor2.getJenisMotor());

        mobil1.setHargaSewaPerHari(400000);
        motor1.setJenisMotor("Sport");

        System.out.println("\n=== SETELAH DIUBAH ===");
        System.out.println("Harga Baru Mobil 1 : Rp" + mobil1.getHargaSewaPerHari());
        System.out.println("Jenis Motor Baru : " + motor1.getJenisMotor());
    }
}
