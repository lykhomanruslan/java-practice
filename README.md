# Car Details CLI

Car Details CLI is a small Java console application that asks for a car's model, color, and speed in km/h, then prints a summary. It uses Java's standard library and runs from a terminal.

## Run locally

With a JDK installed, open a terminal in the repository folder and run:

```sh
javac -d out src/main/Car.java src/main/CarDetailsApp.java
java -cp out main.CarDetailsApp
```

Enter the model and color as text and the speed as a whole number. For example:

```text
Enter car model: Toyota Corolla
Enter car color: Blue
Enter car speed: 80

Car Details:
Model: Toyota Corolla
Color: Blue
Speed: 80 km/h
```

[`CarDetailsApp`](src/main/CarDetailsApp.java) handles terminal input. [`Car`](src/main/Car.java) stores the values and formats the summary.
