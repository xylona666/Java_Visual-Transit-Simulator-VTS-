package edu.umn.cs.csci3081w.project.webserver;

import com.google.gson.JsonObject;

/**
 * The SimulatorCommand class is an abstract class that represents a command
 * in the simulator. Subclasses must implement the execute method to define
 * specific actions for different simulator commands.
 */
public abstract class SimulatorCommand {

  /**
   * Executes the command by processing the given session and command data.
   * Each subclass must implement its own logic for handling the command.
   *
   * @param session the current simulation session
   * @param command the JSON object containing the command data
   */
  public abstract void execute(WebServerSession session, JsonObject command);
}
