package org.example;

public class Encapsulation {
    private double iniDouble;

//Setter >> untuk mengisi nilai ke variabel private
    public void setIniDouble(double value){
        this.iniDouble = value;
    }

//Getter >> untuk mengambil nilai variabel private
    public double getIniDouble(){
        return this.iniDouble;
    }
    void display(){
        System.out.println(this.iniDouble);
    }
    public static void main(String[] args) {
        Encapsulation obj = new Encapsulation(); //membuat object
        obj.setIniDouble(3.75);                  //mengisi angka yang akan dimunculkan
        obj.display();                           //menampilkan nilai
    }
}
