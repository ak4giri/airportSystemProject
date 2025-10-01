import java.util.ArrayList;
import java.util.List;

public class Main {

    //создание объектов
    public static void createEntities(){
        //Airport
        Airport Domodedovo = new Airport("Domodedovo");
        //AirCrafts
        AirlinesCompany ELAL_airlines = new AirlinesCompany("ELAL", AircraftType.SMALL);
        Aircraft aircraftMARCHIAL = new Aircraft(ELAL_airlines);
        AirlinesCompany TURKISH_airlines = new AirlinesCompany("TURKISH", AircraftType.MEDIUM);
        Aircraft aircraftGrape = new Aircraft(TURKISH_airlines);
        AirlinesCompany EMIRATES_airlines = new AirlinesCompany("EMIRATES", AircraftType.LARGE);
        Aircraft aircraftOAE = new Aircraft(EMIRATES_airlines);
        //Passangers
        Passanger Dimitry = new Passanger("Dimitry");
        Passanger David = new Passanger("David");
        Passanger Joshua = new Passanger("Joshua");
        Passanger Michael = new Passanger("Michael");
        Passanger Samuel = new Passanger("Samuel");
        Passanger Richard = new Passanger("Richard");
        Passanger Sarah = new Passanger("Sarah");
        Passanger Josh = new Passanger("Josh");
        Passanger Elizabeth = new Passanger("Elizabeth");
        Passanger Helen  = new Passanger("Helen");
        Passanger John  = new Passanger("John");
        Passanger Mary = new Passanger("Mary");
        Passanger Johnson = new Passanger("Johnson");
        Passanger Joe = new Passanger("Joe");
        Passanger Emma = new Passanger("Emma");
        Passanger Emily = new Passanger("Emily");
        Passanger James = new Passanger("James");
        Passanger Ado = new Passanger("Ado");
        Passanger Jenna = new Passanger("Jenna");
        //Pilots
        Pilot Gatsby = new Pilot("Gatsby");
        Pilot Igor = new Pilot("Igor");
        Pilot Yan  = new Pilot("Yan");
        Pilot Joshie = new Pilot("Joshie");
        Pilot Miryam = new Pilot("Miryam");
        //Adding data to airport
        Domodedovo.addAircraft(aircraftMARCHIAL);
        Domodedovo.addAircraft(aircraftGrape);
        Domodedovo.addAircraft(aircraftGrape);
        Domodedovo.addPilot(Gatsby);
        Domodedovo.addPilot(Igor);
        Domodedovo.addPilot(Yan);
        Domodedovo.addPilot(Joshie);
        Domodedovo.addPilot(Miryam);
    }


    public static void main(String[] args) {
        createEntities();


        Booking.bookFlight();
    }
}
