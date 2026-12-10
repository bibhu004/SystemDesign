public class main_method {

    public static void main(String[] args) {
        ElevatotrolService elevatorControlService = new ElevatorControlService(10);
        ElevatorControlPanel elevatorControlPanel = new ElevatorControlPanel(elevatorControlService);
        FloorControlSystem floorControlSystem = new FloorControlSystem(elevatorControlService);

    }
}
