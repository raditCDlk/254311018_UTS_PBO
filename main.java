public class main {

    public static void main(String[] args) {
        madiunMobil madiunMobil = new madiunMobil("joko", 5, 100000, "18", "Raditya");
        madiunMotor madiunMotor = new madiunMotor("ahmad", 1, 100000, "18", "Raditya");
        madiunMobil.prosesTransaksi();
        madiunMotor.prosesTransaksi();
    }
}
