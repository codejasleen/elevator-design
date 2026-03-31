import java.util.List;

class ElevatorSystem {

    List<ElevatorController> controllers;
    ElevatorSchedular elevatorScheduler;

    void handleExternalRequest(ExternalRequest request) {

        ElevatorController controller =
            elevatorScheduler.selectElevator(controllers, request);

    }
}