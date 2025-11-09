package h05;

import java.lang.reflect.Array;

public class TankerPlane extends Plane implements Refuelling {
    private final double[] availableAmount= new double[FuelType.values().length];
    public TankerPlane(String aircraftRegistration, int baseWeight, FuelType fuelType, double fuelCapacity) {
        super(aircraftRegistration, baseWeight, fuelType, fuelCapacity);
    }
    public void loadFuel(FuelType fuelType,double amount) {
        availableAmount[fuelType.ordinal()] = amount;
    }
    @Override
    public double mass(){
        double s=0;
        for(int i=0;i< availableAmount.length;i++){
            s=s+availableAmount[i];
        }
        return this.getBaseWeight()+s;
    }
    @Override
    public void refuelPlane(Plane plane){
        double fuelNeeded = plane.getFuelCapacity()-plane.getCurrentFuelLevel();
        FuelType fuelType = plane.getFuelType();
        double availableFuel = availableAmount[fuelType.ordinal()];
        double fuelToTransfer = Math.min(fuelNeeded, availableFuel);
        plane.refuel(fuelToTransfer);
        availableAmount[fuelType.ordinal()]=availableAmount[fuelType.ordinal()]-fuelToTransfer;
    }

}
