import java.util.List;
import java.util.Optional;

public class Airport  {
    public List<Aircraft> aircrafts;
    public List<Pilot> pilotList;

    public Airport(String name) {

    }

    public void addAircraft (Aircraft aircraft) {
        aircrafts.add(aircraft);
    }
    public void removeAircraft (Aircraft aircraft) {
        aircrafts.remove(aircraft);
    }
    public void addPilot (Pilot pilot) {
        pilotList.add(pilot);
    }
    public void removePilot (Pilot pilot) {
        pilotList.remove(pilot);
    }



    //чтобы создать полет нужно найти доступный самолет, проверить его вместимость
    //пассажиры указывают один тип полета и добавляются в список пассажиров. теперь нужно создать полет -
    // для этого найти подходящий самолет и проверить вместимость. если вместимость не подходит, подбираем другой самолет или берем два
    public Optional<Aircraft> findAircraftForFlight (Flight flight) {
        for (Aircraft aircraft : aircrafts) {
            if (aircraft.getIsAvailable() && (aircraft.getMAX_PASSANGERS() <= flight.getPassangers().size())){
                flight.setAircraftForFlight(aircraft);
                return Optional.of(aircraft);
            } else {

            }
        }
        return Optional.empty();
    }

}
