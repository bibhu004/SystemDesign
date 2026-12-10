import java.util.List;

public class main_method {

    public static void main(String[] args) throws InterruptedException {
        Elevator e1 = new Elevator_1(1);
        Elevator e2 = new Elevator_2(2);

        List<Elevator> elevators = List.of(e1, e2);

        Thread t1 = new Thread(e1, "Elevator-1-Worker");
        Thread t2 = new Thread(e2, "Elevator-2-Worker");

        t1.start();
        t2.start();

        // Simulate hall calls.
        e1.addReq(Direction.UP, 5);
        e2.addReq(Direction.UP, 3);

        elevatorStatus(e1);
        elevatorStatus(e2);
        Thread.sleep(2000);

        // A new request arrives while elevators are operating.
        e1.addReq(Direction.UP, 8);
        e2.addReq(Direction.DOWN, 0);

        elevatorStatus(e1);
        elevatorStatus(e2);

        // Allow the simulation to run for a while.
        Thread.sleep(12000);

        // Shut down both workers cleanly.
        e1.stopElevator();
        e2.stopElevator();

        t1.join();
        t2.join();

        System.out.println("Simulation finished.");
    }

    public static void elevatorStatus(Elevator e1) {
        System.out.println("Elevator_" + e1.getEid() + " : CurrentFloor : " + e1.getCurrFloor() + " , Direction: "
                + e1.getDirection() + " Pending Req  : " + e1.getPendingRequestCount());
    }
}

// public class main_method {

// public static void main(String[] args) {
// ElevatorControlService elevatorControlService = new
// ElevatorControlService(10);
// ElevatorControlPanel elevatorControlPanel = new
// ElevatorControlPanel(elevatorControlService);
// FloorControlSystem floorControlSystem = new
// FloorControlSystem(elevatorControlService);

// Elevator e1 = elevatorControlService.getElevatorById(1);
// Elevator e2 = elevatorControlService.getElevatorById(2);

// elevatorControlPanel.setDestination(5, 1);
// elevatorControlPanel.setDestination(7, 2);

// elevatorStatus(e1);
// elevatorStatus(e2);

// // System.out.println("Elevator_" + e2.getEid() + " : CurrentFloor : "+
// // e2.getCurrFloor() + " , Direction: " + e2.getDirection() + " ,
// // NextDestination : " + e2.getNextDestination() + " , Pending Req : " +
// // e2.getPendingReq());
// try {
// Thread.sleep(1000);
// } catch (Exception e) {
// // TODO: handle exception
// }

// floorControlSystem.hallPress(Direction.UP, 8);
// floorControlSystem.hallPress(Direction.DOWN, 9);
// elevatorStatus(e1);
// elevatorStatus(e2);
// try {
// Thread.sleep(1000);
// } catch (Exception e) {
// // TODO: handle exception
// }

// elevatorControlPanel.setDestination(9, 1);
// elevatorControlPanel.setDestination(3, 2);

// elevatorStatus(e1);
// elevatorStatus(e2);

// }

// public static void elevatorStatus(Elevator e1) {
// System.out.println("Elevator_" + e1.getEid() + " : CurrentFloor : " +
// e1.getCurrFloor() + " , Direction: "
// + e1.getDirection() + " , NextDestination : " + e1.getNextDestination() + " ,
// Pending Req : "
// + e1.getPendingReq());
// }
// }
