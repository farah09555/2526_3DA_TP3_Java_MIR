import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import javafx.scene.PerspectiveCamera;
import javafx.scene.input.MouseEvent;
import javafx.scene.input.MouseButton;
import javafx.scene.input.PickResult;

public class Interface extends Application {

    private World world;
    private double previousY;

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("TP3 Aviation");

        world = new World();

        Earth earth = new Earth();
        Pane pane = new Pane(earth);
        pane.setPickOnBounds(false);

        Scene theScene = new Scene(pane, 800, 600, true);

        PerspectiveCamera camera = new PerspectiveCamera(true);
        camera.setTranslateZ(-1200);
        camera.setNearClip(0.1);
        camera.setFarClip(5000);
        camera.setFieldOfView(35);
        theScene.setCamera(camera);

        // ZOOM
        theScene.addEventHandler(MouseEvent.ANY, event -> {
            if (event.getEventType() == MouseEvent.MOUSE_PRESSED) {
                previousY = event.getSceneY();
            }
            if (event.getEventType() == MouseEvent.MOUSE_DRAGGED) {
                double delta = event.getSceneY() - previousY;
                camera.setTranslateZ(camera.getTranslateZ() + delta * 2);
                previousY = event.getSceneY();
            }
        });

        // CLIC DROIT
        theScene.addEventHandler(MouseEvent.MOUSE_CLICKED, event -> {
            if (event.getButton() == MouseButton.SECONDARY) {

                PickResult pick = event.getPickResult();

                if (pick != null && pick.getIntersectedNode() != null) {

                    double x = pick.getIntersectedPoint().getX();
                    double y = pick.getIntersectedPoint().getY();
                    double z = pick.getIntersectedPoint().getZ();

                    double R = 300;
                    double lat = Math.toDegrees(Math.asin(-y / R));
                    double lon = Math.toDegrees(Math.atan2(x, -z));

                    Aeroport nearest = world.findNearest(lat, lon);
                    System.out.println("Nearest airport: " + nearest);

                    earth.displayRedSphere(nearest);

                    // THREAD ONLINE
                    new Thread(() -> {
                        try {
                            String url =
                                    "http://api.aviationstack.com/v1/flights?access_key=d6e56482a2bd560b0adf10ebcedd0946&arr_iata="
                                            + nearest.getCodeIATA();

                            java.net.http.HttpClient client = java.net.http.HttpClient.newHttpClient();
                            java.net.http.HttpRequest req = java.net.http.HttpRequest.newBuilder()
                                    .uri(java.net.URI.create(url))
                                    .build();

                            java.net.http.HttpResponse<String> resp =
                                    client.send(req, java.net.http.HttpResponse.BodyHandlers.ofString());
                            System.out.println("Réponse API brute : " + resp.body());

                            JsonFlightFillerOracle filler =
                                    new JsonFlightFillerOracle(resp.body(), world);

                            javafx.application.Platform.runLater(() -> {
                                for (Flight f : filler.getList()) {
                                    earth.displayYellowSphere(f.getDeparture());
                                }
                            });

                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }).start();
                }
            }
        });

        primaryStage.setScene(theScene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
