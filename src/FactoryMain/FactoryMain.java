package FactoryMain;

public class FactoryMain {

    public static void main(String[] args) {

        AnimalFactory factory=new AnimalFactory();
        Animal obj1= factory.getAnimal("dog");
        Animal obj2= factory.getAnimal("cat");
        obj1.speak();
        obj2.speak();

    //Steps to implement Factory design pattern

    //Step1: Pehle ek interface banao jisme common method hai ..humare case me its the Animal interface

    //Step2: Ab uss interface ko implement kro multiple classes me

    //Step 3: Ab ek factory class banao jo actual me object bnaega different classes ka

    //Step4: Apne main method me factory wale class ke method ko use kro





    }



}
