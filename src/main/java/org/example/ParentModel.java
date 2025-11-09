package org.example;

public class ParentModel {
    public void lampuHijau() {
        System.out.println("Silahkan Berjalan");
    }

    abstract class Kendaraan {
        abstract void Beroda();
    }

    public class Mobil extends Kendaraan {
        void Beroda() {
            System.out.println("Mobil Beroda 4");
        }
    }
}

