package penambahan2;

public class Penambahan2 {
    public static void main(String[] args) {
        int w, x, y, z;
        x = 5;
        w = 5;

        // y = 8 - x++
        // Tahap 1: Nilai y dihitung dengan nilai x saat ini (5)
        // Jadi, y = 8 - 5 = 3
        y = 8 - x++; 
        // Tahap 2: Setelah ekspresi selesai, nilai x bertambah 1 menjadi 6
        System.out.println("Nilai x: " + x); // Output: 6
        System.out.println("Nilai y: " + y); // Output: 3

        System.out.println("--------------------");

        // z = 8 - ++w
        // Tahap 1: Nilai w bertambah 1 menjadi 6
        // Tahap 2: Nilai z dihitung dengan nilai w yang baru (6)
        // Jadi, z = 8 - 6 = 2
        z = 8 - ++w; 
        System.out.println("Nilai w: " + w); // Output: 6
        System.out.println("Nilai z: " + z); // Output: 2
    }
}