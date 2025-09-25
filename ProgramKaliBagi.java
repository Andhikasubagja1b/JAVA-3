package programkalibagi;

public class ProgramKaliBagi {
    public static void main(String[] args) {
        int angka = 10;
        int hasilKali;
        int hasilBagi;

        // Perkalian dengan 2 menggunakan left shift (<<)
        // 10 << 1 = 20
        hasilKali = angka << 1; 

        // Pembagian dengan 2 menggunakan right shift (>>)
        // 10 >> 1 = 5
        hasilBagi = angka >> 1;

        System.out.println("Angka awal: " + angka);
        System.out.println("Hasil perkalian dengan 2 (tanpa *): " + hasilKali);
        System.out.println("Hasil pembagian dengan 2 (tanpa /): " + hasilBagi);
    }
}