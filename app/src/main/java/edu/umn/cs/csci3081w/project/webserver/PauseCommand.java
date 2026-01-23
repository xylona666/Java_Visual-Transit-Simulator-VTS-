package edu.umn.cs.csci3081w.project.webserver;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;

/**
 * The PauseCommand class is responsible for pausing the state of the simulation.
 * It triggers the simulation pause logic through the VisualTransitSimulator.
 */
public class PauseCommand extends SimulatorCommand {

  private VisualTransitSimulator simulator;

  /**
   * Pauses simulation constructor functionality.
   *
   * @param simulator the VisualTransitSimulator object used to pause the simulation
   */
  public PauseCommand(VisualTransitSimulator simulator) {
    this.simulator = simulator;
  }

  /**
   * Executes the pause command by triggering a pause of the simulation state.
   * This method calls the `pause()` function of the VisualTransitSimulator.
   *
   * @param session current simulation session
   * @param command the content of the start simulations content
   */
  @Override
  public void execute(WebServerSession session, JsonObject command) {
    simulator.pause();
  }

}
