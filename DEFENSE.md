# Defense notes

## Inheritance and abstraction

The abstract Robot class stores shared identity and owns a battery. It declares performTask() without an implementation. Each subclass supplies its own behavior. The ordinary describe() method is also overridden, with super.describe() reusing the shared description.

## Interfaces

IOperable defines start() and stop(). SurveyRobot implements this interface. CargoRobot and RepairRobot implement both IOperable and IRechargeable. Code can use an interface reference to call only the operations exposed by that interface.

## Encapsulation and access

Fields are private where possible. The protected name and power helper methods are available to subclasses. The serial number cannot be reassigned. The final getSerial() method cannot be overridden, and the final BatteryPack class cannot be extended.

## Relationships

Robot creates and owns its BatteryPack, illustrating composition. ResearchStation registers robots created outside the station, illustrating aggregation.

## Polymorphism and casting

Main assigns a CargoRobot to a Robot reference (upcasting). The fleet array contains different robot subclasses. Calling performTask() in the loop invokes the implementation for the actual object. An instanceof check precedes the cast back to CargoRobot (downcasting).

## Demonstration

Run Main to see each robot's description and task. The program also displays battery charge before and after recharge, calls the unique robot methods through task execution, and prints overridden toString() results.
