import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Aircraft {
    //Самолет, имеет вместимость и авиакомпанию
    private AirlinesCompany airlinesCompany;
    private AircraftType aircraftType;
    private int MAX_PASSANGERS;
    private int aircraftID;
    private boolean available;
    private boolean usable; //usable or broken

    Random rand = new Random();

    public Aircraft(AirlinesCompany airlinesCompany) {
        this.airlinesCompany = airlinesCompany;
        this.aircraftType = airlinesCompany.getTypeOfAircrafts();
        this.usable = true;
        aircraftID = rand.nextInt(); //?
        System.out.println("Aircraft " + aircraftID + " has been created. " + airlinesCompany + ", " + aircraftType);
        setAvailable();
    }

    public AirlinesCompany getAirlinesCompany() {
        return airlinesCompany;
    }
    public AircraftType getAircraftType() {

        return aircraftType;
    }
    public int getMAX_PASSANGERS() {
        switch (aircraftType) {
            case SMALL: MAX_PASSANGERS = 10; break;
            case MEDIUM: MAX_PASSANGERS = 15; break;
            case LARGE: MAX_PASSANGERS = 17; break;
        }
        return MAX_PASSANGERS;
    }
    public void setAvailable () {
        available = true;
        System.out.println("The Aircraft " + aircraftID + " has been set available.");
    }
    public void setUnavailable () {
        available = false;
        System.out.println("The Aircraft " + aircraftID + " has been set unavailable.");
    }
    public boolean getIsAvailable() {
        System.out.println("The aircraft " + aircraftID + " is currently available - " + available);
        return available;
    }

    public void setBroken() {
        usable = false;
    }


}
