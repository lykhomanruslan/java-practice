package main;

public class Animal {
    private String species;
    private String name;
    private String age;

    public Animal(String species, String name, String age) {
        this.species = species;
        this.name = name;
        this.age = age;
    }

    public String getSpecies() {
        return species;
    }

    public String getName() {
        return name;
    }

    public String getAge() {
        return age;
    }
}