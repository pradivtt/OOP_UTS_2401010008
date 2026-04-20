/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kucing;

/**
 *
 * @author Vessel
 */


public class KucingClass {
    // Property
    private String nama;
    private int energi;
    private int lapar;
    private String mood;

    // Constructor
    public KucingClass(String nama) {
        this.nama = nama;
        this.energi = 50;
        this.lapar = 50;
        this.mood = "Biasa";
    }

    // Method makan
    public void makan() {
        lapar -= 20;
        if (lapar < 0) lapar = 0;
        energi += 10;
        updateMood();
        System.out.println(nama + " habis makan 🍗");
    }

    // Method tidur
    public void tidur() {
        energi += 30;
        if (energi > 100) energi = 100;
        lapar += 10;
        updateMood();
        System.out.println(nama + " tidur 😴");
    }

    // Method bermain
    public void bermain() {
        energi -= 20;
        lapar += 15;
        updateMood();
        System.out.println(nama + " bermain 🎾");
    }

    // Method private (tidak bisa diakses luar)
    private void updateMood() {
        if (lapar > 70) {
            mood = "Marah 😾";
        } else if (energi < 30) {
            mood = "Lelah 😿";
        } else if (energi > 70 && lapar < 40) {
            mood = "Bahagia 😺";
        } else {
            mood = "Biasa 😼";
        }
    }

    // Method tampilkan status
    public void tampilkanStatus() {
        System.out.println("\n=== Status Kucing ===");
        System.out.println("Nama   : " + nama);
        System.out.println("Energi : " + energi);
        System.out.println("Lapar  : " + lapar);
        System.out.println("Mood   : " + mood);
    }
}