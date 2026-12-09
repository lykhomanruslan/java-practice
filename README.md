# Java Practice

A collection of small Java applications and examples I built for self-practice. The projects cover console input, object-oriented design, Swing, audio, and Android.

Each project has fewer than 200 source lines. Counts include physical lines in source, Android XML, and build configuration, including blank lines and comments. Counts exclude documentation, binary assets, and generated Gradle wrappers.

| Project | Lines | Description |
| --- | ---: | --- |
| [Course Enrollment Models](apps/course-enrollment-models/) | 39 | Student and course data classes. |
| [Animal Sounds Demo](apps/animal-sounds-demo/) | 43 | Available elephant and launcher sources. Requires `Lion.java` and `Giraffe.java`. |
| [Rocket Launch Simulator](apps/rocket-launch-simulator/) | 69 | Simulate launch, refueling, and status in the console. |
| [Superhero Abilities Demo](apps/superhero-abilities-demo/) | 82 | Track a character’s abilities and state changes. |
| [Explorer Robot Demo](apps/explorer-robot-demo/) | 97 | Robot status, inventory, and scan reports. |
| [Keyboard Piano](apps/keyboard-piano/) | 105 | Map typed keys to musical notes. |
| [Car Details CLI](apps/car-details-cli/) | 106 | Enter a car’s model, color, and speed. |
| [Bookshelf Catalog](apps/bookshelf-catalog/) | 106 | Organize books and their authors. |
| [Zoo Animal Registry](apps/zoo-animal-registry/) | 106 | Add and list animals in a console menu. |
| [Fantasy Character Hierarchy](apps/fantasy-character-hierarchy/) | 113 | Character subclasses and a flight interface. |
| [People, Animals, and Vehicles](apps/people-animals-and-vehicles/) | 125 | Model relationships between people, vehicles, and pets. |
| [Valentine Card Gallery](apps/valentine-card-gallery/) | 178 | Open three styles of Swing greeting cards. |
| [Survival Camp Inventory](apps/survival-camp-inventory/) | 182 | Place items on a map and track inventory. |
| [Android Calculator](apps/calculator-android/) | 193 | Four-function calculator source and Android layouts. Requires an Android Studio project. |

## Run a console app

Install a JDK, then compile and run Car Details CLI from the repository root:

```sh
cd apps/car-details-cli
javac -d out src/main/Car.java src/main/CarDetailsApp.java
java -cp out main.CarDetailsApp
```

Compile each console or Swing project separately because the projects share the `main` package. For the mobile example, follow the [Android Calculator setup](apps/calculator-android/README.md).
