package isp.lab8.airways;

import com.fasterxml.jackson.databind.ObjectMapper;
import examples.files.FilesAndFoldersUtil;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class AirTraficController {

    public void createRoute(List<Waypoint> route, String routeName) throws IOException {

        String workingFolder = Paths.get("route-manger", routeName)
                .toAbsolutePath().toString();
        FilesAndFoldersUtil.createFolder(workingFolder);
        ObjectMapper objectMapper = new ObjectMapper();
        for (Waypoint wp : route) {
            objectMapper.writeValue(
                    new FileWriter(Paths.get(workingFolder,
                            wp.getIndex() + "-" + wp.getName()
                                    + ".json").toString()), wp);

        }
    }

    public List<Waypoint> readRoute(String routeName) {
        return new ArrayList<>();
    }
}
