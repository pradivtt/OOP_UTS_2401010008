/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package kucing;
import java.util.Scanner;


/**
 *
 * @author Vessel
 */
public class Kucing {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan nama kucing: ");
        String nama = input.nextLine();

        KucingClass k = new KucingClass(nama);

        int pilihan;

        do {
            k.tampilkanStatus();

            System.out.println("\nPilih aktivitas:");
            System.out.println("1. Makan");
            System.out.println("2. Tidur");
            System.out.println("3. Bermain");
            System.out.println("0. Keluar");
            System.out.print("Pilihan: ");
            pilihan = input.nextInt();

            switch (pilihan) {
                case 1:
                    k.makan();
                    break;
                case 2:
                    k.tidur();
                    break;
                case 3:
                    k.bermain();
                    break;
                case 0:
                    System.out.println("Program selesai.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }

        } while (pilihan != 0);

        input.close();
    }

}
