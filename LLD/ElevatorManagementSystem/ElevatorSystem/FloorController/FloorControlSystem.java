public class FloorControlSystem {

    private ElevatorControlService elevatorControlService;

    public FloorControlSystem(ElevatorControlService elevatorControlService) {
        this.elevatorControlService = elevatorControlService;
    }

    public boolean hallPress(Direction direction, int reqFloor) {
        return elevatorControlService.elevatorCall(direction, reqFloor);
    }

}
