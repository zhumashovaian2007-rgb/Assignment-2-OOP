package lab;

public class Main {
    public static void main(String[] args) {
        SurveyRobot survey = new SurveyRobot("S1", "Atlas", 4, 25);
        CargoRobot cargo = new CargoRobot("C1", "Freight", 80, "samples");
        RepairRobot repair = new RepairRobot("R1", "Torque", "wrench", 12);

        ResearchStation station = new ResearchStation();
        station.register(survey);
        station.register(cargo);
        station.register(repair);

        Robot upcast = cargo;
        IOperable operator = survey;
        IRechargeable charger = cargo;
        operator.start();
        cargo.start();
        repair.start();

        Robot[] fleet = station.robots().toArray(new Robot[0]);
        for (Robot robot : fleet) {
            System.out.println(robot.describe());
            robot.performTask();
        }

        if (upcast instanceof CargoRobot) {
            CargoRobot downcast = (CargoRobot) upcast;
            System.out.println("Capacity demonstrated by transport:");
            downcast.transportCargo();
        }
        System.out.println("Battery after task: " + charger.batteryLevel());
        charger.recharge();
        System.out.println("Battery after recharge: " + charger.batteryLevel());
        System.out.println(survey);
        System.out.println(repair);
        operator.stop();
        cargo.stop();
        repair.stop();
    }
}
