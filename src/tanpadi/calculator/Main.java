package tanpadi.calculator;

public class Main {

    public static void main(String[] args) {

        Calculator calculator = new Calculator();

        int hasilTambah = calculator.tambah(5, 3);
        int hasilKurang = calculator.kurang(5, 3);

        System.out.println("Hasil tambah: " + hasilTambah);
        System.out.println("Hasil kurang: " + hasilKurang);
    }
}
