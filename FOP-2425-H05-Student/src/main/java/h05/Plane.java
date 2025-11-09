package h05;

public abstract class Plane implements Flying {
    private final String aircraftRegistration ;
    private final int baseWeight;
    private final FuelType fuelType;
    private final double fuelCapacity;
    private double currentFuelLevel;
    public Plane(String aircraftRegistration, int baseWeight, FuelType fuelType, double fuelCapacity) {
        this.aircraftRegistration = aircraftRegistration;
        this.baseWeight = baseWeight;
        this.fuelType = fuelType;
        this.fuelCapacity = fuelCapacity;
        currentFuelLevel = 0.0;
    }

    @Override
    public String getIdentifier() {
        return aircraftRegistration;
    }
    public FuelType getFuelType() {
        return fuelType;
    }
    public double getFuelCapacity() {
        return fuelCapacity;
    }
    public double getCurrentFuelLevel() {
        return currentFuelLevel;
    }

    public int getBaseWeight() {
        return baseWeight;
    }

    public void refuel(double amount) {
        double fuel= currentFuelLevel+ amount;
        if (fuel > fuelCapacity) {
            currentFuelLevel = fuelCapacity;
            System.out.println("The Tank of Plane "+ aircraftRegistration +" has overflowed!");
        }
        else{
            currentFuelLevel = fuel;
        }
    }

    protected abstract double mass();

    protected double getFuelConsumptionPerKilometer(){

        double CONSUMPTION_PER_KM_KG = 1.1494e-4;
        double mass= mass();
        return CONSUMPTION_PER_KM_KG * mass * fuelType.getConsumptionMultiplicator();
    };
    public void fly (double distance) {
        double consumedFuel = getFuelConsumptionPerKilometer()*distance;
        if (consumedFuel > currentFuelLevel) {
            System.out.println("Plane " +aircraftRegistration + " does not have enough fuel to fly " +distance+" km.");
        }
        else{
            currentFuelLevel = currentFuelLevel-consumedFuel;
            System.out.println("Plane "+ aircraftRegistration +" flew "+ distance+" km and has "+currentFuelLevel +" liters of" +
                " fuel left.");
        }
    }

    public void takeOff(){
        Airspace.get().register(this);
    };
    public void land(){
        Airspace.get().deregister(this);
    };

}
