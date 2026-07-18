public class CustomStack {
    private int maxSize;
    private int[] stackArray;
    private int top;

    // Constructor untuk inisialisasi ukuran stack
    public CustomStack(int size) {
        this.maxSize = size;
        this.stackArray = new int[maxSize];
        this.top = -1; // Stack kosong berarti top ada di -1
    }

    // PUSH: Menambahkan elemen ke tumpukan paling atas
    public void push(int value) {
        if (isFull()) {
            System.out.println("Stack Penuh! Tidak bisa menambahkan: " + value);
            return;
        }
        stackArray[++top] = value;
        System.out.println("Push berhasil: " + value);
    }

    // POP: Mengambil dan menghapus elemen teratas dari tumpukan
    public int pop() {
        if (isEmpty()) {
            System.out.println("Stack Kosong! Tidak ada yang bisa di-pop.");
            return -1;
        }
        int poppedValue = stackArray[top--];
        System.out.println("Pop berhasil: " + poppedValue);
        return poppedValue;
    }

    // PEEK: Melihat elemen teratas tanpa menghapusnya
    public int peek() {
        if (isEmpty()) {
            System.out.println("Stack Kosong!");
            return -1;
        }
        return stackArray[top];
    }

    // Mengecek apakah stack kosong
    public boolean isEmpty() {
        return (top == -1);
    }

    // Mengecek apakah stack penuh
    public boolean isFull() {
        return (top == maxSize - 1);
    }
}