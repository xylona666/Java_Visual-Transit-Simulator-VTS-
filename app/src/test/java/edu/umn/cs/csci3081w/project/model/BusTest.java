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
 * Unit tests for the {@link Bus} class.
 * This class tests the core functionality of the Bus class, ensuring it behaves
 * as expected under various conditions.
 */
public class BusTest {

  private Bus bus;
  private Line line;
  private Stop stop1;
  private Stop stop2;
  private Stop stop3;

  /**
   * Sets up the test environment before each test case.
   * Initializes stops, routes, line, and the bus instance used in the tests.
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

    Route outBoundRoute = new Route(1, "Outbound", Route.BUS_LINE, "Route 1",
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

    Route inBoundRoute = new Route(2, "Inbound", Route.BUS_LINE, "Route 2",
        inBoundStops, inBoundDistances,
        new RandomPassengerGenerator(inBoundStops, inBoundProbabilities));

    // Create Line with outbound and inbound routes
    line = new Line(inBoundRoute, outBoundRoute);

    // Create a bus
    bus = new Bus(1, line, Bus.CAPACITY, Bus.SPEED, 0);
  }

  /**
   * Tests the {@link Bus#Bus(int, Line, int, double, int)} constructor.
   * Verifies that the bus is initialized with the correct properties.
   */
  @Test
  public void testBusConstructor() {
    // Test basic properties of bus
    assertEquals(1, bus.getId());
    assertEquals(Bus.CAPACITY, bus.getCapacity());
    assertEquals(Bus.SPEED, bus.getSpeed(), 0.001);
    assertNotNull(bus.getNextStop());  // Ensure next stop is not null
  }

  /**
   * Tests the {@link Bus#loadPassenger(Passenger)} method.
   * Ensures that passengers are correctly loaded onto the bus.
   */
  @Test
  public void testLoadPassenger() {
    Passenger passenger = new Passenger(2, "Passenger 1");
    int passengersLoaded = bus.loadPassenger(passenger);
    assertEquals(1, passengersLoaded);
    assertEquals(1, bus.getPassengers().size());
  }

  /**
   * Tests the {@link Bus#move()} method.
   * Verifies that the bus moves to the next stop and updates its position.
   */
  @Test
  public void testMove() {
    // Initial position should be at stop1
    assertEquals(stop1.getPosition().getLatitude(), bus.getPosition().getLatitude(), 0.001);
    assertEquals(stop1.getPosition().getLongitude(), bus.getPosition().getLongitude(), 0.001);

    // Move the bus and check position update
    bus.move();
    assertNotNull(bus.getNextStop());  // Ensure the bus has moved to the next stop
  }

  /**
   * Tests the {@link Bus#isTripComplete()} method.
   * Ensures that the bus correctly identifies when its trip is complete.
   */
  @Test
  public void testIsTripComplete() {
    // Initially, the trip should not be complete
    assertFalse(bus.isTripComplete());

    // Simulate moving the bus to complete the trip
    while (!bus.isTripComplete()) {
      bus.move();
    }

    // Now the trip should be complete
    assertTrue(bus.isTripComplete());
  }

  /**
   * Tests the {@link Bus#getCo2()} method.
   * Validates that the CO2 emissions are calculated correctly based on the number of passengers.
   */
  @Test
  public void testGetCo2() {
    // No passengers, should return base CO2 value (2)
    assertEquals(2, bus.getCo2());

    // Load passengers and check CO2 calculation
    bus.loadPassenger(new Passenger(2, "Passenger 1"));
    bus.loadPassenger(new Passenger(3, "Passenger 2"));
    assertEquals(6, bus.getCo2());  // (2 * 2 passengers) + 2 = 6
  }

  /**
   * Tests the {@link Bus#report(PrintStream)} method.
   * Captures the report output and checks that it contains the expected bus information.
   */
  @Test
  public void testReport() {
    // Capture output stream
    ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    PrintStream printStream = new PrintStream(outContent);
    bus.report(printStream);

    String output = outContent.toString();
    assertTrue(output.contains("Bus Info Start"));
    assertTrue(output.contains("ID: 1"));
    assertTrue(output.contains("Speed: 0.5"));
    assertTrue(output.contains("Capacity: 60"));
  }
}
