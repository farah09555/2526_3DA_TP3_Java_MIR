public class Flight {
    private Aeroport departure;
    private Aeroport arrival;
    private String airlineName;

    public Flight(Aeroport dep, Aeroport arr, String airlineName) {
        this.departure = dep;
        this.arrival = arr;
        this.airlineName = airlineName;
    }

    public Aeroport getDeparture() { return departure; }
    public Aeroport getArrival() { return arrival; }
    public String getAirlineName() { return airlineName; }

    @Override
    public String toString() {
        return airlineName + " : " + departure.getCodeIATA() + " → " + arrival.getCodeIATA();
    }
}
