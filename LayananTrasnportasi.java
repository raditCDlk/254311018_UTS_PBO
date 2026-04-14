public abstract class LayananTrasnportasi {

    protected String namaDriver;
    protected double jarak;
    protected double saldoUser;

    public LayananTrasnportasi(String namaDriver, double jarak, double saldoUser) {
        {
            this.namaDriver = namaDriver;
            this.jarak = jarak;
            this.saldoUser = saldoUser;
        }
    }

    public abstract double hitungtarif();

    public void setJarak(double jarak) {
        if(jarak <=0){
            this.jarak =1;
            System.out.println("Jarak harus lebih besar dari 0");
        }else{
            this.jarak = jarak;
        }
    }
}
