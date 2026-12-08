package com.rizal.kalkulator;

public class Kalkulator {

    public int tambah(int a, int b) {
        return a + b;
    }

    public int kurang(int a, int b) {
        return a - b;
    }

    public int kali(int a, int b) {
        return a * b;
    }

    public double bagi(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Tidak bisa dibagi nol!");
        }

        return a / b;
    }
}