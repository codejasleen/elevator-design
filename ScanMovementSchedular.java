import java.util.Collections;
import java.util.PriorityQueue;

class ScanMovementSchedular implements MovementSchedular {

    PriorityQueue<Integer> upQueue = new PriorityQueue<>();
    PriorityQueue<Integer> downQueue =
        new PriorityQueue<>(Collections.reverseOrder());

    public void addRequest(Elevator elevator, int floor) {
        if (floor > elevator.currentFloor) {
            upQueue.offer(floor);
        } else {
            downQueue.offer(floor);
        }
    }

    public int getNextStop(Elevator elevator) {
        if (elevator.direction == Direction.UP) {
            if (!upQueue.isEmpty()) return upQueue.poll();
            elevator.direction = Direction.DOWN;
            return downQueue.poll();
        } else {
            if (!downQueue.isEmpty()) return downQueue.poll();
            elevator.direction = Direction.UP;
            return upQueue.poll();
        }
    }
}
