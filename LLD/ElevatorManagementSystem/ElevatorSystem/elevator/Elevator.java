import java.util.Comparator;
import java.util.PriorityQueue;

public abstract class Elevator implements Runnable {

    private final Object lock = new Object();

    private final PriorityQueue<Integer> upQueue = new PriorityQueue<>();

    private final PriorityQueue<Integer> downQueue = new PriorityQueue<>(Comparator.reverseOrder());

    private int currFloor;
    private State state;
    private Direction direction;
    private int nextDest;
    private final int eid;

    private volatile boolean running = true;

    public Elevator(int eid) {
        this.eid = eid;
        this.currFloor = 0;
        this.state = State.HALT;
        this.direction = Direction.IDLE;
        this.nextDest = 0;
    }

    // Called by the control service or elevator panel.
    public boolean addReq(Direction reqDirection, int reqFloor) {
        if (reqDirection == null || reqDirection == Direction.IDLE) {
            return false;
        }

        synchronized (lock) {
            PriorityQueue<Integer> queue = reqDirection == Direction.UP
                    ? upQueue
                    : downQueue;

            // Avoid duplicate pending stops.
            if (reqFloor != currFloor && !queue.contains(reqFloor)) {
                queue.offer(reqFloor);
            }

            // Wake the worker if it is waiting.
            lock.notifyAll();
            return true;
        }
    }

    @Override
    public void run() {
        while (running) {
            int target;
            int step;

            synchronized (lock) {
                // Wait until at least one queue contains work.
                while (running && upQueue.isEmpty()
                        && downQueue.isEmpty()) {

                    state = State.HALT;
                    direction = Direction.IDLE;

                    try {
                        lock.wait();
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                }

                if (!running) {
                    return;
                }

                // Select or reverse direction when necessary.
                chooseDirection();

                PriorityQueue<Integer> activeQueue = direction == Direction.UP
                        ? upQueue
                        : downQueue;

                target = activeQueue.peek();

                // A request may already be at the current floor.
                if (target == currFloor) {
                    activeQueue.poll();
                    continue;
                }

                nextDest = target;
                step = direction == Direction.UP ? 1 : -1;

                state = direction == Direction.UP
                        ? State.MOVING_UP
                        : State.MOVING_DOWN;
            }

            // IMPORTANT: Do not hold the lock while sleeping.
            try {
                Thread.sleep(1000); // Simulate one floor of travel.
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }

            synchronized (lock) {
                // Move one floor.
                currFloor += step;

                System.out.println(
                        "Elevator " + eid
                                + " reached floor " + currFloor);

                // Remove the destination after reaching it.
                if (currFloor == target) {
                    PriorityQueue<Integer> servedQueue = direction == Direction.UP
                            ? upQueue
                            : downQueue;

                    servedQueue.remove(target);

                    System.out.println(
                            "Elevator " + eid
                                    + " served floor " + currFloor);
                }
            }
        }
    }

    // Must be called while holding lock.
    private void chooseDirection() {
        if (direction == Direction.UP && upQueue.isEmpty()
                && !downQueue.isEmpty()) {
            direction = Direction.DOWN;
        } else if (direction == Direction.DOWN
                && downQueue.isEmpty() && !upQueue.isEmpty()) {
            direction = Direction.UP;
        } else if (direction == Direction.IDLE) {
            if (upQueue.isEmpty()) {
                direction = Direction.DOWN;
            } else if (downQueue.isEmpty()) {
                direction = Direction.UP;
            } else {
                int upDistance = Math.abs(upQueue.peek() - currFloor);
                int downDistance = Math.abs(downQueue.peek() - currFloor);

                direction = upDistance <= downDistance
                        ? Direction.UP
                        : Direction.DOWN;
            }
        }
    }

    public void stopElevator() {
        synchronized (lock) {
            running = false;
            lock.notifyAll();
        }
    }

    public int getEid() {
        return eid;
    }

    public int getCurrFloor() {
        synchronized (lock) {
            return currFloor;
        }
    }

    public State getState() {
        synchronized (lock) {
            return state;
        }
    }

    public Direction getDirection() {
        synchronized (lock) {
            return direction;
        }
    }

    public int getPendingRequestCount() {
        synchronized (lock) {
            return upQueue.size() + downQueue.size();
        }
    }
}

// import java.util.Comparator;
// import java.util.PriorityQueue;

// public abstract class Elevator {

// PriorityQueue<Integer> UP_Queue;
// PriorityQueue<Integer> DOWN_Queue;
// int currFloor;
// State state;
// Direction direction;
// int nextDest;
// int eid;

// public Elevator(int eid) {
// UP_Queue = new PriorityQueue<>();
// DOWN_Queue = new PriorityQueue<>(Comparator.reverseOrder());
// currFloor = 0;
// state = State.HALT;
// direction = Direction.IDLE;
// nextDest = currFloor;
// this.eid = eid;
// }

// protected boolean addReq(Direction reqDirection, int reqFloor) {
// if (reqDirection == Direction.UP) {
// UP_Queue.offer(reqFloor);
// return true;
// }
// DOWN_Queue.offer(reqFloor);
// return true;
// }

// public int getEid() {
// return eid;
// }

// public void setCurrFloor(int currFloor) {
// this.currFloor = currFloor;
// }

// protected int getCurrFloor() {
// return currFloor;
// }

// public void setState(State state) {
// this.state = state;
// }

// protected State getState() {
// return state;
// }

// public void setDirection(Direction direction) {
// this.direction = direction;
// }

// protected Direction getDirection() {
// return direction;
// }

// protected int getPendingReq() {

// return UP_Queue.size() + DOWN_Queue.size();
// }

// public void setNextDest(int nextDest) {
// this.nextDest = nextDest;
// }

// protected int getNextDestination() {
// return nextDest;
// }

// }
