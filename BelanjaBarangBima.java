import java.util.Scanner;

public class BelanjaBarangBima {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Masukan Nama Barang1:");
        String Barang1 = input.nextLine();
        System.out.println("Masukan Harga Barang1");
        Double Harga = input.nextDouble();


        System.out.println("Masukan Nama Barang2:");
        String Barang2 = input.next();
        System.out.println("Masukan Harga Barang2");
        Double Harga2 = input.nextDouble();


        System.out.println("Masukan Nama Barang3:");
        String Barang3 = input.next();
        System.out.println("Masukan Harga Barang3");
        Double Harga3 = input.nextDouble();

        System.out.println("============================");

        System.out.println("Barang yang dibeli: " +Barang1);
        System.out.println("Harga: " +Harga);


        System.out.println("Barang yang dibeli: " +Barang2);
        System.out.println("Harga: " +Harga2);


        System.out.println("Barang yang dibeli: " +Barang3);
        System.out.println("Harga: " +Harga3);



    }
}
    

    