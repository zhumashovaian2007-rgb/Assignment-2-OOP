# Research Station Robotics

Assignment 2 — Inheritance and Polymorphism

A Java console project simulating survey, cargo and repair robots at a research station.

## Run

Requires JDK 17 or later. From the project directory in PowerShell:

```powershell
New-Item -ItemType Directory -Force out | Out-Null
javac -d out (Get-ChildItem src/main/java/lab/*.java).FullName
java -cp out lab.Main
```

## Design

- `Robot` is the abstract superclass. Each subclass overrides `performTask()` and `describe()`, and calls the superclass constructor and description using `super`.
- `SurveyRobot`, `CargoRobot` and `RepairRobot` each have their own fields and task method.
- `IOperable` provides start and stop. Survey robots implement only this interface. Cargo and repair robots also implement `IRechargeable`.
- A robot owns its `BatteryPack` (composition). A `ResearchStation` holds references to independently created robots (aggregation).
- `BatteryPack` is final, the serial field is final, and `getSerial()` is a final method.
- Private fields encapsulate state. Protected members provide controlled access for subclasses. The three robot classes override `toString()`.
- `Main` uses subclass, superclass and interface references, an array of robots, a polymorphic loop, an upcast and a checked downcast.

See [Defense notes](DEFENSE.md) for a short explanation of the design.
