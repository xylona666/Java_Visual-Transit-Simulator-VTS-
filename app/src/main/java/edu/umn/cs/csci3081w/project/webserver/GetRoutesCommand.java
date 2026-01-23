package edu.umn.cs.csci3081w.project.webserver;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import edu.umn.cs.csci3081w.project.model.Route;
import java.util.List;

/**
 * The GetRoutesCommand class retrieves route information from the simulation and
 * sends it back to the client in a JSON format. This class extends the
 * SimulatorCommand class and overrides its execute method.
 */
public class GetRoutesCommand extends SimulatorCommand {

  private VisualTransitSimulator simulator;

  /**
   * Constructor for GetRoutesCommand.
   *
   * @param simulator the VisualTransitSimulator object used to retrieve route data
   */
  public GetRoutesCommand(VisualTransitSimulator simulator) {
    this.simulator = simulator;
  }

  /**
   * Executes the get routes command by retrieving the routes from the simulator,
   * converting the data to JSON format, and sending the information to the client.
   *
   * @param session the current simulation session
   * @param command the JSON object containing the get routes command
   */
  @Override
  public void execute(WebServerSession session, JsonObject command) {
    List<Route> routes = simulator.getRoutes();
    JsonObject data = new JsonObject();
    data.addProperty("command", "updateRoutes");
    JsonArray routesArray = new JsonArray();

    // Iterate through each route to retrieve information
    for (int i = 0; i < routes.size(); i++) {
      JsonObject r = new JsonObject();
      r.addProperty("id", routes.get(i).getId());

      JsonArray stopArray = new JsonArray();
      // Iterate through each stop for the route
      for (int j = 0; j < (routes.get(i).getStops().size()); j++) {
        JsonObject stopStruct = new JsonObject();
        stopStruct.addProperty("id", routes.get(i).getStops().get(j).getId());
        stopStruct.addProperty("numPeople", routes.get(i).getStops().get(j).getPassengers().size());

        // Add position (longitude, latitude) information
        JsonObject jsonObj = new JsonObject();
        jsonObj.addProperty("longitude",
            routes.get(i).getStops().get(j).getPosition().getLongitude());
        jsonObj.addProperty("latitude",
            routes.get(i).getStops().get(j).getPosition().getLatitude());
        stopStruct.add("position", jsonObj);

        stopArray.add(stopStruct);
      }
      r.add("stops", stopArray);
      routesArray.add(r);
    }

    data.add("routes", routesArray);
    session.sendJson(data);
  }
}
