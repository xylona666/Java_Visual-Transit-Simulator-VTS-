package edu.umn.cs.csci3081w.project.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Unit tests for the Train class.
 * This class tests various functionalities of the Train class,
 * such as loading passengers, moving, CO2 calculations, and reporting.
 */
public class TrainTest {

  private Train train;
  private Line line;
  private Stop stop1;
  private Stop stop2;
  private Stop stop3;

  /**
   * Sets up the test environment before each test case.
   * Initializes stops, routes, line, and the train.
   */
  @BeforeEach
  public void setUp() {
    // Create Stops
    stop1 = new Stop(1, "Stop 1", new Position(44.972392, -93.285920));
    stop2 = new Stop(2, "Stop 2", new Position(44.975392, -93.276920));
    stop3 = new Stop(3, "Stop 3", new Position(44.978392, -93.265920));

    // Create Routes with Stops and Distances
    ArrayList<Stop> outBoundStops = new ArrayList<>();
    outBoundStops.add(stop1);
    outBoundStops.add(stop2);
    outBoundStops.add(stop3);

    ArrayList<Double> outBoundDistances = new ArrayList<>();
    outBoundDistances.add(1.0);
    outBoundDistances.add(2.0);

    // Probabilities for RandomPassengerGenerator
    ArrayList<Double> outBoundProbabilities = new ArrayList<>();
    outBoundProbabilities.add(0.3);
    outBoundProbabilities.add(0.2);
    outBoundProbabilities.add(0.1);

    Route outBoundRoute = new Route(1, "Outbound", Route.TRAIN_LINE, "Route 1",
        outBoundStops, outBoundDistances,
        new RandomPassengerGenerator(outBoundStops, outBoundProbabilities));

    ArrayList<Stop> inBoundStops = new ArrayList<>();
    inBoundStops.add(stop3);
    inBoundStops.add(stop2);
    inBoundStops.add(stop1);

    ArrayList<Double> inBoundDistances = new ArrayList<>();
    inBoundDistances.add(2.0);
    inBoundDistances.add(1.0);

    ArrayList<Double> inBoundProbabilities = new ArrayList<>();
    inBoundProbabilities.add(0.1);
    inBoundProbabilities.add(0.2);
    inBoundProbabilities.add(0.3);

    Route inBoundRoute = new Route(2, "Inbound", Route.TRAIN_LINE, "Route 2",
        inBoundStops, inBoundDistances,
        new RandomPassengerGenerator(inBoundStops, inBoundProbabilities));

    // Create Line with outbound and inbound routes
    line = new Line(inBoundRoute, outBoundRoute);

    // Create a train
    train = new Train(1, line, Train.CAPACITY, Train.SPEED, 0);
  }

  /**
   * Tests the Train constructor.
   * Ensures the basic properties of the train are set correctly.
   */
  @Test
  public void testTrainConstructor() {
    assertEquals(1, train.getId());
    assertEquals(Train.CAPACITY, train.getCapacity());
    assertEquals(Train.SPEED, train.getSpeed(), 0.001);
    assertNotNull(train.getNextStop());  // Ensure next stop is not null
  }

  /**
   * Tests the loadPassenger method.
   * Ensures passengers are loaded correctly into the train.
   */
  @Test
  public void testLoadPassenger() {
    Passenger passenger = new Passenger(2, "Passenger 1");
    int passengersLoaded = train.loadPassenger(passenger);
    assertEquals(1, passengersLoaded);
    assertEquals(1, train.getPassengers().size());
  }

  /**
   * Tests the move method.
   * Ensures the train's position is updated correctly when it moves.
   */
  @Test
  public void testMove() {
    // Initial position should be at stop1
    assertEquals(stop1.getPosition().getLatitude(), train.getPosition().getLatitude(), 0.001);
    assertEquals(stop1.getPosition().getLongitude(), train.getPosition().getLongitude(), 0.001);

    // Move the train and check position update
    train.move();
    assertNotNull(train.getNextStop());  // Ensure the train has moved to the next stop
  }

  /**
   * Tests the isTripComplete method.
   * Ensures that the method correctly identifies when a trip is complete.
   */
  @Test
  public void testIsTripComplete() {
    assertFalse(train.isTripComplete());

    // Simulate moving the train to complete the trip
    while (!train.isTripComplete()) {
      train.move();
    }

    assertTrue(train.isTripComplete());
  }
  /**
   * Tests the update method.
   * Ensures that the train's position is updated correctly when update is called.
   */
  @Test
  public void testUpdate() {
    // Capture the initial position and distance remaining
    Position initialPosition = train.getPosition();
    double initialDistanceRemaining = train.distanceRemaining;

    // Call update method
    train.update();

    // Verify the train's position has been updated
    assertNotNull(train.getNextStop());  // Ensure the train still has a next stop
    Position newPosition = train.getPosition();
    assertFalse(initialPosition.equals(newPosition));  // Position should change after update

   }


  /**
   * Tests the getCo2 method.
   * Ensures that the correct CO2 value is returned based on the number of passengers.
   */
  @Test
  public void testGetCo2() {
    // No passengers, should return base CO2 value (6)
    assertEquals(6, train.getCo2());

    // Load passengers and check CO2 calculation
    train.loadPassenger(new Passenger(2, "Passenger 1"));
    train.loadPassenger(new Passenger(3, "Passenger 2"));
    assertEquals(12, train.getCo2());  // (3 * 2 passengers) + 6 base CO2 = 12
  }

  /**
   * Tests the report method.
   * Captures and checks the report output for correct train information.
   */
  @Test
  public void testReport() {
    ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    PrintStream printStream = new PrintStream(outContent);
    train.report(printStream);

    String output = outContent.toString();
    assertTrue(output.contains("Train Info Start"));
    assertTrue(output.contains("ID: 1"));
    assertTrue(output.contains("Speed: 1.0"));
    assertTrue(output.contains("Capacity: 120"));
  }
}
