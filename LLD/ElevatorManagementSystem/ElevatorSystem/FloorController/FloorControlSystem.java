public class FloorControlSystem {

    private ElevatorControlService elevatorControlService;

    public FloorControlSystem(ElevatorControlService elevatorControlService) {
        this.elevatorControlService = elevatorControlService;
    }

    public boolean hallPress(Direction direction, int floors) {
        return elevatorControlService.elevatorCall(direction, floors);
    }

}
