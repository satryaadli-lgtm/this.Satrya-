import java.util.Scanner;
public class Main  {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

       
        Mobil m1 = new Mobil();
        System.out.println(" ==== Masukan Data Mobil ====");

        System.out.print("Masukan kecepatan :");
        int kecepatan = input.nextInt();

        System.out.print("Masukan merk :");
        String merk = input.nextLine();

        System.out.print("Masukan plat :");
        String plat = input.nextLine();

        System.out.print("Masukan warna :");
        String warna = input.nextLine();

        System.out.print("Masuka waktu tempuh :");
        double waktu = input.nextDouble(); 
        


        m1.setKecepatan(50);
        m1.setManufaktur("Toyota");
        m1.setNoPlat("AB 1231 UA");
        m1.setWarna("Merah");
        m1.setWaktu(waktu);
        m1.displayMessage();

        System.out.println("================");

    
        Mobil m2 = new Mobil();
        m2.setKecepatan(kecepatan);
        m2.setManufaktur(merk);
        m2.setNoPlat(plat);
        m2.setWarna(warna);
        m2.setWaktu(waktu);
        m2.displayMessage();

        System.out.println("================");

        System.out.println("mobil pada objek m1 di rubah menjadi warna hijau");
        m1.setWarna("Hijau");

        m1.displayMessage();
    }
}