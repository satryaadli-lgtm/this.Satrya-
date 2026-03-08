public class Mobil {

    private String noPlat;
    private String warna;
    private String manufaktur;
    private double kecepatan;
    private double waktu;

    public void setNoPlat(String s){
        noPlat = s;
    }

    public void setWarna(String s){
        warna = s;
    }

    public void setManufaktur(String s){
        manufaktur = s;
    }

    public void setKecepatan(int i){
        kecepatan = i;
    }
    public void setKecepatan (double k) {
        kecepatan = ubahKecepatan(k);
    }
    private double  ubahKecepatan (double kmh) {
        return kmh / 3.6;
    }

    public void setWaktu(double w) {
        waktu = ubahSekon(w);
    }
    private double ubahSekon (double jam) {
        return jam * 3600;
    }
    public double hitungJarak() {
        return kecepatan * waktu;
    }

    public void displayMessage(){
        
        double jarakKm = hitungJarak() / 1000;

        System.out.println("Mobil anda adalah bermerek " + manufaktur);
        System.out.println("mempunyai nomor plat " + noPlat);
        System.out.println("serta memiliki warna " + warna);
        System.out.println("kecepatan mobil (m/s): " + kecepatan);
        System.out.println("waktu tempuh (sekon): " + waktu);
        System.out.println("jarak yang ditempuh (meter): " + hitungJarak());
    }
}