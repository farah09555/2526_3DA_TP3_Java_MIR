//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

public class Aeroport {
    private String nom;
    private double latitude;
    private double longitude;
    private String codeIATA;
    private static final double RAYON_TERRE = (double)6371.0F;

    public Aeroport(String nom, double latitude, double longitude, String codeIATA) {
        this.nom = nom;
        this.latitude = latitude;
        this.longitude = longitude;
        this.codeIATA = codeIATA;
    }

    public String getNom() {
        return this.nom;
    }

    public double getLatitude() {
        return this.latitude;
    }

    public double getLongitude() {
        return this.longitude;
    }

    public String getCodeIATA() {
        return this.codeIATA;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }

    public double calculDistance(Aeroport a) {
        double lat1 = Math.toRadians(this.latitude);
        double lon1 = Math.toRadians(this.longitude);
        double lat2 = Math.toRadians(a.latitude);
        double lon2 = Math.toRadians(a.longitude);
        double dLat = lat2 - lat1;
        double dLon = lon2 - lon1;
        double meanLat = (lat1 + lat2) / (double)2.0F;
        double norme = Math.sqrt(Math.pow(dLat, (double)2.0F) + Math.pow(dLon * Math.cos(meanLat), (double)2.0F));
        return norme * (double)6371.0F;
    }

    public String toString() {
        return this.nom + " (" + this.codeIATA + ") [" + this.latitude + ", " + this.longitude + "]";
    }
}
