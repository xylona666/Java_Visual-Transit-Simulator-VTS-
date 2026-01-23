package edu.umn.cs.csci3081w.project.webserver;

import com.google.gson.JsonObject;

/**
 * The UpdateCommand class is responsible for updating the state of the simulation.
 * It triggers the simulation update logic through the VisualTransitSimulator.
 */
public class UpdateCommand extends SimulatorCommand {

  private VisualTransitSimulator simulator;

  /**
   * Constructor for UpdateCommand.
   *
   * @param simulator the VisualTransitSimulator object used to update the simulation
   */
  public UpdateCommand(VisualTransitSimulator simulator) {
    this.simulator = simulator;
  }

  /**
   * Executes the update command by triggering an update of the simulation state.
   * This method calls the `update()` function of the VisualTransitSimulator.
   *
   * @param session the current simulation session
   * @param command the JSON object containing the update command
   */
  @Override
  public void execute(WebServerSession session, JsonObject command) {
    simulator.update();
  }

}
