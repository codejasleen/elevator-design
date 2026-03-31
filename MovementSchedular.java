interface MovementSchedular {
    void addRequest(Elevator elevator, int floor);
    int getNextStop(Elevator elevator);
}
