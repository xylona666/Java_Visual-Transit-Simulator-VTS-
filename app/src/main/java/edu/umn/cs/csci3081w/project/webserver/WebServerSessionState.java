package edu.umn.cs.csci3081w.project.webserver;

import java.util.HashMap;
import java.util.Map;

/**
 * The WebServerSessionState class stores the state of the WebServer session,
 * particularly the mapping of commands that can be executed during the simulation.
 * This class provides access to the list of available commands for the session.
 */
public class WebServerSessionState {

  private Map<String, SimulatorCommand> commands;

  /**
   * Constructor for WebServerSessionState.
   * Initializes the map to store commands.
   */
  public WebServerSessionState() {
    this.commands = new HashMap<String, SimulatorCommand>();
  }

  /**
   * Gets the map of commands for the current session.
   *
   * @return the map of command names to SimulatorCommand objects
   */
  public Map<String, SimulatorCommand> getCommands() {
    return commands;
  }
}
