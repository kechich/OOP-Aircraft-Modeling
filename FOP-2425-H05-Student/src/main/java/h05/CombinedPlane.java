package h05;

public class CombinedPlane extends PassengerPlane implements CarriesCargo {
    private final CargoStack containers;

    @Override
    public void loadContainer(int containerWeight){
        containers.push(containerWeight);
    }
    @Override
    public boolean hasFreightLoaded(){
        return !containers.empty();
    }
    @Override
    public int unloadNextContainer(){

        return containers.pop();
    }

    public CombinedPlane(String aircraftRegistration, int baseWeight, FuelType fuelType, double fuelCapacity, int crewCount) {
        super(aircraftRegistration, baseWeight, fuelType, fuelCapacity, crewCount);
        this.containers = new CargoStack();
    }

    @Override
    public double mass(){
        return (double) (this.getCrewCount()+this.getPassengersCount())*AVERAGE_PEOPLE_WEIGHT+this.getPassengersCount()*AVERAGE_LUGGAGE_WEIGHT+getBaseWeight() + containers.getSum();
    }
}
