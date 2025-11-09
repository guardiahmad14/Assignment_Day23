package org.example;

public class Inheritance extends ParentModel {
    public static void lampuKuning(){
        System.out.println("Berhati-hati");
    }
    public static void lampuMerah(){
        System.out.println("Berhenti");
    }
    public static void main(String[] args) {
        Inheritance lampu = new Inheritance();
        lampu.lampuHijau();
        lampu.lampuKuning();
        lampu.lampuMerah();
    }
}
