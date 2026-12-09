package main;

public class FantasyCharactersApp {
    public static void main(String[] args) {
    }
}

// TASK 1.1 - Flyable interface
interface Flyable {
    void fly();
}

// TASK 1.2 - Dragon must not extend Character; it must implement Flyable
class Dragon implements Flyable {
    @Override
    public void fly() {
        System.out.println("Dragon flying");
    }
}

// TASK 2.1 - Character superclass
class Character {
    private String name;
    protected int age;

    // Constructor
    public Character(String name, int age) {
        this.name = name;
        this.age = age;
        System.out.println("Character created");
    }

    // getter for name
    public String getName() {
        return name;
    }

    public void speak() {
        System.out.println("...");
    }
}

// TASK 2.2 - Stark subclass
class Stark extends Character {
    public Stark(String name, int age) {
        super(name, age);
        System.out.println("Stark created");
    }
}

// TASK 2.3 - JonSnow class
class JonSnow extends Stark {
    public JonSnow(String name, int age) {
        super(name, age);
        System.out.println("Jon Snow created");
    }

    @Override
    public void speak() {
        System.out.println("I know nothing");
    }
}

// TASK 2.4 - Arya class
class Arya extends Stark {
    public Arya(String name, int age) {
        super(name, age);
        System.out.println("Arya created");
    }

    @Override
    public void speak() {
        System.out.println("Not today");
    }
}

// TASK 2.5 - Lannister & Tyrion
class Lannister extends Character {
    public Lannister(String name, int age) {
        super(name, age);
        System.out.println("Lannister created");
    }

    @Override
    public void speak() {
        System.out.println("I always pay my debts");
    }
}

class Tyrion extends Lannister {
    public Tyrion(String name, int age) {
        super(name, age);
        System.out.println("Tyrion created");
    }

    @Override
    public void speak() {
        System.out.println("I drink and I know things");
    }
}

// TASK 2.6 - Direwolf
class Direwolf extends Character {
    public Direwolf(String name, int age) {
        super(name, age);
        System.out.println("Direwolf created");
    }

    @Override
    public void speak() {
        System.out.println("Howl");
    }
}
