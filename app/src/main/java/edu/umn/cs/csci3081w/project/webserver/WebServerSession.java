package edu.umn.cs.csci3081w.project.webserver;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import javax.websocket.OnClose;
import javax.websocket.OnError;
import javax.websocket.OnMessage;
import javax.websocket.OnOpen;
import javax.websocket.Session;
import javax.websocket.server.ServerEndpoint;

/**
 * The WebServerSession class handles the WebSocket communication between the server and client.
 * It receives commands from the client, processes them, and sends back JSON responses.
 * The class manages session lifecycle events such as opening and closing connections.
 */
@ServerEndpoint(
    value = "/simulator",
    subprotocols = {"web_server"}
)
public class WebServerSession {

  private Session session;
  private WebServerSessionState webServerState;

  /**
   * Constructor for WebServerSession.
   * Prints a message indicating the class is loaded.
   */
  public WebServerSession() {
    System.out.println("class loaded " + this.getClass());
  }

  /**
   * Function which runs when a client connection is made.
   * Initializes the simulation commands and state.
   *
   * @param session the session object for the WebSocket connection
   */
  @OnOpen
  public void onOpen(Session session) {
    System.out.println("session opened");
    // Save session object
    this.session = session;
    webServerState = new WebServerSessionState();
    VisualTransitSimulator simulator = new VisualTransitSimulator(
        getClass().getClassLoader().getResource("config.txt").getFile());
    // Initialize available commands
    webServerState.getCommands().put("getRoutes", new GetRoutesCommand(simulator));
    webServerState.getCommands().put("getVehicles", new GetVehiclesCommand(simulator));
    webServerState.getCommands().put("start", new StartCommand(simulator));
    webServerState.getCommands().put("pause", new PauseCommand(simulator));
    webServerState.getCommands().put("resume", new PauseCommand(simulator));
    webServerState.getCommands().put("update", new UpdateCommand(simulator));
    webServerState.getCommands().put("initLines", new InitLinesCommand(simulator));
  }

  /**
   * Function which executes when a simulation command is received from the client.
   * Parses the incoming message and executes the corresponding command.
   *
   * @param message the incoming message from the client in JSON format
   */
  @OnMessage
  public void onMessage(String message) {
    JsonObject commandJson = JsonParser.parseString(message).getAsJsonObject();
    String command = commandJson.get("command").getAsString();
    if (command != null) {
      if (webServerState.getCommands().keySet().contains(command)) {
        SimulatorCommand myC = webServerState.getCommands().get(command);
        myC.execute(this, commandJson);
      }
    }
  }

  /**
   * Sends simulation information to the client in JSON format.
   *
   * @param message the JSON message to send to the client
   */
  public void sendJson(JsonObject message) {
    try {
      session.getBasicRemote().sendText(message.toString());
    } catch (IOException ex) {
      ex.printStackTrace();
    }
  }

  /**
   * Handles errors during the WebSocket communication.
   *
   * @param e the exception that occurred during the communication
   */
  @OnError
  public void onError(Throwable e) {
    e.printStackTrace();
  }

  /**
   * Function which runs when the session is closed by the client.
   * Cleans up the session by setting it to null.
   *
   * @param session the session object that was closed
   */
  @OnClose
  public void onClose(Session session) {
    System.out.println("session closed");
    // Nullify the session as it is closed
    this.session = null;
  }
}
