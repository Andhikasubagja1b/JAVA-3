package penambahan;

public class Penambahan {
    public static void main(String[] args) {
        int x, y, z;
        x = 42;

        // y = x++ (nilai x saat ini (42) diberikan ke y, lalu x bertambah menjadi 43)
        y = x++; 
        
        // Tampilkan nilai x dan y saat ini
        System.out.println("Nilai x saat ini: " + x); // Output: 43
        System.out.println("Nilai y saat ini: " + y); // Output: 42

        // z = ++x (x bertambah menjadi 44, lalu nilai baru x (44) diberikan ke z)
        z = ++x; 
        
        // Tampilkan nilai x dan z saat ini
        System.out.println("Nilai x saat ini: " + x); // Output: 44
        System.out.println("Nilai z saat ini: " + z); // Output: 44
    }
}