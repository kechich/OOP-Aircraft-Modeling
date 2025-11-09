package h05;

public class PassengerPlane extends Plane implements CarriesPassengers{
    private int passengerCount=0;
    private final int crewCount;

    @Override
    public void board(int peopleCount){
        passengerCount=passengerCount+peopleCount;
    }
    @Override
    public void disembark(){
        passengerCount=0;
    }
    @Override
    public int getPassengersCount(){
        return passengerCount;
    }


    public PassengerPlane(String aircraftRegistration, int baseWeight, FuelType fuelType, double fuelCapacity, int crewCount){
        super(aircraftRegistration,baseWeight,fuelType,fuelCapacity);
        this.crewCount=crewCount;
    }
    protected final char AVERAGE_PEOPLE_WEIGHT= 100;
    protected final char AVERAGE_LUGGAGE_WEIGHT= 15;

    @Override
    public double mass() {
        return (crewCount+passengerCount)*AVERAGE_PEOPLE_WEIGHT+passengerCount*AVERAGE_LUGGAGE_WEIGHT+ getBaseWeight();
    }
    public int getCrewCount(){
        return crewCount;
    }

}
