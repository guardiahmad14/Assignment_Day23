package org.example;

public class Polymorphism extends ParentModel {

    @Override
    public void lampuHijau() {
        System.out.println("Gapapa kok jalan terus aja");
    }

    public static int pengurangan(int a, int b) {
        return a - b;
    }

    public static double pengurangan(double a, double b) {
        return a - b;
    }

    public static float pengurangan(float a, float b){
        return a - b;
    }

    public static void main(String[] args){
        Polymorphism lampu = new Polymorphism();
        lampu.lampuHijau();
        System.out.println(pengurangan(10, 6)); // memanggil method pertambahan dengan param int
        System.out.println(pengurangan(33.5, 11.7)); // memanggil method pertambahan dengan param double
        System.out.println(pengurangan(10, 12)); //memanggil method pengurangan dengan param int
        System.out.println(pengurangan(88f, 12.5f)); //memanggil method pengurangan dengan param float
    }
}
