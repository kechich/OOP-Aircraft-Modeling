package h05;

/**
 * Main entry point in executing the program.
 */
public class Main {
    /**
     * Main entry point in executing the program.
     *
     * @param args program arguments, currently ignored
     */
    public static void main(String[] args) {
        // TODO: H5.6
        Airspace.get().scanAirspace();
        Runway runway1=new Runway(1000);
        Runway runway2=new Runway(2000);
        WeatherBalloon ballon=new WeatherBalloon(99);
        ballon.start();
        Tank tankA=new Tank(FuelType.JetA);
        Tank tankB=new Tank(FuelType.JetB);
        TankerPlane tanker=new TankerPlane("D-ABCD",10000,FuelType.JetA,1000);
        tanker.loadFuel(FuelType.AvGas,100000);
        tanker.loadFuel(FuelType.Biokerosin,10000);
        PassengerPlane passenger=new PassengerPlane("GaG-67",10000,FuelType.JetA,1700,5);
        tanker.refuelPlane(passenger);
        passenger.board(100);
        passenger.takeOff();
        Airspace.get().scanAirspace();
        CargoPlane cargo=new CargoPlane("D-AFFF",8000,FuelType.JetB,1500);
        cargo.loadContainer(1000);
        tanker.refuelPlane(cargo);
        passenger.disembark();
        Airspace.get().scanAirspace();
        cargo.takeOff();
        cargo.fly(1000);
        Airspace.get().scanAirspace();
        CombinedPlane combined = new CombinedPlane("D-ABBB",9000,FuelType.AvGas,10700,5);
        tanker.refuelPlane(combined);
        combined.board(30);
        combined.loadContainer(400);
        combined.takeOff();
        combined.fly(3000);
        Airspace.get().scanAirspace();
        runway1.land(combined);
        runway2.land(cargo);
        Airspace.get().scanAirspace();
        ballon.pop();
        Airspace.get().scanAirspace();
        Airspace.get().scanAirspace();


    }
}
