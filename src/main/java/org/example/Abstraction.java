package org.example;

public class Abstraction extends ParentModel {
    void Kendaraan() {
        System.out.println("Ini adalah Kendaraan Beroda 4");
    }

    public static void main(String[] args) {
        Abstraction abs = new Abstraction();
        Kendaraan Mobil = abs.new Mobil();
        Mobil.Beroda();
    }
}
