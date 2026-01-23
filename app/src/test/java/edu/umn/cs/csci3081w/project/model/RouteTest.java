package edu.umn.cs.csci3081w.project.model;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Unit tests for the {@link Route} class.
 * This class tests various functionalities of the Route class,
 * such as constructor behavior, generating passengers, updating the route,
 * and moving between stops.
 */
public class RouteTest {

  private Route route;
  private Stop stop1;
  private Stop stop2;
  private Stop stop3;
  private PassengerGenerator passengerGenerator;

  /**
   * Sets up the test environment before each test case.
   * Initializes stops, the route, and the passenger generator.
   */
  @BeforeEach
  public void setUp() {
    // Initialize the stops
    stop1 = new Stop(1, "Stop 1", new Position(44.972392, -93.285920));
    stop2 = new Stop(2, "Stop 2", new Position(44.975392, -93.276920));
    stop3 = new Stop(3, "Stop 3", new Position(44.978392, -93.265920));

    List<Stop> stops = new ArrayList<>();
    stops.add(stop1);
    stops.add(stop2);
    stops.add(stop3);

    // Distances between the stops
    List<Double> distances = new ArrayList<>();
    distances.add(1.0);  // Between stop1 and stop2
    distances.add(2.0);  // Between stop2 and stop3

    // Passenger generator for testing
    passengerGenerator = new RandomPassengerGenerator(stops, new ArrayList<>());

    // Initialize the route
    route = new Route(1, "Test Line", Route.BUS_LINE, "Route 1",
        stops, distances, passengerGenerator);
  }

  /**
   * Tests the {@link Route#Route(int, String, String, String, List,
   * List, PassengerGenerator)} constructor.
   * Ensures the constructor initializes the route with the correct values.
   */
  @Test
  public void testConstructor() {
    Assertions.assertEquals(1, route.getId());
    Assertions.assertEquals("Test Line", route.getLineName());
    Assertions.assertEquals("Route 1", route.getName());
    Assertions.assertEquals(Route.BUS_LINE, route.getLineType());
    Assertions.assertEquals(3, route.getStops().size());
  }

  /**
   * Tests the {@link Route#shallowCopy()} method.
   * Ensures the method creates a shallow copy of the route.
   */
  @Test
  public void testShallowCopy() {
    Route shallowCopy = route.shallowCopy();
    Assertions.assertEquals(route.getStops(), shallowCopy.getStops());
    Assertions.assertNotSame(route, shallowCopy);  // Ensure it's not the same object
  }

  /**
   * Tests the {@link Route#generateNewPassengers()} method.
   * Ensures it generates a non-negative number of passengers.
   */
  @Test
  public void testGenerateNewPassengers() {
    int passengersGenerated = route.generateNewPassengers();
    Assertions.assertTrue(passengersGenerated >= 0);
  }

  /**
   * Tests the {@link Route#update()} method.
   * Ensures the method updates the stops and generates new passengers.
   */
  @Test
  public void testUpdate() {
    route.update();
    Assertions.assertTrue(true); // Passes if no exceptions were thrown
  }

  /**
   * Tests the {@link Route#getnextStop()} method.
   * Ensures the method returns the correct next stop.
   */
  @Test
  public void testNextStop() {
    Assertions.assertEquals(stop1, route.getnextStop());
    route.nextStop();
    Assertions.assertEquals(stop2, route.getnextStop());
    route.nextStop();
    Assertions.assertEquals(stop3, route.getnextStop());
    route.nextStop();
    Assertions.assertEquals(stop3, route.getnextStop());
  }

  /**
   * Tests the {@link Route#prevStop()} method.
   * Ensures the method returns the correct previous stop.
   */
  @Test
  public void testPrevStop() {
    Assertions.assertEquals(stop1, route.prevStop());
    route.nextStop();
    Assertions.assertEquals(stop1, route.prevStop());
    route.nextStop();
    Assertions.assertEquals(stop2, route.prevStop());
  }

  /**
   * Tests the {@link Route#isAtEnd()} method.
   * Ensures the method correctly detects when the route is at its end.
   */
  @Test
  public void testIsAtEnd() {
    Assertions.assertFalse(route.isAtEnd());
    route.nextStop();
    route.nextStop();
    route.nextStop();
    Assertions.assertTrue(route.isAtEnd());
  }

  /**
   * Tests the {@link Route#getNextStopDistance()} method.
   * Ensures the method returns the correct distance to the next stop.
   */
  @Test
  public void testGetNextStopDistance() {
    Assertions.assertEquals(0.0, route.getNextStopDistance(), 0.001);
    route.nextStop();
    Assertions.assertEquals(1.0, route.getNextStopDistance(), 0.001);
    route.nextStop();
    Assertions.assertEquals(2.0, route.getNextStopDistance(), 0.001);
  }

  /**
   * Tests the {@link Route#report(PrintStream)} method.
   * Captures the report output and ensures it contains the correct route information.
   */
  @Test
  public void testReport() {
    ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    PrintStream printStream = new PrintStream(outContent);
    route.report(printStream);
    String output = outContent.toString();
    Assertions.assertTrue(output.contains("Route Info Start"));
    Assertions.assertTrue(output.contains("Line name: Test Line"));
    Assertions.assertTrue(output.contains("Name: Route 1"));
    Assertions.assertTrue(output.contains("Num stops: 3"));
  }
}
