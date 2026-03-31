import java.util.Collections;
import java.util.PriorityQueue;

public class ElevatorController {
    Elevator elevator;
    MovementSchedular movementScheduler;

    PriorityQueue<Integer> upQueue = new PriorityQueue<>();
    PriorityQueue<Integer> downQueue = 
        new PriorityQueue<>(Collections.reverseOrder());

    void submitExternalRequest(ExternalRequest request) {
        addFloor(request.floor);
    }

    void submitInternalRequest(InternalRequest request) {
        addFloor(request.destinationFloor);
    }

    private void addFloor(int floor) {
        if (floor > elevator.currentFloor) {
            upQueue.offer(floor);
        } else {
            downQueue.offer(floor);
        }
    }
     void move() {
        int nextStop = movementScheduler.getNextStop(elevator);

        travelTo(nextStop);

        openDoor();

        waitForPassengers();

        closeDoor();
    }
    private void travelTo(int floor) {
        elevator.currentFloor = floor;
    }

    void openDoor() {
        System.out.println("Door opened at floor " + elevator.currentFloor);
    }

    void closeDoor() {
        System.out.println("Door closed");
    }

    private void waitForPassengers() {
        try {
            Thread.sleep(2000); // simulate wait
        } catch (InterruptedException e) {}
    }
}
