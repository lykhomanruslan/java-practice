package main;

public class PeopleAnimalsVehiclesApp 
{
    public static void main(String[] args) {

        Address address = new Address("Finland", "Helsinki");

        Car car1 = new Car("Toyota", "Corolla");
        Car car2 = new Car("Tesla", "Model 3");
        Car[] cars = {car1, car2};

        Dog dog1 = new Dog();
        Dog dog2 = new Dog();
        Dog[] dogs = {dog1, dog2};

        Human human = new Human(dogs, address, cars);

        dog1.owner = human;
        dog2.owner = human;

        human.breathe();
        human.reproduce();

        dog1.lovesHumans();

        Tiger tiger = new Tiger();
        tiger.attacksHumans();

        System.out.println("\nHuman lives in: " 
            + human.address.city + ", " + human.address.country);

        System.out.println("Human owns " + human.cars.length + " cars:");
        for (Car car : human.cars) {
            System.out.println("- " + car.make + " " + car.model);
        }

        System.out.println("Human owns " + human.dogs.length + " dogs.");
        System.out.println("Dog's owner is a Human: " + (dog1.owner == human));
    }
}

interface Wild {
    void attacksHumans();
}

interface Domesticated {
    void lovesHumans();
}

class LivingBeing {
    public void breathe() {
        System.out.println("LivingBeing breathes.");
    }

    public void reproduce() {
        System.out.println("LivingBeing reproduces.");
    }
}

class Mammal extends LivingBeing {
    public void breathe() {
        System.out.println("Mammal breathes.");
    }

    public void reproduce() {
        System.out.println("Mammal reproduces.");
    }
}

class Plant extends LivingBeing {
    public void breathe() {
        System.out.println("Plant breathes.");
    }

    public void reproduce() {
        System.out.println("Plant reproduces.");
    }
}

class Human extends Mammal {
    public Dog[] dogs;
    public Address address;
    public Car[] cars;

    public Human(Dog[] dogs, Address address, Car[] cars) {
        this.dogs = dogs;
        this.address = address;
        this.cars = cars;
    }
}

class Dog extends Mammal implements Domesticated {
    public Human owner;

    public void lovesHumans() {
        System.out.println("Dog loves humans.");
    }
}

class Tiger extends Mammal implements Wild {
    public void attacksHumans() {
        System.out.println("Tiger attacks humans.");
    }
}

class Address {
    public String country;
    public String city;

    public Address(String country, String city) {
        this.country = country;
        this.city = city;
    }
}

class Car {
    public String make;
    public String model;

    public Car(String make, String model) {
        this.make = make;
        this.model = model;
    }
}
