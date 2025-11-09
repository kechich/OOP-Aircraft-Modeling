package h05;

public class Tank implements Refuelling{
    private final FuelType fuelType;
    public Tank(FuelType fuelType) {
        this.fuelType = fuelType;
    }
    @Override
    public void refuelPlane(Plane plane) {
        if (plane.getFuelType().equals(fuelType)) {
            plane.refuel(plane.getFuelCapacity()-plane.getCurrentFuelLevel());
        }
        else {
            System.out.println("Refueling failed");
        }
    }
}
