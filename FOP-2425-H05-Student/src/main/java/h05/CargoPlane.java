package h05;

import java.awt.*;

public class CargoPlane extends Plane implements CarriesCargo {
    private final CargoStack containers;

    public CargoPlane(String aircraftRegistration, int baseWeight, FuelType fuelType, double fuelCapacity){
        super(aircraftRegistration,baseWeight,fuelType,fuelCapacity);
        this.containers = new CargoStack();
    }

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
    @Override
    public double mass(){

        return (double) getBaseWeight() + containers.getSum();
    }

}
