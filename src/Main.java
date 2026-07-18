public class Main {
    public static void main(String[] args) {
        // Membuat stack dengan kapasitas maksimal 5 elemen
        CustomStack tumpukan = new CustomStack(5);

        System.out.println("--- Proses Push ---");
        tumpukan.push(10);
        tumpukan.push(20);
        tumpukan.push(30);

        System.out.println("\n--- Proses Peek ---");
        System.out.println("Elemen teratas saat ini: " + tumpukan.peek()); // Akan menampilkan 30

        System.out.println("\n--- Proses Pop ---");
        tumpukan.pop(); // Menghapus 30
        tumpukan.pop(); // Menghapus 20

        System.out.println("\n--- Kondisi Terakhir ---");
        System.out.println("Elemen teratas sekarang: " + tumpukan.peek()); // Akan menampilkan 10
    }
}