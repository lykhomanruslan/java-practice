package main;

import java.util.ArrayList;

public class Zoo {
    ArrayList<Animal> animalList = new ArrayList<>();

    public void addAnimal(String inputSpecies, String inputName, String inputAge) {
        animalList.add(new Animal(inputSpecies, inputName, inputAge));
    }

    public void listAnimal(String inputZoo){
        System.out.println(inputZoo + " contains the following animals:");
        for (int k = 0; k < animalList.size(); k++){
            Animal object = animalList.get(k);
            String species = object.getSpecies();
            String name = object.getName();
            String age = object.getAge();
            System.out.println(species + ": " + name + ", " + age + " years");
        }
    }

    public void runAnimal(int laps){
        for (int i = 0; i < animalList.size(); i++){
            for (int x = 0; x < laps; x++){
                System.out.println(animalList.get(i).getName() + " runs really fast!");
            }
        }
    }
}