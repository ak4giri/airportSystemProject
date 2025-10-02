import sun.text.resources.cldr.FormatData;

import java.util.ArrayList;
import java.util.List;

public class Flight {
    //сам полет как объект: должен содержать всех пассажиров, тип отправки.
    private final FlightType flightType;
    private Aircraft aircraft;
    private List<Passanger> passangers;
    private Pilot pilot;



    public Flight(FlightType flightType) {
        this.flightType = flightType;
        passangers = new ArrayList<>();
    }

    public List<Passanger> getPassangers() {
        return passangers;
    }

    public void setAircraftForFlight(Aircraft aircraft) {
        this.aircraft = aircraft;
    }

    public void cancelFlight(){
        //метод вызываемый при невозможности найти подходящий самолет и ставящий программу на ожидание новых подходящих самолетов
        System.out.println("Дорогие пассажиры, просим прощения за неудобства, но в данный момент в аэропорту не находится свободных самолетов. В момент, когда такой самолет появится в наличие, мы уведомим вас о новом времени полета. Благодарим за внимание. ");
        flightWaitingMode();
    }

    public void flightWaitingMode(){
        Thread searchAircraft;
        searchAircraft = new Thread(new Runnable() {
            public void run() {
                //поток который будет регулярно чекать, есть ли новые самолеты доступные

            }
        });
    }


}
