public class ExternalPanel {
     ElevatorSystem system;

    ExternalPanel(ElevatorSystem system) {
        this.system = system;
    }

    void pressUp(int floor) {
        system.handleExternalRequest(
            new ExternalRequest(floor, Direction.UP)
        );
    }

    void pressDown(int floor) {
        system.handleExternalRequest(
            new ExternalRequest(floor, Direction.DOWN)
        );
    }
}
