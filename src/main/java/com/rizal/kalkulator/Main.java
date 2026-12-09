package com.rizal.kalkulator;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Kalkulator kalkulator = new Kalkulator();

        System.out.println("=== KALKULATOR JAVA ===");
        System.out.println("1. Penjumlahan");
        System.out.println("2. Pengurangan");
        System.out.println("3. Perkalian");
        System.out.println("4. Pembagian");

        System.out.print("Pilih operasi: ");
        int pilihan = input.nextInt();

        System.out.print("Masukkan angka pertama: ");
        double a = input.nextDouble();

        System.out.print("Masukkan angka kedua: ");
        double b = input.nextDouble();

        switch (pilihan) {
            case 1:
                System.out.println("Hasil: " + kalkulator.tambah((int) a, (int) b));
                break;
            case 2:
                System.out.println("Hasil: " + kalkulator.kurang((int) a, (int) b));
                break;
            case 3:
                System.out.println("Hasil: " + kalkulator.kali((int) a, (int) b));
                break;
            case 4:
                try {
                    System.out.println("Hasil: " + kalkulator.bagi(a, b));
                } catch (ArithmeticException e) {
                    System.out.println(e.getMessage());
                }
                break;
            default:
                System.out.println("Pilihan tidak valid!");
        }

        input.close();
    }
}
