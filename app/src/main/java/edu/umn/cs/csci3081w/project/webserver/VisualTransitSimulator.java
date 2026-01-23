package edu.umn.cs.csci3081w.project.webserver;

import edu.umn.cs.csci3081w.project.model.Bus;
import edu.umn.cs.csci3081w.project.model.Counter;
import edu.umn.cs.csci3081w.project.model.Line;
import edu.umn.cs.csci3081w.project.model.Route;
import edu.umn.cs.csci3081w.project.model.StorageFacility;
import edu.umn.cs.csci3081w.project.model.Train;
import edu.umn.cs.csci3081w.project.model.Vehicle;
import java.util.ArrayList;
import java.util.List;

/**
 * The VisualTransitSimulator class is responsible for simulating transit operations,
 * including managing vehicles (buses, trains), routes, and the state of the simulation
 * over a series of time steps. It handles the creation, updating, and removal of
 * vehicles as they complete trips.
 */
public class VisualTransitSimulator {

  private static boolean LOGGING = false; // Logging flag for simulation output
  private boolean pause = false;

  private int numTimeSteps = 0;
  private int simulationTimeElapsed = 0;
  private Counter counter;
  private List<Route> routes;
  private List<Vehicle> activeVehicles;
  private List<Vehicle> completedTripVehicles;
  private List<Integer> vehicleStartTimings;
  private List<Integer> timeSinceLastVehicle;
  private StorageFacility storageFacility;

  /**
   * Constructor for VisualTransitSimulator.
   * Initializes the simulator with the configuration from a file and prepares the simulation state.
   *
   * @param configFile the file containing the simulation configuration
   */
  public VisualTransitSimulator(String configFile) {
    this.counter = new Counter();
    ConfigManager configManager = new ConfigManager();
    configManager.readConfig(counter, configFile);
    this.routes = configManager.getRoutes();
    this.storageFacility = configManager.getStorageFacility();

    this.activeVehicles = new ArrayList<>();
    this.completedTripVehicles = new ArrayList<>();
    this.vehicleStartTimings = new ArrayList<>();
    this.timeSinceLastVehicle = new ArrayList<>();

    if (VisualTransitSimulator.LOGGING) {
      System.out.println("////Simulation Routes////");
      for (Route route : routes) {
        route.report(System.out);
      }
    }
  }

  /**
   * Starts the simulation by initializing the number of time steps
   * and the start timings for vehicles.
   *
   * @param vehicleStartTimings the start timings for each vehicle
   * @param numTimeSteps        the total number of time steps for the simulation
   */
  public void start(List<Integer> vehicleStartTimings, int numTimeSteps) {
    this.vehicleStartTimings = vehicleStartTimings;
    this.numTimeSteps = numTimeSteps;
    for (int i = 0; i < vehicleStartTimings.size(); i++) {
      this.timeSinceLastVehicle.add(i, 0);
    }
    simulationTimeElapsed = 0;
  }

  /**
   * Responds to the Pause/Resume buttom being pressed by pauses the state
   * of the simulation.
   */
  public void pause() {
    this.pause = !pause;
  }

  /**
   * Updates the state of the simulation by progressing through time steps.
   * This method handles the creation of vehicles, updating of vehicles and routes,
   * and the return of completed vehicles to the storage facility.
   */
  public void update() {
    if (!pause) {
      simulationTimeElapsed++;
      if (simulationTimeElapsed > numTimeSteps) {
        return;
      }
      System.out.println("~~~~The simulation time is now at time step "
              + simulationTimeElapsed + "~~~~");
      // Generate vehicles based on start timings
      for (int i = 0; i < timeSinceLastVehicle.size(); i++) {
        if (timeSinceLastVehicle.get(i) <= 0) {
          Route outbound = routes.get(2 * i);
          Route inbound = routes.get(2 * i + 1);

          // Create buses or trains depending on route type
          if (outbound.getLineType().equals(Route.BUS_LINE)
              && inbound.getLineType().equals(Route.BUS_LINE)) {
            Line line = new Line(inbound.shallowCopy(), outbound.shallowCopy());
            Bus bus = storageFacility.createBusIfAvailable(line);
            if (bus != null) {
              activeVehicles.add(bus);
              System.out.println("Bus created at time step " + simulationTimeElapsed);
            }
          } else if (outbound.getLineType().equals(Route.TRAIN_LINE)
              && inbound.getLineType().equals(Route.TRAIN_LINE)) {
            Line line = new Line(inbound.shallowCopy(), outbound.shallowCopy());
            Train train = storageFacility.createTrainIfAvailable(line);
            if (train != null) {
              activeVehicles.add(train);
              System.out.println("Train created at time step " + simulationTimeElapsed);
            }
          }
          timeSinceLastVehicle.set(i, vehicleStartTimings.get(i));
        } else {
          timeSinceLastVehicle.set(i, timeSinceLastVehicle.get(i) - 1);
        }
      }
      // Update active vehicles
      for (int i = activeVehicles.size() - 1; i >= 0; i--) {
        Vehicle currVehicle = activeVehicles.get(i);
        currVehicle.update();
        if (currVehicle.isTripComplete()) {
          Vehicle completedTripVehicle = activeVehicles.remove(i);
          completedTripVehicles.add(completedTripVehicle);

          // Return vehicle to storage
          if (completedTripVehicle instanceof Bus) {
            storageFacility.returnBusToStorage();
          } else if (completedTripVehicle instanceof Train) {
            storageFacility.returnTrainToStorage();
          }
        } else if (VisualTransitSimulator.LOGGING) {
          currVehicle.report(System.out);
        }
      }
    }

    // Update routes
    for (Route currRoute : routes) {
      currRoute.update();
      if (VisualTransitSimulator.LOGGING) {
        currRoute.report(System.out);
      }
    }
  }

  /**
   * Gets the list of routes in the simulation.
   *
   * @return the list of routes
   */
  public List<Route> getRoutes() {
    return routes;
  }

  /**
   * Gets the list of active vehicles in the simulation.
   *
   * @return the list of active vehicles
   */
  public List<Vehicle> getActiveVehicles() {
    return activeVehicles;
  }

}