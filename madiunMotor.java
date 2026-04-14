public class madiunMotor extends LayananTrasnportasi {

    private String nim;
    private String namaUser;

    public madiunMotor(String namaDriver, double jarak, double saldoUser, String nim, String namaUser) {
        super(namaDriver, jarak, saldoUser);
        this.nim = nim;
        this.namaUser = namaUser;
    }

    @Override
    public double hitungtarif() {
        return (this.jarak * 2500);
    }

    public void prosesTransaksi() {
        double totalTarif = hitungtarif();

        System.out.println("=== Transaksi Oleh: " + namaUser + " NIM: 2543110" + nim + " ===");

        if (saldoUser >= totalTarif) {
            System.out.println("Transaksi Berhasil");
            System.out.println("Total Tarif : " + totalTarif);
            System.out.println("Nama Driver : " + this.namaDriver);
            System.out.println("Jarak : " + this.jarak);
        } else {
            System.out.println("Transaksi Gagal: saldo tidak mencukupi untuk perjalanan ini");
        }
    }

}
