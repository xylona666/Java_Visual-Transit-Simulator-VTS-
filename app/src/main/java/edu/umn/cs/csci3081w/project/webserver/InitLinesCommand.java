package edu.umn.cs.csci3081w.project.webserver;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import edu.umn.cs.csci3081w.project.model.Route;

/**
 * The InitLinesCommand class initializes the lines information for the simulation
 * and sends the data to the client. It retrieves the number of lines and line details
 * from the routes available in the simulator.
 */
public class InitLinesCommand extends SimulatorCommand {

  private VisualTransitSimulator simulator;

  /**
   * Constructor for InitLinesCommand.
   *
   * @param simulator the VisualTransitSimulator object used to retrieve routes and line data
   */
  public InitLinesCommand(VisualTransitSimulator simulator) {
    this.simulator = simulator;
  }

  /**
   * Executes the initialize lines command by retrieving routes from the simulator,
   * determining the number of lines, and sending the line names and types to the client.
   *
   * @param session the current simulation session
   * @param command the JSON object containing the initialize lines command
   */
  @Override
  public void execute(WebServerSession session, JsonObject command) {
    int numLines = (simulator.getRoutes().size()) / 2;
    // Each line has 2 routes (inbound and outbound)
    JsonObject data = new JsonObject();
    data.addProperty("command", "initLines");
    data.addProperty("numLines", numLines);

    JsonArray linesArray = new JsonArray();

    // Iterate through the routes, assuming every two routes form a line
    for (int i = 0; i < simulator.getRoutes().size(); i = i + 2) {
      Route currRoute = simulator.getRoutes().get(i);
      JsonObject s = new JsonObject();
      s.addProperty("name", currRoute.getLineName());
      s.addProperty("type", currRoute.getLineType());
      linesArray.add(s);
    }

    data.add("lines", linesArray);
    session.sendJson(data);
  }
}
