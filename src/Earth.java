import javafx.scene.Group;
import javafx.scene.paint.PhongMaterial;
import javafx.scene.shape.Sphere;
import javafx.scene.image.Image;
import javafx.animation.AnimationTimer;
import javafx.scene.transform.Rotate;
import javafx.scene.paint.Color;

public class Earth extends Group {

    private Sphere sph;
    private Rotate ry = new Rotate(0, Rotate.Y_AXIS);

    public Earth() {
        sph = new Sphere(300);
        sph.getTransforms().add(ry);
        this.getChildren().add(sph);

        PhongMaterial material = new PhongMaterial();
        material.setDiffuseMap(new Image("file:data/earth.jpg"));
        sph.setMaterial(material);

        AnimationTimer timer = new AnimationTimer() {
            @Override
            public void handle(long time) {
                double angle = (time / 1_000_000_000.0) * (360.0 / 15.0);
                ry.setAngle(angle);
            }
        };
        timer.start();
    }

    public Sphere createSphere(Aeroport a, Color color) {
        Sphere s = new Sphere(3);
        PhongMaterial m = new PhongMaterial(color);
        s.setMaterial(m);

        double R = 300;

        double lat = Math.toRadians(a.getLatitude());
        double lon = Math.toRadians(a.getLongitude());

        double x = R * Math.cos(lat) * Math.sin(lon);
        double y = -R * Math.sin(lat);
        double z = -R * Math.cos(lat) * Math.cos(lon);

        s.setTranslateX(x);
        s.setTranslateY(y);
        s.setTranslateZ(z);

        return s;
    }

    public void displayRedSphere(Aeroport a) {
        this.getChildren().add(createSphere(a, Color.RED));
    }
    public void displayYellowSphere(Aeroport a) {
        this.getChildren().add(createSphere(a, Color.YELLOW));
    }

}
