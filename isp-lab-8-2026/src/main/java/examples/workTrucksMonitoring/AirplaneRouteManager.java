package examples.workTrucksMonitoring;

import com.fasterxml.jackson.databind.ObjectMapper;
import examples.files.FileReadUtil;
import examples.files.FilesAndFoldersUtil;
import isp.lab8.airways.Waypoint;
import isp.lab8.airways.WaypointDistanceCalculator;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class AirplaneRouteManager {

    public void createRute(List<Waypoint> waypoints, String routeName) throws IOException {
        String workingFolder = Paths.get("route-manager", routeName).toAbsolutePath().toString();
        FilesAndFoldersUtil.createFolder(workingFolder);
        ObjectMapper objectMapper = new ObjectMapper();
        for (Waypoint wp : waypoints) {
//            objectMapper.writeValue(new FileWriter(Paths.get(workingFolder, wp.getName() + ".json").toString()), wp);
        }
    }

    public List<Waypoint> readRoute(String routeName) throws IOException {
        ObjectMapper objectMapper = new ObjectMapper();

        List<Waypoint> waypoints = new ArrayList<>();
        String workingFolder = Paths.get("route-manager", routeName).toAbsolutePath().toString();

        List<String> files = FilesAndFoldersUtil.getFilesInFolder(workingFolder);
        for (String file : files) {
            String jsonContent = FileReadUtil.readAllFileLines(Paths.get(workingFolder, file).toString()).stream().collect(Collectors.joining("\n"));
            Waypoint wp = objectMapper.readValue(jsonContent, Waypoint.class);
            waypoints.add(wp);
        }
        return waypoints;
    }

    public double calculateDistance(List<Waypoint> waypoints) {
        double distance = 0;
        for (int i = 0; i < waypoints.size() - 1; i++) {
            Waypoint wp1 = waypoints.get(i);
            Waypoint wp2 = waypoints.get(i + 1);
//            distance += WaypointDistanceCalculator.calculateDistance(wp1.getLatitude(), wp1.getLongitude(), wp2.getLatitude(), wp2.getLongitude());
            ;
        }
        return distance;
    }
}
