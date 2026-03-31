import java.util.List;

interface ElevatorSchedular {
    ElevatorController selectElevator(
        List<ElevatorController> elevators,
        ExternalRequest request
    );
}
