# Java Practice

A collection of small Java applications and examples I built for self-practice. The projects cover console input, object-oriented design, Swing, audio, and Android.

| Project | Description |
| --- | --- |
| [Course Enrollment Models](apps/course-enrollment-models/) | Student and course data classes. |
| [Animal Sounds Demo](apps/animal-sounds-demo/) | Available elephant and launcher sources. Requires `Lion.java` and `Giraffe.java`. |
| [Rocket Launch Simulator](apps/rocket-launch-simulator/) | Simulate launch, refueling, and status in the console. |
| [Superhero Abilities Demo](apps/superhero-abilities-demo/) | Track a character’s abilities and state changes. |
| [Explorer Robot Demo](apps/explorer-robot-demo/) | Robot status, inventory, and scan reports. |
| [Keyboard Piano](apps/keyboard-piano/) | Map typed keys to musical notes. |
| [Car Details CLI](apps/car-details-cli/) | Enter a car’s model, color, and speed. |
| [Bookshelf Catalog](apps/bookshelf-catalog/) | Organize books and their authors. |
| [Zoo Animal Registry](apps/zoo-animal-registry/) | Add and list animals in a console menu. |
| [Fantasy Character Hierarchy](apps/fantasy-character-hierarchy/) | Character subclasses and a flight interface. |
| [People, Animals, and Vehicles](apps/people-animals-and-vehicles/) | Model relationships between people, vehicles, and pets. |
| [Valentine Card Gallery](apps/valentine-card-gallery/) | Open three styles of Swing greeting cards. |
| [Survival Camp Inventory](apps/survival-camp-inventory/) | Place items on a map and track inventory. |
| [Android Calculator](apps/calculator-android/) | Four-function calculator source and Android layouts. Requires an Android Studio project. |

## Run a console app

Install a JDK, then compile and run Car Details CLI from the repository root:

```sh
cd apps/car-details-cli
javac -d out src/main/Car.java src/main/CarDetailsApp.java
java -cp out main.CarDetailsApp
```

Compile each console or Swing project separately because the projects share the `main` package. For the mobile example, follow the [Android Calculator setup](apps/calculator-android/README.md).
