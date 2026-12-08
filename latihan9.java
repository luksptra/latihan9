//Luas & Keliling Persegi Panjang
public class latihan9{
    //static double luas (double p,double l) {
    //    return p * l;
    //}
    //static double keliling (double p,double l) {
    //    return 2 * (p + l);
    //}
    //public static void main(String[] args) {
    //    double hasil = luas(4, 5);
    //    double hasil2 = keliling(hasil, hasil);
    //    System.out.println("Luas : " +hasil);
    //    System.out.println("Keliling : " +hasil2);
    //}

    //Method Konversi suhu Celcius ke Fahrenheit, Kelvin, dan Reamur
    static double CkeF(double C) {
        return (C * 9 / 5) + 32;
    }
    static double CkeK(double C) {
        return C + 273.15;
    }
    static double CkeR(double C) {
        return C * 4 / 5;
    }
    public static void main(String[] args) {
        double hasil1 = CkeF(90);
        double hasil2 = CkeK(50);
        double hasil3 = CkeR(360);
        System.out.println("Celcius ke Fahreinheit : " +hasil1);
        System.out.println("Celcius ke Kelvin : " +hasil2);
        System.out.println("Celcius ke Reamur : " +hasil3);
    }
}