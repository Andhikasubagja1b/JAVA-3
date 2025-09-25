package pengurangan;

public class Pengurangan {
    public static void main(String[] args) {
        int x, y, z;
        x = 42;

        // y = x-- (nilai x saat ini (42) diberikan ke y, lalu x berkurang menjadi 41)
        y = x--;
        
        // Tampilkan nilai x dan y saat ini
        System.out.println("Nilai x saat ini: " + x); // Output: 41
        System.out.println("Nilai y saat ini: " + y); // Output: 42

        // z = --x (x berkurang menjadi 40, lalu nilai baru x (40) diberikan ke z)
        z = --x;
        
        // Tampilkan nilai x dan z saat ini
        System.out.println("Nilai x saat ini: " + x); // Output: 40
        System.out.println("Nilai z saat ini: " + z); // Output: 40
    }
}