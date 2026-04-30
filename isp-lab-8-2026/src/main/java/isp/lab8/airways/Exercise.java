package isp.lab8.airways;


import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Exercise {
    public static void main(String[] args) {

        Waypoint wp1 = new Waypoint(1,
                "Cluj-Napoca", 46.7852,
                23.6862, 310);
        Waypoint wp2 = new Waypoint(2, "Bucharest",
                44.5711, 26.0858, 90);
        List<Waypoint> route = new ArrayList<>();
        route.add(wp1);
        route.add(wp2);
        AirTraficController airTraficController = new AirTraficController();
        try {
            airTraficController.createRoute(route, "LRCL-LROP");
        } catch (IOException e) {
            System.out.println("Cannot create route");
        }

    }
}
