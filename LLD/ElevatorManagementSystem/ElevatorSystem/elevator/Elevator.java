import java.util.Comparator;
import java.util.PriorityQueue;

public abstract class Elevator {

    PriorityQueue<Integer> UP_Queue;
    PriorityQueue<Integer> DOWN_Queue;
    int currFloor;
    State state;
    Direction direction;
    int nextDest;
    int eid;

    public Elevator(int eid) {
        UP_Queue = new PriorityQueue<>();
        DOWN_Queue = new PriorityQueue<>(Comparator.reverseOrder());
        currFloor = 0;
        state = State.HALT;
        direction = Direction.IDLE;
        nextDest = currFloor;
        this.eid = eid;
    }

    protected boolean addReq(Direction reqDirection, int reqFloor) {
        if (reqDirection == Direction.UP) {
            UP_Queue.offer(reqFloor);
            return true;
        }
        DOWN_Queue.offer(reqFloor);
        return true;
    }

    public int getEid() {
        return eid;
    }

    public void setCurrFloor(int currFloor) {
        this.currFloor = currFloor;
    }

    protected int getCurrFloor() {
        return currFloor;
    }

    public void setState(State state) {
        this.state = state;
    }

    protected State getState() {
        return state;
    }

    public void setDirection(Direction direction) {
        this.direction = direction;
    }

    protected Direction getDirection() {
        return direction;
    }

    protected int getPendingReq(Direction reqDireciton) {
        if (reqDireciton == Direction.UP) {
            return UP_Queue.size();
        }
        return DOWN_Queue.size();
    }

    public void setNextDest(int nextDest) {
        this.nextDest = nextDest;
    }

    protected int getNextDestination() {
        return nextDest;
    }

}
