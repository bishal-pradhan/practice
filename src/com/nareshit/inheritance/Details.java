package com.nareshit.inheritance;

import java.util.Scanner;

class Animal{
    String type;
    Animal(String type){
        this.type=type;
    }
}
class Mammal extends Animal{
    boolean hasFur;
    Mammal(String type,boolean hasFur){
        super(type);
        this.hasFur=hasFur;
    }
}
class Dog extends Mammal{
    String breed;
    Dog(String type,boolean hasFur,String breed){
        super(type,hasFur);
        this.breed=breed;
    }
}

  
   public void show(){
    System.out.println("Type: "+type);
    System.out.println("Has Fur: "+hasFur);
    System.out.println("Breed: "+breed);
}

 public class Details{
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        String type=sc.next();
        boolean hasFur=sc.nextBoolean();
        String breed=sc.next();
        Dog d= new Dog(type,hasFur,breed);
        System.out.println(d);
        d.show();
    }
 }


