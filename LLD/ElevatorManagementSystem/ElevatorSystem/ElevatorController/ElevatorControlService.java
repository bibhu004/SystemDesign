import java.util.ArrayList;
import java.util.List;

public class ElevatorControlService {

    private final List<Elevator> elevators = new ArrayList<>();
    int floors;

    public ElevatorControlService(int floors) {
        Elevator_1 e1 = new Elevator_1(1);
        Elevator_2 e2 = new Elevator_2(2);

        elevators.add(e1);
        elevators.add(e2);
        this.floors = floors;
    }

    public Elevator getElevatorById(int id) {
        for (Elevator ele : elevators) {
            if (ele.getEid() == id)
                return ele;
        }
        return null;
    }

    public boolean elevatorCall(Direction direction, int reqFloor) {
        if (reqFloor < 0 || reqFloor > floors) {
            return false;
        }

        Elevator elevator = selectElevator(direction, reqFloor);

        if (elevator == null) {
            return false;
        }

        return elevator.addReq(direction, reqFloor);
    }

    public boolean elevatorCallFromPanel(int reqFloor, int ele_id) {
        if (reqFloor > floors || reqFloor < 0)
            return false;
        for (Elevator ele : elevators) {
            if (ele.getEid() == ele_id) {
                if (reqFloor > ele.getCurrFloor()) {
                    ele.addReq(Direction.UP, reqFloor);
                    return true;
                }
                ele.addReq(Direction.DOWN, reqFloor);
                return true;
            }
        }
        return false;
    }

    private Elevator selectElevator(Direction reqDirection, int reqFloor) {
        Elevator best = null;
        int bestDistance = Integer.MAX_VALUE;

        // 1. Prefer idle elevators with no pending stops.
        for (Elevator elevator : elevators) {
            if (elevator.getState() == State.HALT
                    && elevator.getDirection() == Direction.IDLE
                    && elevator.getPendingRequestCount() == 0) {

                int distance = Math.abs(
                        elevator.getCurrFloor() - reqFloor);

                if (distance < bestDistance) {
                    bestDistance = distance;
                    best = elevator;
                }
            }
        }

        if (best != null) {
            return best;
        }

        // 2. Prefer elevators already moving in the requested direction.
        bestDistance = Integer.MAX_VALUE;

        for (Elevator elevator : elevators) {
            if (canServeRequest(elevator, reqDirection, reqFloor)) {
                int distance = Math.abs(
                        elevator.getCurrFloor() - reqFloor);

                if (distance < bestDistance) {
                    bestDistance = distance;
                    best = elevator;
                }
            }
        }

        if (best != null) {
            return best;
        }

        // 3. Fallback: choose the elevator with the fewest pending stops.
        int minPending = Integer.MAX_VALUE;

        for (Elevator elevator : elevators) {
            int pending = elevator.getPendingRequestCount();

            if (pending < minPending) {
                minPending = pending;
                best = elevator;
            }
        }

        return best;
    }

    private boolean canServeRequest(
            Elevator elevator,
            Direction reqDirection,
            int reqFloor) {

        if (elevator.getDirection() != reqDirection) {
            return false;
        }

        if (reqDirection == Direction.UP) {
            return reqFloor >= elevator.getCurrFloor();
        }

        if (reqDirection == Direction.DOWN) {
            return reqFloor <= elevator.getCurrFloor();
        }

        return false;
    }
}
