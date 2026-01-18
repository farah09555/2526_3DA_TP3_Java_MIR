//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

public class main {
    public static void main(String[] args) {
        Aeroport cdg = new Aeroport("Paris Charles de Gaulle", 49.0097, 2.5479, "CDG");
        System.out.println(cdg);
        Aeroport orly = new Aeroport("Paris Orly", 48.7262, 2.3652, "ORY");
        System.out.println(orly);
        System.out.println("\n--- Tests des getters ---");
        System.out.println("Nom de l'aéroport : " + cdg.getNom());
        System.out.println("Latitude : " + cdg.getLatitude());
        System.out.println("Longitude : " + cdg.getLongitude());
        System.out.println("Code IATA : " + cdg.getCodeIATA());
        System.out.println("\n--- Test des setters ---");
        orly.setNom("Orly Sud");
        orly.setLatitude(48.725);
        orly.setLongitude(2.36);
        System.out.println("Après modification : " + String.valueOf(orly));
        World world = new World();
        Aeroport cdgFromWorld = world.findByCode("CDG");
        System.out.println("\nRecherche par code : " + String.valueOf(cdgFromWorld));
        double latitudeParis = 48.866;
        double longitudeParis = 2.316;
        Aeroport nearest = world.findNearest(latitudeParis, longitudeParis);
        System.out.println("Aéroport le plus proche de Paris : " + String.valueOf(nearest));
        Aeroport paris = new Aeroport("Paris", latitudeParis, longitudeParis, "");
        double distanceKm = nearest.calculDistance(paris);
        System.out.printf("Distance jusqu'à %s : %.2f km%n", nearest.getNom(), distanceKm);
    }
}
