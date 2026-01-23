package edu.umn.cs.csci3081w.project.webserver;

import edu.umn.cs.csci3081w.project.model.Bus;
import edu.umn.cs.csci3081w.project.model.Counter;
import edu.umn.cs.csci3081w.project.model.Line;
import edu.umn.cs.csci3081w.project.model.Position;
import edu.umn.cs.csci3081w.project.model.RandomPassengerGenerator;
import edu.umn.cs.csci3081w.project.model.Route;
import edu.umn.cs.csci3081w.project.model.Stop;
import edu.umn.cs.csci3081w.project.model.StorageFacility;
import edu.umn.cs.csci3081w.project.model.Train;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import org.apache.commons.io.FileUtils;

/**
 * The ConfigManager class is responsible for configuring the state of the simulation.
 * It is used to read the configuration file and using that information, it
 * calculates the distances between subsequent stops. It also has methods to return
 * the route and storageFacility information.
 */
public class ConfigManager {
  private static final String LINE_START = "LINE_START";
  private static final String LINE_END = "LINE_END";
  private static final String ROUTE_START = "ROUTE_START";
  private static final String ROUTE_END = "ROUTE_END";
  private static final String BUS_LINE = "BUS_LINE";
  private static final String TRAIN_LINE = "TRAIN_LINE";
  private static final String STORAGE_FACILITY_START = "STORAGE_FACILITY_START";
  private static final String STORAGE_FACILITY_END = "STORAGE_FACILITY_END";

  private List<Route> routes = new ArrayList<>();
  private StorageFacility storageFacility;

  public ConfigManager() {}

  /**
   * Reads the configuration file, which contains information about lines, routes, stops,
   * and the storage facility.
   *
   * @param counter  Counter for identifiers
   * @param fileName Name of the configuration file
   */
  public void readConfig(Counter counter, String fileName) {
    File configFile = FileUtils.getFile(fileName);
    try {
      String currLineName = "";
      String currLineType = "";
      String currRouteName = "";
      List<Stop> stops = new ArrayList<>();
      List<Double> probabilities = new ArrayList<>();
      boolean isReadingStorageFacility = false;
      int busesNum = 0;
      int trainsNum = 0;

      Scanner scanner = new Scanner(configFile);
      while (scanner.hasNextLine()) {
        String line = scanner.nextLine().trim();
        String[] splits = line.split(",");
        String chunk = splits[0].trim();

        if (chunk.equals(LINE_START)) {
          currLineType = "";
          String lineTypeFromConfig = splits[1].trim();
          if (lineTypeFromConfig.equals(BUS_LINE)) {
            currLineType = Route.BUS_LINE;
          } else if (lineTypeFromConfig.equals(TRAIN_LINE)) {
            currLineType = Route.TRAIN_LINE;
          }
          currLineName = splits[2].trim();
        } else if (chunk.equals(LINE_END)) {
          currLineType = "";
          currLineName = "";
        } else if (chunk.equals(ROUTE_START)) {
          currRouteName = splits[1].trim();
        } else if (chunk.equals(ROUTE_END)) {
          if (!stops.isEmpty()) {
            List<Double> distances = calculateDistances(stops);
            routes.add(new Route(
                counter.getRouteIdCounterAndIncrement(),
                currLineName,
                currLineType,
                currRouteName,
                stops,
                distances,
                new RandomPassengerGenerator(stops, probabilities)
            ));
            currRouteName = "";
            stops.clear();
            probabilities.clear();
          }
        } else if (chunk.equals("STOP")) {
          String currStopName = splits[1].trim();
          double currStopLatitude = Double.parseDouble(splits[2].trim());
          double currStopLongitude = Double.parseDouble(splits[3].trim());
          double probability = Double.parseDouble(splits[4].trim());
          probabilities.add(probability);
          stops.add(new Stop(
              counter.getStopIdCounterAndIncrement(),
              currStopName,
              new Position(currStopLongitude, currStopLatitude)
          ));
        } else if (chunk.equals(STORAGE_FACILITY_START)) {
          isReadingStorageFacility = true;
        } else if (chunk.equals(STORAGE_FACILITY_END)) {
          storageFacility = new StorageFacility(busesNum, trainsNum);
          isReadingStorageFacility = false;
        } else if (isReadingStorageFacility) {
          if (chunk.equals("BUSES")) {
            busesNum = Integer.parseInt(splits[1].trim());
          } else if (chunk.equals("TRAINS")) {
            trainsNum = Integer.parseInt(splits[1].trim());
          }
        }
      }
      scanner.close();
    } catch (Exception e) {
      e.printStackTrace();
    }
  }

  /**
   * Calculates the distances between subsequent stops.
   *
   * @param stops List of stops
   * @return List of distances between the stops
   */
  private List<Double> calculateDistances(List<Stop> stops) {
    List<Double> distances = new ArrayList<>();
    for (int i = 1; i < stops.size(); i++) {
      Stop prevStop = stops.get(i - 1);
      Stop currStop = stops.get(i);
      double prevLatitude = prevStop.getPosition().getLatitude() * 69 * 2;
      double prevLongitude = prevStop.getPosition().getLongitude() * 55 * 2;
      double currLatitude = currStop.getPosition().getLatitude() * 69 * 2;
      double currLongitude = currStop.getPosition().getLongitude() * 55 * 2;
      double dist = Math.sqrt(
          Math.pow(currLatitude - prevLatitude, 2)
              + Math.pow(currLongitude - prevLongitude, 2)
      );
      distances.add(dist);
    }
    return distances;
  }

  public List<Route> getRoutes() {
    return routes;
  }

  public StorageFacility getStorageFacility() {
    return storageFacility;
  }
}
