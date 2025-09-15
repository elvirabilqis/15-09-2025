import java.util.Scanner;

public class HargaBelanja {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int harga;
        int total = 0;
        
        System.out.println("=== Program Hitung Total Harga Buku");
        System.out.println("Masukkan harga buku satu per satu");
        System.out.println("Ketik 0 jika sudah selesai");

        System.out.println("Masukkan harga buku");
        harga = input.nextInt();

        while (harga != 0) {
            total += harga;

            System.out.println("Masukkan harga buku: ");
            harga = input.nextInt();
       }

       System.out.println("Total harga semua buku: " + total);
       input.close();
}
}