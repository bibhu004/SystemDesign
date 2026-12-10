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

    public boolean elevatorCall(Direction direction, int reqFloor) {
        if (reqFloor > floors || reqFloor < 0)
            return false;
        int min_diff = Integer.MAX_VALUE;
        Elevator idleElevator;

        for (Elevator ele : elevators) {
            if (ele.getDirection() == direction || ele.getState() == State.HALT) {
                int diff = Math.abs(ele.getCurrFloor() - reqFloor);
                if (diff < min_diff) {
                    min_diff = diff;
                    idleElevator = ele;
                }
            }
        }

        if (idleElevator == null) {
            int min_Pending_req = Integer.MAX_VALUE;

            for (Elevator ele : elevators) {
                Direction dir = ele.getDirection();
                int pendingReq = ele.getPendingReq(dir);
                if (pendingReq < min_Pending_req) {
                    min_Pending_req = pendingReq;
                    idleElevator = ele;
                }
            }
        }

        return idleElevator.addReq(direction, reqFloor);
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

}
