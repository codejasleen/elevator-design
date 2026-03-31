import java.util.List;

public class NearestElevatorSchedular implements ElevatorSchedular {
    public ElevatorController selectElevator(
        List<ElevatorController> elevators,
        ExternalRequest request
    ) {
        ElevatorController best = null;
        int minDistance = Integer.MAX_VALUE;

        for (ElevatorController e : elevators) {
            int distance = Math.abs(
                e.elevator.currentFloor - request.floor
            );

            if (distance < minDistance) {
                minDistance = distance;
                best = e;
            }
        }

        return best;
    }
}
