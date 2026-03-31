import java.util.ArrayList;
import java.util.List;

public class Elevator {
    int id;
    int currentFloor;
    Direction direction;
    ElevatorState state;
    double currentLoad;
    double maxLoad = 750;

    List<Integer> requests = new ArrayList<>();

    void move() { /* move logic */ }

    void addRequest(int floor) {
        requests.add(floor);
    }
}
