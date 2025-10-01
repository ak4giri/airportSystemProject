public class AirlinesCompany {
    //авиакомпания
    private String companyName;
    private AircraftType typeOfAircrafts;
    public AirlinesCompany(String companyName, AircraftType typeOfAircrafts) {
        this.companyName = companyName;
        this.typeOfAircrafts = typeOfAircrafts;
    }
    public AircraftType getTypeOfAircrafts() {
        return typeOfAircrafts;
    }
}
