public class InternalPanel {
ElevatorController controller;

    void pressOpenDoor() {
        controller.openDoor();
    }

    void pressCloseDoor() {
        controller.closeDoor();
    }

    void pressAlarm() {
        System.out.println("🚨 Alarm triggered!");
    }}
