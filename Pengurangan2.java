package pengurangan2;

public class Pengurangan2 {
    public static void main(String[] args) {
        int w, x, y, z;
        x = 5;
        w = 5;

        // y = 8 - x--
        // Tahap 1: Nilai y dihitung dengan nilai x saat ini (5)
        // Jadi, y = 8 - 5 = 3
        y = 8 - x--;
        // Tahap 2: Setelah ekspresi selesai, nilai x berkurang 1 menjadi 4
        System.out.println("Nilai x: " + x); // Output: 4
        System.out.println("Nilai y: " + y); // Output: 3

        System.out.println("--------------------");

        // z = 8 - --w
        // Tahap 1: Nilai w berkurang 1 menjadi 4
        // Tahap 2: Nilai z dihitung dengan nilai w yang baru (4)
        // Jadi, z = 8 - 4 = 4
        z = 8 - --w;
        System.out.println("Nilai w: " + w); // Output: 4
        System.out.println("Nilai z: " + z); // Output: 4
    }
}