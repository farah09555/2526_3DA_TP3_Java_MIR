import javax.json.*;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

public class JsonFlightFillerOracle {

    private ArrayList<Flight> list = new ArrayList<>();

    public JsonFlightFillerOracle(String jsonString, World w) {
        try {
            InputStream is = new ByteArrayInputStream(jsonString.getBytes(StandardCharsets.UTF_8));
            JsonReader rdr = Json.createReader(is);
            JsonObject obj = rdr.readObject();

            // Récupération du tableau "data"
            JsonArray results = obj.getJsonArray("data");

            // 🔥 ANTI-CRASH : si data n'existe pas → STOP
            if (results == null) {
                System.out.println("⚠️ Pas de champ 'data' dans la réponse API.");
                System.out.println("Réponse brute = " + obj);
                return;
            }

            // 🔥 ANTI-CRASH : si data est vide → STOP
            if (results.isEmpty()) {
                System.out.println("⚠️ Aucun vol trouvé pour cet aéroport.");
                return;
            }

            // Parcours des résultats
            for (JsonObject result : results.getValuesAs(JsonObject.class)) {

                JsonObject depObj = result.getJsonObject("departure");
                JsonObject arrObj = result.getJsonObject("arrival");
                JsonObject airObj = result.getJsonObject("airline");

                if (depObj == null || arrObj == null || airObj == null) continue;

                String depCode = depObj.getString("iata", "");
                String arrCode = arrObj.getString("iata", "");
                String airline = airObj.getString("name", "");

                Aeroport dep = w.findByCode(depCode);
                Aeroport arr = w.findByCode(arrCode);

                if (dep != null && arr != null) {
                    list.add(new Flight(dep, arr, airline));
                }
            }

            System.out.println("Vols trouvés : " + list.size());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public ArrayList<Flight> getList() {
        return list;
    }
}
