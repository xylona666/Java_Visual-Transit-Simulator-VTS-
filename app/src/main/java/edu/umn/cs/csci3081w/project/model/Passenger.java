package edu.umn.cs.csci3081w.project.model;

import java.io.PrintStream;

/**
 * The Passenger class represents a passenger using the transit system.
 * It tracks the passenger's name, destination stop, wait time, and time spent on
 * the vehicle.
 */
public class Passenger {

  private String name;
  private int destinationStopId;
  private int waitAtStop;
  private int timeOnVehicle;

  /**
   * Constructor for Passenger.
   *
   * @param destinationStopId the destination stop id where the passenger wants to get off
   * @param name              the name of the passenger
   */
  public Passenger(int destinationStopId, String name) {
    this.name = name;
    this.destinationStopId = destinationStopId;
    this.waitAtStop = 0;
    this.timeOnVehicle = 0;
  }

  /**
   * Updates the time spent waiting at the stop or on the vehicle.
   * Increments the wait time at the stop if the passenger is not on the vehicle.
   * Increments the time on the vehicle if the passenger is onboard.
   */
  public void pasUpdate() {
    if (isOnVehicle()) {
      timeOnVehicle++;
    } else {
      waitAtStop++;
    }
  }

  /**
   * Sets the passenger as onboard a vehicle.
   * Initializes the time spent on the vehicle.
   */
  public void setOnVehicle() {
    timeOnVehicle = 1;
  }

  /**
   * Checks whether the passenger is currently onboard a vehicle.
   *
   * @return true if the passenger is on the vehicle, false otherwise
   */
  public boolean isOnVehicle() {
    return timeOnVehicle > 0;
  }

  /**
   * Gets the destination stop id for the passenger.
   *
   * @return the destination stop id
   */
  public int getDestination() {
    return destinationStopId;
  }

  /**
   * Reports the statistics for the passenger including name, destination, wait time,
   * and time spent on the vehicle.
   *
   * @param out the stream for printing the passenger information
   */
  public void report(PrintStream out) {
    out.println("####Passenger Info Start####");
    out.println("Name: " + name);
    out.println("Destination: " + destinationStopId);
    out.println("Wait at stop: " + waitAtStop);
    out.println("Time on vehicle: " + timeOnVehicle);
    out.println("####Passenger Info End####");
  }

}
