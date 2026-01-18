//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

public class World {
    private List<Aeroport> airports = new ArrayList();

    public World() {
        String fileName = "data/airport-codes no comma.csv";

        try (BufferedReader buf = new BufferedReader(new FileReader(fileName))) {
            String line = buf.readLine();

            for(line = buf.readLine(); line != null; line = buf.readLine()) {
                line = line.replaceAll("\"", "");
                String[] fields = line.split(",");

                try {
                    if (fields.length > 12 && fields[1].equals("large_airport")) {
                        String code = fields[9];
                        String name = fields[2];
                        double latitude = Double.parseDouble(fields[11]);
                        double longitude = Double.parseDouble(fields[12]);
                        this.airports.add(new Aeroport(name, latitude, longitude, code));
                    }
                } catch (NumberFormatException var12) {
                }
            }

            System.out.println("✅ " + this.airports.size() + " grands aéroports chargés.");
        } catch (Exception e) {
            System.out.println("⚠️ Erreur lors de la lecture du fichier : " + fileName);
            e.printStackTrace();
        }

    }

    public Aeroport findByCode(String code) {
        for(Aeroport a : this.airports) {
            if (a.getCodeIATA().equalsIgnoreCase(code)) {
                return a;
            }
        }

        return null;
    }

    public double distance(double lon1, double lat1, double lon2, double lat2) {
        Aeroport a1 = new Aeroport("A1", lat1, lon1, "");
        Aeroport a2 = new Aeroport("A2", lat2, lon2, "");
        return a1.calculDistance(a2);
    }

    public Aeroport findNearest(double latitude, double longitude) {
        if (this.airports.isEmpty()) {
            return null;
        } else {
            Aeroport reference = new Aeroport("Ref", latitude, longitude, "");
            Aeroport nearest = (Aeroport)this.airports.get(0);
            double minDistance = nearest.calculDistance(reference);

            for(Aeroport a : this.airports) {
                double d = a.calculDistance(reference);
                if (d < minDistance) {
                    minDistance = d;
                    nearest = a;
                }
            }

            return nearest;
        }
    }
}
