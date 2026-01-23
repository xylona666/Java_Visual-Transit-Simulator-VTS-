package edu.umn.cs.csci3081w.project.webserver;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import edu.umn.cs.csci3081w.project.model.Bus;
import edu.umn.cs.csci3081w.project.model.Train;
import edu.umn.cs.csci3081w.project.model.Vehicle;
import java.util.List;

/**
 * The GetVehiclesCommand class retrieves information about active vehicles
 * in the simulation and sends it back to the client in a JSON format.
 * This class extends the SimulatorCommand class and overrides its execute method.
 */
public class GetVehiclesCommand extends SimulatorCommand {

  private VisualTransitSimulator simulator;

  /**
   * Constructor for GetVehiclesCommand.
   *
   * @param simulator the VisualTransitSimulator object used to retrieve vehicle data
   */
  public GetVehiclesCommand(VisualTransitSimulator simulator) {
    this.simulator = simulator;
  }

  /**
   * Executes the get vehicles command by retrieving the active vehicles from the simulator,
   * converting the data to JSON format, and sending the information to the client.
   *
   * @param session the current simulation session
   * @param command the JSON object containing the get vehicles command
   */
  @Override
  public void execute(WebServerSession session, JsonObject command) {
    List<Vehicle> vehicles = simulator.getActiveVehicles();
    JsonObject data = new JsonObject();
    data.addProperty("command", "updateVehicles");
    JsonArray vehiclesArray = new JsonArray();

    // Iterate through each active vehicle to retrieve information
    for (int i = 0; i < vehicles.size(); i++) {
      Vehicle currVehicle = vehicles.get(i);
      JsonObject s = new JsonObject();
      s.addProperty("id", currVehicle.getId());
      s.addProperty("numPassengers", currVehicle.getPassengers().size());
      s.addProperty("capacity", currVehicle.getCapacity());

      // Determine if the vehicle is a Bus or Train
      String vehicleType = "";
      if (currVehicle instanceof Bus) {
        vehicleType = Bus.BUS_VEHICLE;
      } else if (currVehicle instanceof Train) {
        vehicleType = Train.TRAIN_VEHICLE;
      }
      s.addProperty("type", vehicleType);
      s.addProperty("co2", currVehicle.getCo2());

      // Add vehicle position (longitude, latitude)
      JsonObject jsonObject = new JsonObject();
      jsonObject.addProperty("longitude", currVehicle.getPosition().getLongitude());
      jsonObject.addProperty("latitude", currVehicle.getPosition().getLatitude());
      s.add("position", jsonObject);

      vehiclesArray.add(s);
    }

    data.add("vehicles", vehiclesArray);
    session.sendJson(data);
  }
}
