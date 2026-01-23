package edu.umn.cs.csci3081w.project.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Unit tests for the {@link Passenger} class.
 * This class tests the core functionality of the Passenger class, ensuring it behaves
 * as expected under various conditions.
 */
public class PassengerTest {

  private Passenger passenger;

  /**
   * Sets up the test environment before each test case.
   * Initializes a Passenger object used in the tests.
   */
  @BeforeEach
  public void setUp() {
    // Initialize a passenger with destination stop ID 5 and name "Test Passenger"
    passenger = new Passenger(5, "Test Passenger");
  }

  /**
   * Tests the {@link Passenger#Passenger(int, String)} constructor.
   * Verifies that the passenger is initialized with the correct destination and that
   * the passenger is not initially on a vehicle.
   */
  @Test
  public void testPassengerConstructor() {
    // Test the constructor values
    Assertions.assertEquals(5, passenger.getDestination());
    assertFalse(passenger.isOnVehicle());  // Should not be on a vehicle initially
  }

  /**
   * Tests the {@link Passenger#setOnVehicle()} method.
   * Verifies that the passenger is correctly marked as being on a vehicle.
   */
  @Test
  public void testSetOnVehicle() {
    // Set the passenger on the vehicle
    passenger.setOnVehicle();

    // Ensure the passenger is marked as on the vehicle
    assertTrue(passenger.isOnVehicle());
  }

  /**
   * Tests the {@link Passenger#pasUpdate()} method while the passenger is waiting at a stop.
   * Ensures that the passenger's status remains "at stop" when the update is called.
   */
  @Test
  public void testisOnVehicle() {
    // Update while the passenger is waiting at the stop
    passenger.pasUpdate();

    // The passenger should still be at the stop, not on the vehicle
    assertFalse(passenger.isOnVehicle());
  }

  /**
   * Tests the {@link Passenger#pasUpdate()} method while the passenger is on the vehicle.
   * Ensures that the passenger's status remains "on vehicle" after the update is called.
   */
  @Test
  public void testPasUpdateOnVehicle() {
    // Set the passenger on the vehicle and update
    passenger.setOnVehicle();
    passenger.pasUpdate();

    // The passenger should have spent time on the vehicle
    assertTrue(passenger.isOnVehicle());
  }

  /**
   * Tests the {@link Passenger#report(PrintStream)} method.
   * Captures the output of the report and verifies
   * that it contains the expected passenger information.
   */
  @Test
  public void testReport() {
    // Capture the output stream to verify the report method
    ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    PrintStream printStream = new PrintStream(outContent);

    passenger.report(printStream);

    // Check that the output contains the correct passenger information
    String output = outContent.toString();
    assertTrue(output.contains("Test Passenger"));
    assertTrue(output.contains("Destination: 5"));
    assertTrue(output.contains("Wait at stop: 0"));
  }
}
